package in.swiggy.android.instamart_tooltip_kit;

import android.content.SharedPreferences;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f54402a;
    public static boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f54403c;

    static {
        new LinkedHashSet();
        f54403c = kotlin.collections.p0.g(new Pair(ToolTipType.VALUESAVER, 1), new Pair(ToolTipType.MENU_DYNAMIC_FILTER, 2), new Pair(ToolTipType.MENU_SEARCH, 1), new Pair(ToolTipType.INSTARUSH, 4), new Pair(ToolTipType.MAXSAVERR, 3), new Pair(ToolTipType.GOURMET, 2), new Pair(ToolTipType.HANDPICKED, 1), new Pair(ToolTipType.RE_X_PRESELECT_AWARENESS, 5), new Pair(ToolTipType.RE_X_PRESELECT_INTERACTION, 5), new Pair(ToolTipType.MENU_CART_FTUE, 1), new Pair(ToolTipType.SWITCH, 6));
    }

    public static int a(ToolTipType toolTipType, IFeatureFlags iFeatureFlags) {
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        Integer intOrNull4;
        Integer intOrNull5;
        Integer intOrNull6;
        Integer intOrNull7;
        Integer intOrNull8;
        int i2 = m1.f54398a[toolTipType.ordinal()];
        if (i2 == 1) {
            z0 z0VarB = a1.f54317a.b(iFeatureFlags);
            if (z0VarB != null) {
                return z0VarB.f54475c;
            }
            return 0;
        }
        if (i2 == 2) {
            return 6;
        }
        if (i2 == 3) {
            try {
                String value = iFeatureFlags.getValue("capped_number_of_sessions_gourment_tooltip_v2");
                return (value == null || (intOrNull = StringsKt.toIntOrNull(value)) == null) ? Integer.parseInt("0") : intOrNull.intValue();
            } catch (Exception unused) {
                return Integer.parseInt("0");
            }
        }
        if (i2 == 5) {
            try {
                String value2 = iFeatureFlags.getValue("android_instarush_tooltip_frequency_threshold");
                return (value2 == null || (intOrNull2 = StringsKt.toIntOrNull(value2)) == null) ? Integer.parseInt("1") : intOrNull2.intValue();
            } catch (Exception unused2) {
                return Integer.parseInt("1");
            }
        }
        if (i2 == 6) {
            try {
                String value3 = iFeatureFlags.getValue("android_eo_tooltip_frequency_threshold");
                return (value3 == null || (intOrNull3 = StringsKt.toIntOrNull(value3)) == null) ? Integer.parseInt(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT) : intOrNull3.intValue();
            } catch (Exception unused3) {
                return Integer.parseInt(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT);
            }
        }
        if (i2 == 7 || i2 == 8) {
            try {
                String value4 = iFeatureFlags.getValue("android_rex_tooltip_frequency_threshold");
                return (value4 == null || (intOrNull4 = StringsKt.toIntOrNull(value4)) == null) ? Integer.parseInt("1") : intOrNull4.intValue();
            } catch (Exception unused4) {
                return Integer.parseInt("1");
            }
        }
        switch (i2) {
            case 17:
                try {
                    String value5 = iFeatureFlags.getValue("android_menu_search_tooltip_frequency_threshold");
                    return (value5 == null || (intOrNull8 = StringsKt.toIntOrNull(value5)) == null) ? Integer.parseInt("1") : intOrNull8.intValue();
                } catch (Exception unused5) {
                    return Integer.parseInt("1");
                }
            case 18:
                try {
                    String value6 = iFeatureFlags.getValue("android_final_price_tooltip_frequency_threshold");
                    return (value6 == null || (intOrNull7 = StringsKt.toIntOrNull(value6)) == null) ? Integer.parseInt(APIConstants.AUTH_OUTSIDE_PAYU) : intOrNull7.intValue();
                } catch (Exception unused6) {
                    return Integer.parseInt(APIConstants.AUTH_OUTSIDE_PAYU);
                }
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                try {
                    String value7 = iFeatureFlags.getValue("android_menu_cart_ftue_tooltip_frequency_threshold");
                    return (value7 == null || (intOrNull6 = StringsKt.toIntOrNull(value7)) == null) ? Integer.parseInt(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT) : intOrNull6.intValue();
                } catch (Exception unused7) {
                    return Integer.parseInt(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT);
                }
            default:
                try {
                    String value8 = iFeatureFlags.getValue("capped_number_of_sessions_handpicked_tooltip_v2");
                    return (value8 == null || (intOrNull5 = StringsKt.toIntOrNull(value8)) == null) ? Integer.parseInt("0") : intOrNull5.intValue();
                } catch (Exception unused8) {
                    return Integer.parseInt("0");
                }
        }
    }

    public static ToolTipType b(List list, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, String str) {
        list.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        if (in.swiggy.dls.im.componentkit.utils.f.a(sharedPreferences)) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
            int i2 = 0;
            for (Object obj : list2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                arrayList.add(new Pair((ToolTipType) obj, Integer.valueOf(i2)));
                i2 = i3;
            }
            List listS0 = CollectionsKt.s0(new androidx.camera.core.streamsharing.a(new n1(0), 11), arrayList);
            ArrayList<ToolTipType> arrayList2 = new ArrayList(kotlin.collections.b0.q(listS0, 10));
            Iterator it = listS0.iterator();
            while (it.hasNext()) {
                arrayList2.add((ToolTipType) ((Pair) it.next()).f87263a);
            }
            for (ToolTipType toolTipType : arrayList2) {
                if (f(sharedPreferences, iFeatureFlags, toolTipType, str)) {
                    return toolTipType;
                }
            }
        }
        return null;
    }

    public static void c(ToolTipType toolTipType, SharedPreferences sharedPreferences) {
        String str = toolTipType + "TOOLTIP_IMPRESSION_SESSION_KEY";
        int i2 = sharedPreferences.getInt(str, 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putInt(str, i2 + 1);
        editorEdit.apply();
    }

    public static void d(ToolTipType toolTipType, SharedPreferences sharedPreferences, String str) {
        toolTipType.getClass();
        sharedPreferences.getClass();
        if (toolTipType == ToolTipType.TOING_PRICE_COMPARISON_DISH_FIRST) {
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Boolean bool = in.swiggy.dls.im.componentkit.utils.f.f84341a;
        editorEdit.putInt(toolTipType + "TOOLTIP_LAST_IMPRESSION_SESSION_KEY", sharedPreferences.getInt("total_user_sessions_count", 0));
        editorEdit.apply();
        switch (m1.f54398a[toolTipType.ordinal()]) {
            case 15:
                if (str == null) {
                    str = "";
                }
                String str2 = toolTipType + str + "TOOLTIP_IMPRESSION_SESSION_KEY";
                int i2 = sharedPreferences.getInt(str2, 0);
                b = true;
                SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                editorEdit2.putInt(str2, i2 + 1);
                editorEdit2.apply();
                break;
            case 16:
                if (str == null) {
                    str = "";
                }
                String str3 = toolTipType + str + "TOOLTIP_IMPRESSION_SESSION_KEY";
                int i3 = sharedPreferences.getInt(str3, 0);
                b = true;
                SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
                editorEdit3.putInt(str3, i3 + 1);
                editorEdit3.apply();
                break;
            case 17:
                c(toolTipType, sharedPreferences);
                break;
            default:
                c(toolTipType, sharedPreferences);
                break;
        }
    }

    public static boolean e(ToolTipType toolTipType, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags) {
        int iA = a(toolTipType, iFeatureFlags);
        sharedPreferences.getClass();
        if (sharedPreferences.getInt(toolTipType + "TOOLTIP_IMPRESSION_SESSION_KEY", 0) < iA) {
            Boolean bool = in.swiggy.dls.im.componentkit.utils.f.f84341a;
            if (sharedPreferences.getInt("total_user_sessions_count", 0) - sharedPreferences.getInt(toolTipType + "TOOLTIP_LAST_IMPRESSION_SESSION_KEY", -1) >= 1) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:65:0x014a A[RETURN] */
    public static boolean f(SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, ToolTipType toolTipType, String str) {
        boolean zO;
        toolTipType.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        switch (m1.f54398a[toolTipType.ordinal()]) {
            case 1:
                if (a1.f54317a.b(iFeatureFlags) != null) {
                    return e(toolTipType, sharedPreferences, iFeatureFlags);
                }
                return false;
            case 2:
                Boolean bool = f54402a;
                if (bool != null) {
                    zO = bool.booleanValue();
                } else {
                    String value = iFeatureFlags.getValue("maxsaverr_tooltip_enabled_v2");
                    zO = value != null ? com.facebook.appevents.j.O(value, false) : com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false);
                    f54402a = Boolean.valueOf(zO);
                }
                if (zO) {
                    ToolTipType toolTipType2 = ToolTipType.MAXSAVERR;
                    toolTipType2.getClass();
                    int i2 = sharedPreferences.getInt(toolTipType2 + "TOOLTIP_IMPRESSION_SESSION_KEY", 0);
                    if (i2 < a(toolTipType2, iFeatureFlags)) {
                        Boolean bool2 = in.swiggy.dls.im.componentkit.utils.f.f84341a;
                        int i3 = sharedPreferences.getInt("total_user_sessions_count", 0);
                        int i4 = sharedPreferences.getInt(toolTipType2 + "TOOLTIP_LAST_IMPRESSION_SESSION_KEY", -1);
                        if (i4 == -1 || (i2 >= 3 ? i3 - i4 >= 5 : i3 - i4 >= 2)) {
                            return true;
                        }
                    }
                }
                return false;
            case 3:
                return e(toolTipType, sharedPreferences, iFeatureFlags);
            case 4:
                return e(toolTipType, sharedPreferences, iFeatureFlags);
            case 5:
                return e(toolTipType, sharedPreferences, iFeatureFlags);
            case 6:
                return e(toolTipType, sharedPreferences, iFeatureFlags);
            case 7:
                return e(toolTipType, sharedPreferences, iFeatureFlags);
            case 8:
                return e(toolTipType, sharedPreferences, iFeatureFlags);
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                return false;
            case 15:
                if (str == null) {
                    str = "";
                }
                if (sharedPreferences.getInt(toolTipType + str + "TOOLTIP_IMPRESSION_SESSION_KEY", 0) < sharedPreferences.getInt("menu_filter_tooltip_frequency_threshold_".concat(str), 0)) {
                    Boolean bool3 = in.swiggy.dls.im.componentkit.utils.f.f84341a;
                    if (sharedPreferences.getInt("total_user_sessions_count", 0) - sharedPreferences.getInt(toolTipType + "TOOLTIP_LAST_IMPRESSION_SESSION_KEY", -1) >= 1 && !b) {
                        return true;
                    }
                }
                return false;
            case 16:
                if (str == null) {
                    str = "";
                }
                if (sharedPreferences.getInt(toolTipType + str + "TOOLTIP_IMPRESSION_SESSION_KEY", 0) < sharedPreferences.getInt("srp_filter_tooltip_frequency_threshold_".concat(str), 0)) {
                    Boolean bool4 = in.swiggy.dls.im.componentkit.utils.f.f84341a;
                    if (sharedPreferences.getInt("total_user_sessions_count", 0) - sharedPreferences.getInt(toolTipType + "TOOLTIP_LAST_IMPRESSION_SESSION_KEY", -1) >= 1 && !b) {
                        return true;
                    }
                }
                return false;
            case 17:
                return e(toolTipType, sharedPreferences, iFeatureFlags);
            case 18:
                return e(toolTipType, sharedPreferences, iFeatureFlags);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return e(toolTipType, sharedPreferences, iFeatureFlags);
            default:
                androidx.work.impl.model.p.j();
                return false;
        }
    }
}
