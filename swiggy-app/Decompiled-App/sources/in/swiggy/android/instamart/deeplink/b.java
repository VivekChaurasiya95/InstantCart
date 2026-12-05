package in.swiggy.android.instamart.deeplink;

import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.listing.v;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    public static String a(IFeatureFlags iFeatureFlags) {
        String value;
        if (iFeatureFlags != null) {
            try {
                value = iFeatureFlags.getValue("im_cart_kill_switch");
            } catch (Exception unused) {
                return "swiggy://stores/instamart/cart";
            }
        } else {
            value = null;
        }
        if (!j.O(value, j.O("true", false))) {
            return "swiggy://stores/instamart/cart";
        }
        boolean zO = j.O(iFeatureFlags != null ? iFeatureFlags.getValue("im_cart_url_configurable_xp_enabled") : null, j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
        String value2 = iFeatureFlags != null ? iFeatureFlags.getValue("im_cart_new_deeplink") : null;
        String value3 = iFeatureFlags != null ? iFeatureFlags.getValue("im_cart_old_deeplink") : null;
        if (Boolean.valueOf(zO).equals(Boolean.TRUE)) {
            return value2 == null ? "swiggy://stores/instamart/cart" : value2;
        }
        return value3 == null ? "swiggy://stores/instamart/cart" : value3;
    }

    public static String b(String str, Map map) {
        str.getClass();
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("swiggy://externalWidget?banner_type=WEBVIEW&card_type=HALF_CARD&url=");
            sb.append(URLEncoder.encode(str, StandardCharsets.UTF_8.toString()));
            for (Map.Entry entry : map.entrySet()) {
                j.i(sb, entry.getValue(), (String) entry.getKey());
            }
        } catch (UnsupportedEncodingException e2) {
            sb.setLength(0);
            w.g("Error in processing the url : " + e2);
        } catch (IllegalCharsetNameException e3) {
            sb.setLength(0);
            w.g("Error in processing the url : " + e3);
        }
        return sb.toString();
    }

    public static String c(IFeatureFlags iFeatureFlags) {
        String strA = a(iFeatureFlags);
        String strJ0 = StringsKt.j0(strA, "swiggy://stores", strA);
        return (strJ0.equals(strA) || StringsKt.T(strJ0)) ? "/instamart/cart" : strJ0;
    }

    public static String d(Boolean bool, String str, String str2, String str3, boolean z) {
        str.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("swiggy://stores/instamart/item/");
        sb.append(str);
        if (z) {
            sb.append("?slashDeal=true");
            j.i(sb, Boolean.TRUE, "refresh_cart_after_mini_pdp");
        } else if (str2 != null || str3 != null || bool != null) {
            sb.append("?");
        }
        if (str2 != null) {
            if (z) {
                sb.append("&");
            }
            sb.append("spinId=".concat(str2));
        }
        if (str3 != null) {
            if (z || str2 != null) {
                sb.append("&");
            }
            sb.append("parentProductId=".concat(str3));
        }
        if (bool != null) {
            if (z || str2 != null || str3 != null) {
                sb.append("&");
            }
            sb.append("inStock=" + bool);
        }
        return sb.toString();
    }
}
