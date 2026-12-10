# AutoMine - Minecraft Plugin

AutoMine is a lightweight Paper plugin for Minecraft servers that automatically breaks the block a player is looking at while auto-mining is enabled. It is ideal for survival and creative servers, event modes, minigames, or QoL tweaks where players want a hands-free mining experience. The plugin runs a periodic task that ray-traces up to 5 blocks in front of each enabled player and mines the targeted block, respecting the correct drops, routing them straight into the player's inventory (or dropping leftovers naturally on the ground), skipping bedrock, and automatically disabling itself when a player leaves the server.

## Install

1. Build the plugin from source with Maven (Java 21 required):
   ```
   mvn package
   ```
2. Copy the resulting `target/plugin-1.0.0.jar` into the `plugins/` folder of your Paper 1.21+ server.
3. Restart the server. The plugin registers the `/automine` command automatically - no configuration needed.

## Use

1. Join the server as a player.
2. Run `/automine` (or `/automine on`) to enable auto-mining. You will see a confirmation message.
3. Look at any block within 5 blocks of you - it breaks itself every 10 ticks (0.5 seconds) and the drops go into your inventory. An action bar message shows what was mined.
4. Run `/automine off` to disable auto-mining.
5. In creative mode, blocks are removed without drops. Bedrock is never broken. Spectators are ignored.
6. Auto-mining is automatically disabled when a player disconnects.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/5d6296c1-80f7-4cf2-9f3c-c7b217ec33a2?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=5d6296c1-80f7-4cf2-9f3c-c7b217ec33a2
