package in.swiggy.android.commons.utils.contextservice;

import androidx.camera.camera2.internal.f2;
import androidx.compose.foundation.layout.b3;
import defpackage.e;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.imageutil.g;
import in.swiggy.android.commons.utils.w;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.text.x;

/* JADX INFO: loaded from: classes.dex */
public interface c {
    static String a(c cVar, String str, Map map) {
        BusinessLine businessLineR = ((b) cVar).r();
        b bVar = (b) cVar;
        bVar.getClass();
        businessLineR.getClass();
        return ((in.swiggy.android.utils.metadata.a) ((in.swiggy.android.commons.utils.mediametadata.a) bVar.f31951d.get())).a(bVar.A(businessLineR, str), map);
    }

    static String b(int i2, int i3, int i4, c cVar, BusinessLine businessLine, String str, boolean z, boolean z2) {
        BusinessLine businessLineR = (i4 & 32) != 0 ? ((b) cVar).r() : businessLine;
        b bVar = (b) cVar;
        bVar.getClass();
        businessLineR.getClass();
        return g.j(bVar.f31949a, str, i3, i2, z, z2, false, businessLineR, false, false, 128);
    }

    static /* synthetic */ String f(c cVar, int i2, int i3, String str, BusinessLine businessLine, Map map, int i4) {
        if ((i4 & 8) != 0) {
            businessLine = ((b) cVar).r();
        }
        return ((b) cVar).w(i2, i3, businessLine, str, map, false, false);
    }

    static String g(c cVar, int i2, int i3, String str, boolean z) {
        BusinessLine businessLineR = ((b) cVar).r();
        b bVar = (b) cVar;
        bVar.getClass();
        businessLineR.getClass();
        return g.j(bVar.f31949a, str, i3, i2, z, false, false, businessLineR, false, false, 1664);
    }

    static String h(c cVar, String str, boolean z, Map map) {
        BusinessLine businessLineR = ((b) cVar).r();
        businessLineR.getClass();
        return ((in.swiggy.android.utils.metadata.a) ((in.swiggy.android.commons.utils.mediametadata.a) ((b) cVar).f31951d.get())).a(g.f(str, z, businessLineR, 48), map);
    }

    static String i(int i2, int i3, int i4, c cVar, BusinessLine businessLine, String str, boolean z, boolean z2) {
        if ((i4 & 32) != 0) {
            businessLine = ((b) cVar).r();
        }
        BusinessLine businessLine2 = businessLine;
        ((b) cVar).getClass();
        str.getClass();
        businessLine2.getClass();
        return g.m(i2, i3, 32, businessLine2, str, z, z2, false, false);
    }

    static String j(c cVar, String str) {
        String strL;
        BusinessLine businessLineR = ((b) cVar).r();
        ((b) cVar).getClass();
        businessLineR.getClass();
        try {
            strL = g.l(businessLineR, str);
        } catch (Exception e2) {
            w.h("ImageUrlBuilder", e2.getMessage());
            strL = "";
        }
        boolean z = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84715e;
        if (!z) {
            return strL;
        }
        if (!z) {
            e.f("AssetTransformerSDK is not initialized. Call initialize() first.");
            return null;
        }
        f2 f2Var = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.b;
        f2Var.getClass();
        if (str == null) {
            str = "";
        }
        g gVar = g.f31990a;
        String strN = f2Var.N(g.y(businessLineR), str);
        w.e("ImageUrlBuilder", "appUrl: " + strL + " \n sdkUrl: " + strN);
        if (g.a(strL, strN) || g.x) {
            return strN;
        }
        w.h("ImageUrlBuilder", "getDecodedLottieUrl: URL mismatch detected\nAppUrl: " + strL + "\nSdkUrl: " + strN);
        b3 b3Var = g.t;
        if (b3Var == null) {
            return strL;
        }
        b3Var.invoke("asset_url_unequal", p0.e(new Pair("asset_sdk_url", strN), new Pair("app_url", strL)));
        return strL;
    }

    static String k(c cVar, String str, boolean z) {
        BusinessLine businessLineR = ((b) cVar).r();
        ((b) cVar).getClass();
        businessLineR.getClass();
        return g.f(str, z, businessLineR, 48);
    }

    static /* synthetic */ String l(c cVar, int i2, int i3, String str, BusinessLine businessLine, int i4) {
        if ((i4 & 8) != 0) {
            businessLine = ((b) cVar).r();
        }
        return ((b) cVar).x(i2, i3, str, businessLine, false, false);
    }

    static String m(c cVar, int i2, int i3, String str, Map map) {
        BusinessLine businessLineR = ((b) cVar).r();
        b bVar = (b) cVar;
        bVar.getClass();
        str.getClass();
        businessLineR.getClass();
        return ((in.swiggy.android.utils.metadata.a) ((in.swiggy.android.commons.utils.mediametadata.a) bVar.f31951d.get())).a(x.t(x.t(g.m(i3, i2, 416, businessLineR, str, false, false, false, false), "/swiggy/image/upload/", "/swiggy/video/upload/", false), "f_avif,", "", false), map);
    }
}
