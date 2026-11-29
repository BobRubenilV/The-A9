
package com.apexnine.powers;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.item.ItemStack;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class PowerManager {

    private static final Set<String> VALID_POWERS =
            Set.of(
                    "water", "ice", "teleportation",
                    "fire", "magma",
                    "tornado", "storm",
                    "explosion", "gas",
                    "telekinesis", "telepathy",
                    "sand", "shield",
                    "size_manipulation",
                    "thunder", "electro_port",
                    "dark_claws", "bite",
                    "dragon_breath", "shadow_tail"
            );

    private static final ConcurrentHashMap<UUID, Set<String>> PLAYER_POWERS =
            new ConcurrentHashMap<>();

    public static boolean hasPower(PlayerEntity player, String power) {
        return PLAYER_POWERS
                .getOrDefault(player.getUuid(), Set.of())
                .contains(power);
    }

    public static void unlockPower(PlayerEntity player, String power) {
        if (!VALID_POWERS.contains(power)) return;

        PLAYER_POWERS
                .computeIfAbsent(player.getUuid(), id -> new HashSet<>())
                .add(power);
    }

    public static void savePowerToItem(PlayerEntity player, ItemStack stack) {
        if (!(stack.getItem() instanceof PowerCoreItem core)) return;

        unlockPower(player, core.getPowerId());
    }

    public static void removeAllPowers(PlayerEntity player) {
        PLAYER_POWERS.remove(player.getUuid());
    }

    public static Set<String> getPowers(PlayerEntity player) {
        return Set.copyOf(
                PLAYER_POWERS.getOrDefault(player.getUuid(), Set.of())
        );
    }
}
