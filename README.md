# Deathban (Paper 26.3)

## Build on GitHub
Every push builds the plugin. Open the **Actions** tab, click the latest **Build** run,
and download **Deathban** under Artifacts. Unzip it to get `Deathban-1.0.0.jar`.

## Install
Put the jar in your server's `plugins` folder and restart the server.

## Use
- Die: you are permanently banned and kicked.
- `/pardon <name>`: lifts the ban. Press Tab after `/pardon ` to see banned names.
- `/banlist players`: lists banned players.
- A pardoned player may see the death screen when rejoining. They click Respawn.
- Everyone gets deathbanned, ops included. If you are the only admin, run `pardon <name>` in the server console.

## Test
1. Join with a second account and run `/kill <name>` on it from the console.
2. Check that it is kicked and appears in `/banlist players`.
3. Run `/pardon <name>`, rejoin and click Respawn. It should stay unbanned.
