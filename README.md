# Weapon Forge

Client-side Fabric mod project for Minecraft 1.21.11 (Java 21).

- Press **P** to open the workshop.
- The current screen is an early UI prototype.
- Build on GitHub Actions with `.github/workflows/build.yml`.

## Important when replacing an older repository version

Delete obsolete Java source files from the repository before uploading this project.
In particular, remove old `WeaponForgeScreen.java` and old `WorkshopScreen.java` files.
The project uses Mojang official mappings, so its source imports must not be mixed with Yarn-mapped source files.

The current prototype is not yet a complete weapon editor: interactive item dragging,
real enchantment changes, custom weapon models, and persistence are future work.
