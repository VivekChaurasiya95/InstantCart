package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.deeplink.DeepLinkResult;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public final class AFh1vSDK {
    public final Map<String, Object> AFAdRevenueData;
    public long areAllFieldsValid;
    public final long[] component1;
    public final long[] component2;
    public long component3;
    public final long[] component4;
    public long equals;
    public final AFc1qSDK getCurrencyIso4217Code;
    public long getMediationNetwork;
    public final Map<String, Object> getMonetizationNetwork;
    public final Map<String, Object> getRevenue;
    public long toString;

    public AFh1vSDK(AFc1qSDK aFc1qSDK) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.AFAdRevenueData = concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        this.getMonetizationNetwork = concurrentHashMap2;
        ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
        this.getRevenue = concurrentHashMap3;
        this.getMediationNetwork = 0L;
        this.component3 = 0L;
        this.component1 = new long[2];
        this.component2 = new long[2];
        this.component4 = new long[2];
        this.areAllFieldsValid = 0L;
        this.equals = 0L;
        this.getCurrencyIso4217Code = aFc1qSDK;
        concurrentHashMap.putAll(getCurrencyIso4217Code("first_launch"));
        concurrentHashMap2.putAll(getCurrencyIso4217Code("ddl"));
        concurrentHashMap3.putAll(getCurrencyIso4217Code("gcd"));
        this.toString = aFc1qSDK.getCurrencyIso4217Code("prev_session_dur", 0L);
    }

    public final void AFAdRevenueData(int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.equals;
        if (j2 != 0) {
            this.getRevenue.put("net", Long.valueOf(jCurrentTimeMillis - j2));
        } else {
            AFLogger.afInfoLog("Metrics: gcdStart ts is missing");
        }
        this.getRevenue.put("retries", Integer.valueOf(i2));
        this.getCurrencyIso4217Code.getMediationNetwork("gcd", JSONObjectInstrumentation.toString(new JSONObject(this.getRevenue)));
    }

    public final void getCurrencyIso4217Code(int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.areAllFieldsValid = jCurrentTimeMillis;
        if (i2 == 1) {
            long j2 = this.component3;
            if (j2 == 0) {
                AFLogger.afInfoLog("Metrics: fg ts is missing");
                return;
            }
            this.AFAdRevenueData.put("from_fg", Long.valueOf(jCurrentTimeMillis - j2));
            this.getCurrencyIso4217Code.getMediationNetwork("first_launch", JSONObjectInstrumentation.toString(new JSONObject(this.AFAdRevenueData)));
        }
    }

    public final void getMediationNetwork(DeepLinkResult deepLinkResult, long j2) {
        this.getMonetizationNetwork.put("status", deepLinkResult.getStatus().toString());
        this.getMonetizationNetwork.put("timeout_value", Long.valueOf(j2));
        this.getCurrencyIso4217Code.getMediationNetwork("ddl", JSONObjectInstrumentation.toString(new JSONObject(this.getMonetizationNetwork)));
    }

    public final void getMediationNetwork(AFh1tSDK aFh1tSDK) {
        if (getCurrencyIso4217Code()) {
            this.AFAdRevenueData.put("start_with", aFh1tSDK.toString());
            this.getCurrencyIso4217Code.getMediationNetwork("first_launch", JSONObjectInstrumentation.toString(new JSONObject(this.AFAdRevenueData)));
        }
    }

    private Map<String, Object> getCurrencyIso4217Code(String str) {
        Map<String, Object> map = Collections.EMPTY_MAP;
        String strAFAdRevenueData = this.getCurrencyIso4217Code.AFAdRevenueData(str, (String) null);
        if (strAFAdRevenueData != null) {
            try {
                return AFg1lSDK.getMonetizationNetwork(new JSONObject(strAFAdRevenueData));
            } catch (Exception e2) {
                AFLogger.afErrorLog("Error while parsing cached json data", e2, true);
            }
        }
        return map;
    }

    public final boolean getCurrencyIso4217Code() {
        return this.getCurrencyIso4217Code.AFAdRevenueData("appsFlyerCount", 0) == 0;
    }

    public final void AFAdRevenueData() {
        this.component3 = System.currentTimeMillis();
        if (getCurrencyIso4217Code()) {
            long j2 = this.getMediationNetwork;
            if (j2 != 0) {
                this.AFAdRevenueData.put("init_to_fg", Long.valueOf(this.component3 - j2));
                this.getCurrencyIso4217Code.getMediationNetwork("first_launch", JSONObjectInstrumentation.toString(new JSONObject(this.AFAdRevenueData)));
                return;
            }
            AFLogger.afInfoLog("Metrics: init ts is missing");
        }
    }
}
