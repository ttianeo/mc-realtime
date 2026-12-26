package com.tianeo.realtime.realtime;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLevelEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.clock.ServerClockManager;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.world.clock.WorldClocks;
import net.minecraft.world.level.gamerules.GameRules;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.LocalTime;

public class Realtime implements ModInitializer {
    public static final Logger LOGGER = LogManager.getLogger("Realtime");
    public int SetTimeOfDayCount = 0;

    @Override
    public void onInitialize() {
        // Register GameRules Event
        ServerLevelEvents.LOAD.register(this::DisableDoDaylightCycle);
        ServerTickEvents.START_SERVER_TICK.register(this::SetTimeToRealtime);
        LOGGER.info("Successfully loaded Realtime");
    }

    // disable advance_time (formerly doDaylightCycle) and init the value of timeOfDay
    public void DisableDoDaylightCycle(MinecraftServer server, ServerLevel level) {
        server.getGameRules().set(GameRules.ADVANCE_TIME, false, server);
        SetTimeOfDayCount = 59;
        SetTimeToRealtime(server);
    }

    // set game time to real time (every 60 ticks)
    public void SetTimeToRealtime(MinecraftServer server) {
        if (++SetTimeOfDayCount % 60 == 0) {
            try {
                ServerLevel world = server.overworld();
                if (world != null) {
                    LocalTime systemTime = LocalTime.now(); // system time
                    long ticks = calculateTicksFromLocalTime(systemTime);

                    Holder<WorldClock> overworldClock = world.dimensionType().defaultClock()
                            .orElseGet(() -> server.registryAccess()
                                    .lookupOrThrow(Registries.WORLD_CLOCK)
                                    .getOrThrow(WorldClocks.OVERWORLD));
                    ServerClockManager clockManager = server.clockManager();
                    if (clockManager.getInstance(overworldClock).totalTicks() != ticks) {
                        clockManager.setTotalTicks(overworldClock, ticks);
                    }
                } else {
                    LOGGER.error("Failed to get overworld pointer");
                }
            } catch (Exception e) {
                LOGGER.error("Failed to set time of day", e);
            }

            SetTimeOfDayCount = 0;
        }
    }

    public static long calculateTicksFromLocalTime(LocalTime systemTime) {
        // 6:00-0tick,18:00-12000tick
        // seconds passed from 6:00
        long secondsFromSixAM = systemTime.getSecond() + systemTime.getMinute() * 60L + (systemTime.getHour() - 6L) * 3600L;
        // transfer to ticks
        return (Math.round(secondsFromSixAM * 24000 / 86400.0) + 24000) % 24000;
    }
}
