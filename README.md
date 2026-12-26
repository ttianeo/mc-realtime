# Real Time of Day

A small mod helps you synchronize game time with real-time

## Description

Real Time refers to the operating system where you run the MC client or server

Mod will disable game rules: `doDaylightCycle` (renamed to `advance_time` in MC 1.21.11+/26.x)

The corresponding relationship is as follows:

| Real Time | MC Time of Day (tick) |
|:---------:|:---------------------:|
|  6:00:00  |           0           |
| 18:00:00  |         12000         |
|  5:00:00  |         23000         |

## Download and Install

1. The latest stable release can be downloaded from our
   official [Modrinth](https://modrinth.com/mod/real-time-of-day) and [Curseforge](https://legacy.curseforge.com/minecraft/mc-mods/real-time-of-day) pages.
2. Download JAR files that match your MC version
3. Put it in the mod folder

## Supported Version

Available on both client and server

|     Mod Version     |  MC Version   |        Fabric API         |
|:-------------------:|:-------------:|:-------------------------:|
|  1.0.3-1.16-1.19.4  |  1.16-1.19.4  | \>= 0.13.1+build.370-1.16 |
|  1.0.3-1.20-1.21.1  |  1.20-1.21.1  |      \>= 0.83.0+1.20      |
| 1.0.3-1.21.2-1.21.6 | 1.21.2-1.21.6 |    \>= 0.106.1+1.21.2     |
| 1.0.4-26.4-26.4.1   |  26.4-26.4.1  |     \>= 0.169.4+26.4      |