package in.swiggy.android.feature.bottombar;

import android.content.pm.PackageManager;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.bottombar.j;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarType;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47767a = 0;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f47768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f47769d;

    public /* synthetic */ e(j jVar, f fVar, int i2) {
        this.f47769d = jVar;
        this.b = fVar;
        this.f47768c = i2;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01e2 A[Catch: Exception -> 0x020f, TryCatch #0 {Exception -> 0x020f, blocks: (B:110:0x01d2, B:112:0x01e2, B:114:0x01ec, B:116:0x01f2, B:118:0x01f7, B:125:0x0209, B:126:0x020c), top: B:178:0x01d2 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x01f7 A[Catch: Exception -> 0x020f, TryCatch #0 {Exception -> 0x020f, blocks: (B:110:0x01d2, B:112:0x01e2, B:114:0x01ec, B:116:0x01f2, B:118:0x01f7, B:125:0x0209, B:126:0x020c), top: B:178:0x01d2 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x0211 A[Catch: NameNotFoundException -> 0x0239, TRY_ENTER, TryCatch #1 {NameNotFoundException -> 0x0239, blocks: (B:94:0x019d, B:108:0x01cd, B:128:0x0211, B:130:0x0216, B:132:0x021c, B:135:0x022d, B:138:0x0234, B:143:0x0240, B:133:0x0224), top: B:180:0x019d }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0224 A[Catch: NameNotFoundException -> 0x0239, TryCatch #1 {NameNotFoundException -> 0x0239, blocks: (B:94:0x019d, B:108:0x01cd, B:128:0x0211, B:130:0x0216, B:132:0x021c, B:135:0x022d, B:138:0x0234, B:143:0x0240, B:133:0x0224), top: B:180:0x019d }] */
    /* JADX WARN: Code duplicated, block: B:135:0x022d A[Catch: NameNotFoundException -> 0x0239, TryCatch #1 {NameNotFoundException -> 0x0239, blocks: (B:94:0x019d, B:108:0x01cd, B:128:0x0211, B:130:0x0216, B:132:0x021c, B:135:0x022d, B:138:0x0234, B:143:0x0240, B:133:0x0224), top: B:180:0x019d }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0234 A[Catch: NameNotFoundException -> 0x0239, TryCatch #1 {NameNotFoundException -> 0x0239, blocks: (B:94:0x019d, B:108:0x01cd, B:128:0x0211, B:130:0x0216, B:132:0x021c, B:135:0x022d, B:138:0x0234, B:143:0x0240, B:133:0x0224), top: B:180:0x019d }] */
    /* JADX WARN: Code duplicated, block: B:140:0x023b  */
    /* JADX WARN: Code duplicated, block: B:142:0x023e  */
    /* JADX WARN: Code duplicated, block: B:150:0x025f  */
    /* JADX WARN: Code duplicated, block: B:151:0x0262  */
    /* JADX WARN: Code duplicated, block: B:154:0x0267  */
    /* JADX WARN: Code duplicated, block: B:156:0x026b  */
    /* JADX WARN: Code duplicated, block: B:157:0x026e  */
    /* JADX WARN: Code duplicated, block: B:178:0x01d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x00ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x020c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e0 A[Catch: Exception -> 0x00c7, TryCatch #3 {Exception -> 0x00c7, blocks: (B:44:0x00d8, B:46:0x00e0, B:48:0x00ea, B:50:0x00f0, B:52:0x00f5, B:60:0x010b, B:61:0x0112), top: B:184:0x00d8 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0117  */
    /* JADX WARN: Code duplicated, block: B:66:0x011c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0131  */
    /* JADX WARN: Code duplicated, block: B:74:0x013a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0176 A[Catch: NameNotFoundException -> 0x0253, TryCatch #2 {NameNotFoundException -> 0x0253, blocks: (B:80:0x0170, B:82:0x0176, B:96:0x01ac, B:98:0x01b2, B:100:0x01b8, B:102:0x01be, B:104:0x01c4, B:145:0x024d, B:83:0x017b, B:85:0x0181, B:86:0x0186, B:88:0x018c, B:89:0x0191, B:91:0x0197), top: B:182:0x0170 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x017b A[Catch: NameNotFoundException -> 0x0253, TryCatch #2 {NameNotFoundException -> 0x0253, blocks: (B:80:0x0170, B:82:0x0176, B:96:0x01ac, B:98:0x01b2, B:100:0x01b8, B:102:0x01be, B:104:0x01c4, B:145:0x024d, B:83:0x017b, B:85:0x0181, B:86:0x0186, B:88:0x018c, B:89:0x0191, B:91:0x0197), top: B:182:0x0170 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0181 A[Catch: NameNotFoundException -> 0x0253, TryCatch #2 {NameNotFoundException -> 0x0253, blocks: (B:80:0x0170, B:82:0x0176, B:96:0x01ac, B:98:0x01b2, B:100:0x01b8, B:102:0x01be, B:104:0x01c4, B:145:0x024d, B:83:0x017b, B:85:0x0181, B:86:0x0186, B:88:0x018c, B:89:0x0191, B:91:0x0197), top: B:182:0x0170 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0186 A[Catch: NameNotFoundException -> 0x0253, TryCatch #2 {NameNotFoundException -> 0x0253, blocks: (B:80:0x0170, B:82:0x0176, B:96:0x01ac, B:98:0x01b2, B:100:0x01b8, B:102:0x01be, B:104:0x01c4, B:145:0x024d, B:83:0x017b, B:85:0x0181, B:86:0x0186, B:88:0x018c, B:89:0x0191, B:91:0x0197), top: B:182:0x0170 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x018c A[Catch: NameNotFoundException -> 0x0253, TryCatch #2 {NameNotFoundException -> 0x0253, blocks: (B:80:0x0170, B:82:0x0176, B:96:0x01ac, B:98:0x01b2, B:100:0x01b8, B:102:0x01be, B:104:0x01c4, B:145:0x024d, B:83:0x017b, B:85:0x0181, B:86:0x0186, B:88:0x018c, B:89:0x0191, B:91:0x0197), top: B:182:0x0170 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0191 A[Catch: NameNotFoundException -> 0x0253, TryCatch #2 {NameNotFoundException -> 0x0253, blocks: (B:80:0x0170, B:82:0x0176, B:96:0x01ac, B:98:0x01b2, B:100:0x01b8, B:102:0x01be, B:104:0x01c4, B:145:0x024d, B:83:0x017b, B:85:0x0181, B:86:0x0186, B:88:0x018c, B:89:0x0191, B:91:0x0197), top: B:182:0x0170 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0197 A[Catch: NameNotFoundException -> 0x0253, TRY_LEAVE, TryCatch #2 {NameNotFoundException -> 0x0253, blocks: (B:80:0x0170, B:82:0x0176, B:96:0x01ac, B:98:0x01b2, B:100:0x01b8, B:102:0x01be, B:104:0x01c4, B:145:0x024d, B:83:0x017b, B:85:0x0181, B:86:0x0186, B:88:0x018c, B:89:0x0191, B:91:0x0197), top: B:182:0x0170 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x019c  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String strT;
        HttpUrl httpUrlV;
        int length;
        j jVar;
        HttpUrl httpUrl;
        j jVar2;
        int i2;
        String strSubstring;
        String host;
        HashMap map;
        BottomBarType bottomBarType;
        String str;
        String str2;
        boolean z;
        boolean z2;
        String strT2;
        HttpUrl httpUrl2;
        int length2;
        int iQ;
        int i3;
        int i4;
        char cCharAt;
        String strQueryParameter;
        List<String> listPathSegments;
        List<String> listPathSegments2;
        CTA cta;
        int i5 = this.f47767a;
        j jVar3 = this.f47769d;
        int i6 = this.f47768c;
        f fVar = this.b;
        switch (i5) {
            case 0:
                j jVar4 = (j) obj;
                j jVar5 = (j) obj2;
                jVar4.getClass();
                jVar5.getClass();
                HashMap map2 = new HashMap();
                map2.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) ((in.swiggy.android.apputils.bottombar.d) fVar.b().get()).f30292a.get())).j().f());
                if ((jVar3 != null ? jVar3.s : null) == BottomBarType.TYPE_FULL_IMAGE) {
                    String str3 = jVar3.f30806d;
                    map2.put("asset_id", str3 == null ? "" : str3);
                }
                in.swiggy.android.analytics.gtm.c cVarS = ((in.swiggy.android.analytics.interfaces.a) fVar.g().get()).s(jVar5.f30804a, "impression-bottom-bar", "L0", i6 + 1, jVar4.f30804a, map2);
                cVarS.getClass();
                ((in.swiggy.android.analytics.interfaces.a) fVar.g().get()).a(cVarS);
                break;
            default:
                j jVar6 = (j) obj;
                j jVar7 = (j) obj2;
                jVar6.getClass();
                jVar7.getClass();
                BottomBarInfo bottomBarInfo = (BottomBarInfo) CollectionsKt.W(i6, ((in.swiggy.android.apputils.bottombar.d) fVar.b().get()).b());
                String strValueOf = String.valueOf((bottomBarInfo == null || (cta = bottomBarInfo.getCta()) == null) ? null : cta.getLink());
                if (x.x(strValueOf, "swiggy://", false)) {
                    strT = x.t(strValueOf, "swiggy://", "https://www.swiggy.com/", false);
                } else if (x.x(strValueOf, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                    strT = x.t(strValueOf, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                } else if (!x.x(strValueOf, "toing://", false)) {
                    if (x.x(strValueOf, "instamart://", false)) {
                        strT = x.t(strValueOf, "instamart://", "https://www.swiggy.com/", false);
                    } else {
                        strT = strValueOf;
                    }
                    httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
                    if (!x.x(strValueOf, "swiggy://", false) || x.x(strValueOf, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(strValueOf, "instamart://", false) || x.x(strValueOf, "swiggydiners://", false) || x.x(strValueOf, "toing://", false)) {
                        try {
                            length = strValueOf.length();
                            jVar = jVar6;
                            httpUrl = httpUrlV;
                            jVar2 = jVar7;
                            try {
                                int iQ2 = StringsKt.Q(strValueOf, ':', 0, 6);
                                i2 = iQ2 + 2;
                                if (length <= i2 && strValueOf.charAt(iQ2 + 1) == '/' && strValueOf.charAt(i2) == '/') {
                                    int i7 = iQ2 + 3;
                                    int i8 = i7;
                                    while (i8 < length) {
                                        char cCharAt2 = strValueOf.charAt(i8);
                                        int i9 = length;
                                        if (cCharAt2 == '#' || cCharAt2 == '/' || cCharAt2 == '?' || cCharAt2 == '\\') {
                                            strSubstring = strValueOf.substring(i7, i8);
                                        } else {
                                            i8++;
                                            length = i9;
                                        }
                                        break;
                                    }
                                    strSubstring = strValueOf.substring(i7, i8);
                                } else {
                                    strSubstring = "";
                                }
                                host = strSubstring;
                            } catch (Exception unused) {
                                host = "";
                            }
                        } catch (Exception unused2) {
                            jVar = jVar6;
                            httpUrl = httpUrlV;
                            jVar2 = jVar7;
                        }
                        break;
                    } else if (httpUrlV == null || (host = httpUrlV.getHost()) == null) {
                        jVar = jVar6;
                        httpUrl = httpUrlV;
                        jVar2 = jVar7;
                        host = "";
                    } else {
                        jVar = jVar6;
                        httpUrl = httpUrlV;
                        jVar2 = jVar7;
                    }
                    if (httpUrl != null) {
                        httpUrl.query();
                    }
                    if (httpUrl != null || (listPathSegments2 = httpUrl.pathSegments()) == null) {
                        a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                    } else {
                        new ArrayList(listPathSegments2);
                    }
                    if (httpUrl != null) {
                        httpUrl.encodedPath();
                    }
                    map = new HashMap();
                    map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) ((in.swiggy.android.apputils.bottombar.d) fVar.b().get()).f30292a.get())).j().f());
                    if (!com.bumptech.glide.d.a0(host) && host.equals("openExternalApp")) {
                        z = false;
                        try {
                            if (x.x(strValueOf, "swiggy://", false)) {
                                strT2 = x.t(strValueOf, "swiggy://", "https://www.swiggy.com/", false);
                            } else if (x.x(strValueOf, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                                strT2 = x.t(strValueOf, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                            } else if (x.x(strValueOf, "toing://", false)) {
                                strT2 = x.t(strValueOf, "toing://", "https://www.swiggy.com/", false);
                            } else if (x.x(strValueOf, "instamart://", false)) {
                                strT2 = x.t(strValueOf, "instamart://", "https://www.swiggy.com/", false);
                            } else {
                                strT2 = strValueOf;
                            }
                            try {
                                httpUrl2 = HttpUrl.INSTANCE.parse(StringsKt.u0(strT2).toString());
                                if (!x.x(strValueOf, "swiggy://", false) || x.x(strValueOf, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(strValueOf, "instamart://", false) || x.x(strValueOf, "swiggydiners://", false) || x.x(strValueOf, "toing://", false)) {
                                    try {
                                        length2 = strValueOf.length();
                                        iQ = StringsKt.Q(strValueOf, ':', 0, 6);
                                        i3 = iQ + 2;
                                        if (length2 > i3 && strValueOf.charAt(iQ + 1) == '/' && strValueOf.charAt(i3) == '/') {
                                            int i10 = iQ + 3;
                                            for (i4 = i10; i4 < length2; i4++) {
                                                cCharAt = strValueOf.charAt(i4);
                                                if (cCharAt != '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                                    strValueOf.substring(i10, i4);
                                                }
                                                break;
                                            }
                                            strValueOf.substring(i10, i4);
                                        }
                                        break;
                                    } catch (Exception unused3) {
                                    }
                                } else if (httpUrl2 != null) {
                                    httpUrl2.getHost();
                                }
                                if (httpUrl2 != null) {
                                    httpUrl2.query();
                                }
                                if (httpUrl2 != null || (listPathSegments = httpUrl2.pathSegments()) == null) {
                                    a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                                } else {
                                    new ArrayList(listPathSegments);
                                }
                                if (httpUrl2 != null) {
                                    httpUrl2.encodedPath();
                                }
                                if (httpUrl2 != null) {
                                    strQueryParameter = httpUrl2.queryParameter("pkg");
                                } else {
                                    strQueryParameter = null;
                                }
                                if (strQueryParameter == null) {
                                    strQueryParameter = "";
                                }
                                z = false;
                                ((in.swiggy.android.commons.utils.contextservice.b) fVar.b.D4()).E().getPackageInfo(strQueryParameter, 0);
                                z2 = true;
                            } catch (PackageManager.NameNotFoundException unused4) {
                                z = false;
                                z2 = z;
                            }
                        } catch (PackageManager.NameNotFoundException unused5) {
                        }
                        map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.IS_APP_INSTALLED, String.valueOf(z2));
                    }
                    if (jVar3 != null) {
                        bottomBarType = jVar3.s;
                    } else {
                        bottomBarType = null;
                    }
                    if (bottomBarType == BottomBarType.TYPE_FULL_IMAGE) {
                        str = jVar3.f30806d;
                        if (str == null) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        map.put("asset_id", str2);
                    }
                    in.swiggy.android.analytics.gtm.c cVarS2 = ((in.swiggy.android.analytics.interfaces.a) fVar.g().get()).s(jVar2.f30804a, "click-bottom-bar", "L0", i6 + 1, jVar.f30804a, map);
                    cVarS2.getClass();
                    ((in.swiggy.android.analytics.interfaces.a) fVar.g().get()).d(cVarS2);
                } else {
                    strT = x.t(strValueOf, "toing://", "https://www.swiggy.com/", false);
                }
                httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
                if (x.x(strValueOf, "swiggy://", false)) {
                    length = strValueOf.length();
                    jVar = jVar6;
                    httpUrl = httpUrlV;
                    jVar2 = jVar7;
                    int iQ3 = StringsKt.Q(strValueOf, ':', 0, 6);
                    i2 = iQ3 + 2;
                    if (length <= i2) {
                        strSubstring = "";
                    } else {
                        strSubstring = "";
                    }
                    host = strSubstring;
                } else {
                    length = strValueOf.length();
                    jVar = jVar6;
                    httpUrl = httpUrlV;
                    jVar2 = jVar7;
                    int iQ4 = StringsKt.Q(strValueOf, ':', 0, 6);
                    i2 = iQ4 + 2;
                    if (length <= i2) {
                        strSubstring = "";
                    } else {
                        strSubstring = "";
                    }
                    host = strSubstring;
                }
                if (httpUrl != null) {
                    httpUrl.query();
                }
                if (httpUrl != null) {
                    a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                } else {
                    a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                }
                if (httpUrl != null) {
                    httpUrl.encodedPath();
                }
                map = new HashMap();
                map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) ((in.swiggy.android.apputils.bottombar.d) fVar.b().get()).f30292a.get())).j().f());
                if (!com.bumptech.glide.d.a0(host)) {
                    z = false;
                    if (x.x(strValueOf, "swiggy://", false)) {
                        strT2 = x.t(strValueOf, "swiggy://", "https://www.swiggy.com/", false);
                    } else if (x.x(strValueOf, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                        strT2 = x.t(strValueOf, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                    } else if (x.x(strValueOf, "toing://", false)) {
                        strT2 = x.t(strValueOf, "toing://", "https://www.swiggy.com/", false);
                    } else if (x.x(strValueOf, "instamart://", false)) {
                        strT2 = x.t(strValueOf, "instamart://", "https://www.swiggy.com/", false);
                    } else {
                        strT2 = strValueOf;
                    }
                    httpUrl2 = HttpUrl.INSTANCE.parse(StringsKt.u0(strT2).toString());
                    if (x.x(strValueOf, "swiggy://", false)) {
                        length2 = strValueOf.length();
                        iQ = StringsKt.Q(strValueOf, ':', 0, 6);
                        i3 = iQ + 2;
                        if (length2 > i3) {
                            int i11 = iQ + 3;
                            while (i4 < length2) {
                                cCharAt = strValueOf.charAt(i4);
                                if (cCharAt != '#') {
                                }
                                strValueOf.substring(i11, i4);
                                break;
                            }
                            strValueOf.substring(i11, i4);
                        }
                    } else {
                        length2 = strValueOf.length();
                        iQ = StringsKt.Q(strValueOf, ':', 0, 6);
                        i3 = iQ + 2;
                        if (length2 > i3) {
                            int i12 = iQ + 3;
                            while (i4 < length2) {
                                cCharAt = strValueOf.charAt(i4);
                                if (cCharAt != '#') {
                                }
                                strValueOf.substring(i12, i4);
                                break;
                            }
                            strValueOf.substring(i12, i4);
                        }
                    }
                    if (httpUrl2 != null) {
                        httpUrl2.query();
                    }
                    if (httpUrl2 != null) {
                        a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                    } else {
                        a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                    }
                    if (httpUrl2 != null) {
                        httpUrl2.encodedPath();
                    }
                    if (httpUrl2 != null) {
                        strQueryParameter = httpUrl2.queryParameter("pkg");
                    } else {
                        strQueryParameter = null;
                    }
                    if (strQueryParameter == null) {
                        strQueryParameter = "";
                    }
                    z = false;
                    ((in.swiggy.android.commons.utils.contextservice.b) fVar.b.D4()).E().getPackageInfo(strQueryParameter, 0);
                    z2 = true;
                    map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.IS_APP_INSTALLED, String.valueOf(z2));
                }
                if (jVar3 != null) {
                    bottomBarType = jVar3.s;
                } else {
                    bottomBarType = null;
                }
                if (bottomBarType == BottomBarType.TYPE_FULL_IMAGE) {
                    str = jVar3.f30806d;
                    if (str == null) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    map.put("asset_id", str2);
                }
                in.swiggy.android.analytics.gtm.c cVarS3 = ((in.swiggy.android.analytics.interfaces.a) fVar.g().get()).s(jVar2.f30804a, "click-bottom-bar", "L0", i6 + 1, jVar.f30804a, map);
                cVarS3.getClass();
                ((in.swiggy.android.analytics.interfaces.a) fVar.g().get()).d(cVarS3);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e(f fVar, int i2, j jVar) {
        this.b = fVar;
        this.f47768c = i2;
        this.f47769d = jVar;
    }
}
