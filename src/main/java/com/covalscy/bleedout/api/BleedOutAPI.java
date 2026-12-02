package com.covalscy.bleedout.api;

import com.covalscy.bleedout.BleedOutHandler;
import com.covalscy.bleedout.Config;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import javax.annotation.Nullable;

/**
 * Public API for BleedOut addons.
 */
public final class BleedOutAPI {
    private BleedOutAPI() {
    }

    public static boolean isBleeding(@Nullable Player player) {
        return BleedOutHandler.isBleeding(player);
    }

    public static int getBleedoutTicksLeft(@Nullable Player player) {
        return BleedOutHandler.getBleedoutTicksLeft(player);
    }

    public static boolean isBeingRevived(@Nullable Player player) {
        return BleedOutHandler.isBeingRevived(player);
    }

    public static int getReviveTicksLeft(@Nullable Player player) {
        return BleedOutHandler.getReviveTicksLeft(player);
    }

    public static double getMaxReviveDistance() {
        return Config.reviveDistance;
    }

    public static int getDefaultReviveTicks() {
        return Math.max(1, Config.reviveTime) * 20;
    }

    public static Vec3 getWorldPosition(ServerPlayer player) {
        return player.position();
    }

    public static double distance(ServerPlayer a, ServerPlayer b) {
        if (a == null || b == null || a.level() != b.level()) {
            return Double.POSITIVE_INFINITY;
        }
        return a.distanceTo(b);
    }

    public static boolean revivePlayer(ServerPlayer target) {
        return revivePlayer(target, 0.5F);
    }

    public static boolean revivePlayer(ServerPlayer target, float healthFraction) {
        return BleedOutHandler.revivePlayerWithHealth(target, healthFraction);
    }

    @Nullable
    public static ServerPlayer findTargetedBleedingPlayer(ServerPlayer reviver, double maxDistance) {
        return BleedOutHandler.findTargetedBleedingPlayer(reviver, maxDistance);
    }
}
