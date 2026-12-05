package in.swiggy.android.track.v4.deeplink.impl;

import com.google.common.collect.ImmutableSet;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes7.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f66802a;
    public final in.swiggy.android.deeplink.interfaces.b b;

    public h(ImmutableSet immutableSet, in.swiggy.android.deeplink.interfaces.b bVar) {
        immutableSet.getClass();
        bVar.getClass();
        this.f66802a = immutableSet;
        this.b = bVar;
    }

    public final boolean a(String str) {
        String strT;
        List<String> listPathSegments;
        String host;
        str.getClass();
        String strE = ((in.swiggy.android.deeplinks.a) this.b).e(str);
        strE.getClass();
        if (x.x(strE, "swiggy://", false)) {
            strT = x.t(strE, "swiggy://", "https://www.swiggy.com/", false);
        } else if (x.x(strE, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT = x.t(strE, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (x.x(strE, "toing://", false)) {
            strT = x.t(strE, "toing://", "https://www.swiggy.com/", false);
        } else {
            strT = x.x(strE, "instamart://", false) ? x.t(strE, "instamart://", "https://www.swiggy.com/", false) : strE;
        }
        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
        String strSubstring = "";
        if (x.x(strE, "swiggy://", false) || x.x(strE, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(strE, "instamart://", false) || x.x(strE, "swiggydiners://", false) || x.x(strE, "toing://", false)) {
            try {
                int length = strE.length();
                int iQ = StringsKt.Q(strE, ':', 0, 6);
                int i2 = iQ + 2;
                if (length > i2 && strE.charAt(iQ + 1) == '/' && strE.charAt(i2) == '/') {
                    int i3 = iQ + 3;
                    int i4 = i3;
                    while (i4 < length) {
                        char cCharAt = strE.charAt(i4);
                        if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                            break;
                        }
                        i4++;
                    }
                    strSubstring = strE.substring(i3, i4);
                }
            } catch (Exception unused) {
            }
        } else if (httpUrlV != null && (host = httpUrlV.getHost()) != null) {
            strSubstring = host;
        }
        if (httpUrlV != null) {
            httpUrlV.query();
        }
        ArrayList arrayListL = (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) ? a0.l(RemoteSettings.FORWARD_SLASH_STRING) : new ArrayList(listPathSegments);
        if (httpUrlV != null) {
            httpUrlV.encodedPath();
        }
        return Intrinsics.e(CollectionsKt.W(0, arrayListL), "push_notification_permission") || (strSubstring.length() > 0 && strSubstring.equals("track-internal") && arrayListL.size() >= 1 && Intrinsics.e(arrayListL.get(0), "track-internal"));
    }
}
