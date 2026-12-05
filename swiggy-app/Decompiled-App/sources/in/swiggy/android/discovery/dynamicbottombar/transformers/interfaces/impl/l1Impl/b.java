package in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.l1Impl;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.deeplinks.a f41839a;
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f41840c;

    public b(in.swiggy.android.deeplinks.a aVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, dagger.a aVar2) {
        bVar.getClass();
        aVar2.getClass();
        this.f41839a = aVar;
        this.b = bVar;
        this.f41840c = aVar2;
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.b
    public final boolean a(String str) {
        String strT;
        List<String> listPathSegments;
        String host;
        str.getClass();
        if (androidx.camera.core.c.v(this.f41839a.b(), str)) {
            return false;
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
        String strSubstring = "";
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
                    strSubstring = str.substring(i3, i4);
                }
            } catch (Exception unused) {
            }
        } else if (httpUrlV != null && (host = httpUrlV.getHost()) != null) {
            strSubstring = host;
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
        return strSubstring.equals("discovery");
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.b
    public final String b(String str, List list) {
        String strT;
        in.swiggy.android.deeplinks.a aVar;
        Object next;
        List<String> listPathSegments;
        str.getClass();
        list.getClass();
        if (a(str)) {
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
            if (httpUrlV != null) {
                httpUrlV.queryParameter("collection_id");
            }
            List list2 = list;
            ArrayList arrayList = new ArrayList(b0.q(list2, 10));
            Iterator it = list2.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                aVar = this.f41839a;
                if (!zHasNext) {
                    break;
                }
                String link = ((BottomBarInfo) it.next()).getCta().getLink();
                if (link == null) {
                    link = "";
                }
                arrayList.add(aVar.e(link));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (a(str)) {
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
            } while (!in.swiggy.android.widget.grid.meals.view.di.a.r((String) next, str, aVar.b(), this.b, this.f41840c));
            String str2 = (String) next;
            if (str2 != null) {
                return str2;
            }
        }
        return null;
    }
}
