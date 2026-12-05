package in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl;

import androidx.transition.h;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.a0;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class a implements in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41826a;
    public final in.swiggy.android.apputils.bottombar.d b;

    public a(in.swiggy.android.apputils.bottombar.d dVar, int i2) {
        this.f41826a = i2;
        switch (i2) {
            case 2:
                dVar.getClass();
                this.b = dVar;
                break;
            case 3:
                dVar.getClass();
                this.b = dVar;
                break;
            case 4:
                dVar.getClass();
                this.b = dVar;
                break;
            default:
                dVar.getClass();
                this.b = dVar;
                break;
        }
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
        String strQueryParameter = httpUrlV != null ? httpUrlV.queryParameter("collection_id") : null;
        return strQueryParameter == null ? "" : strQueryParameter;
    }

    public static String d(String str) {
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
        String strQueryParameter = httpUrlV != null ? httpUrlV.queryParameter("id") : null;
        return strQueryParameter == null ? "" : strQueryParameter;
    }

    @Override // in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.a
    public final boolean a(String str) {
        String strT;
        List<String> listPathSegments;
        String host;
        String strT2;
        List<String> listPathSegments2;
        String host2;
        int i2 = this.f41826a;
        String strSubstring = "";
        str.getClass();
        switch (i2) {
            case 0:
                try {
                    if (x.x(str, "swiggy://", false)) {
                        strT = x.t(str, "swiggy://", "https://www.swiggy.com/", false);
                    } else if (x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                        strT = x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                    } else if (x.x(str, "toing://", false)) {
                        strT = x.t(str, "toing://", "https://www.swiggy.com/", false);
                    } else {
                        strT = x.x(str, "instamart://", false) ? x.t(str, "instamart://", "https://www.swiggy.com/", false) : str;
                    }
                    HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.u0(strT).toString());
                    if (x.x(str, "swiggy://", false) || x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str, "instamart://", false) || x.x(str, "swiggydiners://", false) || x.x(str, "toing://", false)) {
                        try {
                            int length = str.length();
                            int iQ = StringsKt.Q(str, ':', 0, 6);
                            int i3 = iQ + 2;
                            if (length > i3 && str.charAt(iQ + 1) == '/' && str.charAt(i3) == '/') {
                                int i4 = iQ + 3;
                                for (int i5 = i4; i5 < length; i5++) {
                                    char cCharAt = str.charAt(i5);
                                    if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                        strSubstring = str.substring(i4, i5);
                                    }
                                    break;
                                }
                                strSubstring = str.substring(i4, i5);
                            }
                            break;
                        } catch (Exception unused) {
                        }
                    } else if (httpUrl != null && (host = httpUrl.getHost()) != null) {
                        strSubstring = host;
                    }
                    if (httpUrl != null) {
                        httpUrl.query();
                    }
                    if (httpUrl == null || (listPathSegments = httpUrl.pathSegments()) == null) {
                        a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                    } else {
                        new ArrayList(listPathSegments);
                    }
                    if (httpUrl != null) {
                        httpUrl.encodedPath();
                    }
                    String strC = c(str);
                    if (!com.bumptech.glide.d.a0(strSubstring) && strSubstring.equals("collectionV2") && h.N(strC)) {
                        return true;
                    }
                } catch (Exception unused2) {
                }
                return false;
            case 1:
                return StringsKt.K(str, "swiggydiners://events_home", false);
            case 2:
                return StringsKt.K(str, "swiggy://home", false);
            case 3:
                try {
                    if (x.x(str, "swiggy://", false)) {
                        strT2 = x.t(str, "swiggy://", "https://www.swiggy.com/", false);
                    } else if (x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                        strT2 = x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                    } else if (x.x(str, "toing://", false)) {
                        strT2 = x.t(str, "toing://", "https://www.swiggy.com/", false);
                    } else {
                        strT2 = x.x(str, "instamart://", false) ? x.t(str, "instamart://", "https://www.swiggy.com/", false) : str;
                    }
                    HttpUrl httpUrl2 = HttpUrl.INSTANCE.parse(StringsKt.u0(strT2).toString());
                    if (x.x(str, "swiggy://", false) || x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str, "instamart://", false) || x.x(str, "swiggydiners://", false) || x.x(str, "toing://", false)) {
                        try {
                            int length2 = str.length();
                            int iQ2 = StringsKt.Q(str, ':', 0, 6);
                            int i6 = iQ2 + 2;
                            if (length2 > i6 && str.charAt(iQ2 + 1) == '/' && str.charAt(i6) == '/') {
                                int i7 = iQ2 + 3;
                                for (int i8 = i7; i8 < length2; i8++) {
                                    char cCharAt2 = str.charAt(i8);
                                    if (cCharAt2 == '#' || cCharAt2 == '/' || cCharAt2 == '?' || cCharAt2 == '\\') {
                                        strSubstring = str.substring(i7, i8);
                                    }
                                    break;
                                }
                                strSubstring = str.substring(i7, i8);
                            }
                            break;
                        } catch (Exception unused3) {
                        }
                    } else if (httpUrl2 != null && (host2 = httpUrl2.getHost()) != null) {
                        strSubstring = host2;
                    }
                    if (httpUrl2 != null) {
                        httpUrl2.query();
                    }
                    if (httpUrl2 == null || (listPathSegments2 = httpUrl2.pathSegments()) == null) {
                        a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                    } else {
                        new ArrayList(listPathSegments2);
                    }
                    if (httpUrl2 != null) {
                        httpUrl2.encodedPath();
                    }
                    String strQueryParameter = httpUrl2 != null ? httpUrl2.queryParameter("id") : null;
                    if (!StringsKt.T(strSubstring) && strSubstring.equals("fusion-landing") && h.N(strQueryParameter)) {
                        return true;
                    }
                } catch (Exception unused4) {
                }
                return false;
            default:
                return com.facebook.appevents.cloudbridge.c.C(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:83:0x014d  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v5 java.lang.Object, still in use, count: 2, list:
          (r7v5 java.lang.Object) from 0x01cd: PHI (r7 I:??) = (r7v2 java.lang.Object), (r7v5 java.lang.Object) binds: [B:107:0x01cc, B:143:0x01cd] A[DONT_GENERATE, DONT_INLINE]
          (r7v5 java.lang.Object) from 0x01bf: CHECK_CAST (java.lang.String) (r7v5 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.a
    public final java.lang.String b(java.lang.String r7) {
        /*
            Method dump skipped, instruction units count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.a.b(java.lang.String):java.lang.String");
    }

    public a(in.swiggy.android.apputils.bottombar.d dVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar) {
        this.f41826a = 1;
        dVar.getClass();
        bVar.getClass();
        this.b = dVar;
    }
}
