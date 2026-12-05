package in.swiggy.android.dls.compose.utils;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f44962a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f44963c;

    static {
        int[] iArr = new int[TextStyle.values().length];
        try {
            iArr[TextStyle.HEADER1.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[TextStyle.HEADER2.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[TextStyle.HEADER3.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[TextStyle.HEADER4.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[TextStyle.HEADER5.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[TextStyle.HEADER3_REGULAR.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[TextStyle.HEADER3_MEDIUM.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[TextStyle.SUBHEADER1_REGULAR.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[TextStyle.BODY1_REGULAR.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[TextStyle.BODY2_REGULAR.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[TextStyle.BODY3_REGULAR.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr[TextStyle.BODY1_MEDIUM.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr[TextStyle.BODY2_MEDIUM.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr[TextStyle.BODY3_MEDIUM.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr[TextStyle.BODY1_BOLD.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr[TextStyle.BODY2_BOLD.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr[TextStyle.BODY3_BOLD.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr[TextStyle.BUTTON1.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr[TextStyle.BUTTON2.ordinal()] = 19;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr[TextStyle.BUTTON3.ordinal()] = 20;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr[TextStyle.BUTTON4.ordinal()] = 21;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr[TextStyle.BUTTON5.ordinal()] = 22;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr[TextStyle.DISCOUNT_MAIN.ordinal()] = 23;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr[TextStyle.DISCOUNT_SUBTEXT.ordinal()] = 24;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            iArr[TextStyle.DISCOUNT_ONE_TITLE_LARGE.ordinal()] = 25;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            iArr[TextStyle.DISCOUNT_ONE_TITLE_SMALL.ordinal()] = 26;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            iArr[TextStyle.DISCOUNT_ONE_SUBTEXT_LARGE.ordinal()] = 27;
        } catch (NoSuchFieldError unused27) {
        }
        try {
            iArr[TextStyle.DISCOUNT_ONE_SUBTEXT_SMALL.ordinal()] = 28;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            iArr[TextStyle.TAG_TEXT.ordinal()] = 29;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            iArr[TextStyle.ALL_CAPS1.ordinal()] = 30;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            iArr[TextStyle.CAPTION_TEXT.ordinal()] = 31;
        } catch (NoSuchFieldError unused31) {
        }
        try {
            iArr[TextStyle.SUBHEADER1_BOLD.ordinal()] = 32;
        } catch (NoSuchFieldError unused32) {
        }
        try {
            iArr[TextStyle.DISCOUNT_INACTIVE.ordinal()] = 33;
        } catch (NoSuchFieldError unused33) {
        }
        try {
            iArr[TextStyle.DISCOUNT_HEADER1.ordinal()] = 34;
        } catch (NoSuchFieldError unused34) {
        }
        try {
            iArr[TextStyle.DISCOUNT_HEADER2.ordinal()] = 35;
        } catch (NoSuchFieldError unused35) {
        }
        try {
            iArr[TextStyle.DISCOUNT_HEADER3.ordinal()] = 36;
        } catch (NoSuchFieldError unused36) {
        }
        try {
            iArr[TextStyle.DISCOUNT_HEADER3_5.ordinal()] = 37;
        } catch (NoSuchFieldError unused37) {
        }
        try {
            iArr[TextStyle.DISCOUNT_HEADER4.ordinal()] = 38;
        } catch (NoSuchFieldError unused38) {
        }
        try {
            iArr[TextStyle.DISCOUNT_SUBHEADER1.ordinal()] = 39;
        } catch (NoSuchFieldError unused39) {
        }
        try {
            iArr[TextStyle.DISCOUNT_SUBHEADER2.ordinal()] = 40;
        } catch (NoSuchFieldError unused40) {
        }
        try {
            iArr[TextStyle.DISCOUNT_BODY1.ordinal()] = 41;
        } catch (NoSuchFieldError unused41) {
        }
        try {
            iArr[TextStyle.BUTTON4_BOLD.ordinal()] = 42;
        } catch (NoSuchFieldError unused42) {
        }
        try {
            iArr[TextStyle.HEADER4_MEDIUM.ordinal()] = 43;
        } catch (NoSuchFieldError unused43) {
        }
        try {
            iArr[TextStyle.HEADER5_BLACK.ordinal()] = 44;
        } catch (NoSuchFieldError unused44) {
        }
        try {
            iArr[TextStyle.BUTTON3_BLACK.ordinal()] = 45;
        } catch (NoSuchFieldError unused45) {
        }
        try {
            iArr[TextStyle.HEADER5_MEDIUM.ordinal()] = 46;
        } catch (NoSuchFieldError unused46) {
        }
        try {
            iArr[TextStyle.BODY3_REGULAR_LIGHT.ordinal()] = 47;
        } catch (NoSuchFieldError unused47) {
        }
        try {
            iArr[TextStyle.CAPTION_TEXT_LIGHT.ordinal()] = 48;
        } catch (NoSuchFieldError unused48) {
        }
        f44962a = iArr;
        int[] iArr2 = new int[TextStyleV2.values().length];
        try {
            iArr2[TextStyleV2.HERO_NEUTRAL_BLACK.ordinal()] = 1;
        } catch (NoSuchFieldError unused49) {
        }
        try {
            iArr2[TextStyleV2.HERO_NEUTRAL_BOLD.ordinal()] = 2;
        } catch (NoSuchFieldError unused50) {
        }
        try {
            iArr2[TextStyleV2.HEADER1_NEUTRAL_BLACK.ordinal()] = 3;
        } catch (NoSuchFieldError unused51) {
        }
        try {
            iArr2[TextStyleV2.HEADER1_NEUTRAL_BOLD.ordinal()] = 4;
        } catch (NoSuchFieldError unused52) {
        }
        try {
            iArr2[TextStyleV2.HEADER2_NEUTRAL_BLACK.ordinal()] = 5;
        } catch (NoSuchFieldError unused53) {
        }
        try {
            iArr2[TextStyleV2.HEADER2_NEUTRAL_BOLD.ordinal()] = 6;
        } catch (NoSuchFieldError unused54) {
        }
        try {
            iArr2[TextStyleV2.SUBHEADING1_NEUTRAL_BOLD.ordinal()] = 7;
        } catch (NoSuchFieldError unused55) {
        }
        try {
            iArr2[TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM.ordinal()] = 8;
        } catch (NoSuchFieldError unused56) {
        }
        try {
            iArr2[TextStyleV2.SUBHEADING2_NEUTRAL_BOLD.ordinal()] = 9;
        } catch (NoSuchFieldError unused57) {
        }
        try {
            iArr2[TextStyleV2.SUBHEADING2_NEUTRAL_MEDIUM.ordinal()] = 10;
        } catch (NoSuchFieldError unused58) {
        }
        try {
            iArr2[TextStyleV2.SUBHEADING2_NEUTRAL_BLACK.ordinal()] = 11;
        } catch (NoSuchFieldError unused59) {
        }
        try {
            iArr2[TextStyleV2.BODY1_NEUTRAL_BLACK.ordinal()] = 12;
        } catch (NoSuchFieldError unused60) {
        }
        try {
            iArr2[TextStyleV2.BODY1_NEUTRAL_MEDIUM.ordinal()] = 13;
        } catch (NoSuchFieldError unused61) {
        }
        try {
            iArr2[TextStyleV2.BODY1_NEUTRAL_REGULAR.ordinal()] = 14;
        } catch (NoSuchFieldError unused62) {
        }
        try {
            iArr2[TextStyleV2.BODY1_NEUTRAL_BOLD.ordinal()] = 15;
        } catch (NoSuchFieldError unused63) {
        }
        try {
            iArr2[TextStyleV2.BODY2_NEUTRAL_BOLD.ordinal()] = 16;
        } catch (NoSuchFieldError unused64) {
        }
        try {
            iArr2[TextStyleV2.BODY2_NEUTRAL_MEDIUM.ordinal()] = 17;
        } catch (NoSuchFieldError unused65) {
        }
        try {
            iArr2[TextStyleV2.BODY2_NEUTRAL_REGULAR.ordinal()] = 18;
        } catch (NoSuchFieldError unused66) {
        }
        try {
            iArr2[TextStyleV2.BODY2_NEUTRAL_BLACK.ordinal()] = 19;
        } catch (NoSuchFieldError unused67) {
        }
        try {
            iArr2[TextStyleV2.BODY3_NEUTRAL_MEDIUM.ordinal()] = 20;
        } catch (NoSuchFieldError unused68) {
        }
        try {
            iArr2[TextStyleV2.BODY3_NEUTRAL_REGULAR.ordinal()] = 21;
        } catch (NoSuchFieldError unused69) {
        }
        try {
            iArr2[TextStyleV2.BODY3_NEUTRAL_BOLD.ordinal()] = 22;
        } catch (NoSuchFieldError unused70) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_NEUTRAL_BLACK.ordinal()] = 23;
        } catch (NoSuchFieldError unused71) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_NEUTRAL_MEDIUM.ordinal()] = 24;
        } catch (NoSuchFieldError unused72) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED.ordinal()] = 25;
        } catch (NoSuchFieldError unused73) {
        }
        try {
            iArr2[TextStyleV2.CAPTION_NEUTRAL_BLACK.ordinal()] = 26;
        } catch (NoSuchFieldError unused74) {
        }
        try {
            iArr2[TextStyleV2.CAPTION_NEUTRAL_BOLD.ordinal()] = 27;
        } catch (NoSuchFieldError unused75) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_NEUTRAL_BOLD.ordinal()] = 28;
        } catch (NoSuchFieldError unused76) {
        }
        try {
            iArr2[TextStyleV2.CAPTION_NEUTRAL_MEDIUM.ordinal()] = 29;
        } catch (NoSuchFieldError unused77) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_NEUTRAL_REGULAR.ordinal()] = 30;
        } catch (NoSuchFieldError unused78) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_TIGHT_NEUTRAL_BOLD.ordinal()] = 31;
        } catch (NoSuchFieldError unused79) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_SMALL_NEUTRAL_BLACK.ordinal()] = 32;
        } catch (NoSuchFieldError unused80) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_SMALL_NEUTRAL_MEDIUM.ordinal()] = 33;
        } catch (NoSuchFieldError unused81) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_SMALL_NEUTRAL_BOLD_SPACED.ordinal()] = 34;
        } catch (NoSuchFieldError unused82) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_SMALL_NEUTRAL_BOLD.ordinal()] = 35;
        } catch (NoSuchFieldError unused83) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_SMALL_NEUTRAL_REGULAR.ordinal()] = 36;
        } catch (NoSuchFieldError unused84) {
        }
        try {
            iArr2[TextStyleV2.SUBHEADING1_NEUTRAL_BLACK.ordinal()] = 37;
        } catch (NoSuchFieldError unused85) {
        }
        try {
            iArr2[TextStyleV2.HEADER_H2_BIGGER.ordinal()] = 38;
        } catch (NoSuchFieldError unused86) {
        }
        try {
            iArr2[TextStyleV2.HEADER_H3_BIGGER.ordinal()] = 39;
        } catch (NoSuchFieldError unused87) {
        }
        try {
            iArr2[TextStyleV2.HEADER_H4_BIGGER.ordinal()] = 40;
        } catch (NoSuchFieldError unused88) {
        }
        try {
            iArr2[TextStyleV2.BODY3_NEUTRAL_REGULAR_LIGHT.ordinal()] = 41;
        } catch (NoSuchFieldError unused89) {
        }
        try {
            iArr2[TextStyleV2.CAPTION_TEXT_LIGHT.ordinal()] = 42;
        } catch (NoSuchFieldError unused90) {
        }
        b = iArr2;
        int[] iArr3 = new int[TextColor.values().length];
        try {
            iArr3[TextColor.COLOR_PRIMARY.ordinal()] = 1;
        } catch (NoSuchFieldError unused91) {
        }
        try {
            iArr3[TextColor.COLOR_PRIMARY_SUB.ordinal()] = 2;
        } catch (NoSuchFieldError unused92) {
        }
        try {
            iArr3[TextColor.COLOR_POSITIVE.ordinal()] = 3;
        } catch (NoSuchFieldError unused93) {
        }
        try {
            iArr3[TextColor.COLOR_NEGATIVE.ordinal()] = 4;
        } catch (NoSuchFieldError unused94) {
        }
        try {
            iArr3[TextColor.COLOR_BACKGROUND_PRIMARY.ordinal()] = 5;
        } catch (NoSuchFieldError unused95) {
        }
        try {
            iArr3[TextColor.COLOR_BACKGROUND_SECONDARY.ordinal()] = 6;
        } catch (NoSuchFieldError unused96) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_HIGHEST_EMPHASIS.ordinal()] = 7;
        } catch (NoSuchFieldError unused97) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_HIGH_EMPHASIS.ordinal()] = 8;
        } catch (NoSuchFieldError unused98) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_MED_EMPHASIS.ordinal()] = 9;
        } catch (NoSuchFieldError unused99) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_LOW_EMPHASIS.ordinal()] = 10;
        } catch (NoSuchFieldError unused100) {
        }
        try {
            iArr3[TextColor.DIVIDER_COLOR.ordinal()] = 11;
        } catch (NoSuchFieldError unused101) {
        }
        try {
            iArr3[TextColor.COLOR_HIGHLIGHT.ordinal()] = 12;
        } catch (NoSuchFieldError unused102) {
        }
        try {
            iArr3[TextColor.COLOR_BACKGROUND_OVERLAY_LIGHT.ordinal()] = 13;
        } catch (NoSuchFieldError unused103) {
        }
        try {
            iArr3[TextColor.COLOR_BACKGROUND_OVERLAY_DARK.ordinal()] = 14;
        } catch (NoSuchFieldError unused104) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_BUTTON_PRIMARY.ordinal()] = 15;
        } catch (NoSuchFieldError unused105) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_BUTTON_SECONDARY.ordinal()] = 16;
        } catch (NoSuchFieldError unused106) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_BUTTON_TERTIARY.ordinal()] = 17;
        } catch (NoSuchFieldError unused107) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_BUTTON_DISABLED.ordinal()] = 18;
        } catch (NoSuchFieldError unused108) {
        }
        try {
            iArr3[TextColor.COLOR_SWIGGY_ONE.ordinal()] = 19;
        } catch (NoSuchFieldError unused109) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_OVERLAY_SMALL_HEADING.ordinal()] = 20;
        } catch (NoSuchFieldError unused110) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_OVERLAY_SMALL_SUBHEADING.ordinal()] = 21;
        } catch (NoSuchFieldError unused111) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_OVERLAY_HEADING.ordinal()] = 22;
        } catch (NoSuchFieldError unused112) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_OVERLAY_SUBHEADING.ordinal()] = 23;
        } catch (NoSuchFieldError unused113) {
        }
        try {
            iArr3[TextColor.COLOR_POSITIVE_SUB.ordinal()] = 24;
        } catch (NoSuchFieldError unused114) {
        }
        try {
            iArr3[TextColor.COLOR_NEGATIVE_SUB.ordinal()] = 25;
        } catch (NoSuchFieldError unused115) {
        }
        try {
            iArr3[TextColor.COLOR_HIGHLIGHT_SUB.ordinal()] = 26;
        } catch (NoSuchFieldError unused116) {
        }
        try {
            iArr3[TextColor.COLOR_RAIN.ordinal()] = 27;
        } catch (NoSuchFieldError unused117) {
        }
        try {
            iArr3[TextColor.COLOR_RAIN_SUB.ordinal()] = 28;
        } catch (NoSuchFieldError unused118) {
        }
        try {
            iArr3[TextColor.COLOR_MC_LAVENDER.ordinal()] = 29;
        } catch (NoSuchFieldError unused119) {
        }
        try {
            iArr3[TextColor.COLOR_BACKGROUND_PRIMARY_INVERSE.ordinal()] = 30;
        } catch (NoSuchFieldError unused120) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE.ordinal()] = 31;
        } catch (NoSuchFieldError unused121) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE.ordinal()] = 32;
        } catch (NoSuchFieldError unused122) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE.ordinal()] = 33;
        } catch (NoSuchFieldError unused123) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE.ordinal()] = 34;
        } catch (NoSuchFieldError unused124) {
        }
        try {
            iArr3[TextColor.COLOR_BACKGROUND_BUTTON_TERTIARY_LOW.ordinal()] = 35;
        } catch (NoSuchFieldError unused125) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_DISABLED.ordinal()] = 36;
        } catch (NoSuchFieldError unused126) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_DISABLED_INVERSE.ordinal()] = 37;
        } catch (NoSuchFieldError unused127) {
        }
        try {
            iArr3[TextColor.COLOR_PRIMARY_ACCENT.ordinal()] = 38;
        } catch (NoSuchFieldError unused128) {
        }
        try {
            iArr3[TextColor.COLOR_PRIMARY_INSTAMART.ordinal()] = 39;
        } catch (NoSuchFieldError unused129) {
        }
        try {
            iArr3[TextColor.COLOR_PRIMARY_DINEOUT.ordinal()] = 40;
        } catch (NoSuchFieldError unused130) {
        }
        try {
            iArr3[TextColor.COLOR_PRIMARY_ONE_BLCK.ordinal()] = 41;
        } catch (NoSuchFieldError unused131) {
        }
        try {
            iArr3[TextColor.COLOR_SECONDARY_ONE_BLCK.ordinal()] = 42;
        } catch (NoSuchFieldError unused132) {
        }
        try {
            iArr3[TextColor.COLOR_BLUE_YONDER_700.ordinal()] = 43;
        } catch (NoSuchFieldError unused133) {
        }
        try {
            iArr3[TextColor.COLOR_SLATE_75.ordinal()] = 44;
        } catch (NoSuchFieldError unused134) {
        }
        try {
            iArr3[TextColor.COLOR_SLATE_ALPHA_45.ordinal()] = 45;
        } catch (NoSuchFieldError unused135) {
        }
        try {
            iArr3[TextColor.COLOR_PRIMARY_ONE_BLCK_SUB.ordinal()] = 46;
        } catch (NoSuchFieldError unused136) {
        }
        try {
            iArr3[TextColor.COLOR_SECONDARY_ONE_BLCK_SUB.ordinal()] = 47;
        } catch (NoSuchFieldError unused137) {
        }
        try {
            iArr3[TextColor.COLOR_PRIMARY_HANDPICKED.ordinal()] = 48;
        } catch (NoSuchFieldError unused138) {
        }
        try {
            iArr3[TextColor.COLOR_SECONDARY_HANDPICKED.ordinal()] = 49;
        } catch (NoSuchFieldError unused139) {
        }
        try {
            iArr3[TextColor.COLOR_NOTEWORTHY.ordinal()] = 50;
        } catch (NoSuchFieldError unused140) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_ADD_BUTTON.ordinal()] = 51;
        } catch (NoSuchFieldError unused141) {
        }
        try {
            iArr3[TextColor.COLOR_IPL_ONLY.ordinal()] = 52;
        } catch (NoSuchFieldError unused142) {
        }
        try {
            iArr3[TextColor.COLOR_PRIMARY_POP.ordinal()] = 53;
        } catch (NoSuchFieldError unused143) {
        }
        try {
            iArr3[TextColor.COLOR_PHARMA_GREEN.ordinal()] = 54;
        } catch (NoSuchFieldError unused144) {
        }
        try {
            iArr3[TextColor.COLOR_SLATE_ALPHA_05.ordinal()] = 55;
        } catch (NoSuchFieldError unused145) {
        }
        try {
            iArr3[TextColor.COLOR_PRIMARY_GOURMET.ordinal()] = 56;
        } catch (NoSuchFieldError unused146) {
        }
        try {
            iArr3[TextColor.RATING_EXCELLENT.ordinal()] = 57;
        } catch (NoSuchFieldError unused147) {
        }
        try {
            iArr3[TextColor.RATING_VERY_GOOD.ordinal()] = 58;
        } catch (NoSuchFieldError unused148) {
        }
        try {
            iArr3[TextColor.RATING_MEDIUM.ordinal()] = 59;
        } catch (NoSuchFieldError unused149) {
        }
        try {
            iArr3[TextColor.RATING_LOW.ordinal()] = 60;
        } catch (NoSuchFieldError unused150) {
        }
        try {
            iArr3[TextColor.RATING_NONE.ordinal()] = 61;
        } catch (NoSuchFieldError unused151) {
        }
        try {
            iArr3[TextColor.SPECIAL_POSITIVE.ordinal()] = 62;
        } catch (NoSuchFieldError unused152) {
        }
        try {
            iArr3[TextColor.SPECIAL_PRIMARY.ordinal()] = 63;
        } catch (NoSuchFieldError unused153) {
        }
        try {
            iArr3[TextColor.MAX_SAVER_PRIMARY.ordinal()] = 64;
        } catch (NoSuchFieldError unused154) {
        }
        try {
            iArr3[TextColor.MAX_SAVER_SECONDARY.ordinal()] = 65;
        } catch (NoSuchFieldError unused155) {
        }
        try {
            iArr3[TextColor.MAX_SAVER_TERTIARY.ordinal()] = 66;
        } catch (NoSuchFieldError unused156) {
        }
        try {
            iArr3[TextColor.SUB_BRANDS_DINE_CASH_TERTIARY.ordinal()] = 67;
        } catch (NoSuchFieldError unused157) {
        }
        try {
            iArr3[TextColor.SUB_BRANDS_DINE_CASH_SECONDARY.ordinal()] = 68;
        } catch (NoSuchFieldError unused158) {
        }
        try {
            iArr3[TextColor.SUB_BRANDS_DINE_CASH_PRIMARY.ordinal()] = 69;
        } catch (NoSuchFieldError unused159) {
        }
        try {
            iArr3[TextColor.SPECIAL_BUTTON_TEXT.ordinal()] = 70;
        } catch (NoSuchFieldError unused160) {
        }
        try {
            iArr3[TextColor.COLOR_INFO.ordinal()] = 71;
        } catch (NoSuchFieldError unused161) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_BUTTON_TERTIARY_LOW.ordinal()] = 72;
        } catch (NoSuchFieldError unused162) {
        }
        try {
            iArr3[TextColor.COLOR_BACKGROUND_TERTIARY.ordinal()] = 73;
        } catch (NoSuchFieldError unused163) {
        }
        try {
            iArr3[TextColor.COLOR_BACKGROUND_QUATERNARY.ordinal()] = 74;
        } catch (NoSuchFieldError unused164) {
        }
        try {
            iArr3[TextColor.COLOR_BACKGROUND_VERY_SUB.ordinal()] = 75;
        } catch (NoSuchFieldError unused165) {
        }
        try {
            iArr3[TextColor.COLOR_BACKGROUND_SECONDARY_ALPHA.ordinal()] = 76;
        } catch (NoSuchFieldError unused166) {
        }
        try {
            iArr3[TextColor.COLOR_BACKGROUND_DISABLED.ordinal()] = 77;
        } catch (NoSuchFieldError unused167) {
        }
        try {
            iArr3[TextColor.COLOR_BACKGROUND_SELECTED.ordinal()] = 78;
        } catch (NoSuchFieldError unused168) {
        }
        try {
            iArr3[TextColor.COLOR_BORDER_SUB_SECONDARY.ordinal()] = 79;
        } catch (NoSuchFieldError unused169) {
        }
        try {
            iArr3[TextColor.COLOR_BORDER_TERTIARY.ordinal()] = 80;
        } catch (NoSuchFieldError unused170) {
        }
        try {
            iArr3[TextColor.COLOR_BORDER_SELECTED.ordinal()] = 81;
        } catch (NoSuchFieldError unused171) {
        }
        try {
            iArr3[TextColor.COLOR_BORDER_PRIMARY_INVERSE.ordinal()] = 82;
        } catch (NoSuchFieldError unused172) {
        }
        try {
            iArr3[TextColor.COLOR_BORDER_SECONDARY_INVERSE.ordinal()] = 83;
        } catch (NoSuchFieldError unused173) {
        }
        try {
            iArr3[TextColor.COLOR_BORDER_TERTIARY_INVERSE.ordinal()] = 84;
        } catch (NoSuchFieldError unused174) {
        }
        try {
            iArr3[TextColor.COLOR_BACKGROUND_BUTTON_TERTIARY_SUB.ordinal()] = 85;
        } catch (NoSuchFieldError unused175) {
        }
        try {
            iArr3[TextColor.CANVAS_PRIMARY.ordinal()] = 86;
        } catch (NoSuchFieldError unused176) {
        }
        try {
            iArr3[TextColor.CANVAS_SECONDARY.ordinal()] = 87;
        } catch (NoSuchFieldError unused177) {
        }
        try {
            iArr3[TextColor.CONTAINER_BORDER_QUATERNARY.ordinal()] = 88;
        } catch (NoSuchFieldError unused178) {
        }
        try {
            iArr3[TextColor.CONTAINER_BORDER_LEXUS_PRIMARY.ordinal()] = 89;
        } catch (NoSuchFieldError unused179) {
        }
        try {
            iArr3[TextColor.CONTAINER_BORDER_PRIMARY_INVERSE.ordinal()] = 90;
        } catch (NoSuchFieldError unused180) {
        }
        try {
            iArr3[TextColor.GIFTABLE_SECONDARY.ordinal()] = 91;
        } catch (NoSuchFieldError unused181) {
        }
        try {
            iArr3[TextColor.GIFTABLE_TERTIARY.ordinal()] = 92;
        } catch (NoSuchFieldError unused182) {
        }
        try {
            iArr3[TextColor.PERISHABLE_DEAL_RUSH_PRIMARY.ordinal()] = 93;
        } catch (NoSuchFieldError unused183) {
        }
        try {
            iArr3[TextColor.COLOR_BOLT.ordinal()] = 94;
        } catch (NoSuchFieldError unused184) {
        }
        try {
            iArr3[TextColor.FOOD_DEAL_RUSH_PRIMARY.ordinal()] = 95;
        } catch (NoSuchFieldError unused185) {
        }
        try {
            iArr3[TextColor.FOOD_DEAL_RUSH_SECONDARY.ordinal()] = 96;
        } catch (NoSuchFieldError unused186) {
        }
        try {
            iArr3[TextColor.INSTAMART_SAMPLING_PRIMARY.ordinal()] = 97;
        } catch (NoSuchFieldError unused187) {
        }
        try {
            iArr3[TextColor.INSTAMART_SAMPLING_SECONDARY.ordinal()] = 98;
        } catch (NoSuchFieldError unused188) {
        }
        try {
            iArr3[TextColor.BRAND_PROTEINATOR_PRIMARY.ordinal()] = 99;
        } catch (NoSuchFieldError unused189) {
        }
        try {
            iArr3[TextColor.SPECIAL_PRICE_TEXT.ordinal()] = 100;
        } catch (NoSuchFieldError unused190) {
        }
        try {
            iArr3[TextColor.SPECIAL_PRICE_BACKGROUND.ordinal()] = 101;
        } catch (NoSuchFieldError unused191) {
        }
        try {
            iArr3[TextColor.SUB_BRANDS_IM_UPGRADE_PRIMARY.ordinal()] = 102;
        } catch (NoSuchFieldError unused192) {
        }
        try {
            iArr3[TextColor.COLOR_WARNING.ordinal()] = 103;
        } catch (NoSuchFieldError unused193) {
        }
        try {
            iArr3[TextColor.COLOR_WARNING_SUB.ordinal()] = 104;
        } catch (NoSuchFieldError unused194) {
        }
        try {
            iArr3[TextColor.ITEM_PASS_PRIMARY.ordinal()] = 105;
        } catch (NoSuchFieldError unused195) {
        }
        try {
            iArr3[TextColor.SPECIAL_PRICE_AIP_TEXT_DARK.ordinal()] = 106;
        } catch (NoSuchFieldError unused196) {
        }
        try {
            iArr3[TextColor.SPECIAL_PRICE_AIP_TEXT_LIGHT.ordinal()] = 107;
        } catch (NoSuchFieldError unused197) {
        }
        try {
            iArr3[TextColor.SUB_BRANDS_SWITCH_PRIMARY_COLOR.ordinal()] = 108;
        } catch (NoSuchFieldError unused198) {
        }
        try {
            iArr3[TextColor.TEXT_COLOR_BUTTON_SELECTED.ordinal()] = 109;
        } catch (NoSuchFieldError unused199) {
        }
        try {
            iArr3[TextColor.UI_CONSTANT_WHITE_HIGHEST_EMPHASIS.ordinal()] = 110;
        } catch (NoSuchFieldError unused200) {
        }
        try {
            iArr3[TextColor.UI_CONSTANT_WHITE_HIGH_EMPHASIS.ordinal()] = 111;
        } catch (NoSuchFieldError unused201) {
        }
        try {
            iArr3[TextColor.UI_CONSTANT_WHITE_MED_EMPHASIS.ordinal()] = 112;
        } catch (NoSuchFieldError unused202) {
        }
        try {
            iArr3[TextColor.UI_CONSTANT_WHITE_LOW_EMPHASIS.ordinal()] = 113;
        } catch (NoSuchFieldError unused203) {
        }
        try {
            iArr3[TextColor.UI_CONSTANT_BLACK_HIGHEST_EMPHASIS.ordinal()] = 114;
        } catch (NoSuchFieldError unused204) {
        }
        try {
            iArr3[TextColor.UI_CONSTANT_BLACK_HIGH_EMPHASIS.ordinal()] = 115;
        } catch (NoSuchFieldError unused205) {
        }
        try {
            iArr3[TextColor.UI_CONSTANT_BLACK_MED_EMPHASIS.ordinal()] = 116;
        } catch (NoSuchFieldError unused206) {
        }
        try {
            iArr3[TextColor.UI_CONSTANT_BLACK_LOW_EMPHASIS.ordinal()] = 117;
        } catch (NoSuchFieldError unused207) {
        }
        try {
            iArr3[TextColor.GRADIENT_AI_BORDER_H1.ordinal()] = 118;
        } catch (NoSuchFieldError unused208) {
        }
        try {
            iArr3[TextColor.GRADIENT_AI_BORDER_H2.ordinal()] = 119;
        } catch (NoSuchFieldError unused209) {
        }
        try {
            iArr3[TextColor.GRADIENT_AI_TEXT_H1.ordinal()] = 120;
        } catch (NoSuchFieldError unused210) {
        }
        try {
            iArr3[TextColor.GRADIENT_AI_TEXT_H2.ordinal()] = 121;
        } catch (NoSuchFieldError unused211) {
        }
        try {
            iArr3[TextColor.GRADIENT_AI_TEXT_H3.ordinal()] = 122;
        } catch (NoSuchFieldError unused212) {
        }
        try {
            iArr3[TextColor.GRADIENT_AI_CONTAINER_H1.ordinal()] = 123;
        } catch (NoSuchFieldError unused213) {
        }
        try {
            iArr3[TextColor.GRADIENT_AI_CONTAINER_H2.ordinal()] = 124;
        } catch (NoSuchFieldError unused214) {
        }
        try {
            iArr3[TextColor.GRADIENT_AI_CONTAINER_H3.ordinal()] = 125;
        } catch (NoSuchFieldError unused215) {
        }
        try {
            iArr3[TextColor.SUB_BRANDS_DINE_CASH_CONTAINER.ordinal()] = 126;
        } catch (NoSuchFieldError unused216) {
        }
        try {
            iArr3[TextColor.GRADIENT_FADE_BASE.ordinal()] = 127;
        } catch (NoSuchFieldError unused217) {
        }
        try {
            iArr3[TextColor.GRADIENT_FADE_MID.ordinal()] = 128;
        } catch (NoSuchFieldError unused218) {
        }
        try {
            iArr3[TextColor.GRADIENT_FADE_EDGE.ordinal()] = 129;
        } catch (NoSuchFieldError unused219) {
        }
        try {
            iArr3[TextColor.COLOR_SECONDARY.ordinal()] = 130;
        } catch (NoSuchFieldError unused220) {
        }
        f44963c = iArr3;
    }
}
