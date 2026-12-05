package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Map;
import kotlin.collections.p0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public final class AFa1lSDK implements AFa1gSDK {

    @NotNull
    private final AFc1qSDK getMonetizationNetwork;

    public AFa1lSDK(@NotNull AFc1qSDK aFc1qSDK) {
        aFc1qSDK.getClass();
        this.getMonetizationNetwork = aFc1qSDK;
    }

    @Override // com.appsflyer.internal.AFa1gSDK
    @NotNull
    public final Map<String, Object> getCurrencyIso4217Code() {
        if (this.getMonetizationNetwork.getMediationNetwork("deeplink_data")) {
            try {
                String strAFAdRevenueData = this.getMonetizationNetwork.AFAdRevenueData("deeplink_data", (String) null);
                return strAFAdRevenueData == null ? p0.c() : AFj1eSDK.getCurrencyIso4217Code(new JSONObject(strAFAdRevenueData));
            } catch (Throwable th) {
                AFLogger.afErrorLog("Exception while parsing stored deeplink data", th, true, false);
            }
        }
        return p0.c();
    }

    @Override // com.appsflyer.internal.AFa1gSDK
    public final void getMediationNetwork(@NotNull Map<String, ? extends Object> map) {
        map.getClass();
        this.getMonetizationNetwork.getMediationNetwork("deeplink_data", JSONObjectInstrumentation.toString(new JSONObject(map)));
    }

    @Override // com.appsflyer.internal.AFa1gSDK
    public final void getMonetizationNetwork() {
        this.getMonetizationNetwork.getMonetizationNetwork("deeplink_data");
    }
}
