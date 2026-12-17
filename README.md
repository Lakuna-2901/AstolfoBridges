# AstolfoBridges

Bridge duels plugin (upstream: AstolfoDev/AstolfoBridges, GPL-3.0).

## Paper 1.21.1 port (Lakuna-2901 fork, 1.0-lakuna.1)

Ported to Paper 1.21.1 / Java 21 (api-version '1.21'). MongoDB driver updated to
mongodb-driver-sync 4.11.1 (shaded). Material/Sound renames: NETHER_PORTAL,
END_PORTAL, ENTITY_ENDER_DRAGON_DEATH/GROWL, ENTITY_EXPERIENCE_ORB_PICKUP;
wool checks use Tag.WOOL and team wool is MAGENTA_WOOL/ORANGE_WOOL.
The upstream hardcoded a placeholder MongoDB URL ("INSERT YOUR URL HERE") in
source, so it could not enable as shipped. The URI now comes from config.yml
(`mongodb-uri`); when unset, Mongo-backed scoring is disabled, the plugin still
enables, and /start refuses with a message. /start also guards sender type and
the 2-player requirement. License (GPL-3.0) unchanged, bundled in the jar.
