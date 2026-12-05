package in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.deeplinks.resolver.WebLinkResolverV2;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class e implements in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WebLinkResolverV2 f41837a;
    public final in.swiggy.android.apputils.bottombar.d b;

    public e(WebLinkResolverV2 webLinkResolverV2, in.swiggy.android.apputils.bottombar.d dVar) {
        dVar.getClass();
        this.f41837a = webLinkResolverV2;
        this.b = dVar;
    }

    public static String c(String str) {
        String strT;
        List<String> listPathSegments;
        str.getClass();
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
                        }
                        i4++;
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
        String strQueryParameter = httpUrlV != null ? httpUrlV.queryParameter("webview_url") : null;
        if (strQueryParameter != null) {
            return strQueryParameter;
        }
        return null;
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.a
    public final boolean a(String str) {
        str.getClass();
        try {
            return this.f41837a.resolve(str);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.a
    public final String b(String str) {
        Object next;
        str.getClass();
        if (a(str)) {
            String strC = c(str);
            List listB = this.b.b();
            ArrayList arrayList = new ArrayList(b0.q(listB, 10));
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                String link = ((BottomBarInfo) it.next()).getCta().getLink();
                if (link == null) {
                    link = "";
                }
                arrayList.add(link);
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (a((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            Iterator it2 = arrayList2.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.e(c((String) next), strC));
            String str2 = (String) next;
            if (str2 != null) {
                return str2;
            }
        }
        return null;
    }
}
