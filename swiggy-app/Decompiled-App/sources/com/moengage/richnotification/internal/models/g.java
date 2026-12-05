package com.moengage.richnotification.internal.models;

import android.content.Context;
import android.net.Uri;
import com.google.firebase.sessions.settings.RemoteSettings;
import defpackage.w;
import in.swiggy.android.commonapp_kit.utils.DinersDeeplinkUtil$getUri$$inlined$fromJson$1;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.feature.landing.croutonbanner.CartCroutonPage;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24827a;
    public final String b;

    public g(CartCroutonPage cartCroutonPage, String str) {
        this.f24827a = 2;
        cartCroutonPage.getClass();
        this.b = androidx.camera.camera2.internal.l.o(cartCroutonPage.name(), (str == null || str.length() == 0) ? "" : w.k(":", str));
    }

    public String a() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x015b  */
    public Uri b(Context context) {
        String strT;
        String str;
        List<String> listPathSegments;
        String host;
        context.getClass();
        String str2 = this.b;
        str2.getClass();
        boolean z = true;
        if (x.x(str2, "swiggy://", false)) {
            strT = x.t(str2, "swiggy://", "https://www.swiggy.com/", false);
        } else if (x.x(str2, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT = x.t(str2, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (x.x(str2, "toing://", false)) {
            strT = x.t(str2, "toing://", "https://www.swiggy.com/", false);
        } else if (x.x(str2, "instamart://", false)) {
            strT = x.t(str2, "instamart://", "https://www.swiggy.com/", false);
        } else {
            strT = str2;
            z = false;
        }
        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
        String strSubstring = "";
        if (x.x(str2, "swiggy://", false) || x.x(str2, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str2, "instamart://", false) || x.x(str2, "swiggydiners://", false) || x.x(str2, "toing://", false)) {
            try {
                int length = str2.length();
                int iQ = StringsKt.Q(str2, ':', 0, 6);
                int i2 = iQ + 2;
                if (length > i2 && str2.charAt(iQ + 1) == '/' && str2.charAt(i2) == '/') {
                    int i3 = iQ + 3;
                    int i4 = i3;
                    while (i4 < length) {
                        char cCharAt = str2.charAt(i4);
                        if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                            break;
                        }
                        i4++;
                    }
                    strSubstring = str2.substring(i3, i4);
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
        if ((Boolean.valueOf(z).equals(Boolean.TRUE) && strSubstring.equals("r_d")) || (com.facebook.appevents.j.C(Boolean.valueOf(z)) && Intrinsics.e(arrayListL.get(0), "r_d"))) {
            String strQueryParameter = httpUrlV != null ? httpUrlV.queryParameter("q") : null;
            try {
                InputStream inputStreamOpenRawResource = context.getResources().openRawResource(in.swiggy.android.commonapp_kit.e.do_swiggy_rid_mapping);
                inputStreamOpenRawResource.getClass();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8), 8192);
                try {
                    String strS = com.facebook.appevents.cloudbridge.c.S(bufferedReader);
                    bufferedReader.close();
                    Map map = (Map) in.swiggy.android.tejas.commons.utils.a.a().b(strS, new DinersDeeplinkUtil$getUri$$inlined$fromJson$1().getType());
                    if (map == null || (str = (String) map.get(strQueryParameter)) == null) {
                        str = "0";
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        com.facebook.appevents.c.j(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("DinersDeeplinkUtil", e2);
            }
        } else {
            str = "0";
        }
        if (str.equals("0")) {
            Uri uri = Uri.parse(str2);
            uri.getClass();
            return uri;
        }
        Uri uriBuild = new Uri.Builder().scheme("swiggydiners").authority("details").appendPath(str).build();
        uriBuild.getClass();
        return uriBuild;
    }

    public String toString() {
        switch (this.f24827a) {
            case 0:
                return androidx.camera.camera2.internal.l.t(new StringBuilder("HeaderStyle(appNameColor="), this.b, ')');
            default:
                return super.toString();
        }
    }

    public g(String str, int i2) {
        this.f24827a = i2;
        switch (i2) {
            case 1:
                str.getClass();
                this.b = str;
                break;
            default:
                this.b = str;
                break;
        }
    }
}
