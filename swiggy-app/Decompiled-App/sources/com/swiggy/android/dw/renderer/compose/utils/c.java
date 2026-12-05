package com.swiggy.android.dw.renderer.compose.utils;

import com.swiggy.android.dw.schema.properties.Typography;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f25554a;

    static {
        int[] iArr = new int[Typography.values().length];
        try {
            iArr[Typography.HEADER1_BLACK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[Typography.HEADER2_BLACK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[Typography.HEADER3_BLACK.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[Typography.HEADER3_MEDIUM.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[Typography.HEADER3_REGULAR.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[Typography.HEADER4_BLACK.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[Typography.HEADER4_MEDIUM.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[Typography.HEADER5_BLACK.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[Typography.HEADER5_BOLD.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr[Typography.SUBHEADER1_REGULAR.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr[Typography.SUBHEADER1_BOLD.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr[Typography.BODY1_REGULAR.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr[Typography.BODY1_MEDIUM.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr[Typography.BODY1_BOLD.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr[Typography.BODY2_REGULAR.ordinal()] = 15;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr[Typography.BODY2_MEDIUM.ordinal()] = 16;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr[Typography.BODY2_BOLD.ordinal()] = 17;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr[Typography.BODY3_REGULAR.ordinal()] = 18;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr[Typography.BODY3_MEDIUM.ordinal()] = 19;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr[Typography.BODY3_BOLD.ordinal()] = 20;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr[Typography.ALL_CAPS1.ordinal()] = 21;
        } catch (NoSuchFieldError unused21) {
        }
        try {
            iArr[Typography.BUTTON1_BLACK.ordinal()] = 22;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr[Typography.BUTTON2_BOLD.ordinal()] = 23;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr[Typography.BUTTON3_BOLD.ordinal()] = 24;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            iArr[Typography.BUTTON3_BLACK.ordinal()] = 25;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            iArr[Typography.BUTTON4_BLACK.ordinal()] = 26;
        } catch (NoSuchFieldError unused26) {
        }
        try {
            iArr[Typography.BUTTON4_BOLD.ordinal()] = 27;
        } catch (NoSuchFieldError unused27) {
        }
        try {
            iArr[Typography.BUTTON5_BOLD.ordinal()] = 28;
        } catch (NoSuchFieldError unused28) {
        }
        try {
            iArr[Typography.DISCOUNT_HEADER1.ordinal()] = 29;
        } catch (NoSuchFieldError unused29) {
        }
        try {
            iArr[Typography.DISCOUNT_HEADER2.ordinal()] = 30;
        } catch (NoSuchFieldError unused30) {
        }
        try {
            iArr[Typography.DISCOUNT_HEADER3.ordinal()] = 31;
        } catch (NoSuchFieldError unused31) {
        }
        try {
            iArr[Typography.DISCOUNT_HEADER3_5.ordinal()] = 32;
        } catch (NoSuchFieldError unused32) {
        }
        try {
            iArr[Typography.DISCOUNT_HEADER4.ordinal()] = 33;
        } catch (NoSuchFieldError unused33) {
        }
        try {
            iArr[Typography.DISCOUNT_SUBHEADER1.ordinal()] = 34;
        } catch (NoSuchFieldError unused34) {
        }
        try {
            iArr[Typography.DISCOUNT_SUBHEADER2.ordinal()] = 35;
        } catch (NoSuchFieldError unused35) {
        }
        try {
            iArr[Typography.DISCOUNT_BODY1.ordinal()] = 36;
        } catch (NoSuchFieldError unused36) {
        }
        try {
            iArr[Typography.TAG_TEXT.ordinal()] = 37;
        } catch (NoSuchFieldError unused37) {
        }
        try {
            iArr[Typography.CAPTION_TEXT.ordinal()] = 38;
        } catch (NoSuchFieldError unused38) {
        }
        try {
            iArr[Typography.V2_HERO_NEUTRAL_BLACK.ordinal()] = 39;
        } catch (NoSuchFieldError unused39) {
        }
        try {
            iArr[Typography.V2_HERO_NEUTRAL_BOLD.ordinal()] = 40;
        } catch (NoSuchFieldError unused40) {
        }
        try {
            iArr[Typography.V2_HEADER1_NEUTRAL_BLACK.ordinal()] = 41;
        } catch (NoSuchFieldError unused41) {
        }
        try {
            iArr[Typography.V2_HEADER1_NEUTRAL_BOLD.ordinal()] = 42;
        } catch (NoSuchFieldError unused42) {
        }
        try {
            iArr[Typography.V2_HEADER2_NEUTRAL_BLACK.ordinal()] = 43;
        } catch (NoSuchFieldError unused43) {
        }
        try {
            iArr[Typography.V2_HEADER2_NEUTRAL_BOLD.ordinal()] = 44;
        } catch (NoSuchFieldError unused44) {
        }
        try {
            iArr[Typography.V2_HEADER_H2_BIGGER.ordinal()] = 45;
        } catch (NoSuchFieldError unused45) {
        }
        try {
            iArr[Typography.V2_HEADER_H3_BIGGER.ordinal()] = 46;
        } catch (NoSuchFieldError unused46) {
        }
        try {
            iArr[Typography.V2_HEADER_H4_BIGGER.ordinal()] = 47;
        } catch (NoSuchFieldError unused47) {
        }
        try {
            iArr[Typography.V2_SUBHEADING1_NEUTRAL_BLACK.ordinal()] = 48;
        } catch (NoSuchFieldError unused48) {
        }
        try {
            iArr[Typography.V2_SUBHEADING1_NEUTRAL_BOLD.ordinal()] = 49;
        } catch (NoSuchFieldError unused49) {
        }
        try {
            iArr[Typography.V2_SUBHEADING1_NEUTRAL_MEDIUM.ordinal()] = 50;
        } catch (NoSuchFieldError unused50) {
        }
        try {
            iArr[Typography.V2_SUBHEADING2_NEUTRAL_BOLD.ordinal()] = 51;
        } catch (NoSuchFieldError unused51) {
        }
        try {
            iArr[Typography.V2_SUBHEADING2_NEUTRAL_MEDIUM.ordinal()] = 52;
        } catch (NoSuchFieldError unused52) {
        }
        try {
            iArr[Typography.V2_SUBHEADING2_NEUTRAL_BLACK.ordinal()] = 53;
        } catch (NoSuchFieldError unused53) {
        }
        try {
            iArr[Typography.V2_BODY1_NEUTRAL_BLACK.ordinal()] = 54;
        } catch (NoSuchFieldError unused54) {
        }
        try {
            iArr[Typography.V2_BODY1_NEUTRAL_BOLD.ordinal()] = 55;
        } catch (NoSuchFieldError unused55) {
        }
        try {
            iArr[Typography.V2_BODY1_NEUTRAL_MEDIUM.ordinal()] = 56;
        } catch (NoSuchFieldError unused56) {
        }
        try {
            iArr[Typography.V2_BODY1_NEUTRAL_REGULAR.ordinal()] = 57;
        } catch (NoSuchFieldError unused57) {
        }
        try {
            iArr[Typography.V2_BODY2_NEUTRAL_BOLD.ordinal()] = 58;
        } catch (NoSuchFieldError unused58) {
        }
        try {
            iArr[Typography.V2_BODY2_NEUTRAL_MEDIUM.ordinal()] = 59;
        } catch (NoSuchFieldError unused59) {
        }
        try {
            iArr[Typography.V2_BODY2_NEUTRAL_REGULAR.ordinal()] = 60;
        } catch (NoSuchFieldError unused60) {
        }
        try {
            iArr[Typography.V2_BODY2_NEUTRAL_BLACK.ordinal()] = 61;
        } catch (NoSuchFieldError unused61) {
        }
        try {
            iArr[Typography.V2_BODY3_NEUTRAL_BOLD.ordinal()] = 62;
        } catch (NoSuchFieldError unused62) {
        }
        try {
            iArr[Typography.V2_BODY3_NEUTRAL_MEDIUM.ordinal()] = 63;
        } catch (NoSuchFieldError unused63) {
        }
        try {
            iArr[Typography.V2_BODY3_NEUTRAL_REGULAR.ordinal()] = 64;
        } catch (NoSuchFieldError unused64) {
        }
        try {
            iArr[Typography.V2_OVERLINE_NEUTRAL_BLACK.ordinal()] = 65;
        } catch (NoSuchFieldError unused65) {
        }
        try {
            iArr[Typography.V2_OVERLINE_NEUTRAL_BOLD.ordinal()] = 66;
        } catch (NoSuchFieldError unused66) {
        }
        try {
            iArr[Typography.V2_OVERLINE_NEUTRAL_BOLD_SPACED.ordinal()] = 67;
        } catch (NoSuchFieldError unused67) {
        }
        try {
            iArr[Typography.V2_OVERLINE_NEUTRAL_MEDIUM.ordinal()] = 68;
        } catch (NoSuchFieldError unused68) {
        }
        try {
            iArr[Typography.V2_OVERLINE_NEUTRAL_REGULAR.ordinal()] = 69;
        } catch (NoSuchFieldError unused69) {
        }
        try {
            iArr[Typography.V2_OVERLINE_SMALL_NEUTRAL_BLACK.ordinal()] = 70;
        } catch (NoSuchFieldError unused70) {
        }
        try {
            iArr[Typography.V2_OVERLINE_SMALL_NEUTRAL_MEDIUM.ordinal()] = 71;
        } catch (NoSuchFieldError unused71) {
        }
        try {
            iArr[Typography.V2_OVERLINE_SMALL_NEUTRAL_BOLD_SPACED.ordinal()] = 72;
        } catch (NoSuchFieldError unused72) {
        }
        try {
            iArr[Typography.V2_OVERLINE_SMALL_NEUTRAL_BOLD.ordinal()] = 73;
        } catch (NoSuchFieldError unused73) {
        }
        try {
            iArr[Typography.V2_OVERLINE_SMALL_NEUTRAL_REGULAR.ordinal()] = 74;
        } catch (NoSuchFieldError unused74) {
        }
        try {
            iArr[Typography.V2_CAPTION_NEUTRAL_BLACK.ordinal()] = 75;
        } catch (NoSuchFieldError unused75) {
        }
        try {
            iArr[Typography.V2_CAPTION_NEUTRAL_BOLD.ordinal()] = 76;
        } catch (NoSuchFieldError unused76) {
        }
        try {
            iArr[Typography.V2_CAPTION_NEUTRAL_MEDIUM.ordinal()] = 77;
        } catch (NoSuchFieldError unused77) {
        }
        f25554a = iArr;
    }
}
