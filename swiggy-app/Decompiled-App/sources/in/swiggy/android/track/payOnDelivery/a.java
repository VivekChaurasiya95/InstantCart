package in.swiggy.android.track.payOnDelivery;

import android.content.SharedPreferences;
import android.util.AndroidRuntimeException;
import android.webkit.CookieManager;
import com.google.android.play.core.appupdate.b;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver;
import in.swiggy.android.swiggylynx.plugin.SwiggyLynxPluginData;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.collections.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    public static final LynxData a(SharedPreferences sharedPreferences, String str, int i2, String str2, boolean z) {
        String string;
        sharedPreferences.getClass();
        str.getClass();
        String string2 = sharedPreferences.getString("web_payment_url", "");
        if (string2 == null) {
            string2 = "";
        }
        if (!b.v0(string2)) {
            string2 = "https://payments.swiggy.com";
        }
        String str3 = string2;
        Set setB = x0.b(new SwiggyLynxPluginData.PaymentLynxPluginData(null));
        LinkedHashMap linkedHashMapI = p0.i(new Pair("marketplaceId", z ? APIConstants.AUTH_OUTSIDE_PAYU : "1"), new Pair(SubscriptionPurchaseResolver.QUERY_PARAM_BL, "pay_on_delivery"), new Pair("marketplaceCategory", z ? OrderInfo.JOB_TYPE_INSTAMART : "FOOD"), new Pair("x-web-checkout-flow", "payment"), new Pair("isux4", "true"), new Pair("orderid", str), new Pair("transactionid", str2), new Pair("cartkey", ""));
        if (x.x(str3, "https://payments-staging.swiggy.com", false) && (string = sharedPreferences.getString("payment-secret-key", "22ZsWnFBjrQc2vu6eqQE")) != null && !StringsKt.T(string)) {
            linkedHashMapI.put("payment-secret-key", string);
        }
        LynxData lynxData = new LynxData(str3, false, i2, linkedHashMapI, setB, null, false, null, 226, null);
        if (Intrinsics.e(sharedPreferences.getString("cookies_remove_web_payment", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "true")) {
            try {
                CookieManager cookieManager = CookieManager.getInstance();
                String cookie = cookieManager.getCookie(str3);
                if (cookie != null) {
                    for (String str4 : (String[]) new Regex(";").i(cookie).toArray(new String[0])) {
                        String[] strArr = (String[]) new Regex("=").i(str4).toArray(new String[0]);
                        if (Intrinsics.e(StringsKt.u0(strArr[0]).toString(), "x-web-checkout-flow")) {
                            cookieManager.setCookie(str3, strArr[0] + "=;");
                            return lynxData;
                        }
                    }
                }
            } catch (AndroidRuntimeException e2) {
                w.l("AutoPayHelper", e2);
            }
        }
        return lynxData;
    }
}
