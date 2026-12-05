package utils;

import android.net.Uri;
import com.bumptech.glide.d;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.sec.c;
import org.bouncycastle.asn1.x9.e;
import org.bouncycastle.asn1.x9.h;
import org.bouncycastle.asn1.x9.i;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static h a(k kVar) {
        i iVar = (i) e.b.get(kVar);
        h parameters = iVar != null ? iVar.getParameters() : null;
        if (parameters == null) {
            parameters = c.e(kVar);
        }
        if (parameters == null) {
            i iVar2 = (i) org.bouncycastle.asn1.teletrust.a.b.get(kVar);
            parameters = iVar2 != null ? iVar2.getParameters() : null;
        }
        if (parameters == null) {
            i iVar3 = (i) org.bouncycastle.asn1.anssi.b.f89261a.get(kVar);
            parameters = iVar3 == null ? null : iVar3.getParameters();
        }
        if (parameters == null) {
            parameters = org.bouncycastle.asn1.cryptopro.b.a(kVar);
        }
        if (parameters != null) {
            return parameters;
        }
        i iVar4 = (i) org.bouncycastle.asn1.gm.a.f89307a.get(kVar);
        if (iVar4 == null) {
            return null;
        }
        return iVar4.getParameters();
    }

    public static final boolean b(String str) {
        String strT;
        List<String> listPathSegments;
        String host;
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
        return !d.a0(strSubstring) && strSubstring.equals("externalWidget");
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:72:0x011b  */
    public static final boolean c(String str) {
        String strT;
        boolean z;
        boolean z2;
        String queryParameter;
        List<String> listPathSegments;
        String host;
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
        Uri uri = Uri.parse(str);
        if (d.a0(strSubstring) || !strSubstring.equals("entity")) {
            z = false;
        } else {
            List<String> pathSegments = uri.getPathSegments();
            pathSegments.getClass();
            if (Intrinsics.e(CollectionsKt.W(0, pathSegments), "VOUCHER")) {
                z = true;
            } else {
                z = false;
            }
        }
        if (d.a0(strSubstring) || !strSubstring.equals("entity")) {
            z2 = false;
        } else {
            List<String> pathSegments2 = uri.getPathSegments();
            pathSegments2.getClass();
            if (Intrinsics.e(CollectionsKt.W(0, pathSegments2), "DINECASH_DEAL_DETAIL")) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        return z || (!d.a0(strSubstring) && strSubstring.equals("sku") && (queryParameter = uri.getQueryParameter("openHalfCard")) != null && Boolean.parseBoolean(queryParameter)) || z2;
    }

    public static final Pair d(String str) {
        str.getClass();
        Uri uri = Uri.parse(str);
        String host = uri.getHost();
        if (host != null) {
            int iHashCode = host.hashCode();
            if (iHashCode != -1298275357) {
                if (iHashCode == 113949 && host.equals("sku")) {
                    List<String> pathSegments = uri.getPathSegments();
                    pathSegments.getClass();
                    return new Pair((String) CollectionsKt.firstOrNull(pathSegments), uri.getQueryParameter("brandId"));
                }
            } else if (host.equals("entity")) {
                List<String> pathSegments2 = uri.getPathSegments();
                pathSegments2.getClass();
                return Intrinsics.e(CollectionsKt.W(0, pathSegments2), "DINECASH_DEAL_DETAIL") ? new Pair((String) CollectionsKt.W(1, pathSegments2), "DINECASH_DEAL_DETAIL") : new Pair((String) CollectionsKt.W(1, pathSegments2), uri.getQueryParameter("brandId"));
            }
        }
        return new Pair(null, null);
    }
}
