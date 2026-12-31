# Skill Tree — Forge 1.20.1

Starter RPG skill-tree mod for Minecraft Java 1.20.1 / Forge 47.2.0.

## Current starter features
- Press **K** in-game to open the skill tree.
- Four starter skills: Power, Vitality, Mining and Archery.
- Unlocks spend Minecraft experience levels.
- Vitality adds max health; Mining grants Haste; Archery grants Speed.

## Build the JAR on GitHub (no Gradle installation on your PC)

1. Create/sign in to a GitHub account.
2. Create a **public** repository, for example `SkillTreeForge`.
3. Upload the contents of this project folder to the repository (including the hidden `.github` folder).
4. Open the repository's **Actions** tab.
5. Select **Build Forge mod** and press **Run workflow** (or wait for the build after pushing to `main`).
6. Open the completed workflow run. Under **Artifacts**, download `skilltree-forge-1.20.1`.
7. Extract the downloaded artifact ZIP. The `.jar` inside goes into `.minecraft/mods`.

## Important
This repository contains the original starter implementation, not the planned expanded version with six branches, 150 skills, bosses, structures or an admin panel. Those features still need to be implemented. The workflow automates compilation; it does not add those features or guarantee a successful build. If the build fails, open the workflow run and share the error log.

Target: Java 17, Minecraft 1.20.1, Forge 47.2.0.
