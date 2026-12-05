package in.swiggy.android.dls.cardcontainer;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f44046a;

    static {
        int[] iArr = new int[CardThemeColor.values().length];
        try {
            iArr[CardThemeColor.COLOR_PRIMARY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CardThemeColor.COLOR_PRIMARY_SUB.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CardThemeColor.COLOR_POSITIVE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[CardThemeColor.COLOR_NEGATIVE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[CardThemeColor.COLOR_BACKGROUND_PRIMARY.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[CardThemeColor.COLOR_BACKGROUND_SECONDARY.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[CardThemeColor.TEXT_COLOR_HIGHEST_EMPHASIS.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[CardThemeColor.TEXT_COLOR_HIGH_EMPHASIS.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[CardThemeColor.TEXT_COLOR_MED_EMPHASIS.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[CardThemeColor.TEXT_COLOR_LOW_EMPHASIS.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[CardThemeColor.DIVIDER_COLOR.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr[CardThemeColor.COLOR_HIGHLIGHT.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr[CardThemeColor.COLOR_BACKGROUND_OVERLAY_LIGHT.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr[CardThemeColor.COLOR_BACKGROUND_OVERLAY_DARK.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr[CardThemeColor.TEXT_COLOR_BUTTON_PRIMARY.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr[CardThemeColor.TEXT_COLOR_BUTTON_PRIMARY_SUB.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr[CardThemeColor.TEXT_COLOR_BUTTON_SECONDARY.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr[CardThemeColor.TEXT_COLOR_BUTTON_TERTIARY.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr[CardThemeColor.TEXT_COLOR_BUTTON_DISABLED.ordinal()] = 19;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr[CardThemeColor.COLOR_SWIGGY_ONE.ordinal()] = 20;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr[CardThemeColor.TEXT_COLOR_OVERLAY_SMALL_HEADING.ordinal()] = 21;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr[CardThemeColor.TEXT_COLOR_OVERLAY_SMALL_SUBHEADING.ordinal()] = 22;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr[CardThemeColor.TEXT_COLOR_OVERLAY_HEADING.ordinal()] = 23;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr[CardThemeColor.TEXT_COLOR_OVERLAY_SUBHEADING.ordinal()] = 24;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            iArr[CardThemeColor.COLOR_POSITIVE_SUB.ordinal()] = 25;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            iArr[CardThemeColor.COLOR_NEGATIVE_SUB.ordinal()] = 26;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            iArr[CardThemeColor.COLOR_HIGHLIGHT_SUB.ordinal()] = 27;
        } catch (NoSuchFieldError unused27) {
        }
        try {
            iArr[CardThemeColor.COLOR_RAIN.ordinal()] = 28;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            iArr[CardThemeColor.COLOR_RAIN_SUB.ordinal()] = 29;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            iArr[CardThemeColor.COLOR_MC_LAVENDER.ordinal()] = 30;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            iArr[CardThemeColor.COLOR_BORDER_PRIMARY.ordinal()] = 31;
        } catch (NoSuchFieldError unused31) {
        }
        try {
            iArr[CardThemeColor.COLOR_BORDER_SECONDARY.ordinal()] = 32;
        } catch (NoSuchFieldError unused32) {
        }
        try {
            iArr[CardThemeColor.COLOR_BACKGROUND_BUTTON_PRIMARY.ordinal()] = 33;
        } catch (NoSuchFieldError unused33) {
        }
        try {
            iArr[CardThemeColor.COLOR_BACKGROUND_BUTTON_SECONDARY.ordinal()] = 34;
        } catch (NoSuchFieldError unused34) {
        }
        try {
            iArr[CardThemeColor.COLOR_BACKGROUND_BUTTON_TERTIARY.ordinal()] = 35;
        } catch (NoSuchFieldError unused35) {
        }
        try {
            iArr[CardThemeColor.COLOR_BACKGROUND_BUTTON_DISABLED.ordinal()] = 36;
        } catch (NoSuchFieldError unused36) {
        }
        try {
            iArr[CardThemeColor.COLOR_BACKGROUND_BUTTON_TERTIARY_LOW.ordinal()] = 37;
        } catch (NoSuchFieldError unused37) {
        }
        try {
            iArr[CardThemeColor.TEXT_COLOR_DISABLED.ordinal()] = 38;
        } catch (NoSuchFieldError unused38) {
        }
        try {
            iArr[CardThemeColor.TEXT_COLOR_DISABLED_INVERSE.ordinal()] = 39;
        } catch (NoSuchFieldError unused39) {
        }
        try {
            iArr[CardThemeColor.COLOR_BACKGROUND_ADD_BUTTON.ordinal()] = 40;
        } catch (NoSuchFieldError unused40) {
        }
        try {
            iArr[CardThemeColor.COLOR_BACKGROUND_ADD_BUTTON_SUB.ordinal()] = 41;
        } catch (NoSuchFieldError unused41) {
        }
        try {
            iArr[CardThemeColor.COLOR_PRIMARY_ACCENT.ordinal()] = 42;
        } catch (NoSuchFieldError unused42) {
        }
        try {
            iArr[CardThemeColor.COLOR_PRIMARY_INSTAMART.ordinal()] = 43;
        } catch (NoSuchFieldError unused43) {
        }
        try {
            iArr[CardThemeColor.COLOR_PRIMARY_DINEOUT.ordinal()] = 44;
        } catch (NoSuchFieldError unused44) {
        }
        try {
            iArr[CardThemeColor.COLOR_BACKGROUND_PRIMARY_INVERSE.ordinal()] = 45;
        } catch (NoSuchFieldError unused45) {
        }
        try {
            iArr[CardThemeColor.COLOR_PRIMARY_ONE_BLCK.ordinal()] = 46;
        } catch (NoSuchFieldError unused46) {
        }
        try {
            iArr[CardThemeColor.COLOR_SECONDARY_ONE_BLCK.ordinal()] = 47;
        } catch (NoSuchFieldError unused47) {
        }
        try {
            iArr[CardThemeColor.COLOR_PRIMARY_ONE_BLCK_SUB.ordinal()] = 48;
        } catch (NoSuchFieldError unused48) {
        }
        try {
            iArr[CardThemeColor.COLOR_SECONDARY_ONE_BLCK_SUB.ordinal()] = 49;
        } catch (NoSuchFieldError unused49) {
        }
        try {
            iArr[CardThemeColor.COLOR_PRIMARY_HANDPICKED.ordinal()] = 50;
        } catch (NoSuchFieldError unused50) {
        }
        try {
            iArr[CardThemeColor.COLOR_SECONDARY_HANDPICKED.ordinal()] = 51;
        } catch (NoSuchFieldError unused51) {
        }
        try {
            iArr[CardThemeColor.COLOR_NOTEWORTHY.ordinal()] = 52;
        } catch (NoSuchFieldError unused52) {
        }
        try {
            iArr[CardThemeColor.RATING_EXCELLENT.ordinal()] = 53;
        } catch (NoSuchFieldError unused53) {
        }
        try {
            iArr[CardThemeColor.RATING_VERY_GOOD.ordinal()] = 54;
        } catch (NoSuchFieldError unused54) {
        }
        try {
            iArr[CardThemeColor.RATING_MEDIUM.ordinal()] = 55;
        } catch (NoSuchFieldError unused55) {
        }
        try {
            iArr[CardThemeColor.RATING_LOW.ordinal()] = 56;
        } catch (NoSuchFieldError unused56) {
        }
        try {
            iArr[CardThemeColor.RATING_NONE.ordinal()] = 57;
        } catch (NoSuchFieldError unused57) {
        }
        try {
            iArr[CardThemeColor.SPECIAL_PRIMARY.ordinal()] = 58;
        } catch (NoSuchFieldError unused58) {
        }
        try {
            iArr[CardThemeColor.SPECIAL_POSITIVE.ordinal()] = 59;
        } catch (NoSuchFieldError unused59) {
        }
        try {
            iArr[CardThemeColor.MAX_SAVER_PRIMARY.ordinal()] = 60;
        } catch (NoSuchFieldError unused60) {
        }
        try {
            iArr[CardThemeColor.MAX_SAVER_SECONDARY.ordinal()] = 61;
        } catch (NoSuchFieldError unused61) {
        }
        try {
            iArr[CardThemeColor.MAX_SAVER_TERTIARY.ordinal()] = 62;
        } catch (NoSuchFieldError unused62) {
        }
        try {
            iArr[CardThemeColor.COLOR_WARNING.ordinal()] = 63;
        } catch (NoSuchFieldError unused63) {
        }
        try {
            iArr[CardThemeColor.COLOR_WARNING_SUB.ordinal()] = 64;
        } catch (NoSuchFieldError unused64) {
        }
        try {
            iArr[CardThemeColor.COLOR_PRIMARY_ACCENT_SUB.ordinal()] = 65;
        } catch (NoSuchFieldError unused65) {
        }
        try {
            iArr[CardThemeColor.COLOR_BOLT.ordinal()] = 66;
        } catch (NoSuchFieldError unused66) {
        }
        try {
            iArr[CardThemeColor.COLOR_INSANELY_GOOD.ordinal()] = 67;
        } catch (NoSuchFieldError unused67) {
        }
        try {
            iArr[CardThemeColor.COLOR_SECONDARY.ordinal()] = 68;
        } catch (NoSuchFieldError unused68) {
        }
        try {
            iArr[CardThemeColor.COLOR_PHARMA_GREEN.ordinal()] = 69;
        } catch (NoSuchFieldError unused69) {
        }
        try {
            iArr[CardThemeColor.COLOR_IPL_ONLY.ordinal()] = 70;
        } catch (NoSuchFieldError unused70) {
        }
        try {
            iArr[CardThemeColor.COLOR_INDICATOR.ordinal()] = 71;
        } catch (NoSuchFieldError unused71) {
        }
        try {
            iArr[CardThemeColor.COLOR_TRACK.ordinal()] = 72;
        } catch (NoSuchFieldError unused72) {
        }
        try {
            iArr[CardThemeColor.SUB_BRANDS_DINE_CASH_PRIMARY.ordinal()] = 73;
        } catch (NoSuchFieldError unused73) {
        }
        try {
            iArr[CardThemeColor.SUB_BRANDS_DINE_CASH_TERTIARY.ordinal()] = 74;
        } catch (NoSuchFieldError unused74) {
        }
        try {
            iArr[CardThemeColor.SUB_BRANDS_DINE_CASH_SECONDARY.ordinal()] = 75;
        } catch (NoSuchFieldError unused75) {
        }
        try {
            iArr[CardThemeColor.CONTAINER_BORDER_TERTIARY.ordinal()] = 76;
        } catch (NoSuchFieldError unused76) {
        }
        try {
            iArr[CardThemeColor.CONTAINER_BORDER_QUATERNARY.ordinal()] = 77;
        } catch (NoSuchFieldError unused77) {
        }
        try {
            iArr[CardThemeColor.CONTAINER_BORDER_LEXUS_PRIMARY.ordinal()] = 78;
        } catch (NoSuchFieldError unused78) {
        }
        try {
            iArr[CardThemeColor.CONTAINER_BORDER_PRIMARY_INVERSE.ordinal()] = 79;
        } catch (NoSuchFieldError unused79) {
        }
        try {
            iArr[CardThemeColor.COLOR_INFO.ordinal()] = 80;
        } catch (NoSuchFieldError unused80) {
        }
        try {
            iArr[CardThemeColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE.ordinal()] = 81;
        } catch (NoSuchFieldError unused81) {
        }
        try {
            iArr[CardThemeColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE.ordinal()] = 82;
        } catch (NoSuchFieldError unused82) {
        }
        try {
            iArr[CardThemeColor.TEXT_COLOR_MED_EMPHASIS_INVERSE.ordinal()] = 83;
        } catch (NoSuchFieldError unused83) {
        }
        try {
            iArr[CardThemeColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE.ordinal()] = 84;
        } catch (NoSuchFieldError unused84) {
        }
        try {
            iArr[CardThemeColor.COLOR_BACKGROUND_TERTIARY.ordinal()] = 85;
        } catch (NoSuchFieldError unused85) {
        }
        try {
            iArr[CardThemeColor.COLOR_BACKGROUND_QUATERNARY.ordinal()] = 86;
        } catch (NoSuchFieldError unused86) {
        }
        try {
            iArr[CardThemeColor.COLOR_BACKGROUND_VERY_SUB.ordinal()] = 87;
        } catch (NoSuchFieldError unused87) {
        }
        try {
            iArr[CardThemeColor.COLOR_BACKGROUND_SECONDARY_ALPHA.ordinal()] = 88;
        } catch (NoSuchFieldError unused88) {
        }
        try {
            iArr[CardThemeColor.COLOR_BACKGROUND_DISABLED.ordinal()] = 89;
        } catch (NoSuchFieldError unused89) {
        }
        try {
            iArr[CardThemeColor.COLOR_BACKGROUND_SELECTED.ordinal()] = 90;
        } catch (NoSuchFieldError unused90) {
        }
        try {
            iArr[CardThemeColor.COLOR_BORDER_SUB_SECONDARY.ordinal()] = 91;
        } catch (NoSuchFieldError unused91) {
        }
        try {
            iArr[CardThemeColor.COLOR_BORDER_TERTIARY.ordinal()] = 92;
        } catch (NoSuchFieldError unused92) {
        }
        try {
            iArr[CardThemeColor.COLOR_BORDER_SELECTED.ordinal()] = 93;
        } catch (NoSuchFieldError unused93) {
        }
        try {
            iArr[CardThemeColor.COLOR_BORDER_PRIMARY_INVERSE.ordinal()] = 94;
        } catch (NoSuchFieldError unused94) {
        }
        try {
            iArr[CardThemeColor.COLOR_BORDER_SECONDARY_INVERSE.ordinal()] = 95;
        } catch (NoSuchFieldError unused95) {
        }
        try {
            iArr[CardThemeColor.COLOR_BORDER_TERTIARY_INVERSE.ordinal()] = 96;
        } catch (NoSuchFieldError unused96) {
        }
        try {
            iArr[CardThemeColor.TEXT_COLOR_BUTTON_TERTIARY_LOW.ordinal()] = 97;
        } catch (NoSuchFieldError unused97) {
        }
        try {
            iArr[CardThemeColor.COLOR_BACKGROUND_BUTTON_TERTIARY_SUB.ordinal()] = 98;
        } catch (NoSuchFieldError unused98) {
        }
        try {
            iArr[CardThemeColor.SPECIAL_BUTTON_TEXT.ordinal()] = 99;
        } catch (NoSuchFieldError unused99) {
        }
        try {
            iArr[CardThemeColor.CANVAS_PRIMARY.ordinal()] = 100;
        } catch (NoSuchFieldError unused100) {
        }
        try {
            iArr[CardThemeColor.CANVAS_SECONDARY.ordinal()] = 101;
        } catch (NoSuchFieldError unused101) {
        }
        try {
            iArr[CardThemeColor.COLOR_PERISHABLE_DEAL_RUSH_PRIMARY.ordinal()] = 102;
        } catch (NoSuchFieldError unused102) {
        }
        try {
            iArr[CardThemeColor.GIFTABLE_SECONDARY.ordinal()] = 103;
        } catch (NoSuchFieldError unused103) {
        }
        try {
            iArr[CardThemeColor.GIFTABLE_TERTIARY.ordinal()] = 104;
        } catch (NoSuchFieldError unused104) {
        }
        try {
            iArr[CardThemeColor.FOOD_DEAL_RUSH_PRIMARY.ordinal()] = 105;
        } catch (NoSuchFieldError unused105) {
        }
        try {
            iArr[CardThemeColor.FOOD_DEAL_RUSH_SECONDARY.ordinal()] = 106;
        } catch (NoSuchFieldError unused106) {
        }
        try {
            iArr[CardThemeColor.INSTAMART_SAMPLING_PRIMARY.ordinal()] = 107;
        } catch (NoSuchFieldError unused107) {
        }
        try {
            iArr[CardThemeColor.INSTAMART_SAMPLING_SECONDARY.ordinal()] = 108;
        } catch (NoSuchFieldError unused108) {
        }
        try {
            iArr[CardThemeColor.SPECIAL_PRICE_TEXT.ordinal()] = 109;
        } catch (NoSuchFieldError unused109) {
        }
        try {
            iArr[CardThemeColor.SPECIAL_PRICE_BACKGROUND.ordinal()] = 110;
        } catch (NoSuchFieldError unused110) {
        }
        try {
            iArr[CardThemeColor.SUB_BRANDS_IM_UPGRADE_PRIMARY.ordinal()] = 111;
        } catch (NoSuchFieldError unused111) {
        }
        try {
            iArr[CardThemeColor.ITEM_PASS_PRIMARY.ordinal()] = 112;
        } catch (NoSuchFieldError unused112) {
        }
        try {
            iArr[CardThemeColor.SPECIAL_PRICE_AIP_TEXT_DARK.ordinal()] = 113;
        } catch (NoSuchFieldError unused113) {
        }
        try {
            iArr[CardThemeColor.SPECIAL_PRICE_AIP_TEXT_LIGHT.ordinal()] = 114;
        } catch (NoSuchFieldError unused114) {
        }
        try {
            iArr[CardThemeColor.SUB_BRANDS_SWITCH_PRIMARY_COLOR.ordinal()] = 115;
        } catch (NoSuchFieldError unused115) {
        }
        try {
            iArr[CardThemeColor.UI_CONSTANT_WHITE_HIGHEST_EMPHASIS.ordinal()] = 116;
        } catch (NoSuchFieldError unused116) {
        }
        try {
            iArr[CardThemeColor.UI_CONSTANT_WHITE_HIGH_EMPHASIS.ordinal()] = 117;
        } catch (NoSuchFieldError unused117) {
        }
        try {
            iArr[CardThemeColor.UI_CONSTANT_WHITE_MED_EMPHASIS.ordinal()] = 118;
        } catch (NoSuchFieldError unused118) {
        }
        try {
            iArr[CardThemeColor.UI_CONSTANT_WHITE_LOW_EMPHASIS.ordinal()] = 119;
        } catch (NoSuchFieldError unused119) {
        }
        try {
            iArr[CardThemeColor.UI_CONSTANT_BLACK_HIGHEST_EMPHASIS.ordinal()] = 120;
        } catch (NoSuchFieldError unused120) {
        }
        try {
            iArr[CardThemeColor.UI_CONSTANT_BLACK_HIGH_EMPHASIS.ordinal()] = 121;
        } catch (NoSuchFieldError unused121) {
        }
        try {
            iArr[CardThemeColor.UI_CONSTANT_BLACK_MED_EMPHASIS.ordinal()] = 122;
        } catch (NoSuchFieldError unused122) {
        }
        try {
            iArr[CardThemeColor.UI_CONSTANT_BLACK_LOW_EMPHASIS.ordinal()] = 123;
        } catch (NoSuchFieldError unused123) {
        }
        try {
            iArr[CardThemeColor.GRADIENT_AI_BORDER_H1.ordinal()] = 124;
        } catch (NoSuchFieldError unused124) {
        }
        try {
            iArr[CardThemeColor.GRADIENT_AI_BORDER_H2.ordinal()] = 125;
        } catch (NoSuchFieldError unused125) {
        }
        try {
            iArr[CardThemeColor.GRADIENT_AI_TEXT_H1.ordinal()] = 126;
        } catch (NoSuchFieldError unused126) {
        }
        try {
            iArr[CardThemeColor.GRADIENT_AI_TEXT_H2.ordinal()] = 127;
        } catch (NoSuchFieldError unused127) {
        }
        try {
            iArr[CardThemeColor.GRADIENT_AI_TEXT_H3.ordinal()] = 128;
        } catch (NoSuchFieldError unused128) {
        }
        try {
            iArr[CardThemeColor.GRADIENT_AI_CONTAINER_H1.ordinal()] = 129;
        } catch (NoSuchFieldError unused129) {
        }
        try {
            iArr[CardThemeColor.GRADIENT_AI_CONTAINER_H2.ordinal()] = 130;
        } catch (NoSuchFieldError unused130) {
        }
        try {
            iArr[CardThemeColor.GRADIENT_AI_CONTAINER_H3.ordinal()] = 131;
        } catch (NoSuchFieldError unused131) {
        }
        try {
            iArr[CardThemeColor.SUB_BRANDS_DINE_CASH_CONTAINER.ordinal()] = 132;
        } catch (NoSuchFieldError unused132) {
        }
        try {
            iArr[CardThemeColor.GRADIENT_FADE_BASE.ordinal()] = 133;
        } catch (NoSuchFieldError unused133) {
        }
        try {
            iArr[CardThemeColor.GRADIENT_FADE_MID.ordinal()] = 134;
        } catch (NoSuchFieldError unused134) {
        }
        try {
            iArr[CardThemeColor.GRADIENT_FADE_EDGE.ordinal()] = 135;
        } catch (NoSuchFieldError unused135) {
        }
        f44046a = iArr;
    }
}
