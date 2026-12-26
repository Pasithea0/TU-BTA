package useless.legacyui.settings;

import net.minecraft.core.util.helper.ITranslatable;

/**
 * Title logo drawn on the main and pause menus.
 *
 * <p>Each constant carries the source size of its texture so the draw code can keep that artwork's
 * own aspect ratio. The console edition logos range from about 4.2:1 to 6.2:1, so drawing them all
 * into the single 569:139 box the mod shipped with would stretch them.
 */
public enum LogoStyle implements ITranslatable {
    TU_BTA("betterthanlegacy", 1138, 278),
    LEGACY_CONSOLE("legacy_console", 435, 81),
    XBOX("xbox", 255, 47),
    MINECRAFT("minecraft", 547, 88),
    XBOX_360_OLD("xbox_360_old", 561, 133),
    XBOX_360_NEW("xbox_360_new", 562, 105),
    XBOX_ONE("xbox_one", 890, 170),
    PS3("ps3", 565, 103),
    PS4("ps4", 908, 170),
    PS_VITA("ps_vita", 952, 175),
    SWITCH("switch", 575, 110),
    WII_U("wii_u", 1024, 246);

    public static final String TEXTURE_DIR = "/assets/legacyui/textures/gui/title/";

    private final String texture;
    private final int width;
    private final int height;

    LogoStyle(String texture, int width, int height) {
        this.texture = texture;
        this.width = width;
        this.height = height;
    }

    public String getTexturePath() {
        return TEXTURE_DIR + this.texture + ".png";
    }

    public float getAspect() {
        return (float) this.width / (float) this.height;
    }

    @Override
    public String getTranslationKey() {
        return this.name().toLowerCase();
    }
}
