package me.Athar42.ap2cd.listener;

import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.TooltipDisplay;
import io.papermc.paper.event.block.JukeboxPlaylistAdvanceEvent;
import me.Athar42.ap2cd.AudioPlayer2CustomDiscs;
import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

public class AutoConvertJukeBoxPlaylist implements Listener {
    private final AutoConvertJukeBox autoConvertJukeBox = new AutoConvertJukeBox();

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onPlaylistAdvance(JukeboxPlaylistAdvanceEvent event) {

        if (AudioPlayer2CustomDiscs.getReverseAutomaticConvertMode()) return;

        ItemStack discItemStack = event.getPlaylistInventory().getItem(event.getSlot());
        if (discItemStack == null || !autoConvertJukeBox.isVanillaMusicDisc(discItemStack)) return;

        autoConvertJukeBox.convertIfNeeded(discItemStack);

        if (discItemStack.getItemMeta().getPersistentDataContainer().has(new NamespacedKey("customdiscs", "customdisc"), PersistentDataType.STRING)) {
            if (!discItemStack.hasData(DataComponentTypes.TOOLTIP_DISPLAY) || !discItemStack.getData(DataComponentTypes.TOOLTIP_DISPLAY).hiddenComponents().contains(DataComponentTypes.JUKEBOX_PLAYABLE)) {
                discItemStack.setData(DataComponentTypes.TOOLTIP_DISPLAY, TooltipDisplay.tooltipDisplay().addHiddenComponents(DataComponentTypes.JUKEBOX_PLAYABLE).build());
            }
        }
    }

}
