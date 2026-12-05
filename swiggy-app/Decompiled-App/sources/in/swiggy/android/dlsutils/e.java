package in.swiggy.android.dlsutils;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.k;
import in.swiggy.android.dls.cardcontainer.l;
import in.swiggy.android.dls.cardcontainer.m;
import in.swiggy.android.dls.cardcontainer.n;
import in.swiggy.android.dls.cardcontainer.o;
import in.swiggy.android.dls.cardcontainer.p;
import in.swiggy.android.dls.textview.TextColor;
import java.util.Iterator;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static TextColor a(CardThemeColor cardThemeColor) {
        Object next;
        Iterator<E> it = TextColor.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((TextColor) next).name(), cardThemeColor.name()));
        TextColor textColor = (TextColor) next;
        return textColor == null ? g(cardThemeColor.getColorAttr(), TextColor.COLOR_BACKGROUND_PRIMARY) : textColor;
    }

    public static TextColor b(String str) {
        CardThemeColor cardThemeColor = CardThemeColor.COLOR_BACKGROUND_PRIMARY;
        cardThemeColor.getClass();
        return (str == null || str.length() == 0 || h(str)) ? a(cardThemeColor) : a(e(str, cardThemeColor));
    }

    public static final TextColor c(String str, String str2) {
        if (str == null || str.length() == 0) {
            return g(f(str2, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        }
        return h(str) ? c(str2, "text_color_high_emphasis") : g(f(str, str2), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static p d(String str, CardThemeColor cardThemeColor, float f2, int i2) {
        if ((i2 & 2) != 0) {
            cardThemeColor = CardThemeColor.COLOR_BACKGROUND_PRIMARY;
        }
        if ((i2 & 4) != 0) {
            f2 = 1.0f;
        }
        cardThemeColor.getClass();
        if (str != null) {
            switch (str.hashCode()) {
                case -751519995:
                    if (str.equals("border_tertiary")) {
                        return o.b;
                    }
                    break;
                case -580937439:
                    if (str.equals("border_secondary")) {
                        return n.b;
                    }
                    break;
                case -280339778:
                    if (str.equals("color_border_sub_secondary")) {
                        return new k(CardThemeColor.COLOR_BORDER_SUB_SECONDARY, f2);
                    }
                    break;
                case 748662635:
                    if (str.equals("border_none")) {
                        return l.b;
                    }
                    break;
                case 1500003567:
                    if (str.equals("border_primary")) {
                        return m.b;
                    }
                    break;
            }
        }
        return new k(a.a(str, cardThemeColor), f2);
    }

    public static CardThemeColor e(String str, CardThemeColor cardThemeColor) {
        cardThemeColor.getClass();
        if (Intrinsics.e(str, "button_background_secondary")) {
            return CardThemeColor.COLOR_BACKGROUND_BUTTON_SECONDARY;
        }
        return Intrinsics.e(str, "background_primary") ? CardThemeColor.COLOR_BACKGROUND_PRIMARY : a.a(str, cardThemeColor);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0188, code lost:
    
        if (r4.equals("background_selected") == false) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        if (r4.equals("button_text_selected") == false) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0222, code lost:
    
        if (r4.equals("border_tertiary") == false) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0228, code lost:
    
        return in.swiggy.android.dls.f.colorBorderTertiary;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x024b, code lost:
    
        if (r4.equals("primary_sub") == false) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x028a, code lost:
    
        if (r4.equals("color_primary_sub") == false) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x0290, code lost:
    
        return in.swiggy.android.dls.f.colorPrimarySub;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x02bf, code lost:
    
        if (r4.equals("color_background_selected") == false) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x02c5, code lost:
    
        return in.swiggy.android.dls.f.colorBackgroundSelected;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x02cc, code lost:
    
        if (r4.equals("color_border_quaternary") == false) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x02d2, code lost:
    
        return in.swiggy.android.dls.f.containerBorderQuaternary;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x02da, code lost:
    
        if (r4.equals("text_color_button_selected") == false) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x02e0, code lost:
    
        return in.swiggy.android.dls.f.textColorButtonSelected;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004c, code lost:
    
        if (r4.equals("container_border_tertiary") == false) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0300, code lost:
    
        if (r4.equals("color_positive") == false) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x032d, code lost:
    
        if (r4.equals("colorPositive") == false) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x0332, code lost:
    
        return in.swiggy.android.dls.f.colorPositive;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0071, code lost:
    
        if (r4.equals("border_selected") == false) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:482:0x0513, code lost:
    
        if (r4.equals("textHighestEmphasis") == false) goto L524;
     */
    /* JADX WARN: Code restructure failed: missing block: B:485:0x051d, code lost:
    
        if (r4.equals("text_highest_emphasis") == false) goto L524;
     */
    /* JADX WARN: Code restructure failed: missing block: B:488:0x0522, code lost:
    
        return in.swiggy.android.dls.f.textColorHighestEmphasis;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00a5, code lost:
    
        if (r4.equals("border_quaternary") == false) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00af, code lost:
    
        if (r4.equals("color_border_selected") == false) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:614:0x0671, code lost:
    
        if (r4.equals("button_background_primary") == false) goto L721;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00b5, code lost:
    
        return in.swiggy.android.dls.f.colorBorderSelected;
     */
    /* JADX WARN: Code restructure failed: missing block: B:657:0x06ea, code lost:
    
        if (r4.equals("background_button_primary") == false) goto L721;
     */
    /* JADX WARN: Code restructure failed: missing block: B:660:0x06f0, code lost:
    
        return in.swiggy.android.dls.f.colorBackgroundButtonPrimary;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int f(String str, String str2) {
        if (str != null) {
            switch (str.hashCode()) {
                case -2121738173:
                    if (str.equals("background_tertiary")) {
                        return in.swiggy.android.dls.f.colorBackgroundTertiary;
                    }
                    break;
                case -2106111575:
                    if (str.equals("special_price_text")) {
                        return in.swiggy.android.dls.f.specialPriceText;
                    }
                    break;
                case -2048124292:
                    break;
                case -1999695027:
                    if (str.equals("canvas_secondary")) {
                        return in.swiggy.android.dls.f.canvasSecondary;
                    }
                    break;
                case -1971762075:
                    if (str.equals("gradient_fade_base")) {
                        return in.swiggy.android.dls.f.gradientFadeBase;
                    }
                    break;
                case -1971670191:
                    if (str.equals("gradient_fade_edge")) {
                        return in.swiggy.android.dls.f.gradientFadeEdge;
                    }
                    break;
                case -1940112555:
                    break;
                case -1901610884:
                    if (str.equals("text_color_high_emphasis_inverse")) {
                        return in.swiggy.android.dls.f.textColorHighEmphasisInverse;
                    }
                    break;
                case -1766806127:
                    if (str.equals("color_negative")) {
                        return in.swiggy.android.dls.f.colorNegative;
                    }
                    break;
                case -1711994214:
                    break;
                case -1588338283:
                    break;
                case -1543245904:
                    break;
                case -1510113490:
                    if (str.equals("text_color_med_emphasis_inverse")) {
                        return in.swiggy.android.dls.f.textColorMedEmphasisInverse;
                    }
                    break;
                case -1285270940:
                    if (str.equals("brand_proteinator_primary")) {
                        return in.swiggy.android.dls.f.brandProteinatorPrimary;
                    }
                    break;
                case -1264780973:
                    if (str.equals("color_background_quaternary")) {
                        return in.swiggy.android.dls.f.colorBackgroundQuaternary;
                    }
                    break;
                case -1254114393:
                    break;
                case -1238799658:
                    if (str.equals("secondary_one_blck")) {
                        return in.swiggy.android.dls.f.colorSecondaryOneBlck;
                    }
                    break;
                case -1095722419:
                    if (str.equals("color_background_primary")) {
                        return in.swiggy.android.dls.f.colorBackgroundPrimary;
                    }
                    break;
                case -869911086:
                    if (str.equals("border_inverse_secondary")) {
                        return in.swiggy.android.dls.f.colorBorderSecondaryInverse;
                    }
                    break;
                case -867565503:
                    if (str.equals("color_warning_sub")) {
                        return in.swiggy.android.dls.f.colorWarningSub;
                    }
                    break;
                case -867227005:
                    break;
                case -817598092:
                    if (str.equals("secondary")) {
                        return in.swiggy.android.dls.f.colorSecondary;
                    }
                    break;
                case -817114842:
                    if (str.equals("color_primary")) {
                        return in.swiggy.android.dls.f.colorPrimary;
                    }
                    break;
                case -751519995:
                    break;
                case -747798722:
                    if (str.equals("color_background_primary_inverse")) {
                        return in.swiggy.android.dls.f.colorBackgroundPrimaryInverse;
                    }
                    break;
                case -747140547:
                    if (str.equals("text_color_med_emphasis")) {
                        return in.swiggy.android.dls.f.textColorMedEmphasis;
                    }
                    break;
                case -708086921:
                    if (str.equals("sub_brands_dine_cash_secondary")) {
                        return in.swiggy.android.dls.f.subBrandsDinecashSecondary;
                    }
                    break;
                case -687969405:
                    if (str.equals("border_inverse_primary_reverse")) {
                        return in.swiggy.android.dls.f.colorBorderPrimaryInverse;
                    }
                    break;
                case -617783756:
                    if (str.equals("gradient_fade_mid")) {
                        return in.swiggy.android.dls.f.gradientFadeMid;
                    }
                    break;
                case -519910380:
                    if (str.equals("rating_excellent")) {
                        return in.swiggy.android.dls.f.ratingExcellent;
                    }
                    break;
                case -301445500:
                    if (str.equals("sub_brands_dine_cash_container")) {
                        return in.swiggy.android.dls.f.subBrandsDinecashContainer;
                    }
                    break;
                case -225266491:
                    if (str.equals("sub_brands_dine_cash_primary")) {
                        return in.swiggy.android.dls.f.subBrandsDinecashPrimary;
                    }
                    break;
                case -200088253:
                    if (str.equals("background_button_tertiary_low")) {
                        return in.swiggy.android.dls.f.colorBackgroundButtonTertiaryLow;
                    }
                    break;
                case 58386461:
                    if (str.equals("noteworthy")) {
                        return in.swiggy.android.dls.f.colorNoteWorthy;
                    }
                    break;
                case 197798360:
                    if (str.equals("sub_brands_im_upgrade_primary")) {
                        return in.swiggy.android.dls.f.subBrandsImUpgradePrimary;
                    }
                    break;
                case 244630156:
                    break;
                case 264287415:
                    if (str.equals("text_color_overlay_small_subheading")) {
                        return in.swiggy.android.dls.f.textColorOverlaySmallSubheading;
                    }
                    break;
                case 282922504:
                    if (str.equals("primary_one_blck")) {
                        return in.swiggy.android.dls.f.colorPrimaryOneBlck;
                    }
                    break;
                case 302388991:
                    if (str.equals("color_background_secondary")) {
                        return in.swiggy.android.dls.f.colorBackgroundSecondary;
                    }
                    break;
                case 327907414:
                    if (str.equals("text_color_highest_emphasis_inverse")) {
                        return in.swiggy.android.dls.f.textColorHighestEmphasisInverse;
                    }
                    break;
                case 440278299:
                    if (str.equals("text_color_disabled_inverse")) {
                        return in.swiggy.android.dls.f.textColorDisabledInverse;
                    }
                    break;
                case 496955787:
                    if (str.equals("text_color_high_emphasis")) {
                        return in.swiggy.android.dls.f.textColorHighEmphasis;
                    }
                    break;
                case 502163617:
                    if (str.equals("border_inverse_tertiary_dark")) {
                        return in.swiggy.android.dls.f.colorBorderTertiaryInverse;
                    }
                    break;
                case 541308809:
                    if (str.equals("primary_one_blck_sub")) {
                        return in.swiggy.android.dls.f.colorPrimaryOneBlckSub;
                    }
                    break;
                case 622097088:
                    if (str.equals("color_warning")) {
                        return in.swiggy.android.dls.f.colorWarning;
                    }
                    break;
                case 851914029:
                    if (str.equals("text_color_overlay_small_heading")) {
                        return in.swiggy.android.dls.f.textColorOverlaySmallHeading;
                    }
                    break;
                case 955293759:
                    if (str.equals("text_color_overlay_subheading")) {
                        return in.swiggy.android.dls.f.textColorOverlaySubheading;
                    }
                    break;
                case 992898410:
                    if (str.equals("perishable_deal_rush_primary")) {
                        return in.swiggy.android.dls.f.perishable_deal_rush_primary;
                    }
                    break;
                case 1117877846:
                    if (str.equals("color_positive_sub")) {
                        return in.swiggy.android.dls.f.colorPositiveSub;
                    }
                    break;
                case 1284002331:
                    if (str.equals("canvas_primary")) {
                        return in.swiggy.android.dls.f.canvasPrimary;
                    }
                    break;
                case 1289153009:
                    if (str.equals("color_bolt")) {
                        return in.swiggy.android.dls.f.colorBolt;
                    }
                    break;
                case 1316749426:
                    break;
                case 1416870769:
                    break;
                case 1532558679:
                    if (str.equals("secondary_one_blck_sub")) {
                        return in.swiggy.android.dls.f.colorSecondaryOneBlckSub;
                    }
                    break;
                case 1574388390:
                    if (str.equals("text_color_low_emphasis_inverse")) {
                        return in.swiggy.android.dls.f.textColorLowEmphasisInverse;
                    }
                    break;
                case 1599683055:
                    if (str.equals("sub_brands_dine_cash_tertiary")) {
                        return in.swiggy.android.dls.f.subBrandsDinecashTertiary;
                    }
                    break;
                case 1614848334:
                    break;
                case 1617047205:
                    if (str.equals("text_color_overlay_heading")) {
                        return in.swiggy.android.dls.f.textColorOverlayHeading;
                    }
                    break;
                case 1626740803:
                    if (str.equals("color_im_primary")) {
                        return in.swiggy.android.dls.f.colorPrimaryInstamart;
                    }
                    break;
                case 1633171271:
                    break;
                case 1770335077:
                    if (str.equals("text_color_highest_emphasis")) {
                        return in.swiggy.android.dls.f.textColorHighestEmphasis;
                    }
                    break;
                case 1796594464:
                    break;
                case 1903877167:
                    if (str.equals("sub_brands_switch_primary_color")) {
                        return in.swiggy.android.dls.f.subBrandsSwitchPrimaryColor;
                    }
                    break;
                case 2028745184:
                    if (str.equals("button_background_disabled")) {
                        return in.swiggy.android.dls.f.colorBackgroundButtonDisabled;
                    }
                    break;
            }
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -2005776467:
                    if (str.equals("ui_constant_white_low_emphasis")) {
                        return in.swiggy.android.dls.f.uiConstantWhiteLowEmphasis;
                    }
                    break;
                case -1932040918:
                    if (str.equals("text_color_disabled")) {
                        return in.swiggy.android.dls.f.textColorDisabled;
                    }
                    break;
                case -1667944813:
                    if (str.equals("ui_constant_white_high_emphasis")) {
                        return in.swiggy.android.dls.f.uiConstantWhiteHighEmphasis;
                    }
                    break;
                case -1648260043:
                    if (str.equals("ui_constant_white_med_emphasis")) {
                        return in.swiggy.android.dls.f.uiConstantWhiteMedEmphasis;
                    }
                    break;
                case -1239713245:
                    if (str.equals("text_color_button_primary")) {
                        return in.swiggy.android.dls.f.textColorButtonPrimary;
                    }
                    break;
                case -1104656971:
                    if (str.equals("text_color_low_emphasis")) {
                        return in.swiggy.android.dls.f.textColorLowEmphasis;
                    }
                    break;
                case -888285377:
                    if (str.equals("ui_switch")) {
                        return in.swiggy.android.dls.f.uiSwitch;
                    }
                    break;
                case -867116193:
                    if (str.equals("ui_toggle")) {
                        return in.swiggy.android.dls.f.uiToggle;
                    }
                    break;
                case -633841323:
                    if (str.equals("text_color_button_secondary")) {
                        return in.swiggy.android.dls.f.textColorButtonSecondary;
                    }
                    break;
                case -231477353:
                    if (str.equals("ui_constant_black_low_emphasis")) {
                        return in.swiggy.android.dls.f.uiConstantBlackLowEmphasis;
                    }
                    break;
                case -100330425:
                    if (str.equals("ui_constant_black_highest_emphasis")) {
                        return in.swiggy.android.dls.f.uiConstantBlackHighestEmphasis;
                    }
                    break;
                case 126039071:
                    if (str.equals("ui_constant_black_med_emphasis")) {
                        return in.swiggy.android.dls.f.uiConstantBlackMedEmphasis;
                    }
                    break;
                case 216604753:
                    if (str.equals("text_color_button_tertiary")) {
                        return in.swiggy.android.dls.f.textColorButtonTertiary;
                    }
                    break;
                case 445477213:
                    if (str.equals("ui_constant_white_highest_emphasis")) {
                        return in.swiggy.android.dls.f.uiConstantWhiteHighestEmphasis;
                    }
                    break;
                case 653346930:
                    if (str.equals("color_background_overlay_light")) {
                        return in.swiggy.android.dls.f.colorBackgroundOverlayLight;
                    }
                    break;
                case 1131491005:
                    if (str.equals("divider_color")) {
                        return in.swiggy.android.dls.f.dividerColor;
                    }
                    break;
                case 1662341755:
                    if (str.equals("text_color_button_disabled")) {
                        return in.swiggy.android.dls.f.textColorButtonDisabled;
                    }
                    break;
                case 1795720169:
                    if (str.equals("ui_constant_black_high_emphasis")) {
                        return in.swiggy.android.dls.f.uiConstantBlackHighEmphasis;
                    }
                    break;
                case 1892685528:
                    if (str.equals("color_highlight")) {
                        return in.swiggy.android.dls.f.colorHighlight;
                    }
                    break;
                case 1927814078:
                    if (str.equals("text_color_add_button")) {
                        return in.swiggy.android.dls.f.textColorAddButton;
                    }
                    break;
            }
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -2121738173:
                    if (str.equals("background_tertiary")) {
                        return in.swiggy.android.dls.f.colorBackgroundTertiary;
                    }
                    break;
                case -1916123791:
                    if (str.equals("sampling_im_secondary")) {
                        return in.swiggy.android.dls.f.instamartSamplingSecondary;
                    }
                    break;
                case -1863238233:
                    if (str.equals("primary_accent")) {
                        return in.swiggy.android.dls.f.colorPrimaryAccent;
                    }
                    break;
                case -1802401126:
                    if (str.equals("sub_brands_dealrush_food_secondary")) {
                        return in.swiggy.android.dls.f.foodDealRushSecondary;
                    }
                    break;
                case -1719045580:
                    if (str.equals("primary_instamart")) {
                        return in.swiggy.android.dls.f.colorPrimaryInstamart;
                    }
                    break;
                case -1487262270:
                    if (str.equals("background_secondary_alpha")) {
                        return in.swiggy.android.dls.f.colorBackgroundSecondaryAlpha;
                    }
                    break;
                case -1452039193:
                    if (str.equals("text_high_emphasis")) {
                        return in.swiggy.android.dls.f.textColorHighEmphasis;
                    }
                    break;
                case -1371206775:
                    break;
                case -1174103725:
                    break;
                case -1102805713:
                    if (str.equals("background_quaternary")) {
                        return in.swiggy.android.dls.f.colorBackgroundQuaternary;
                    }
                    break;
                case -682982153:
                    if (str.equals("color_swiggy_one")) {
                        return in.swiggy.android.dls.f.colorSwiggyOne;
                    }
                    break;
                case -676001171:
                    if (str.equals("background_disabled")) {
                        return in.swiggy.android.dls.f.colorBackgroundDisabled;
                    }
                    break;
                case -114673496:
                    if (str.equals("sub_brands_dealrush_food_primary")) {
                        return in.swiggy.android.dls.f.foodDealRushPrimary;
                    }
                    break;
                case -108027997:
                    if (str.equals("background_secondary")) {
                        return in.swiggy.android.dls.f.colorBackgroundSecondary;
                    }
                    break;
                case 372358463:
                    if (str.equals("sampling_im_primary")) {
                        return in.swiggy.android.dls.f.instamartSamplingPrimary;
                    }
                    break;
                case 583008182:
                    if (str.equals("button_background_tertiary")) {
                        return in.swiggy.android.dls.f.colorBackgroundButtonTertiary;
                    }
                    break;
                case 758225295:
                    if (str.equals("button_text_secondary")) {
                        return in.swiggy.android.dls.f.textColorButtonSecondary;
                    }
                    break;
                case 918635413:
                    if (str.equals("primary_dineout")) {
                        return in.swiggy.android.dls.f.colorPrimaryDineout;
                    }
                    break;
                case 1129651297:
                    if (str.equals("text_med_emphasis")) {
                        return in.swiggy.android.dls.f.textColorMedEmphasis;
                    }
                    break;
                case 1871444977:
                    if (str.equals("background_primary")) {
                        return in.swiggy.android.dls.f.colorBackgroundPrimary;
                    }
                    break;
                case 2134730384:
                    if (str.equals("button_background_secondary")) {
                        return in.swiggy.android.dls.f.colorBackgroundButtonSecondary;
                    }
                    break;
            }
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -1870261680:
                    if (str.equals("mc_lavender")) {
                        return in.swiggy.android.dls.f.colorMcLavender;
                    }
                    break;
                case -1484923114:
                    if (str.equals("background_overlay_light")) {
                        return in.swiggy.android.dls.f.colorBackgroundOverlayLight;
                    }
                    break;
                case -1451188134:
                    if (str.equals("color_blue_yonder_700")) {
                        return in.swiggy.android.dls.f.colorBlueYonder700;
                    }
                    break;
                case -1399308201:
                    if (str.equals("rating_medium")) {
                        return in.swiggy.android.dls.f.ratingMedium;
                    }
                    break;
                case -1254117448:
                    if (str.equals("color_primary_pop")) {
                        return in.swiggy.android.dls.f.textColorPopAddButton;
                    }
                    break;
                case -1011167932:
                    if (str.equals("color_slate_alpha_45")) {
                        return in.swiggy.android.dls.f.colorSlateAlpha45;
                    }
                    break;
                case -785823041:
                    if (str.equals("special_positive")) {
                        return in.swiggy.android.dls.f.specialPositive;
                    }
                    break;
                case -747140547:
                    if (str.equals("text_color_med_emphasis")) {
                        return in.swiggy.android.dls.f.textColorMedEmphasis;
                    }
                    break;
                case -740883082:
                    if (str.equals("background_overlay_dark")) {
                        return in.swiggy.android.dls.f.colorBackgroundOverlayDark;
                    }
                    break;
                case -681210700:
                    if (str.equals("highlight")) {
                        return in.swiggy.android.dls.f.colorHighlight;
                    }
                    break;
                case -569773865:
                    if (str.equals("button_text_tertiary")) {
                        return in.swiggy.android.dls.f.textColorButtonTertiary;
                    }
                    break;
                case -519910380:
                    if (str.equals("rating_excellent")) {
                        return in.swiggy.android.dls.f.ratingExcellent;
                    }
                    break;
                case -475340506:
                    break;
                case -364237700:
                    if (str.equals("special_primary")) {
                        return in.swiggy.android.dls.f.specialPrimary;
                    }
                    break;
                case -314765822:
                    if (str.equals("primary")) {
                        return androidx.appcompat.a.colorPrimary;
                    }
                    break;
                case -4311305:
                    if (str.equals("max_saver_tertiary")) {
                        return in.swiggy.android.dls.f.maxSaverTertiary;
                    }
                    break;
                case 116018965:
                    if (str.equals("rain_sub")) {
                        return in.swiggy.android.dls.f.colorRainSub;
                    }
                    break;
                case 120182944:
                    if (str.equals("color_slate_75")) {
                        return in.swiggy.android.dls.f.colorSlate75;
                    }
                    break;
                case 226484986:
                    if (str.equals("positive_sub")) {
                        return in.swiggy.android.dls.f.colorPositiveSub;
                    }
                    break;
                case 395892534:
                    if (str.equals("negative_sub")) {
                        return in.swiggy.android.dls.f.colorNegativeSub;
                    }
                    break;
                case 405287066:
                    if (str.equals("rating_none")) {
                        return in.swiggy.android.dls.f.ratingNone;
                    }
                    break;
                case 434674206:
                    break;
                case 463141778:
                    if (str.equals("violet1")) {
                        return in.swiggy.android.dls.f.colorRain;
                    }
                    break;
                case 463141779:
                    if (str.equals("violet2")) {
                        return in.swiggy.android.dls.f.colorRainSub;
                    }
                    break;
                case 747805177:
                    if (str.equals("positive")) {
                        return in.swiggy.android.dls.f.colorPositive;
                    }
                    break;
                case 772134873:
                    if (str.equals("text_low_emphasis")) {
                        return in.swiggy.android.dls.f.textColorLowEmphasis;
                    }
                    break;
                case 782101096:
                    if (str.equals("color_primary_handpicked")) {
                        return in.swiggy.android.dls.f.colorPrimaryHandpicked;
                    }
                    break;
                case 875963137:
                    if (str.equals("button_text_disabled")) {
                        return in.swiggy.android.dls.f.textColorButtonDisabled;
                    }
                    break;
                case 921111605:
                    if (str.equals("negative")) {
                        return in.swiggy.android.dls.f.colorNegative;
                    }
                    break;
                case 1052568068:
                    if (str.equals("rating_very_good")) {
                        return in.swiggy.android.dls.f.ratingVeryGood;
                    }
                    break;
                case 1090224349:
                    if (str.equals("button_text_primary")) {
                        return in.swiggy.android.dls.f.textColorButtonPrimary;
                    }
                    break;
                case 1107695471:
                    if (str.equals("max_saver_secondary")) {
                        return in.swiggy.android.dls.f.maxSaverSecondary;
                    }
                    break;
                case 1385559741:
                    if (str.equals("max_saver_primary")) {
                        return in.swiggy.android.dls.f.maxSaverPrimary;
                    }
                    break;
                case 1540685877:
                    if (str.equals("highlight_sub")) {
                        return in.swiggy.android.dls.f.colorHighlightSub;
                    }
                    break;
                case 1674318617:
                    if (str.equals("divider")) {
                        return in.swiggy.android.dls.f.dividerColor;
                    }
                    break;
                case 2073568438:
                    if (str.equals("color_secondary_handpicked")) {
                        return in.swiggy.android.dls.f.colorSecondaryHandpicked;
                    }
                    break;
                case 2091281842:
                    if (str.equals("rating_low")) {
                        return in.swiggy.android.dls.f.ratingLow;
                    }
                    break;
                case 2096200769:
                    if (str.equals("background_add_button")) {
                        return in.swiggy.android.dls.f.colorBackgroundAddButton;
                    }
                    break;
                case 2110754694:
                    if (str.equals("ipl_only")) {
                        return in.swiggy.android.dls.f.iplOnly;
                    }
                    break;
            }
        }
        if (str2.equals("__unknown_dls_color_token__")) {
            return 0;
        }
        return f(str2, str2);
    }

    public static TextColor g(int i2, TextColor textColor) {
        textColor.getClass();
        if (i2 == androidx.appcompat.a.colorPrimary) {
            return TextColor.COLOR_PRIMARY;
        }
        if (i2 == in.swiggy.android.dls.f.colorSecondary) {
            return TextColor.COLOR_SECONDARY;
        }
        if (i2 == in.swiggy.android.dls.f.colorBorderSelected) {
            return TextColor.COLOR_BORDER_SELECTED;
        }
        if (i2 == in.swiggy.android.dls.f.colorPrimarySub) {
            return TextColor.COLOR_PRIMARY_SUB;
        }
        if (i2 == in.swiggy.android.dls.f.colorPositive) {
            return TextColor.COLOR_POSITIVE;
        }
        if (i2 == in.swiggy.android.dls.f.colorPositiveSub) {
            return TextColor.COLOR_POSITIVE_SUB;
        }
        if (i2 == in.swiggy.android.dls.f.textColorDisabled) {
            return TextColor.TEXT_COLOR_DISABLED;
        }
        if (i2 == in.swiggy.android.dls.f.colorNegative) {
            return TextColor.COLOR_NEGATIVE;
        }
        if (i2 == in.swiggy.android.dls.f.colorBackgroundPrimaryInverse) {
            return TextColor.COLOR_BACKGROUND_PRIMARY_INVERSE;
        }
        if (i2 == in.swiggy.android.dls.f.colorBackgroundPrimary) {
            return TextColor.COLOR_BACKGROUND_PRIMARY;
        }
        if (i2 == in.swiggy.android.dls.f.colorBackgroundSecondary) {
            return TextColor.COLOR_BACKGROUND_SECONDARY;
        }
        if (i2 == in.swiggy.android.dls.f.colorBackgroundSelected) {
            return TextColor.COLOR_BACKGROUND_SELECTED;
        }
        if (i2 == in.swiggy.android.dls.f.textColorButtonSelected) {
            return TextColor.TEXT_COLOR_BUTTON_SELECTED;
        }
        if (i2 == in.swiggy.android.dls.f.textColorHighestEmphasis) {
            return TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        }
        int i3 = in.swiggy.android.dls.f.textColorMedEmphasisInverse;
        if (i2 == i3) {
            return TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
        }
        if (i2 == in.swiggy.android.dls.f.textColorHighestEmphasisInverse) {
            return TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
        }
        if (i2 == in.swiggy.android.dls.f.textColorHighEmphasis) {
            return TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        }
        if (i2 == in.swiggy.android.dls.f.textColorHighEmphasisInverse) {
            return TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
        }
        if (i2 == in.swiggy.android.dls.f.textColorMedEmphasis) {
            return TextColor.TEXT_COLOR_MED_EMPHASIS;
        }
        if (i2 == i3) {
            return TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE;
        }
        if (i2 == in.swiggy.android.dls.f.colorBackgroundButtonTertiaryLow) {
            return TextColor.COLOR_BACKGROUND_BUTTON_TERTIARY_LOW;
        }
        if (i2 == in.swiggy.android.dls.f.colorPrimaryOneBlck) {
            return TextColor.COLOR_PRIMARY_ONE_BLCK;
        }
        if (i2 == in.swiggy.android.dls.f.colorSecondaryOneBlck) {
            return TextColor.COLOR_SECONDARY_ONE_BLCK;
        }
        if (i2 == in.swiggy.android.dls.f.textColorLowEmphasisInverse) {
            return TextColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE;
        }
        if (i2 == in.swiggy.android.dls.f.textColorDisabledInverse) {
            return TextColor.TEXT_COLOR_DISABLED_INVERSE;
        }
        if (i2 == in.swiggy.android.dls.f.colorPrimaryOneBlckSub) {
            return TextColor.COLOR_PRIMARY_ONE_BLCK_SUB;
        }
        if (i2 == in.swiggy.android.dls.f.colorSecondaryOneBlckSub) {
            return TextColor.COLOR_SECONDARY_ONE_BLCK_SUB;
        }
        if (i2 == in.swiggy.android.dls.f.colorNoteWorthy) {
            return TextColor.COLOR_NOTEWORTHY;
        }
        if (i2 == in.swiggy.android.dls.f.subBrandsDinecashTertiary) {
            return TextColor.SUB_BRANDS_DINE_CASH_TERTIARY;
        }
        int i4 = in.swiggy.android.dls.f.ratingExcellent;
        if (i2 == i4) {
            return TextColor.RATING_EXCELLENT;
        }
        if (i2 == in.swiggy.android.dls.f.subBrandsDinecashSecondary) {
            return TextColor.SUB_BRANDS_DINE_CASH_SECONDARY;
        }
        if (i2 == in.swiggy.android.dls.f.subBrandsDinecashPrimary) {
            return TextColor.SUB_BRANDS_DINE_CASH_PRIMARY;
        }
        if (i2 == in.swiggy.android.dls.f.subBrandsImUpgradePrimary) {
            return TextColor.SUB_BRANDS_IM_UPGRADE_PRIMARY;
        }
        if (i2 == in.swiggy.android.dls.f.subBrandsSwitchPrimaryColor) {
            return TextColor.SUB_BRANDS_SWITCH_PRIMARY_COLOR;
        }
        if (i2 == in.swiggy.android.dls.f.colorBackgroundTertiary) {
            return TextColor.COLOR_BACKGROUND_TERTIARY;
        }
        if (i2 == in.swiggy.android.dls.f.colorBorderTertiary) {
            return TextColor.COLOR_BORDER_TERTIARY;
        }
        if (i2 == in.swiggy.android.dls.f.colorBolt) {
            return TextColor.COLOR_BOLT;
        }
        if (i2 == in.swiggy.android.dls.f.perishable_deal_rush_primary) {
            return TextColor.PERISHABLE_DEAL_RUSH_PRIMARY;
        }
        if (i2 == in.swiggy.android.dls.f.brandProteinatorPrimary) {
            return TextColor.BRAND_PROTEINATOR_PRIMARY;
        }
        if (i2 == in.swiggy.android.dls.f.colorBorderSecondaryInverse) {
            return TextColor.COLOR_BORDER_SECONDARY_INVERSE;
        }
        if (i2 == in.swiggy.android.dls.f.textColorOverlayHeading) {
            return TextColor.TEXT_COLOR_OVERLAY_HEADING;
        }
        if (i2 == in.swiggy.android.dls.f.textColorOverlaySmallHeading) {
            return TextColor.TEXT_COLOR_OVERLAY_SMALL_HEADING;
        }
        if (i2 == in.swiggy.android.dls.f.textColorOverlaySubheading) {
            return TextColor.TEXT_COLOR_OVERLAY_SUBHEADING;
        }
        if (i2 == in.swiggy.android.dls.f.textColorOverlaySmallSubheading) {
            return TextColor.TEXT_COLOR_OVERLAY_SMALL_SUBHEADING;
        }
        if (i2 == in.swiggy.android.dls.f.specialPriceText) {
            return TextColor.SPECIAL_PRICE_TEXT;
        }
        if (i2 == in.swiggy.android.dls.f.colorWarning) {
            return TextColor.COLOR_WARNING;
        }
        if (i2 == in.swiggy.android.dls.f.colorWarningSub) {
            return TextColor.COLOR_WARNING_SUB;
        }
        if (i2 == in.swiggy.android.dls.f.textColorLowEmphasis) {
            return TextColor.TEXT_COLOR_LOW_EMPHASIS;
        }
        if (i2 == in.swiggy.android.dls.f.dividerColor) {
            return TextColor.DIVIDER_COLOR;
        }
        if (i2 == in.swiggy.android.dls.f.colorHighlight) {
            return TextColor.COLOR_HIGHLIGHT;
        }
        if (i2 == in.swiggy.android.dls.f.colorBackgroundOverlayLight) {
            return TextColor.COLOR_BACKGROUND_OVERLAY_LIGHT;
        }
        if (i2 == in.swiggy.android.dls.f.colorBackgroundOverlayDark) {
            return TextColor.COLOR_BACKGROUND_OVERLAY_DARK;
        }
        if (i2 == in.swiggy.android.dls.f.textColorButtonPrimary) {
            return TextColor.TEXT_COLOR_BUTTON_PRIMARY;
        }
        if (i2 == in.swiggy.android.dls.f.textColorAddButton) {
            return TextColor.TEXT_COLOR_ADD_BUTTON;
        }
        if (i2 == in.swiggy.android.dls.f.textColorButtonSecondary) {
            return TextColor.TEXT_COLOR_BUTTON_SECONDARY;
        }
        if (i2 == in.swiggy.android.dls.f.textColorButtonTertiary) {
            return TextColor.TEXT_COLOR_BUTTON_TERTIARY;
        }
        if (i2 == in.swiggy.android.dls.f.textColorButtonDisabled) {
            return TextColor.TEXT_COLOR_BUTTON_DISABLED;
        }
        if (i2 == in.swiggy.android.dls.f.textColorPopAddButton) {
            return TextColor.COLOR_PRIMARY_POP;
        }
        if (i2 == in.swiggy.android.dls.f.colorBackgroundButtonSecondary) {
            return TextColor.TEXT_COLOR_BUTTON_SECONDARY;
        }
        if (i2 == in.swiggy.android.dls.f.colorSwiggyOne) {
            return TextColor.COLOR_SWIGGY_ONE;
        }
        if (i2 == in.swiggy.android.dls.f.colorRain) {
            return TextColor.COLOR_RAIN;
        }
        if (i2 == in.swiggy.android.dls.f.colorRainSub) {
            return TextColor.COLOR_RAIN_SUB;
        }
        if (i2 == in.swiggy.android.dls.f.colorMcLavender) {
            return TextColor.COLOR_MC_LAVENDER;
        }
        if (i2 == in.swiggy.android.dls.f.colorPrimaryAccent) {
            return TextColor.COLOR_PRIMARY_ACCENT;
        }
        if (i2 == in.swiggy.android.dls.f.colorPrimaryInstamart) {
            return TextColor.COLOR_PRIMARY_INSTAMART;
        }
        if (i2 == in.swiggy.android.dls.f.colorPrimaryDineout) {
            return TextColor.COLOR_PRIMARY_DINEOUT;
        }
        if (i2 == in.swiggy.android.dls.f.colorHighlightSub) {
            return TextColor.COLOR_HIGHLIGHT_SUB;
        }
        if (i2 == in.swiggy.android.dls.f.colorNegativeSub) {
            return TextColor.COLOR_NEGATIVE_SUB;
        }
        if (i2 == in.swiggy.android.dls.f.colorBlueYonder700) {
            return TextColor.COLOR_BLUE_YONDER_700;
        }
        if (i2 == in.swiggy.android.dls.f.colorSlate75) {
            return TextColor.COLOR_SLATE_75;
        }
        if (i2 == in.swiggy.android.dls.f.colorSlateAlpha45) {
            return TextColor.COLOR_SLATE_ALPHA_45;
        }
        if (i2 == in.swiggy.android.dls.f.colorPrimaryHandpicked) {
            return TextColor.COLOR_PRIMARY_HANDPICKED;
        }
        if (i2 == in.swiggy.android.dls.f.colorSecondaryHandpicked) {
            return TextColor.COLOR_SECONDARY_HANDPICKED;
        }
        if (i2 == in.swiggy.android.dls.f.iplOnly) {
            return TextColor.COLOR_IPL_ONLY;
        }
        if (i2 == i4) {
            return TextColor.RATING_EXCELLENT;
        }
        if (i2 == in.swiggy.android.dls.f.ratingVeryGood) {
            return TextColor.RATING_VERY_GOOD;
        }
        if (i2 == in.swiggy.android.dls.f.ratingMedium) {
            return TextColor.RATING_MEDIUM;
        }
        if (i2 == in.swiggy.android.dls.f.ratingLow) {
            return TextColor.RATING_LOW;
        }
        if (i2 == in.swiggy.android.dls.f.ratingNone) {
            return TextColor.RATING_NONE;
        }
        if (i2 == in.swiggy.android.dls.f.specialPositive) {
            return TextColor.SPECIAL_POSITIVE;
        }
        if (i2 == in.swiggy.android.dls.f.specialPrimary) {
            return TextColor.SPECIAL_PRIMARY;
        }
        if (i2 == in.swiggy.android.dls.f.maxSaverPrimary) {
            return TextColor.MAX_SAVER_PRIMARY;
        }
        if (i2 == in.swiggy.android.dls.f.maxSaverSecondary) {
            return TextColor.MAX_SAVER_SECONDARY;
        }
        if (i2 == in.swiggy.android.dls.f.maxSaverTertiary) {
            return TextColor.MAX_SAVER_TERTIARY;
        }
        if (i2 == in.swiggy.android.dls.f.foodDealRushPrimary) {
            return TextColor.FOOD_DEAL_RUSH_PRIMARY;
        }
        if (i2 == in.swiggy.android.dls.f.foodDealRushSecondary) {
            return TextColor.FOOD_DEAL_RUSH_SECONDARY;
        }
        if (i2 == in.swiggy.android.dls.f.instamartSamplingPrimary) {
            return TextColor.INSTAMART_SAMPLING_PRIMARY;
        }
        if (i2 == in.swiggy.android.dls.f.instamartSamplingSecondary) {
            return TextColor.INSTAMART_SAMPLING_SECONDARY;
        }
        if (i2 == in.swiggy.android.dls.f.uiConstantWhiteHighestEmphasis) {
            return TextColor.UI_CONSTANT_WHITE_HIGHEST_EMPHASIS;
        }
        if (i2 == in.swiggy.android.dls.f.uiConstantWhiteHighEmphasis) {
            return TextColor.UI_CONSTANT_WHITE_HIGH_EMPHASIS;
        }
        if (i2 == in.swiggy.android.dls.f.uiConstantWhiteMedEmphasis) {
            return TextColor.UI_CONSTANT_WHITE_MED_EMPHASIS;
        }
        if (i2 == in.swiggy.android.dls.f.uiConstantWhiteLowEmphasis) {
            return TextColor.UI_CONSTANT_WHITE_LOW_EMPHASIS;
        }
        if (i2 == in.swiggy.android.dls.f.uiConstantBlackHighestEmphasis) {
            return TextColor.UI_CONSTANT_BLACK_HIGHEST_EMPHASIS;
        }
        if (i2 == in.swiggy.android.dls.f.uiConstantBlackHighEmphasis) {
            return TextColor.UI_CONSTANT_BLACK_HIGH_EMPHASIS;
        }
        if (i2 == in.swiggy.android.dls.f.uiConstantBlackMedEmphasis) {
            return TextColor.UI_CONSTANT_BLACK_MED_EMPHASIS;
        }
        return i2 == in.swiggy.android.dls.f.uiConstantBlackLowEmphasis ? TextColor.UI_CONSTANT_BLACK_LOW_EMPHASIS : textColor;
    }

    public static boolean h(String str) {
        Pattern patternCompile = Pattern.compile("^#(?:[0-9a-fA-F]{2}){0,1}(?:[0-9a-fA-F]{3}){1,2}$");
        if (str != null) {
            return patternCompile.matcher(str).matches() || patternCompile.matcher(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(str)).matches();
        }
        return false;
    }

    public static boolean i(String str) {
        return (str == null || StringsKt.T(str) || f(str, "__unknown_dls_color_token__") == 0) ? false : true;
    }
}
