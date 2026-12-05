package in.swiggy.android.dlsutils;

import android.content.Context;
import androidx.compose.foundation.g2;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0112, code lost:
    
        if (r3.equals("color_primary_sub") == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0117, code lost:
    
        return in.swiggy.android.dls.cardcontainer.CardThemeColor.COLOR_PRIMARY_SUB;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x011e, code lost:
    
        if (r3.equals("color_background_selected") == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0123, code lost:
    
        return in.swiggy.android.dls.cardcontainer.CardThemeColor.COLOR_BACKGROUND_SELECTED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (r3.equals("background_primary_inverse") == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0180, code lost:
    
        if (r3.equals("button_text_primary") == false) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x01c5, code lost:
    
        if (r3.equals("text_color_button_primary") == false) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x01ca, code lost:
    
        return in.swiggy.android.dls.cardcontainer.CardThemeColor.TEXT_COLOR_BUTTON_PRIMARY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (r3.equals("border_selected") == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0053, code lost:
    
        if (r3.equals("color_border_selected") == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0059, code lost:
    
        return in.swiggy.android.dls.cardcontainer.CardThemeColor.COLOR_BORDER_SELECTED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0078, code lost:
    
        if (r3.equals("button_background_primary") == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00a9, code lost:
    
        if (r3.equals("background_selected") == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00b3, code lost:
    
        if (r3.equals("background_button_primary") == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00b9, code lost:
    
        return in.swiggy.android.dls.cardcontainer.CardThemeColor.COLOR_BACKGROUND_BUTTON_PRIMARY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00cb, code lost:
    
        if (r3.equals("color_background_primary_inverse") == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00d1, code lost:
    
        return in.swiggy.android.dls.cardcontainer.CardThemeColor.COLOR_BACKGROUND_PRIMARY_INVERSE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00e5, code lost:
    
        if (r3.equals("primary_sub") == false) goto L127;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static CardThemeColor a(String str, CardThemeColor cardThemeColor) {
        cardThemeColor.getClass();
        if (str != null) {
            switch (str.hashCode()) {
                case -1999695027:
                    if (str.equals("canvas_secondary")) {
                        return CardThemeColor.CANVAS_SECONDARY;
                    }
                    break;
                case -1940112555:
                    if (str.equals("color_positive")) {
                        return CardThemeColor.COLOR_POSITIVE;
                    }
                    break;
                case -1766806127:
                    if (str.equals("color_negative")) {
                        return CardThemeColor.COLOR_NEGATIVE;
                    }
                    break;
                case -1543245904:
                    break;
                case -1254114393:
                    break;
                case -1238799658:
                    if (str.equals("secondary_one_blck")) {
                        return CardThemeColor.COLOR_SECONDARY_ONE_BLCK;
                    }
                    break;
                case -1102805713:
                    if (str.equals("background_quaternary")) {
                        return CardThemeColor.COLOR_BACKGROUND_QUATERNARY;
                    }
                    break;
                case -1095722419:
                    if (str.equals("color_background_primary")) {
                        return CardThemeColor.COLOR_BACKGROUND_PRIMARY;
                    }
                    break;
                case -867227005:
                    break;
                case -817114842:
                    if (str.equals("color_primary")) {
                        return CardThemeColor.COLOR_PRIMARY;
                    }
                    break;
                case -747798722:
                    break;
                case -747140547:
                    if (str.equals("text_color_med_emphasis")) {
                        return CardThemeColor.TEXT_COLOR_MED_EMPHASIS;
                    }
                    break;
                case -475340506:
                    break;
                case 244630156:
                    break;
                case 282922504:
                    if (str.equals("primary_one_blck")) {
                        return CardThemeColor.COLOR_PRIMARY_ONE_BLCK;
                    }
                    break;
                case 302388991:
                    if (str.equals("color_background_secondary")) {
                        return CardThemeColor.COLOR_BACKGROUND_SECONDARY;
                    }
                    break;
                case 327907414:
                    if (str.equals("text_color_highest_emphasis_inverse")) {
                        return CardThemeColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                    }
                    break;
                case 434674206:
                    break;
                case 496955787:
                    if (str.equals("text_color_high_emphasis")) {
                        return CardThemeColor.TEXT_COLOR_HIGH_EMPHASIS;
                    }
                    break;
                case 541308809:
                    if (str.equals("primary_one_blck_sub")) {
                        return CardThemeColor.COLOR_PRIMARY_ONE_BLCK_SUB;
                    }
                    break;
                case 1316749426:
                    break;
                case 1532558679:
                    if (str.equals("secondary_one_blck_sub")) {
                        return CardThemeColor.COLOR_SECONDARY_ONE_BLCK_SUB;
                    }
                    break;
                case 1614848334:
                    break;
                case 1633171271:
                    if (str.equals("container_border_tertiary")) {
                        return CardThemeColor.CONTAINER_BORDER_TERTIARY;
                    }
                    break;
                case 1664023778:
                    break;
                case 1770335077:
                    if (str.equals("text_color_highest_emphasis")) {
                        return CardThemeColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                    }
                    break;
            }
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -1780285286:
                    if (str.equals("color_background_overlay_dark")) {
                        return CardThemeColor.COLOR_BACKGROUND_OVERLAY_DARK;
                    }
                    break;
                case -1719045580:
                    if (str.equals("primary_instamart")) {
                        return CardThemeColor.COLOR_PRIMARY_INSTAMART;
                    }
                    break;
                case -1239713245:
                    break;
                case -1104656971:
                    if (str.equals("text_color_low_emphasis")) {
                        return CardThemeColor.TEXT_COLOR_LOW_EMPHASIS;
                    }
                    break;
                case -633841323:
                    if (str.equals("text_color_button_secondary")) {
                        return CardThemeColor.TEXT_COLOR_BUTTON_SECONDARY;
                    }
                    break;
                case 216604753:
                    if (str.equals("text_color_button_tertiary")) {
                        return CardThemeColor.TEXT_COLOR_BUTTON_TERTIARY;
                    }
                    break;
                case 653346930:
                    if (str.equals("color_background_overlay_light")) {
                        return CardThemeColor.COLOR_BACKGROUND_OVERLAY_LIGHT;
                    }
                    break;
                case 918635413:
                    if (str.equals("primary_dineout")) {
                        return CardThemeColor.COLOR_PRIMARY_DINEOUT;
                    }
                    break;
                case 1090224349:
                    break;
                case 1131491005:
                    if (str.equals("divider_color")) {
                        return CardThemeColor.DIVIDER_COLOR;
                    }
                    break;
                case 1662341755:
                    if (str.equals("text_color_button_disabled")) {
                        return CardThemeColor.TEXT_COLOR_BUTTON_DISABLED;
                    }
                    break;
                case 1892685528:
                    if (str.equals("color_highlight")) {
                        return CardThemeColor.COLOR_HIGHLIGHT;
                    }
                    break;
            }
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -2121738173:
                    if (str.equals("background_tertiary")) {
                        return CardThemeColor.COLOR_BACKGROUND_TERTIARY;
                    }
                    break;
                case -1487262270:
                    if (str.equals("background_secondary_alpha")) {
                        return CardThemeColor.COLOR_BACKGROUND_SECONDARY_ALPHA;
                    }
                    break;
                case -1452039193:
                    if (str.equals("text_high_emphasis")) {
                        return CardThemeColor.TEXT_COLOR_HIGH_EMPHASIS;
                    }
                    break;
                case -682982153:
                    if (str.equals("color_swiggy_one")) {
                        return CardThemeColor.COLOR_SWIGGY_ONE;
                    }
                    break;
                case -676001171:
                    if (str.equals("background_disabled")) {
                        return CardThemeColor.COLOR_BACKGROUND_DISABLED;
                    }
                    break;
                case -108027997:
                    if (str.equals("background_secondary")) {
                        return CardThemeColor.COLOR_BACKGROUND_SECONDARY;
                    }
                    break;
                case 264287415:
                    if (str.equals("text_color_overlay_small_subheading")) {
                        return CardThemeColor.TEXT_COLOR_OVERLAY_SMALL_SUBHEADING;
                    }
                    break;
                case 851914029:
                    if (str.equals("text_color_overlay_small_heading")) {
                        return CardThemeColor.TEXT_COLOR_OVERLAY_SMALL_HEADING;
                    }
                    break;
                case 955293759:
                    if (str.equals("text_color_overlay_subheading")) {
                        return CardThemeColor.TEXT_COLOR_OVERLAY_SUBHEADING;
                    }
                    break;
                case 1617047205:
                    if (str.equals("text_color_overlay_heading")) {
                        return CardThemeColor.TEXT_COLOR_OVERLAY_HEADING;
                    }
                    break;
                case 1871444977:
                    if (str.equals("background_primary")) {
                        return CardThemeColor.COLOR_BACKGROUND_PRIMARY;
                    }
                    break;
            }
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -1870261680:
                    if (str.equals("mc_lavender")) {
                        return CardThemeColor.COLOR_MC_LAVENDER;
                    }
                    break;
                case -747140547:
                    if (str.equals("text_color_med_emphasis")) {
                        return CardThemeColor.TEXT_COLOR_MED_EMPHASIS;
                    }
                    break;
                case -681210700:
                    if (str.equals("highlight")) {
                        return CardThemeColor.COLOR_HIGHLIGHT;
                    }
                    break;
                case -314765822:
                    if (str.equals("primary")) {
                        return CardThemeColor.COLOR_PRIMARY;
                    }
                    break;
                case 226484986:
                    if (str.equals("positive_sub")) {
                        return CardThemeColor.COLOR_POSITIVE_SUB;
                    }
                    break;
                case 463141778:
                    if (str.equals("violet1")) {
                        return CardThemeColor.COLOR_RAIN;
                    }
                    break;
                case 747805177:
                    if (str.equals("positive")) {
                        return CardThemeColor.COLOR_POSITIVE;
                    }
                    break;
                case 921111605:
                    if (str.equals("negative")) {
                        return CardThemeColor.COLOR_NEGATIVE;
                    }
                    break;
            }
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -785823041:
                    if (str.equals("special_positive")) {
                        return CardThemeColor.SPECIAL_POSITIVE;
                    }
                    break;
                case -364237700:
                    if (str.equals("special_primary")) {
                        return CardThemeColor.SPECIAL_PRIMARY;
                    }
                    break;
                case -4311305:
                    if (str.equals("max_saver_tertiary")) {
                        return CardThemeColor.MAX_SAVER_TERTIARY;
                    }
                    break;
                case 116018965:
                    if (str.equals("rain_sub")) {
                        return CardThemeColor.COLOR_RAIN_SUB;
                    }
                    break;
                case 395892534:
                    if (str.equals("negative_sub")) {
                        return CardThemeColor.COLOR_NEGATIVE_SUB;
                    }
                    break;
                case 434674206:
                    if (str.equals("button_background_primary")) {
                        return CardThemeColor.COLOR_BACKGROUND_BUTTON_PRIMARY;
                    }
                    break;
                case 583008182:
                    if (str.equals("button_background_tertiary")) {
                        return CardThemeColor.COLOR_BACKGROUND_BUTTON_TERTIARY;
                    }
                    break;
                case 782101096:
                    if (str.equals("color_primary_handpicked")) {
                        return CardThemeColor.COLOR_PRIMARY_HANDPICKED;
                    }
                    break;
                case 1107695471:
                    if (str.equals("max_saver_secondary")) {
                        return CardThemeColor.MAX_SAVER_SECONDARY;
                    }
                    break;
                case 1385559741:
                    if (str.equals("max_saver_primary")) {
                        return CardThemeColor.MAX_SAVER_PRIMARY;
                    }
                    break;
                case 1540685877:
                    if (str.equals("highlight_sub")) {
                        return CardThemeColor.COLOR_HIGHLIGHT_SUB;
                    }
                    break;
                case 1903877167:
                    if (str.equals("sub_brands_switch_primary_color")) {
                        return CardThemeColor.SUB_BRANDS_SWITCH_PRIMARY_COLOR;
                    }
                    break;
                case 2028745184:
                    if (str.equals("button_background_disabled")) {
                        return CardThemeColor.COLOR_BACKGROUND_BUTTON_DISABLED;
                    }
                    break;
                case 2073568438:
                    if (str.equals("color_secondary_handpicked")) {
                        return CardThemeColor.COLOR_SECONDARY_HANDPICKED;
                    }
                    break;
                case 2096200769:
                    if (str.equals("background_add_button")) {
                        return CardThemeColor.COLOR_BACKGROUND_ADD_BUTTON;
                    }
                    break;
            }
        }
        return cardThemeColor;
    }

    public static int b(String str, int i2, Function2 function2, Function1 function1) {
        if (e.i(str)) {
            return ((Number) function1.invoke(Integer.valueOf(e.f(str, "button_background_primary")))).intValue();
        }
        return (str == null || StringsKt.T(str)) ? i2 : ((Number) function2.invoke(str, Integer.valueOf(i2))).intValue();
    }

    public static String c(String str, int i2, Function2 function2) {
        if (!e.i(str)) {
            return str;
        }
        try {
            String hexString = Integer.toHexString(((Number) function2.invoke(Integer.valueOf(e.f(str, "button_background_primary")), Integer.valueOf(i2))).intValue());
            hexString.getClass();
            return ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX + StringsKt.W(8, hexString);
        } catch (Exception unused) {
            return str;
        }
    }

    public static int d(Context context, String str, int i2, Integer num) {
        context.getClass();
        g2 g2Var = new g2(num, context, i2, 5);
        if (e.i(str)) {
            return ((Number) g2Var.invoke(Integer.valueOf(e.f(str, "button_background_primary")))).intValue();
        }
        return (str == null || StringsKt.T(str)) ? i2 : com.facebook.appevents.internal.e.Q(str, i2);
    }
}
