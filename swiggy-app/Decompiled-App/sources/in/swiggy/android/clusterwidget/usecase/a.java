package in.swiggy.android.clusterwidget.usecase;

import androidx.databinding.ObservableInt;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.a0;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableInt f31291a = new ObservableInt();
    public final ObservableInt b = new ObservableInt();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableInt f31292c = new ObservableInt(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f31293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f31294e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f31295f;

    public final ObservableInt a() {
        return this.f31292c;
    }

    public final String b(boolean z) {
        String str = this.f31293d;
        if (!z) {
            return null;
        }
        this.f31293d = null;
        return str;
    }

    public final String c(boolean z) {
        String str = this.f31294e;
        if (!z) {
            return null;
        }
        this.f31294e = null;
        return str;
    }

    public final void d(String str) {
        String strT;
        List<String> listPathSegments;
        if (str == null) {
            str = "";
        }
        if (x.x(str, "swiggy://", false)) {
            strT = x.t(str, "swiggy://", "https://www.swiggy.com/", false);
        } else if (x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT = x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (x.x(str, "toing://", false)) {
            strT = x.t(str, "toing://", "https://www.swiggy.com/", false);
        } else {
            strT = x.x(str, "instamart://", false) ? x.t(str, "instamart://", "https://www.swiggy.com/", false) : str;
        }
        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
        if (x.x(str, "swiggy://", false) || x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str, "instamart://", false) || x.x(str, "swiggydiners://", false) || x.x(str, "toing://", false)) {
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
                    str.substring(i3, i4);
                }
            } catch (Exception unused) {
            }
        } else if (httpUrlV != null) {
            httpUrlV.getHost();
        }
        if (httpUrlV != null) {
            httpUrlV.query();
        }
        if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
            a0.l(RemoteSettings.FORWARD_SLASH_STRING);
        } else {
            new ArrayList(listPathSegments);
        }
        if (httpUrlV != null) {
            httpUrlV.encodedPath();
        }
        String strQueryParameter = httpUrlV != null ? httpUrlV.queryParameter("userSignalKey") : null;
        if (strQueryParameter == null) {
            strQueryParameter = "";
        }
        this.f31293d = strQueryParameter;
        String strQueryParameter2 = httpUrlV != null ? httpUrlV.queryParameter("userSignalValue") : null;
        this.f31294e = strQueryParameter2 != null ? strQueryParameter2 : "";
        this.f31295f = httpUrlV != null ? httpUrlV.queryParameter("rememberUserSignal") : null;
    }
}
