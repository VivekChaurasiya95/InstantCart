package com.appsflyer.internal;

import android.content.Context;
import android.os.Build;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public abstract class AFe1gSDK extends AFe1dSDK<String> {

    @NotNull
    private final AFe1mSDK component2;

    @NotNull
    private final AFc1pSDK copy;

    @NotNull
    private final AFc1qSDK copydefault;

    @NotNull
    private final Map<String, Object> equals;

    @NotNull
    private final AFg1qSDK hashCode;

    @NotNull
    private final AFf1dSDK toString;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFe1gSDK(@NotNull AFe1mSDK aFe1mSDK, @NotNull AFe1mSDK[] aFe1mSDKArr, @NotNull AFc1dSDK aFc1dSDK, String str, @NotNull Map<String, ? extends Object> map) {
        super(aFe1mSDK, aFe1mSDKArr, aFc1dSDK, null);
        aFe1mSDK.getClass();
        aFe1mSDKArr.getClass();
        aFc1dSDK.getClass();
        map.getClass();
        this.component2 = aFe1mSDK;
        this.equals = map;
        AFc1pSDK revenue = aFc1dSDK.getRevenue();
        revenue.getClass();
        this.copy = revenue;
        AFc1qSDK aFc1qSDKComponent2 = aFc1dSDK.component2();
        aFc1qSDKComponent2.getClass();
        this.copydefault = aFc1qSDKComponent2;
        AFg1qSDK aFg1qSDKComponent3 = aFc1dSDK.component3();
        aFg1qSDKComponent3.getClass();
        this.hashCode = aFg1qSDKComponent3;
        AFf1dSDK aFf1dSDKAfErrorLog = aFc1dSDK.afErrorLog();
        aFf1dSDKAfErrorLog.getClass();
        this.toString = aFf1dSDKAfErrorLog;
    }

    public abstract AFd1nSDK<String> AFAdRevenueData(@NotNull Map<String, Object> map, @NotNull String str, String str2);

    public String AFAdRevenueData(@NotNull Map<String, Object> map) {
        map.getClass();
        return null;
    }

    public boolean component1() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final AppsFlyerRequestListener component3() {
        return null;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final boolean copydefault() {
        return true;
    }

    public void getMediationNetwork(@NotNull Map<String, Object> map, String str) {
        map.getClass();
        map.put("app_id", this.copy.getRevenue.getMonetizationNetwork.getPackageName());
        String currencyIso4217Code = AFc1pSDK.getCurrencyIso4217Code();
        if (currencyIso4217Code != null) {
            map.put("cuid", currencyIso4217Code);
        }
        Context context = this.copy.getRevenue.getMonetizationNetwork;
        map.put("app_version_name", AFj1iSDK.getMediationNetwork(context, context.getPackageName()));
        if (component1()) {
            map.put("event_timestamp", Long.valueOf(this.hashCode.AFAdRevenueData()));
        }
        if (str != null) {
            map.put("billing_lib_version", str);
        }
    }

    public String getMonetizationNetwork(@NotNull Map<String, Object> map) {
        map.getClass();
        return null;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final AFd1nSDK<String> getRevenue(@NotNull String str) {
        AFd1cSDK aFd1cSDK;
        str.getClass();
        Map<String, Object> mapS = p0.s(this.equals);
        String strAFAdRevenueData = AFAdRevenueData(mapS);
        String monetizationNetwork = getMonetizationNetwork(mapS);
        Map<String, Object> linkedHashMap = new LinkedHashMap<>(mapS);
        getMediationNetwork(linkedHashMap, strAFAdRevenueData);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String strAFAdRevenueData2 = this.copy.AFAdRevenueData();
        if (strAFAdRevenueData2 != null && !StringsKt.T(strAFAdRevenueData2)) {
            linkedHashMap2.put("advertising_id", strAFAdRevenueData2);
        }
        AFb1mSDK mediationNetwork = AFb1jSDK.getMediationNetwork(this.copy.getRevenue.getMonetizationNetwork);
        String str2 = null;
        String str3 = mediationNetwork != null ? mediationNetwork.getMonetizationNetwork : null;
        if (str3 != null && !StringsKt.T(str3)) {
            linkedHashMap2.put("oaid", str3);
        }
        AFb1mSDK aFb1mSDKK_ = AFb1jSDK.k_(this.copy.getRevenue.getMonetizationNetwork.getContentResolver());
        String str4 = aFb1mSDKK_ != null ? aFb1mSDKK_.getMonetizationNetwork : null;
        if (str4 != null && !StringsKt.T(str4)) {
            linkedHashMap2.put("amazon_aid", str4);
        }
        if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
            linkedHashMap.put(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, "true");
        } else {
            AFf1gSDK aFf1gSDK = ((AFe1dSDK) this).component3;
            String str5 = (String) AFf1gSDK.getCurrencyIso4217Code(new Object[]{aFf1gSDK, this.copydefault}, -1198101809, 1198101809, System.identityHashCode(aFf1gSDK));
            if (str5 != null && !StringsKt.T(str5)) {
                linkedHashMap2.put("imei", str5);
            }
        }
        String revenue = AFb1iSDK.getRevenue(this.copy.getMonetizationNetwork);
        if (revenue == null) {
            revenue = "";
        }
        linkedHashMap2.put("appsflyer_id", revenue);
        linkedHashMap2.put("os_version", String.valueOf(Build.VERSION.SDK_INT));
        linkedHashMap2.put("sdk_version", "6.17.0");
        if (monetizationNetwork != null && !StringsKt.T(monetizationNetwork)) {
            linkedHashMap2.put("sdk_connector_version", monetizationNetwork);
        }
        linkedHashMap.put("device_data", linkedHashMap2);
        this.toString.AFAdRevenueData(linkedHashMap, this.component2);
        AFd1nSDK<String> aFd1nSDKAFAdRevenueData = AFAdRevenueData(linkedHashMap, str, strAFAdRevenueData);
        if (aFd1nSDKAFAdRevenueData != null && (aFd1cSDK = aFd1nSDKAFAdRevenueData.getRevenue) != null) {
            str2 = aFd1cSDK.getMonetizationNetwork;
        }
        if (str2 != null) {
            JSONObject jSONObject = new JSONObject(linkedHashMap);
            AFh1ySDK.getCurrencyIso4217Code(toString() + ": preparing data: ", jSONObject);
            AFd1pSDK aFd1pSDK = ((AFe1dSDK) this).areAllFieldsValid;
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            aFd1pSDK.getCurrencyIso4217Code(str2, string);
        }
        return aFd1nSDKAFAdRevenueData;
    }
}
