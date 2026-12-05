package com.facebook.appevents.internal;

import android.os.Bundle;
import androidx.appcompat.app.v;
import com.facebook.appevents.OperationalDataEnum;
import com.facebook.appevents.iap.InAppPurchaseUtils$BillingClientVersion;
import com.facebook.appevents.iap.InAppPurchaseUtils$IAPProductType;
import com.facebook.appevents.iap.r;
import com.facebook.internal.FeatureManager$Feature;
import com.facebook.internal.n;
import com.facebook.internal.o;
import com.facebook.internal.q;
import com.facebook.w;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Currency;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f16163a = new v(com.facebook.k.a(), 22);

    public static h a(String str, Bundle bundle, com.facebook.appevents.l lVar, JSONObject jSONObject, JSONObject jSONObject2) {
        if (str.equals(InAppPurchaseUtils$IAPProductType.SUBS.getType())) {
            Map map = com.facebook.appevents.l.b;
            OperationalDataEnum operationalDataEnum = OperationalDataEnum.IAPParameters;
            String string = Boolean.toString(jSONObject.optBoolean("autoRenewing", false));
            string.getClass();
            com.google.android.gms.dynamite.f.H(operationalDataEnum, "fb_iap_subs_auto_renewing", string, bundle, lVar);
            String strOptString = jSONObject2.optString("subscriptionPeriod");
            strOptString.getClass();
            com.google.android.gms.dynamite.f.H(operationalDataEnum, "fb_iap_subs_period", strOptString, bundle, lVar);
            String strOptString2 = jSONObject2.optString("freeTrialPeriod");
            strOptString2.getClass();
            com.google.android.gms.dynamite.f.H(operationalDataEnum, "fb_free_trial_period", strOptString2, bundle, lVar);
            String strOptString3 = jSONObject2.optString("introductoryPriceCycles");
            strOptString3.getClass();
            if (strOptString3.length() > 0) {
                com.google.android.gms.dynamite.f.H(operationalDataEnum, "fb_intro_price_cycles", strOptString3, bundle, lVar);
            }
            String strOptString4 = jSONObject2.optString("introductoryPricePeriod");
            strOptString4.getClass();
            if (strOptString4.length() > 0) {
                com.google.android.gms.dynamite.f.H(operationalDataEnum, "fb_intro_period", strOptString4, bundle, lVar);
            }
            String strOptString5 = jSONObject2.optString("introductoryPriceAmountMicros");
            strOptString5.getClass();
            if (strOptString5.length() > 0) {
                com.google.android.gms.dynamite.f.H(operationalDataEnum, "fb_intro_price_amount_micros", strOptString5, bundle, lVar);
            }
        }
        BigDecimal bigDecimal = new BigDecimal(jSONObject2.getLong("price_amount_micros") / 1000000.0d);
        Currency currency = Currency.getInstance(jSONObject2.getString("price_currency_code"));
        currency.getClass();
        return new h(bigDecimal, currency, bundle, lVar);
    }

    public static ArrayList b(String str, Bundle bundle, com.facebook.appevents.l lVar, JSONObject jSONObject) throws JSONException {
        if (!str.equals(InAppPurchaseUtils$IAPProductType.SUBS.getType())) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("oneTimePurchaseOfferDetails");
            if (jSONObject2 == null) {
                return null;
            }
            BigDecimal bigDecimal = new BigDecimal(jSONObject2.getLong("priceAmountMicros") / 1000000.0d);
            Currency currency = Currency.getInstance(jSONObject2.getString("priceCurrencyCode"));
            currency.getClass();
            return a0.l(new h(bigDecimal, currency, bundle, lVar));
        }
        ArrayList arrayList = new ArrayList();
        String str2 = "subscriptionOfferDetails";
        JSONArray jSONArray = jSONObject.getJSONArray("subscriptionOfferDetails");
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        int i2 = 0;
        while (i2 < length) {
            JSONObject jSONObject3 = jSONObject.getJSONArray(str2).getJSONObject(i2);
            if (jSONObject3 == null) {
                return null;
            }
            Bundle bundle2 = new Bundle(bundle);
            com.facebook.appevents.l lVar2 = new com.facebook.appevents.l();
            LinkedHashMap linkedHashMap = lVar.f16170a;
            for (OperationalDataEnum operationalDataEnum : linkedHashMap.keySet()) {
                Map map = (Map) linkedHashMap.get(operationalDataEnum);
                if (map != null) {
                    for (String str3 : map.keySet()) {
                        String str4 = str2;
                        int i3 = length;
                        Object obj = map.get(str3);
                        if (obj != null) {
                            lVar2.a(operationalDataEnum, str3, obj);
                        }
                        str2 = str4;
                        length = i3;
                    }
                }
            }
            String str5 = str2;
            int i4 = length;
            String string = jSONObject3.getString("basePlanId");
            Map map2 = com.facebook.appevents.l.b;
            OperationalDataEnum operationalDataEnum2 = OperationalDataEnum.IAPParameters;
            string.getClass();
            com.google.android.gms.dynamite.f.H(operationalDataEnum2, "fb_iap_base_plan", string, bundle2, lVar2);
            JSONArray jSONArray2 = jSONObject3.getJSONArray("pricingPhases");
            JSONObject jSONObject4 = jSONArray2.getJSONObject(jSONArray2.length() - 1);
            if (jSONObject4 == null) {
                return null;
            }
            String strOptString = jSONObject4.optString("billingPeriod");
            strOptString.getClass();
            com.google.android.gms.dynamite.f.H(operationalDataEnum2, "fb_iap_subs_period", strOptString, bundle2, lVar2);
            if (!jSONObject4.has("recurrenceMode") || jSONObject4.getInt("recurrenceMode") == 3) {
                com.google.android.gms.dynamite.f.H(operationalDataEnum2, "fb_iap_subs_auto_renewing", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, bundle2, lVar2);
            } else {
                com.google.android.gms.dynamite.f.H(operationalDataEnum2, "fb_iap_subs_auto_renewing", "true", bundle2, lVar2);
            }
            BigDecimal bigDecimal2 = new BigDecimal(jSONObject4.getLong("priceAmountMicros") / 1000000.0d);
            Currency currency2 = Currency.getInstance(jSONObject4.getString("priceCurrencyCode"));
            currency2.getClass();
            arrayList.add(new h(bigDecimal2, currency2, bundle2, lVar2));
            i2++;
            str2 = str5;
            length = i4;
        }
        return arrayList;
    }

    public static final boolean c() {
        o oVarB = q.b(com.facebook.k.b());
        return oVarB != null && w.c() && oVarB.f16313e;
    }

    public static final void d(String str, String str2, boolean z, InAppPurchaseUtils$BillingClientVersion inAppPurchaseUtils$BillingClientVersion, boolean z2) {
        ArrayList<h> arrayListL;
        String str3;
        str.getClass();
        str2.getClass();
        if (c()) {
            HashMap map = new HashMap();
            Bundle bundleE = null;
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObject2 = new JSONObject(str2);
                Bundle bundle = new Bundle(1);
                com.facebook.appevents.l lVar = new com.facebook.appevents.l();
                if (inAppPurchaseUtils$BillingClientVersion != null) {
                    com.google.android.gms.dynamite.f.H(OperationalDataEnum.IAPParameters, "fb_iap_sdk_supported_library_versions", inAppPurchaseUtils$BillingClientVersion.getType(), bundle, lVar);
                }
                OperationalDataEnum operationalDataEnum = OperationalDataEnum.IAPParameters;
                String string = jSONObject.getString("productId");
                string.getClass();
                com.google.android.gms.dynamite.f.H(operationalDataEnum, "fb_iap_product_id", string, bundle, lVar);
                String string2 = jSONObject.getString("productId");
                string2.getClass();
                com.google.android.gms.dynamite.f.H(operationalDataEnum, "fb_content_id", string2, bundle, lVar);
                com.google.android.gms.dynamite.f.H(operationalDataEnum, "android_dynamic_ads_content_id", "client_implicit", bundle, lVar);
                String string3 = jSONObject.getString("purchaseTime");
                string3.getClass();
                com.google.android.gms.dynamite.f.H(operationalDataEnum, "fb_iap_purchase_time", string3, bundle, lVar);
                String string4 = jSONObject.getString("purchaseToken");
                string4.getClass();
                com.google.android.gms.dynamite.f.H(operationalDataEnum, "fb_iap_purchase_token", string4, bundle, lVar);
                String strOptString = jSONObject.optString(RemoteConfigConstants.RequestFieldKey.PACKAGE_NAME);
                strOptString.getClass();
                com.google.android.gms.dynamite.f.H(operationalDataEnum, "fb_iap_package_name", strOptString, bundle, lVar);
                String strOptString2 = jSONObject2.optString(EntityTileTextContainer.TITLE);
                strOptString2.getClass();
                com.google.android.gms.dynamite.f.H(operationalDataEnum, "fb_iap_product_title", strOptString2, bundle, lVar);
                String strOptString3 = jSONObject2.optString(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
                strOptString3.getClass();
                com.google.android.gms.dynamite.f.H(operationalDataEnum, "fb_iap_product_description", strOptString3, bundle, lVar);
                String strOptString4 = jSONObject2.optString("type");
                strOptString4.getClass();
                com.google.android.gms.dynamite.f.H(operationalDataEnum, "fb_iap_product_type", strOptString4, bundle, lVar);
                String strD = r.d();
                if (strD != null) {
                    com.google.android.gms.dynamite.f.H(operationalDataEnum, "fb_iap_client_library_version", strD, bundle, lVar);
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str4 = (String) entry.getKey();
                    String str5 = (String) entry.getValue();
                    Map map2 = com.facebook.appevents.l.b;
                    com.google.android.gms.dynamite.f.H(OperationalDataEnum.IAPParameters, str4, str5, bundle, lVar);
                }
                arrayListL = jSONObject2.has("price_amount_micros") ? a0.l(a(strOptString4, bundle, lVar, jSONObject, jSONObject2)) : (jSONObject2.has("subscriptionOfferDetails") || jSONObject2.has("oneTimePurchaseOfferDetails")) ? b(strOptString4, bundle, lVar, jSONObject2) : null;
            } catch (JSONException e2) {
                LogInstrumentation.e("com.facebook.appevents.internal.i", "Error parsing in-app purchase/subscription data.", e2);
            } catch (Exception e3) {
                LogInstrumentation.e("com.facebook.appevents.internal.i", "Failed to get purchase logging parameters,", e3);
            }
            if (arrayListL == null || arrayListL.isEmpty()) {
                return;
            }
            if (!z || !n.b("app_events_if_auto_log_subs", com.facebook.k.b(), false)) {
                str3 = z2 ? "fb_mobile_purchase_restored" : "fb_mobile_purchase";
            } else if (z2) {
                str3 = "SubscriptionRestore";
            } else {
                str3 = com.facebook.appevents.iap.o.f16099a.h(str2) ? "StartTrial" : "Subscribe";
            }
            String str6 = str3;
            if (z && com.facebook.internal.l.b(FeatureManager$Feature.AndroidManualImplicitSubsDedupe)) {
                synchronized (i.class) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        for (h hVar : arrayListL) {
                            arrayList.add(new com.facebook.appevents.iap.a(str6, hVar.d().doubleValue(), hVar.a()));
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ArrayList arrayList2 = new ArrayList(b0.q(arrayListL, 10));
                        for (h hVar2 : arrayListL) {
                            arrayList2.add(new Pair(hVar2.c(), hVar2.b()));
                        }
                        bundleE = r.e(arrayList, jCurrentTimeMillis, true, arrayList2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if (!z && com.facebook.internal.l.b(FeatureManager$Feature.AndroidManualImplicitPurchaseDedupe)) {
                synchronized (i.class) {
                    h hVar3 = (h) arrayListL.get(0);
                    bundleE = r.e(z.c(new com.facebook.appevents.iap.a("fb_mobile_purchase", hVar3.d().doubleValue(), hVar3.a())), System.currentTimeMillis(), true, z.c(new Pair(hVar3.c(), hVar3.b())));
                }
            }
            List list = com.facebook.appevents.iap.n.f16096a;
            com.facebook.appevents.iap.n.a(bundleE, ((h) arrayListL.get(0)).c(), ((h) arrayListL.get(0)).b());
            if (str6.equals("fb_mobile_purchase")) {
                v vVar = f16163a;
                BigDecimal bigDecimalD = ((h) arrayListL.get(0)).d();
                Currency currencyA = ((h) arrayListL.get(0)).a();
                Bundle bundleC = ((h) arrayListL.get(0)).c();
                com.facebook.appevents.l lVarB = ((h) arrayListL.get(0)).b();
                vVar.getClass();
                com.facebook.k kVar = com.facebook.k.f16347a;
                if (w.c()) {
                    com.facebook.appevents.g gVar = (com.facebook.appevents.g) vVar.b;
                    gVar.getClass();
                    if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(gVar)) {
                        return;
                    }
                    try {
                        gVar.h(bigDecimalD, currencyA, bundleC, lVarB);
                        return;
                    } catch (Throwable th2) {
                        com.facebook.internal.instrument.crashshield.a.a(th2, gVar);
                        return;
                    }
                }
                return;
            }
            v vVar2 = f16163a;
            BigDecimal bigDecimalD2 = ((h) arrayListL.get(0)).d();
            Currency currencyA2 = ((h) arrayListL.get(0)).a();
            Bundle bundleC2 = ((h) arrayListL.get(0)).c();
            com.facebook.appevents.l lVarB2 = ((h) arrayListL.get(0)).b();
            vVar2.getClass();
            com.facebook.k kVar2 = com.facebook.k.f16347a;
            if (w.c()) {
                com.facebook.appevents.g gVar2 = (com.facebook.appevents.g) vVar2.b;
                gVar2.getClass();
                if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(gVar2) || currencyA2 == null) {
                    return;
                }
                try {
                    bundleC2.putString("fb_currency", currencyA2.getCurrencyCode());
                    gVar2.e(str6, Double.valueOf(bigDecimalD2.doubleValue()), bundleC2, true, d.b(), lVarB2);
                } catch (Throwable th3) {
                    com.facebook.internal.instrument.crashshield.a.a(th3, gVar2);
                }
            }
        }
    }
}
