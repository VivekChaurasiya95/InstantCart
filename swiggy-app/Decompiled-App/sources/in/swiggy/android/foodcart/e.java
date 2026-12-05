package in.swiggy.android.foodcart;

import android.content.SharedPreferences;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.swiggylynx.plugin.SwiggyLynxPluginData;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.collections.x0;
import kotlin.collections.z0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e {
    /* JADX WARN: Code duplicated, block: B:76:0x0198  */
    public static LynxData a(SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar, IFeatureFlags iFeatureFlags, f fVar, String str, boolean z, in.swiggy.android.repositories.cart.interfaces.c cVar, in.swiggy.android.repositories.cart.interfaces.f fVar2, a aVar, String str2, int i2) {
        String strB;
        String string;
        boolean z2 = (i2 & 32) != 0 ? false : z;
        in.swiggy.android.repositories.cart.interfaces.f fVar3 = (i2 & 128) != 0 ? null : fVar2;
        a aVar2 = (i2 & 256) != 0 ? new a(null, null) : aVar;
        String str3 = (i2 & 512) != 0 ? null : str2;
        sharedPreferences.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("xp_food_cart_static_html_link");
        if (value == null) {
            value = "";
        }
        if (value.length() == 0) {
            value = iFeatureFlags.getValue("web_cart_url");
            if (value == null) {
                value = "";
            }
            if (value.length() == 0) {
                value = str;
            }
        }
        String str4 = aVar2.f51122a;
        if (str4 != null) {
            value = str4;
        }
        LinkedHashSet linkedHashSetI = z0.i(z0.i(x0.b(new SwiggyLynxPluginData.CartLynxPluginData("cart")), x0.b(new SwiggyLynxPluginData.PaymentLynxPluginData(null))), x0.b(SwiggyLynxPluginData.IrctcPluginData.f64928a));
        String str5 = z2 ? "GIFTING" : "FOOD";
        String str6 = z2 ? "GIFTING" : "Regular";
        boolean z3 = fVar.f51134a;
        String str7 = fVar.f51140h;
        String str8 = fVar.f51139g;
        String str9 = fVar.f51136d;
        String str10 = fVar.f51135c;
        in.swiggy.android.repositories.cart.interfaces.f fVar4 = fVar3;
        String str11 = fVar.f51137e;
        a aVar3 = aVar2;
        Pair pair = new Pair("isFromBottomBar", String.valueOf(z3));
        Pair pair2 = new Pair("x-web-checkout-flow", "cart");
        String str12 = fVar.b;
        if (str12 == null) {
            str12 = "";
        }
        Pair pair3 = new Pair("cartAddressId", str12);
        Pair pair4 = new Pair("marketplaceId", "1");
        Pair pair5 = new Pair("marketplaceCategory", str5);
        Pair pair6 = new Pair(SubscriptionPurchaseResolver.QUERY_PARAM_BL, str6);
        String value2 = iFeatureFlags.getValue("android_enable_ux4_for_web_cart_payment");
        if (value2 == null) {
            value2 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        LinkedHashMap linkedHashMapI = p0.i(pair, pair2, pair3, pair4, pair5, pair6, new Pair("isux4", String.valueOf("true".equals(value2))), new Pair("isR1FA", String.valueOf(fVar.f51138f)));
        Integer num = fVar.f51141i;
        if (num != null) {
            linkedHashMapI.put("fullscreenStatusbarHeight", String.valueOf(num.intValue()));
        }
        Integer num2 = fVar.f51142j;
        if (num2 != null) {
            linkedHashMapI.put("fullscreenBottomOffset", String.valueOf(num2.intValue()));
        }
        boolean z4 = true;
        if (str11 != null && (!StringsKt.T(str11))) {
            linkedHashMapI.put("retainedCartOrderId", str11);
        }
        if ((fVar4 == null || !((in.swiggy.android.menupage.utils.cart.k) fVar4).a(str3)) && (cVar == null || !cVar.a(str3))) {
            z4 = false;
        }
        linkedHashMapI.put("cartPagePrefetch", String.valueOf(z4));
        String value3 = iFeatureFlags.getValue("enable_exposing_direct_bridge");
        if (value3 == null) {
            value3 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        if (com.facebook.appevents.j.O(value3, false)) {
            strB = ((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("is_hero_api_inline_html", "default");
            if (!strB.equals("true") && !strB.equals(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                strB = null;
            }
        } else {
            strB = null;
        }
        if (strB != null) {
            linkedHashMapI.put("isHeroApiInlineHtmlXp", strB);
        }
        if (x.x(value, "https://payments-staging.swiggy.com", false) && (string = sharedPreferences.getString("payment-secret-key", "22ZsWnFBjrQc2vu6eqQE")) != null && !StringsKt.T(string)) {
            linkedHashMapI.put("payment-secret-key", string);
        }
        String value4 = iFeatureFlags.getValue("android_enable_cart_source_entry_headers");
        if (value4 == null) {
            value4 = "true";
        }
        if (Boolean.valueOf(Intrinsics.e(String.valueOf(Boolean.parseBoolean(value4)), "true")).equals(Boolean.TRUE)) {
            if (!StringsKt.T(str10)) {
                linkedHashMapI.put("cartSource", str10);
            }
            if (!StringsKt.T(str9)) {
                linkedHashMapI.put("cartEntry", str9);
            }
        }
        if (str8 != null && !StringsKt.T(str8)) {
            linkedHashMapI.put("back_action", str8);
        }
        if (str7 != null && !StringsKt.T(str7)) {
            linkedHashMapI.put("back_action_screen_name", str7);
        }
        String str13 = aVar3.b;
        if (str13 != null) {
            linkedHashMapI.put("foodcartheaders", str13);
        }
        return new LynxData(value, false, 0, linkedHashMapI, linkedHashSetI, null, false, null, 230, null);
    }

    public static final a b(String str, IFoodCartMetadataService iFoodCartMetadataService, String str2) {
        str.getClass();
        iFoodCartMetadataService.getClass();
        if (!iFoodCartMetadataService.isMroCartSession(str)) {
            return new a(null, null);
        }
        if (StringsKt.T(str2)) {
            str2 = null;
        }
        return str2 == null ? new a(null, null) : new a(str2, w.D("{\"x-cart-type\":\"", MroCartScope.INSTANCE.normalizeScopeValue(str), "\"}"));
    }
}
