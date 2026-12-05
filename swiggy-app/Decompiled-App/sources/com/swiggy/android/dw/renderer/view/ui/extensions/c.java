package com.swiggy.android.dw.renderer.view.ui.extensions;

import com.swiggy.android.dw.schema.properties.Typography;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f25733a;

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
            iArr[Typography.HEADER4_BLACK.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[Typography.HEADER4_MEDIUM.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[Typography.HEADER5_BLACK.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr[Typography.HEADER5_BOLD.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr[Typography.HEADER3_REGULAR.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr[Typography.HEADER3_MEDIUM.ordinal()] = 9;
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
            iArr[Typography.V2_SUBHEADING1_NEUTRAL_BOLD.ordinal()] = 45;
        } catch (NoSuchFieldError unused45) {
        }
        try {
            iArr[Typography.V2_SUBHEADING1_NEUTRAL_MEDIUM.ordinal()] = 46;
        } catch (NoSuchFieldError unused46) {
        }
        try {
            iArr[Typography.V2_SUBHEADING2_NEUTRAL_BOLD.ordinal()] = 47;
        } catch (NoSuchFieldError unused47) {
        }
        try {
            iArr[Typography.V2_SUBHEADING2_NEUTRAL_MEDIUM.ordinal()] = 48;
        } catch (NoSuchFieldError unused48) {
        }
        try {
            iArr[Typography.V2_SUBHEADING2_NEUTRAL_BLACK.ordinal()] = 49;
        } catch (NoSuchFieldError unused49) {
        }
        try {
            iArr[Typography.V2_BODY1_NEUTRAL_BLACK.ordinal()] = 50;
        } catch (NoSuchFieldError unused50) {
        }
        try {
            iArr[Typography.V2_BODY1_NEUTRAL_BOLD.ordinal()] = 51;
        } catch (NoSuchFieldError unused51) {
        }
        try {
            iArr[Typography.V2_BODY1_NEUTRAL_MEDIUM.ordinal()] = 52;
        } catch (NoSuchFieldError unused52) {
        }
        try {
            iArr[Typography.V2_BODY1_NEUTRAL_REGULAR.ordinal()] = 53;
        } catch (NoSuchFieldError unused53) {
        }
        try {
            iArr[Typography.V2_BODY2_NEUTRAL_BOLD.ordinal()] = 54;
        } catch (NoSuchFieldError unused54) {
        }
        try {
            iArr[Typography.V2_BODY2_NEUTRAL_MEDIUM.ordinal()] = 55;
        } catch (NoSuchFieldError unused55) {
        }
        try {
            iArr[Typography.V2_BODY2_NEUTRAL_REGULAR.ordinal()] = 56;
        } catch (NoSuchFieldError unused56) {
        }
        try {
            iArr[Typography.V2_BODY2_NEUTRAL_BLACK.ordinal()] = 57;
        } catch (NoSuchFieldError unused57) {
        }
        try {
            iArr[Typography.V2_BODY3_NEUTRAL_MEDIUM.ordinal()] = 58;
        } catch (NoSuchFieldError unused58) {
        }
        try {
            iArr[Typography.V2_BODY3_NEUTRAL_REGULAR.ordinal()] = 59;
        } catch (NoSuchFieldError unused59) {
        }
        try {
            iArr[Typography.V2_BODY3_NEUTRAL_BOLD.ordinal()] = 60;
        } catch (NoSuchFieldError unused60) {
        }
        try {
            iArr[Typography.V2_OVERLINE_NEUTRAL_BLACK.ordinal()] = 61;
        } catch (NoSuchFieldError unused61) {
        }
        try {
            iArr[Typography.V2_OVERLINE_NEUTRAL_MEDIUM.ordinal()] = 62;
        } catch (NoSuchFieldError unused62) {
        }
        try {
            iArr[Typography.V2_OVERLINE_NEUTRAL_BOLD_SPACED.ordinal()] = 63;
        } catch (NoSuchFieldError unused63) {
        }
        try {
            iArr[Typography.V2_OVERLINE_SMALL_NEUTRAL_BLACK.ordinal()] = 64;
        } catch (NoSuchFieldError unused64) {
        }
        try {
            iArr[Typography.V2_OVERLINE_SMALL_NEUTRAL_MEDIUM.ordinal()] = 65;
        } catch (NoSuchFieldError unused65) {
        }
        try {
            iArr[Typography.V2_OVERLINE_SMALL_NEUTRAL_BOLD_SPACED.ordinal()] = 66;
        } catch (NoSuchFieldError unused66) {
        }
        try {
            iArr[Typography.V2_OVERLINE_SMALL_NEUTRAL_BOLD.ordinal()] = 67;
        } catch (NoSuchFieldError unused67) {
        }
        try {
            iArr[Typography.V2_OVERLINE_SMALL_NEUTRAL_REGULAR.ordinal()] = 68;
        } catch (NoSuchFieldError unused68) {
        }
        try {
            iArr[Typography.V2_CAPTION_NEUTRAL_BLACK.ordinal()] = 69;
        } catch (NoSuchFieldError unused69) {
        }
        try {
            iArr[Typography.V2_CAPTION_NEUTRAL_BOLD.ordinal()] = 70;
        } catch (NoSuchFieldError unused70) {
        }
        try {
            iArr[Typography.V2_OVERLINE_NEUTRAL_BOLD.ordinal()] = 71;
        } catch (NoSuchFieldError unused71) {
        }
        try {
            iArr[Typography.V2_CAPTION_NEUTRAL_MEDIUM.ordinal()] = 72;
        } catch (NoSuchFieldError unused72) {
        }
        try {
            iArr[Typography.V2_OVERLINE_NEUTRAL_REGULAR.ordinal()] = 73;
        } catch (NoSuchFieldError unused73) {
        }
        try {
            iArr[Typography.V2_SUBHEADING1_NEUTRAL_BLACK.ordinal()] = 74;
        } catch (NoSuchFieldError unused74) {
        }
        try {
            iArr[Typography.V2_HEADER_H2_BIGGER.ordinal()] = 75;
        } catch (NoSuchFieldError unused75) {
        }
        try {
            iArr[Typography.V2_HEADER_H3_BIGGER.ordinal()] = 76;
        } catch (NoSuchFieldError unused76) {
        }
        try {
            iArr[Typography.V2_HEADER_H4_BIGGER.ordinal()] = 77;
        } catch (NoSuchFieldError unused77) {
        }
        f25733a = iArr;
        int[] iArr2 = new int[TextStyleV2.values().length];
        try {
            iArr2[TextStyleV2.HERO_NEUTRAL_BLACK.ordinal()] = 1;
        } catch (NoSuchFieldError unused78) {
        }
        try {
            iArr2[TextStyleV2.HERO_NEUTRAL_BOLD.ordinal()] = 2;
        } catch (NoSuchFieldError unused79) {
        }
        try {
            iArr2[TextStyleV2.HEADER1_NEUTRAL_BLACK.ordinal()] = 3;
        } catch (NoSuchFieldError unused80) {
        }
        try {
            iArr2[TextStyleV2.HEADER1_NEUTRAL_BOLD.ordinal()] = 4;
        } catch (NoSuchFieldError unused81) {
        }
        try {
            iArr2[TextStyleV2.HEADER2_NEUTRAL_BLACK.ordinal()] = 5;
        } catch (NoSuchFieldError unused82) {
        }
        try {
            iArr2[TextStyleV2.HEADER2_NEUTRAL_BOLD.ordinal()] = 6;
        } catch (NoSuchFieldError unused83) {
        }
        try {
            iArr2[TextStyleV2.SUBHEADING1_NEUTRAL_BOLD.ordinal()] = 7;
        } catch (NoSuchFieldError unused84) {
        }
        try {
            iArr2[TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM.ordinal()] = 8;
        } catch (NoSuchFieldError unused85) {
        }
        try {
            iArr2[TextStyleV2.SUBHEADING2_NEUTRAL_BOLD.ordinal()] = 9;
        } catch (NoSuchFieldError unused86) {
        }
        try {
            iArr2[TextStyleV2.SUBHEADING2_NEUTRAL_MEDIUM.ordinal()] = 10;
        } catch (NoSuchFieldError unused87) {
        }
        try {
            iArr2[TextStyleV2.SUBHEADING2_NEUTRAL_BLACK.ordinal()] = 11;
        } catch (NoSuchFieldError unused88) {
        }
        try {
            iArr2[TextStyleV2.BODY1_NEUTRAL_BLACK.ordinal()] = 12;
        } catch (NoSuchFieldError unused89) {
        }
        try {
            iArr2[TextStyleV2.BODY1_NEUTRAL_BOLD.ordinal()] = 13;
        } catch (NoSuchFieldError unused90) {
        }
        try {
            iArr2[TextStyleV2.BODY1_NEUTRAL_MEDIUM.ordinal()] = 14;
        } catch (NoSuchFieldError unused91) {
        }
        try {
            iArr2[TextStyleV2.BODY1_NEUTRAL_REGULAR.ordinal()] = 15;
        } catch (NoSuchFieldError unused92) {
        }
        try {
            iArr2[TextStyleV2.BODY2_NEUTRAL_BOLD.ordinal()] = 16;
        } catch (NoSuchFieldError unused93) {
        }
        try {
            iArr2[TextStyleV2.BODY2_NEUTRAL_MEDIUM.ordinal()] = 17;
        } catch (NoSuchFieldError unused94) {
        }
        try {
            iArr2[TextStyleV2.BODY2_NEUTRAL_REGULAR.ordinal()] = 18;
        } catch (NoSuchFieldError unused95) {
        }
        try {
            iArr2[TextStyleV2.BODY2_NEUTRAL_BLACK.ordinal()] = 19;
        } catch (NoSuchFieldError unused96) {
        }
        try {
            iArr2[TextStyleV2.BODY3_NEUTRAL_MEDIUM.ordinal()] = 20;
        } catch (NoSuchFieldError unused97) {
        }
        try {
            iArr2[TextStyleV2.BODY3_NEUTRAL_REGULAR.ordinal()] = 21;
        } catch (NoSuchFieldError unused98) {
        }
        try {
            iArr2[TextStyleV2.BODY3_NEUTRAL_BOLD.ordinal()] = 22;
        } catch (NoSuchFieldError unused99) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_NEUTRAL_BLACK.ordinal()] = 23;
        } catch (NoSuchFieldError unused100) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_NEUTRAL_MEDIUM.ordinal()] = 24;
        } catch (NoSuchFieldError unused101) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED.ordinal()] = 25;
        } catch (NoSuchFieldError unused102) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_SMALL_NEUTRAL_BLACK.ordinal()] = 26;
        } catch (NoSuchFieldError unused103) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_SMALL_NEUTRAL_MEDIUM.ordinal()] = 27;
        } catch (NoSuchFieldError unused104) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_SMALL_NEUTRAL_BOLD_SPACED.ordinal()] = 28;
        } catch (NoSuchFieldError unused105) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_SMALL_NEUTRAL_BOLD.ordinal()] = 29;
        } catch (NoSuchFieldError unused106) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_SMALL_NEUTRAL_REGULAR.ordinal()] = 30;
        } catch (NoSuchFieldError unused107) {
        }
        try {
            iArr2[TextStyleV2.CAPTION_NEUTRAL_BLACK.ordinal()] = 31;
        } catch (NoSuchFieldError unused108) {
        }
        try {
            iArr2[TextStyleV2.CAPTION_NEUTRAL_BOLD.ordinal()] = 32;
        } catch (NoSuchFieldError unused109) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_NEUTRAL_BOLD.ordinal()] = 33;
        } catch (NoSuchFieldError unused110) {
        }
        try {
            iArr2[TextStyleV2.CAPTION_NEUTRAL_MEDIUM.ordinal()] = 34;
        } catch (NoSuchFieldError unused111) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_NEUTRAL_REGULAR.ordinal()] = 35;
        } catch (NoSuchFieldError unused112) {
        }
        try {
            iArr2[TextStyleV2.SUBHEADING1_NEUTRAL_BLACK.ordinal()] = 36;
        } catch (NoSuchFieldError unused113) {
        }
        try {
            iArr2[TextStyleV2.HEADER_H2_BIGGER.ordinal()] = 37;
        } catch (NoSuchFieldError unused114) {
        }
        try {
            iArr2[TextStyleV2.HEADER_H3_BIGGER.ordinal()] = 38;
        } catch (NoSuchFieldError unused115) {
        }
        try {
            iArr2[TextStyleV2.HEADER_H4_BIGGER.ordinal()] = 39;
        } catch (NoSuchFieldError unused116) {
        }
        try {
            iArr2[TextStyleV2.OVERLINE_TIGHT_NEUTRAL_BOLD.ordinal()] = 40;
        } catch (NoSuchFieldError unused117) {
        }
        int[] iArr3 = new int[TextStyle.values().length];
        try {
            iArr3[TextStyle.HEADER1.ordinal()] = 1;
        } catch (NoSuchFieldError unused118) {
        }
        try {
            iArr3[TextStyle.HEADER2.ordinal()] = 2;
        } catch (NoSuchFieldError unused119) {
        }
        try {
            iArr3[TextStyle.HEADER3.ordinal()] = 3;
        } catch (NoSuchFieldError unused120) {
        }
        try {
            iArr3[TextStyle.HEADER4.ordinal()] = 4;
        } catch (NoSuchFieldError unused121) {
        }
        try {
            iArr3[TextStyle.HEADER4_MEDIUM.ordinal()] = 5;
        } catch (NoSuchFieldError unused122) {
        }
        try {
            iArr3[TextStyle.HEADER5.ordinal()] = 6;
        } catch (NoSuchFieldError unused123) {
        }
        try {
            iArr3[TextStyle.HEADER5_MEDIUM.ordinal()] = 7;
        } catch (NoSuchFieldError unused124) {
        }
        try {
            iArr3[TextStyle.HEADER5_BLACK.ordinal()] = 8;
        } catch (NoSuchFieldError unused125) {
        }
        try {
            iArr3[TextStyle.HEADER3_REGULAR.ordinal()] = 9;
        } catch (NoSuchFieldError unused126) {
        }
        try {
            iArr3[TextStyle.HEADER3_MEDIUM.ordinal()] = 10;
        } catch (NoSuchFieldError unused127) {
        }
        try {
            iArr3[TextStyle.SUBHEADER1_REGULAR.ordinal()] = 11;
        } catch (NoSuchFieldError unused128) {
        }
        try {
            iArr3[TextStyle.SUBHEADER1_BOLD.ordinal()] = 12;
        } catch (NoSuchFieldError unused129) {
        }
        try {
            iArr3[TextStyle.BODY1_REGULAR.ordinal()] = 13;
        } catch (NoSuchFieldError unused130) {
        }
        try {
            iArr3[TextStyle.BODY1_MEDIUM.ordinal()] = 14;
        } catch (NoSuchFieldError unused131) {
        }
        try {
            iArr3[TextStyle.BODY1_BOLD.ordinal()] = 15;
        } catch (NoSuchFieldError unused132) {
        }
        try {
            iArr3[TextStyle.BODY2_REGULAR.ordinal()] = 16;
        } catch (NoSuchFieldError unused133) {
        }
        try {
            iArr3[TextStyle.BODY2_MEDIUM.ordinal()] = 17;
        } catch (NoSuchFieldError unused134) {
        }
        try {
            iArr3[TextStyle.BODY2_BOLD.ordinal()] = 18;
        } catch (NoSuchFieldError unused135) {
        }
        try {
            iArr3[TextStyle.BODY3_REGULAR.ordinal()] = 19;
        } catch (NoSuchFieldError unused136) {
        }
        try {
            iArr3[TextStyle.BODY3_MEDIUM.ordinal()] = 20;
        } catch (NoSuchFieldError unused137) {
        }
        try {
            iArr3[TextStyle.BODY3_BOLD.ordinal()] = 21;
        } catch (NoSuchFieldError unused138) {
        }
        try {
            iArr3[TextStyle.ALL_CAPS1.ordinal()] = 22;
        } catch (NoSuchFieldError unused139) {
        }
        try {
            iArr3[TextStyle.BUTTON1.ordinal()] = 23;
        } catch (NoSuchFieldError unused140) {
        }
        try {
            iArr3[TextStyle.BUTTON2.ordinal()] = 24;
        } catch (NoSuchFieldError unused141) {
        }
        try {
            iArr3[TextStyle.BUTTON3.ordinal()] = 25;
        } catch (NoSuchFieldError unused142) {
        }
        try {
            iArr3[TextStyle.BUTTON3_BLACK.ordinal()] = 26;
        } catch (NoSuchFieldError unused143) {
        }
        try {
            iArr3[TextStyle.BUTTON4.ordinal()] = 27;
        } catch (NoSuchFieldError unused144) {
        }
        try {
            iArr3[TextStyle.BUTTON4_BOLD.ordinal()] = 28;
        } catch (NoSuchFieldError unused145) {
        }
        try {
            iArr3[TextStyle.BUTTON5.ordinal()] = 29;
        } catch (NoSuchFieldError unused146) {
        }
        try {
            iArr3[TextStyle.DISCOUNT_HEADER1.ordinal()] = 30;
        } catch (NoSuchFieldError unused147) {
        }
        try {
            iArr3[TextStyle.DISCOUNT_HEADER2.ordinal()] = 31;
        } catch (NoSuchFieldError unused148) {
        }
        try {
            iArr3[TextStyle.DISCOUNT_HEADER3.ordinal()] = 32;
        } catch (NoSuchFieldError unused149) {
        }
        try {
            iArr3[TextStyle.DISCOUNT_HEADER3_5.ordinal()] = 33;
        } catch (NoSuchFieldError unused150) {
        }
        try {
            iArr3[TextStyle.DISCOUNT_HEADER4.ordinal()] = 34;
        } catch (NoSuchFieldError unused151) {
        }
        try {
            iArr3[TextStyle.DISCOUNT_SUBHEADER1.ordinal()] = 35;
        } catch (NoSuchFieldError unused152) {
        }
        try {
            iArr3[TextStyle.DISCOUNT_SUBHEADER2.ordinal()] = 36;
        } catch (NoSuchFieldError unused153) {
        }
        try {
            iArr3[TextStyle.DISCOUNT_BODY1.ordinal()] = 37;
        } catch (NoSuchFieldError unused154) {
        }
        try {
            iArr3[TextStyle.TAG_TEXT.ordinal()] = 38;
        } catch (NoSuchFieldError unused155) {
        }
        try {
            iArr3[TextStyle.CAPTION_TEXT.ordinal()] = 39;
        } catch (NoSuchFieldError unused156) {
        }
        try {
            iArr3[TextStyle.DISCOUNT_MAIN.ordinal()] = 40;
        } catch (NoSuchFieldError unused157) {
        }
        try {
            iArr3[TextStyle.DISCOUNT_SUBTEXT.ordinal()] = 41;
        } catch (NoSuchFieldError unused158) {
        }
        try {
            iArr3[TextStyle.DISCOUNT_ONE_TITLE_LARGE.ordinal()] = 42;
        } catch (NoSuchFieldError unused159) {
        }
        try {
            iArr3[TextStyle.DISCOUNT_ONE_TITLE_SMALL.ordinal()] = 43;
        } catch (NoSuchFieldError unused160) {
        }
        try {
            iArr3[TextStyle.DISCOUNT_ONE_SUBTEXT_LARGE.ordinal()] = 44;
        } catch (NoSuchFieldError unused161) {
        }
        try {
            iArr3[TextStyle.DISCOUNT_ONE_SUBTEXT_SMALL.ordinal()] = 45;
        } catch (NoSuchFieldError unused162) {
        }
        try {
            iArr3[TextStyle.DISCOUNT_INACTIVE.ordinal()] = 46;
        } catch (NoSuchFieldError unused163) {
        }
    }
}
