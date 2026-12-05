package in.swiggy.android.commons.utils;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31971a;
    public final HttpUrl b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f31973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f31974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f31975f;

    public g0(String str) {
        String strT;
        List<String> listPathSegments;
        String host;
        str.getClass();
        this.f31971a = str;
        if (kotlin.text.x.x(str, "swiggy://", false)) {
            this.f31975f = true;
            strT = kotlin.text.x.t(str, "swiggy://", "https://www.swiggy.com/", false);
        } else if (kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            this.f31975f = true;
            strT = kotlin.text.x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (kotlin.text.x.x(str, "toing://", false)) {
            this.f31975f = true;
            strT = kotlin.text.x.t(str, "toing://", "https://www.swiggy.com/", false);
        } else if (kotlin.text.x.x(str, "instamart://", false)) {
            this.f31975f = true;
            strT = kotlin.text.x.t(str, "instamart://", "https://www.swiggy.com/", false);
        } else {
            this.f31975f = false;
            strT = str;
        }
        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
        this.b = httpUrlV;
        String strSubstring = "";
        if (kotlin.text.x.x(str, "swiggy://", false) || kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(str, "instamart://", false) || kotlin.text.x.x(str, "swiggydiners://", false) || kotlin.text.x.x(str, "toing://", false)) {
            try {
                int length = str.length();
                int iQ = StringsKt.Q(str, ':', 0, 6);
                int i2 = iQ + 2;
                if (length > i2 && str.charAt(iQ + 1) == '/' && str.charAt(i2) == '/') {
                    int i3 = iQ + 3;
                    int i4 = i3;
                    while (i4 < length) {
                        char cCharAt = str.charAt(i4);
                        if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    strSubstring = str.substring(i3, i4);
                }
            } catch (Exception unused) {
            }
        } else if (httpUrlV != null && (host = httpUrlV.getHost()) != null) {
            strSubstring = host;
        }
        this.f31972c = strSubstring;
        HttpUrl httpUrl = this.b;
        if (httpUrl != null) {
            httpUrl.query();
        }
        HttpUrl httpUrl2 = this.b;
        this.f31973d = (httpUrl2 == null || (listPathSegments = httpUrl2.pathSegments()) == null) ? kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING) : new ArrayList(listPathSegments);
        HttpUrl httpUrl3 = this.b;
        this.f31974e = httpUrl3 != null ? httpUrl3.encodedPath() : null;
    }

    public final String a(String str) {
        HttpUrl httpUrl = this.b;
        if (httpUrl != null) {
            return httpUrl.queryParameter(str);
        }
        return null;
    }
}
