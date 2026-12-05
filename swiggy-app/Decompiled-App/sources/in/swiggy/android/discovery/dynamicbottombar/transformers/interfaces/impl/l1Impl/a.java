package in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.l1Impl;

import com.bumptech.glide.d;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.deeplinks.resolver.ReelsLinkResolver;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.a0;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41838a;

    public /* synthetic */ a(int i2) {
        this.f41838a = i2;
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

    @Override // in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.b
    public final boolean a(String str) {
        String strT;
        List<String> listPathSegments;
        String host;
        String strT2;
        List<String> listPathSegments2;
        String host2;
        int i2 = this.f41838a;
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
                    if (!d.a0(strSubstring) && strSubstring.equals("collectionV2") && !d.a0(new String[]{strC}[0])) {
                        return true;
                    }
                } catch (Exception unused2) {
                }
                return false;
            case 1:
                if (x.x(str, "swiggy://", false)) {
                    strT2 = x.t(str, "swiggy://", "https://www.swiggy.com/", false);
                } else if (x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                    strT2 = x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                } else if (x.x(str, "toing://", false)) {
                    strT2 = x.t(str, "toing://", "https://www.swiggy.com/", false);
                } else {
                    strT2 = x.x(str, "instamart://", false) ? x.t(str, "instamart://", "https://www.swiggy.com/", false) : str;
                }
                HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT2, HttpUrl.INSTANCE);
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
                } else if (httpUrlV != null && (host2 = httpUrlV.getHost()) != null) {
                    strSubstring = host2;
                }
                if (httpUrlV != null) {
                    httpUrlV.query();
                }
                if (httpUrlV == null || (listPathSegments2 = httpUrlV.pathSegments()) == null) {
                    a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                } else {
                    new ArrayList(listPathSegments2);
                }
                if (httpUrlV != null) {
                    httpUrlV.encodedPath();
                }
                return strSubstring.equals(ReelsLinkResolver.BITES);
            case 2:
                return x.x(str, "swiggydiners://", false) && StringsKt.K(str, "events_home", false);
            default:
                return com.facebook.appevents.cloudbridge.c.C(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0073  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:86:0x0174  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v5 java.lang.Object, still in use, count: 2, list:
          (r10v5 java.lang.Object) from 0x0170: PHI (r10 I:??) = (r10v2 java.lang.Object), (r10v5 java.lang.Object) binds: [B:83:0x016f, B:112:0x0170] A[DONT_GENERATE, DONT_INLINE]
          (r10v5 java.lang.Object) from 0x0162: CHECK_CAST (java.lang.String) (r10v5 java.lang.Object)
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
    @Override // in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.b
    public final java.lang.String b(java.lang.String r10, java.util.List r11) {
        /*
            Method dump skipped, instruction units count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.discovery.dynamicbottombar.transformers.interfaces.impl.l1Impl.a.b(java.lang.String, java.util.List):java.lang.String");
    }
}
