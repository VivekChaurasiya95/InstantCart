package in.swiggy.android.swiggylynx.plugin.cart.quickcheckout;

import in.swiggy.android.analytics.newrelic.b;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.text.b0;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static void a(b bVar, QuickCheckoutPayload quickCheckoutPayload, String str, String str2, int i2, long j2, Exception exc) {
        Pair pair = new Pair("status", str);
        Pair pair2 = new Pair("js_result", str2 != null ? b0.I(100, str2) : "null");
        QuickCheckoutType quickCheckoutType = quickCheckoutPayload.f65095a;
        QuickCheckoutData quickCheckoutData = quickCheckoutPayload.b;
        HashMap mapE = p0.e(pair, pair2, new Pair("bridge_type", quickCheckoutType.name()), new Pair("handler", "globalJSBridgeHandler"), new Pair("attempt_count", Integer.valueOf(i2)), new Pair("duration_ms", Long.valueOf(j2)), new Pair("has_local_cart", Boolean.valueOf(quickCheckoutData.f65091a != null)), new Pair("has_cart_response", Boolean.valueOf(quickCheckoutData.f65092c != null)));
        String str3 = quickCheckoutData.b;
        if (str3 != null) {
            mapE.put("cart_update_status", str3);
        }
        String str4 = quickCheckoutData.f65093d;
        if (str4 != null) {
            mapE.put("last_updated_timestamp", str4);
        }
        if (exc != null) {
            mapE.put("error_class", exc.getClass().getSimpleName());
            String message = exc.getMessage();
            if (message == null) {
                message = exc.getClass().getSimpleName();
            }
            mapE.put("error_message", message);
        }
        bVar.a("quick_checkout_js_bridge", mapE);
    }

    public static String b(String str) {
        String strValueOf = String.valueOf(str);
        if (strValueOf.equals(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
            return "handler_unavailable";
        }
        if (strValueOf.equalsIgnoreCase("true")) {
            return "success";
        }
        return (str == null || strValueOf.equals("null")) ? "no_result" : "unexpected_result";
    }
}
