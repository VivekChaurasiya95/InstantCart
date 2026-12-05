package in.swiggy.android.discovery.tabs;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.accounts.fragmentservices.impl.e;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.feature.collection.CollectionViewPagerFragment;
import in.swiggy.android.feature.collection.s0;
import in.swiggy.android.mndutils.model.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.x;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f42612a;
    public final in.swiggy.android.discovery.tabs.mapper.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f42613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f42614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f42615e;

    public a(e eVar, in.swiggy.android.discovery.tabs.mapper.b bVar, in.swiggy.android.discovery.tabs.mapper.c cVar, in.swiggy.android.discovery.tabs.mapper.a aVar, c cVar2) {
        cVar2.getClass();
        this.f42612a = eVar;
        this.b = bVar;
        this.f42613c = cVar2;
        this.f42614d = x.U(new in.swiggy.android.discovery.tabs.mapper.interfaces.a[]{bVar, cVar, aVar});
        this.f42615e = new LinkedHashMap();
    }

    public final boolean a(String str) {
        String strT;
        List<String> listPathSegments;
        String host;
        in.swiggy.android.instamart.deeplink.a aVar = this.b.f42618a;
        aVar.getClass();
        String strG = aVar.g(str);
        if (!aVar.d(str)) {
            return false;
        }
        strG.getClass();
        if (kotlin.text.x.x(strG, "swiggy://", false)) {
            strT = kotlin.text.x.t(strG, "swiggy://", "https://www.swiggy.com/", false);
        } else if (kotlin.text.x.x(strG, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT = kotlin.text.x.t(strG, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (kotlin.text.x.x(strG, "toing://", false)) {
            strT = kotlin.text.x.t(strG, "toing://", "https://www.swiggy.com/", false);
        } else {
            strT = kotlin.text.x.x(strG, "instamart://", false) ? kotlin.text.x.t(strG, "instamart://", "https://www.swiggy.com/", false) : strG;
        }
        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
        String strSubstring = "";
        if (kotlin.text.x.x(strG, "swiggy://", false) || kotlin.text.x.x(strG, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(strG, "instamart://", false) || kotlin.text.x.x(strG, "swiggydiners://", false) || kotlin.text.x.x(strG, "toing://", false)) {
            try {
                int length = strG.length();
                int iQ = StringsKt.Q(strG, ':', 0, 6);
                int i2 = iQ + 2;
                if (length > i2 && strG.charAt(iQ + 1) == '/' && strG.charAt(i2) == '/') {
                    int i3 = iQ + 3;
                    int i4 = i3;
                    while (i4 < length) {
                        char cCharAt = strG.charAt(i4);
                        if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                            break;
                        }
                        i4++;
                    }
                    strSubstring = strG.substring(i3, i4);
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

    public final int b(String str) {
        Integer num;
        if (str.length() == 0) {
            return -1;
        }
        ArrayList arrayList = ((s0) ((CollectionViewPagerFragment) this.f42613c).u1()).S3().T3().f57220a;
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((k) it.next()).b);
        }
        LinkedHashMap linkedHashMap = this.f42615e;
        linkedHashMap.clear();
        Iterator it2 = arrayList2.iterator();
        int i2 = 0;
        while (true) {
            boolean zHasNext = it2.hasNext();
            e eVar = this.f42612a;
            if (!zHasNext) {
                String strF = eVar.F(str);
                if (strF == null || (num = (Integer) linkedHashMap.get(strF)) == null) {
                    return -1;
                }
                return num.intValue();
            }
            Object next = it2.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            String strF2 = eVar.F((String) next);
            if (strF2 != null) {
                linkedHashMap.put(strF2, Integer.valueOf(i2));
            }
            i2 = i3;
        }
    }
}
