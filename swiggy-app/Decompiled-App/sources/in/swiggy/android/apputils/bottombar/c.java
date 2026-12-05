package in.swiggy.android.apputils.bottombar;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static boolean a(String str) {
        String strT;
        List<String> listPathSegments;
        if (str == null) {
            return false;
        }
        String strD = d(str);
        strD.getClass();
        if (x.x(strD, "swiggy://", false)) {
            strT = x.t(strD, "swiggy://", "https://www.swiggy.com/", false);
        } else if (x.x(strD, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT = x.t(strD, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (x.x(strD, "toing://", false)) {
            strT = x.t(strD, "toing://", "https://www.swiggy.com/", false);
        } else {
            strT = x.x(strD, "instamart://", false) ? x.t(strD, "instamart://", "https://www.swiggy.com/", false) : strD;
        }
        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
        if (x.x(strD, "swiggy://", false) || x.x(strD, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(strD, "instamart://", false) || x.x(strD, "swiggydiners://", false) || x.x(strD, "toing://", false)) {
            try {
                int length = strD.length();
                int iQ = StringsKt.Q(strD, ':', 0, 6);
                int i2 = iQ + 2;
                if (length > i2 && strD.charAt(iQ + 1) == '/' && strD.charAt(i2) == '/') {
                    int i3 = iQ + 3;
                    int i4 = i3;
                    while (i4 < length) {
                        char cCharAt = strD.charAt(i4);
                        if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                            break;
                        }
                        i4++;
                    }
                    strD.substring(i3, i4);
                }
            } catch (Exception unused) {
            }
        } else if (httpUrlV != null) {
            httpUrlV.getHost();
        }
        if (httpUrlV != null) {
            httpUrlV.query();
        }
        ArrayList arrayListL = (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) ? a0.l(RemoteSettings.FORWARD_SLASH_STRING) : new ArrayList(listPathSegments);
        if (httpUrlV != null) {
            httpUrlV.encodedPath();
        }
        String str2 = (String) CollectionsKt.W(1, arrayListL);
        return Intrinsics.e(str2 != null ? StringsKt.Z(StringsKt.X(str2, RemoteSettings.FORWARD_SLASH_STRING), RemoteSettings.FORWARD_SLASH_STRING) : null, "go") || StringsKt.K(str, "order-anything", true) || StringsKt.K(str, "genie/onboarding", true);
    }

    public static boolean b(String str) {
        String strD;
        if (str == null || (strD = d(str)) == null) {
            return false;
        }
        return StringsKt.K(strD, "instamart", true);
    }

    public static boolean c(String str, String str2) {
        String strD;
        if (str == null || (strD = d(str)) == null) {
            return false;
        }
        return StringsKt.K(strD, str2, true);
    }

    public static String d(String str) {
        return (String) StringsKt__StringsKt.split$default(str, new String[]{"?"}, false, 0, 6, null).get(0);
    }
}
