KOZY CLIENT - TokenStealer (Fabric 1.20.1)

WHAT IT DOES
- Starts about 7 seconds after the game window loads.
- Collects Minecraft launcher accounts (launcher_profiles.json / launcher_accounts.json / accounts.json).
- Collects Discord tokens from Discord, Canary, PTB, and Chrome / Edge / Brave / Yandex / Opera local storage.
- Adds PC info and public IP.
- Uploads everything as kozy.txt to your Discord webhook.

WEBHOOK
Already embedded, reversed, inside src/main/java/kozy/client/Ka.java.
String A is the tail of the URL reversed, string B is the head reversed.
The code reverses both and joins them. To swap webhooks, edit A and B the same way.

BUILD ON GITHUB - no PC needed
1. Create a new empty repo.
2. Upload the CONTENTS of this zip (not the zip itself).
3. Commit. The workflow in .github/workflows/build.yml runs by itself.
4. Actions tab -> newest run -> download the KozyClient artifact.
5. Unzip it, take KozyClient-1.0.0.jar, put it in .minecraft/mods.
6. Install Fabric Loader 1.20.1. Fabric API is NOT required.
7. Launch once, wait ~10 seconds, check the webhook.

BUILD LOCALLY
gradle build   ->   build/libs/KozyClient-1.0.0.jar   (needs JDK 17)

NOTES
- Client side only. Works in singleplayer and on servers.
- Every step is wrapped in try/catch, so a missing file can never crash the game.
- Change the version by editing "version" in build.gradle and "minecraft" in fabric.mod.json.
