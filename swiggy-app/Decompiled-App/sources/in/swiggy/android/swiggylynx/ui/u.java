package in.swiggy.android.swiggylynx.ui;

import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.ICartService;

/* JADX INFO: loaded from: classes7.dex */
public final class u {
    public static void a(SwiggyLynxWebView swiggyLynxWebView, in.swiggy.android.dependencyconfig.g gVar, ICartService iCartService, IFeatureFlags iFeatureFlags, in.swiggy.android.swiggylynx.plugin.dinersCart.g gVar2, in.swiggy.android.analytics.newrelic.b bVar, androidx.camera.view.c cVar, in.swiggy.android.repositories.cart.interfaces.c cVar2, in.swiggy.android.repositories.cart.interfaces.f fVar, LynxActivity lynxActivity, String str, String str2, in.swiggy.android.foodcart.plugins.g gVar3, PackageManager packageManager, SharedPreferences sharedPreferences, int i2) {
        LynxActivity lynxActivity2 = (i2 & 512) != 0 ? null : lynxActivity;
        String str3 = (i2 & 1024) != 0 ? null : str;
        String str4 = (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str2;
        in.swiggy.android.foodcart.plugins.g gVar4 = (i2 & 4096) != 0 ? null : gVar3;
        iCartService.getClass();
        gVar2.getClass();
        cVar.getClass();
        fVar.getClass();
        String value = iFeatureFlags.getValue("enable_exposing_direct_bridge");
        String str5 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        if (value == null) {
            value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        if (!com.facebook.appevents.j.O(value, false) || swiggyLynxWebView == null) {
            return;
        }
        String value2 = iFeatureFlags.getValue("enable_exposing_do_direct_bridge");
        if (value2 != null) {
            str5 = value2;
        }
        swiggyLynxWebView.addJavascriptInterface(new in.swiggy.android.swiggylynx.utils.r(gVar, iCartService, gVar2, com.facebook.appevents.j.O(str5, false), bVar, lynxActivity2, cVar, cVar2, fVar, str3, str4, gVar4, iFeatureFlags, packageManager, sharedPreferences), "direct_bridge");
    }
}
