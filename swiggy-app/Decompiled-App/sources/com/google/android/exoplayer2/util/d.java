package com.google.android.exoplayer2.util;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.appcompat.widget.a1;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f19703a = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
    public static final Pattern b = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f19704c = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f19705d;

    static {
        HashMap map = new HashMap();
        f19705d = map;
        com.airbnb.lottie.compose.a.w(-984833, map, "aliceblue", -332841, "antiquewhite");
        a1.t(-8388652, -16711681, "aqua", "aquamarine", map);
        com.airbnb.lottie.compose.a.w(-983041, map, "azure", -657956, "beige");
        com.airbnb.lottie.compose.a.w(-6972, map, "bisque", -16777216, "black");
        com.airbnb.lottie.compose.a.w(-5171, map, "blanchedalmond", -16776961, "blue");
        com.airbnb.lottie.compose.a.w(-7722014, map, "blueviolet", -5952982, "brown");
        com.airbnb.lottie.compose.a.w(-2180985, map, "burlywood", -10510688, "cadetblue");
        com.airbnb.lottie.compose.a.w(-8388864, map, "chartreuse", -2987746, "chocolate");
        com.airbnb.lottie.compose.a.w(-32944, map, "coral", -10185235, "cornflowerblue");
        com.airbnb.lottie.compose.a.w(-1828, map, "cornsilk", -2354116, "crimson");
        a1.t(-16777077, -16711681, "cyan", "darkblue", map);
        com.airbnb.lottie.compose.a.w(-16741493, map, "darkcyan", -4684277, "darkgoldenrod");
        a1.t(-16751616, -5658199, "darkgray", "darkgreen", map);
        a1.t(-4343957, -5658199, "darkgrey", "darkkhaki", map);
        com.airbnb.lottie.compose.a.w(-7667573, map, "darkmagenta", -11179217, "darkolivegreen");
        com.airbnb.lottie.compose.a.w(-29696, map, "darkorange", -6737204, "darkorchid");
        com.airbnb.lottie.compose.a.w(-7667712, map, "darkred", -1468806, "darksalmon");
        com.airbnb.lottie.compose.a.w(-7357297, map, "darkseagreen", -12042869, "darkslateblue");
        map.put("darkslategray", -13676721);
        map.put("darkslategrey", -13676721);
        a1.t(-7077677, -16724271, "darkturquoise", "darkviolet", map);
        com.airbnb.lottie.compose.a.w(-60269, map, "deeppink", -16728065, "deepskyblue");
        map.put("dimgray", -9868951);
        map.put("dimgrey", -9868951);
        a1.t(-5103070, -14774017, "dodgerblue", "firebrick", map);
        com.airbnb.lottie.compose.a.w(-1296, map, "floralwhite", -14513374, "forestgreen");
        a1.t(-2302756, -65281, "fuchsia", "gainsboro", map);
        com.airbnb.lottie.compose.a.w(-460545, map, "ghostwhite", -10496, "gold");
        map.put("goldenrod", -2448096);
        map.put("gray", -8355712);
        com.airbnb.lottie.compose.a.w(-16744448, map, "green", -5374161, "greenyellow");
        a1.t(-983056, -8355712, "grey", "honeydew", map);
        com.airbnb.lottie.compose.a.w(-38476, map, "hotpink", -3318692, "indianred");
        com.airbnb.lottie.compose.a.w(-11861886, map, "indigo", -16, "ivory");
        com.airbnb.lottie.compose.a.w(-989556, map, "khaki", -1644806, "lavender");
        com.airbnb.lottie.compose.a.w(-3851, map, "lavenderblush", -8586240, "lawngreen");
        com.airbnb.lottie.compose.a.w(-1331, map, "lemonchiffon", -5383962, "lightblue");
        com.airbnb.lottie.compose.a.w(-1015680, map, "lightcoral", -2031617, "lightcyan");
        map.put("lightgoldenrodyellow", -329006);
        map.put("lightgray", -2894893);
        map.put("lightgreen", -7278960);
        map.put("lightgrey", -2894893);
        com.airbnb.lottie.compose.a.w(-18751, map, "lightpink", -24454, "lightsalmon");
        com.airbnb.lottie.compose.a.w(-14634326, map, "lightseagreen", -7876870, "lightskyblue");
        map.put("lightslategray", -8943463);
        map.put("lightslategrey", -8943463);
        a1.t(-32, -5192482, "lightsteelblue", "lightyellow", map);
        com.airbnb.lottie.compose.a.w(-16711936, map, "lime", -13447886, "limegreen");
        map.put("linen", -331546);
        map.put("magenta", -65281);
        com.airbnb.lottie.compose.a.w(-8388608, map, "maroon", -10039894, "mediumaquamarine");
        com.airbnb.lottie.compose.a.w(-16777011, map, "mediumblue", -4565549, "mediumorchid");
        com.airbnb.lottie.compose.a.w(-7114533, map, "mediumpurple", -12799119, "mediumseagreen");
        com.airbnb.lottie.compose.a.w(-8689426, map, "mediumslateblue", -16713062, "mediumspringgreen");
        com.airbnb.lottie.compose.a.w(-12004916, map, "mediumturquoise", -3730043, "mediumvioletred");
        com.airbnb.lottie.compose.a.w(-15132304, map, "midnightblue", -655366, "mintcream");
        com.airbnb.lottie.compose.a.w(-6943, map, "mistyrose", -6987, "moccasin");
        com.airbnb.lottie.compose.a.w(-8531, map, "navajowhite", -16777088, "navy");
        com.airbnb.lottie.compose.a.w(-133658, map, "oldlace", -8355840, "olive");
        com.airbnb.lottie.compose.a.w(-9728477, map, "olivedrab", -23296, "orange");
        com.airbnb.lottie.compose.a.w(-47872, map, "orangered", -2461482, "orchid");
        com.airbnb.lottie.compose.a.w(-1120086, map, "palegoldenrod", -6751336, "palegreen");
        com.airbnb.lottie.compose.a.w(-5247250, map, "paleturquoise", -2396013, "palevioletred");
        com.airbnb.lottie.compose.a.w(-4139, map, "papayawhip", -9543, "peachpuff");
        com.airbnb.lottie.compose.a.w(-3308225, map, "peru", -16181, "pink");
        com.airbnb.lottie.compose.a.w(-2252579, map, "plum", -5185306, "powderblue");
        com.airbnb.lottie.compose.a.w(-8388480, map, "purple", -10079335, "rebeccapurple");
        com.airbnb.lottie.compose.a.w(-65536, map, "red", -4419697, "rosybrown");
        com.airbnb.lottie.compose.a.w(-12490271, map, "royalblue", -7650029, "saddlebrown");
        com.airbnb.lottie.compose.a.w(-360334, map, "salmon", -744352, "sandybrown");
        com.airbnb.lottie.compose.a.w(-13726889, map, "seagreen", -2578, "seashell");
        com.airbnb.lottie.compose.a.w(-6270419, map, "sienna", -4144960, "silver");
        com.airbnb.lottie.compose.a.w(-7876885, map, "skyblue", -9807155, "slateblue");
        map.put("slategray", -9404272);
        map.put("slategrey", -9404272);
        a1.t(-16711809, -1286, "snow", "springgreen", map);
        com.airbnb.lottie.compose.a.w(-12156236, map, "steelblue", -2968436, "tan");
        com.airbnb.lottie.compose.a.w(-16744320, map, "teal", -2572328, "thistle");
        com.airbnb.lottie.compose.a.w(-40121, map, "tomato", 0, "transparent");
        com.airbnb.lottie.compose.a.w(-12525360, map, "turquoise", -1146130, "violet");
        com.airbnb.lottie.compose.a.w(-663885, map, "wheat", -1, "white");
        com.airbnb.lottie.compose.a.w(-657931, map, "whitesmoke", -256, "yellow");
        map.put("yellowgreen", -6632142);
    }

    public static int a(String str, boolean z) {
        int i2;
        c.e(!TextUtils.isEmpty(str));
        String strReplace = str.replace(" ", "");
        if (strReplace.charAt(0) == '#') {
            int i3 = (int) Long.parseLong(strReplace.substring(1), 16);
            if (strReplace.length() == 7) {
                return (-16777216) | i3;
            }
            if (strReplace.length() == 9) {
                return ((i3 & 255) << 24) | (i3 >>> 8);
            }
            kotlinx.io.a.w();
            return 0;
        }
        if (strReplace.startsWith("rgba")) {
            Matcher matcher = (z ? f19704c : b).matcher(strReplace);
            if (matcher.matches()) {
                if (z) {
                    String strGroup = matcher.group(4);
                    strGroup.getClass();
                    i2 = (int) (Float.parseFloat(strGroup) * 255.0f);
                } else {
                    String strGroup2 = matcher.group(4);
                    strGroup2.getClass();
                    i2 = Integer.parseInt(strGroup2, 10);
                }
                String strGroup3 = matcher.group(1);
                strGroup3.getClass();
                int i4 = Integer.parseInt(strGroup3, 10);
                String strGroup4 = matcher.group(2);
                strGroup4.getClass();
                int i5 = Integer.parseInt(strGroup4, 10);
                String strGroup5 = matcher.group(3);
                strGroup5.getClass();
                return Color.argb(i2, i4, i5, Integer.parseInt(strGroup5, 10));
            }
        } else if (strReplace.startsWith("rgb")) {
            Matcher matcher2 = f19703a.matcher(strReplace);
            if (matcher2.matches()) {
                String strGroup6 = matcher2.group(1);
                strGroup6.getClass();
                int i6 = Integer.parseInt(strGroup6, 10);
                String strGroup7 = matcher2.group(2);
                strGroup7.getClass();
                int i7 = Integer.parseInt(strGroup7, 10);
                String strGroup8 = matcher2.group(3);
                strGroup8.getClass();
                return Color.rgb(i6, i7, Integer.parseInt(strGroup8, 10));
            }
        } else {
            Integer num = (Integer) f19705d.get(com.google.common.base.n.f(strReplace));
            if (num != null) {
                return num.intValue();
            }
        }
        kotlinx.io.a.w();
        return 0;
    }
}
