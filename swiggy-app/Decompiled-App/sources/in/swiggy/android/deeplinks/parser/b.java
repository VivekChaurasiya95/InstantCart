package in.swiggy.android.deeplinks.parser;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.text.StringsKt;
import kotlin.text.b0;
import kotlin.text.x;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f41440a = a0.j(new a("-dishes", "dishes"), new a("-category", "restaurantCategory"), new a("-ambience", "ambienceTag"), new a("-brand", "brandName"), new a("-collection", "tag"), new a("-restaurants", "allCuisines"));

    public static Map a(String str) {
        String strT;
        Object next;
        Pair pair;
        List<String> listPathSegments;
        if (StringsKt.T(str)) {
            return p0.c();
        }
        int i2 = 0;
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
                int i3 = iQ + 2;
                if (length > i3 && str.charAt(iQ + 1) == '/' && str.charAt(i3) == '/') {
                    int i4 = iQ + 3;
                    int i5 = i4;
                    while (i5 < length) {
                        char cCharAt = str.charAt(i5);
                        if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                            break;
                        }
                        i5++;
                    }
                    str.substring(i4, i5);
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
        Iterator it = arrayListL.iterator();
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (x.q((String) it.next(), "dineout", true)) {
                break;
            }
            i2++;
        }
        if (i2 < 0) {
            return p0.c();
        }
        List listP = CollectionsKt.P(arrayListL, i2 + 1);
        String str2 = (String) CollectionsKt.firstOrNull(listP);
        if (str2 != null) {
            if (StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                LinkedHashMap linkedHashMapF = p0.f(new Pair(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, str2));
                for (String str3 : CollectionsKt.P(listP, 1)) {
                    if (StringsKt.T(str3)) {
                        pair = null;
                    } else {
                        Iterator it2 = f41440a.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                            a aVar = (a) next;
                            if (str3.length() > aVar.f41439a.length() && x.p(str3, aVar.f41439a, true)) {
                                break;
                            }
                        }
                        a aVar2 = (a) next;
                        pair = aVar2 == null ? new Pair(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY, str3) : new Pair(aVar2.b, b0.E(aVar2.f41439a.length(), str3));
                    }
                    if (pair != null) {
                        linkedHashMapF.put((String) pair.f87263a, (String) pair.b);
                    }
                }
                return linkedHashMapF;
            }
        }
        return p0.c();
    }
}
