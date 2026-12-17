package me.mucloud.plugin.MK.AutoReplant

import org.bukkit.Material
import org.bukkit.Sound
import org.bukkit.Tag
import org.bukkit.block.Block
import org.bukkit.block.data.Ageable
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.block.Action
import org.bukkit.event.player.PlayerInteractEvent
import org.bukkit.inventory.EquipmentSlot

object Listener : Listener {

    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    fun onInteract(e: PlayerInteractEvent) {
        if (e.action != Action.RIGHT_CLICK_BLOCK) return
        if (e.hand != EquipmentSlot.HAND) return
        if (e.player.isSneaking) return

        val block: Block = e.clickedBlock ?: return
        if (!Tag.CROPS.isTagged(block.type)) return

        val data = block.blockData as? Ageable ?: return
        if (data.age != data.maximumAge) return

        val world = block.world
        val loc = block.location
        val crop = block.type

        // 用玩家手里的工具走原版掉落表，附魔（时运/精准采集等）与普通收获一致
        val drops = block.getDrops(e.player.inventory.itemInMainHand)
        drops.forEach { item ->
            world.dropItemNaturally(loc.add(0.5, 0.5, 0.5), item)
        }

        // 原版收获的粒子 + 音效
        world.playSound(loc, Sound.BLOCK_CROP_BREAK, 1.0f, 1.0f)

        // 同一格直接重种：age 归零
        val fresh = crop.createBlockData() as Ageable
        fresh.age = 0
        block.blockData = fresh

        e.isCancelled = true
    }
}
