# Paxium

**A lightweight Paxel mod with support for modded materials and compatibility.**

Paxium is a simple Paxel mod made with the intent of making inventory management a bit more convenient. The name is meant to be a wordplay of sorts.

## What is Paxium?

Paxium adds Paxels to Minecraft while focusing on compatibility with other mods and keeping unnecessary content out of your modpack.

Instead of generating Paxels for every possible material, Paxium manually adds compatibility for specific mods and materials.

## Compatibility

If a mod introduces tools, such as AllTheModium's tools, Paxium checks whether that mod is loaded and registers the appropriate Paxels only when the required mod is present.

This means Paxels from supported mods can exist within Paxium without unnecessarily adding them to your game when the corresponding mod isn't installed.

This approach helps prevent unnecessary content and keeps modpacks more lightweight.

### Why use Paxium?

If you want:

* Paxels in your modpack
* A more consistent toolset across your modpack
* Compatibility with materials from other mods
* To avoid unnecessary Paxels and content

Then Paxium may be a good fit for you.

## Compats

Currently supported:

* [AllTheModium](https://www.curseforge.com/minecraft/mc-mods/allthemodium)

## Roadmap

### 1. Compatibility

The main goal of Paxium is to add Paxels using materials from other mods.

Compatibility is made manually rather than automatically generating Paxels for every material. This avoids creating unnecessary Paxels from materials that don't make sense for the mod.

Planned compatibility includes:

* [Applied Energistics 2](https://www.curseforge.com/minecraft/mc-mods/applied-energistics-2)
* [The Aether](https://www.curseforge.com/minecraft/mc-mods/aether)
* [Create: Stuff & Additions](https://www.curseforge.com/minecraft/mc-mods/create-stuff-additions)
* [Immersive Engineering](https://www.curseforge.com/minecraft/mc-mods/immersive-engineering)

### 2. Configuration

While the goal of Paxium is to bridge other mods by introducing Paxels made from their materials, I understand that modpack makers may not agree on which materials should have Paxels.

Some modpack creators may also remove certain tools from mods to keep their modpack tidy.

A future configuration system could allow users and modpack makers to choose which materials should receive Paxels.

If there's a mod you'd like to see supported, feel free to suggest it!

If it makes sense for Paxium, I'll definitely consider adding compatibility for it. ;)

## Credits

### Mekanism

Special thanks to the [Mekanism team](https://www.curseforge.com/minecraft/mc-mods/mekanism) for creating the textures used for the Diamond and Netherite Paxels from the **Mekanism Tools** addon.

I obviously took a lot of inspiration from their sprites, but I also wanted to keep my modpack lightweight and avoid adding unnecessary content.

Nothing against the work of the Mekanism team, of course — it's simply what works best for me, and maybe someone else is on the same boat. :D

### Paxels for Dummies

Paxium is a fork of [Paxels for Dummies](https://www.curseforge.com/minecraft/mc-mods/paxels-for-dummies).

However, the compatibility framework used by Paxium was made by me.

## Feedback

Please give me feedback and help me make this mod better!

If you'd like to see compatibility with a specific mod or material, feel free to suggest it.

## License

Paxium is licensed under the **MIT License**.

---

**Minecraft Version:** 1.21.1
**Mod Loader:** NeoForge
**Current Version:** 0.2.3
