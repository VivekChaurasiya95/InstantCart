package com.appsflyer.internal;

import android.os.Build;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import j$.util.DesugarTimeZone;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Pair;
import kotlin.collections.p0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public final class AFf1xSDK extends AFe1dSDK<AFa1mSDK> {
    private int AFInAppEventParameterName;

    @NotNull
    private final List<AFj1qSDK> AFInAppEventType;
    private int AFKeystoreWrapper;
    private int AFLogger;

    @NotNull
    private final AFa1pSDK component2;

    @NotNull
    private final AFh1vSDK copy;

    @NotNull
    private final AFc1kSDK copydefault;

    @NotNull
    private final AFc1pSDK equals;

    @NotNull
    private final AFa1oSDK hashCode;

    @NotNull
    private final CountDownLatch registerClient;

    @NotNull
    private final AFj1sSDK toString;

    public /* synthetic */ class AFa1tSDK {
        public static final /* synthetic */ int[] AFAdRevenueData;
        public static final /* synthetic */ int[] getRevenue;

        static {
            int[] iArr = new int[AFe1rSDK.values().length];
            try {
                iArr[AFe1rSDK.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AFe1rSDK.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            getRevenue = iArr;
            int[] iArr2 = new int[AFj1qSDK.AFa1ySDK.values().length];
            try {
                iArr2[AFj1qSDK.AFa1ySDK.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[AFj1qSDK.AFa1ySDK.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            AFAdRevenueData = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFf1xSDK(@NotNull AFa1pSDK aFa1pSDK, @NotNull AFc1dSDK aFc1dSDK) {
        super(AFe1mSDK.DLSDK, new AFe1mSDK[]{AFe1mSDK.RC_CDN, AFe1mSDK.FETCH_ADVERTISING_ID}, aFc1dSDK, "DdlSdk");
        aFa1pSDK.getClass();
        aFc1dSDK.getClass();
        this.component2 = aFa1pSDK;
        this.registerClient = new CountDownLatch(1);
        this.AFInAppEventType = new ArrayList();
        AFc1pSDK revenue = aFc1dSDK.getRevenue();
        revenue.getClass();
        this.equals = revenue;
        AFc1kSDK aFc1kSDKAfInfoLog = aFc1dSDK.afInfoLog();
        aFc1kSDKAfInfoLog.getClass();
        this.copydefault = aFc1kSDKAfInfoLog;
        AFa1oSDK aFa1oSDKD = aFc1dSDK.d();
        aFa1oSDKD.getClass();
        this.hashCode = aFa1oSDKD;
        AFh1vSDK aFh1vSDKAreAllFieldsValid = aFc1dSDK.areAllFieldsValid();
        aFh1vSDKAreAllFieldsValid.getClass();
        this.copy = aFh1vSDKAreAllFieldsValid;
        AFj1sSDK aFj1sSDKAFLogger = aFc1dSDK.AFLogger();
        aFj1sSDKAFLogger.getClass();
        this.toString = aFj1sSDKAFLogger;
        AFj1qSDK[] revenue2 = aFj1sSDKAFLogger.getRevenue();
        revenue2.getClass();
        ArrayList<AFj1qSDK> arrayList = new ArrayList();
        for (AFj1qSDK aFj1qSDK : revenue2) {
            if (aFj1qSDK != null && aFj1qSDK.component4 != AFj1qSDK.AFa1ySDK.NOT_STARTED) {
                arrayList.add(aFj1qSDK);
            }
        }
        this.AFInAppEventParameterName = arrayList.size();
        for (final AFj1qSDK aFj1qSDK2 : arrayList) {
            AFj1qSDK.AFa1ySDK aFa1ySDK = aFj1qSDK2.component4;
            int i2 = aFa1ySDK == null ? -1 : AFa1tSDK.AFAdRevenueData[aFa1ySDK.ordinal()];
            if (i2 == 1) {
                AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, aFj1qSDK2.AFAdRevenueData.get("source") + " referrer collected earlier", false, 4, null);
                getMediationNetwork(aFj1qSDK2);
            } else if (i2 == 2) {
                aFj1qSDK2.addObserver(new Observer() { // from class: com.appsflyer.internal.l
                    @Override // java.util.Observer
                    public final void update(Observable observable, Object obj) {
                        AFf1xSDK.getMonetizationNetwork(aFj1qSDK2, this, observable, obj);
                    }
                });
            }
        }
    }

    private static Map<String, String> AFAdRevenueData(AFb1mSDK aFb1mSDK) {
        String str;
        if (aFb1mSDK == null || (str = aFb1mSDK.getMonetizationNetwork) == null) {
            return null;
        }
        Boolean bool = aFb1mSDK.getMediationNetwork;
        if (bool == null || !bool.booleanValue()) {
            return p0.g(new Pair("type", "unhashed"), new Pair("value", str));
        }
        return null;
    }

    private final boolean copy() {
        Object obj = this.component2.AFAdRevenueData.get("referrers");
        List list = obj instanceof List ? (List) obj : null;
        return (list != null ? list.size() : 0) < this.AFInAppEventParameterName && !this.component2.AFAdRevenueData.containsKey("referrers");
    }

    private final void getMediationNetwork(AFj1qSDK aFj1qSDK) {
        if (getMonetizationNetwork(aFj1qSDK)) {
            this.AFInAppEventType.add(aFj1qSDK);
            this.registerClient.countDown();
            AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, "Added non-organic ".concat(aFj1qSDK.getClass().getSimpleName()), false, 4, null);
        } else {
            int i2 = this.AFKeystoreWrapper + 1;
            this.AFKeystoreWrapper = i2;
            if (i2 == this.AFInAppEventParameterName) {
                this.registerClient.countDown();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMonetizationNetwork(AFj1qSDK aFj1qSDK, AFf1xSDK aFf1xSDK, Observable observable, Object obj) {
        aFf1xSDK.getClass();
        AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, aFj1qSDK.AFAdRevenueData.get("source") + " referrer collected via observer", false, 4, null);
        observable.getClass();
        aFf1xSDK.getMediationNetwork((AFj1qSDK) observable);
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final boolean a_() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final /* bridge */ /* synthetic */ AppsFlyerRequestListener component3() {
        return null;
    }

    @Override // com.appsflyer.internal.AFe1dSDK
    public final boolean copydefault() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    @NotNull
    public final AFe1rSDK getCurrencyIso4217Code() {
        AFe1rSDK aFe1rSDK = AFe1rSDK.FAILURE;
        try {
            AFe1rSDK currencyIso4217Code = super.getCurrencyIso4217Code();
            currencyIso4217Code.getClass();
            try {
                AFh1vSDK aFh1vSDK = this.copy;
                int i2 = this.AFLogger;
                if (i2 <= 0 || i2 > 2) {
                    AFLogger.afErrorLogForExcManagerOnly("Unexpected ddl requestCount - end", new IllegalStateException("Metrics: Unexpected ddl requestCount = ".concat(String.valueOf(i2))));
                } else {
                    int i3 = i2 - 1;
                    aFh1vSDK.component2[i3] = System.currentTimeMillis();
                    long j2 = aFh1vSDK.component1[i3];
                    if (j2 != 0) {
                        long[] jArr = aFh1vSDK.component4;
                        jArr[i3] = aFh1vSDK.component2[i3] - j2;
                        aFh1vSDK.getMonetizationNetwork.put("net", jArr);
                        aFh1vSDK.getCurrencyIso4217Code.getMediationNetwork("ddl", JSONObjectInstrumentation.toString(new JSONObject(aFh1vSDK.getMonetizationNetwork)));
                    } else {
                        StringBuilder sb = new StringBuilder("Metrics: ddlStart[");
                        sb.append(i3);
                        sb.append("] ts is missing");
                        AFLogger.afInfoLog(sb.toString());
                    }
                }
                int i4 = AFa1tSDK.getRevenue[currencyIso4217Code.ordinal()];
                if (i4 != 1) {
                    if (i4 != 2) {
                        return currencyIso4217Code;
                    }
                    AFLogger aFLogger = AFLogger.INSTANCE;
                    AFg1cSDK aFg1cSDK = AFg1cSDK.DDL;
                    ResponseNetwork responseNetwork = ((AFe1dSDK) this).component1;
                    AFg1gSDK.d$default(aFLogger, aFg1cSDK, "Error occurred. Server response code = " + (responseNetwork != null ? Integer.valueOf(responseNetwork.getStatusCode()) : null), false, 4, null);
                    DeepLinkResult deepLinkResult = new DeepLinkResult(null, DeepLinkResult.Error.HTTP_STATUS_CODE);
                    this.copy.getMediationNetwork(deepLinkResult, this.hashCode.component3);
                    this.hashCode.getRevenue(deepLinkResult);
                    return currencyIso4217Code;
                }
                ResponseNetwork responseNetwork2 = ((AFe1dSDK) this).component1;
                responseNetwork2.getClass();
                Object body = responseNetwork2.getBody();
                body.getClass();
                AFa1mSDK aFa1mSDK = (AFa1mSDK) body;
                DeepLink deepLink = aFa1mSDK.getRevenue;
                if (deepLink != null) {
                    DeepLinkResult deepLinkResult2 = new DeepLinkResult(deepLink, null);
                    this.copy.getMediationNetwork(deepLinkResult2, this.hashCode.component3);
                    this.hashCode.getRevenue(deepLinkResult2);
                    return currencyIso4217Code;
                }
                if (this.AFLogger > 1 || !aFa1mSDK.getGetMonetizationNetwork() || !copy()) {
                    DeepLinkResult deepLinkResult3 = new DeepLinkResult(null, null);
                    this.copy.getMediationNetwork(deepLinkResult3, this.hashCode.component3);
                    this.hashCode.getRevenue(deepLinkResult3);
                    return currencyIso4217Code;
                }
                AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, "Waiting for referrers...", false, 4, null);
                this.registerClient.await();
                AFh1vSDK aFh1vSDK2 = this.copy;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j3 = aFh1vSDK2.component2[0];
                if (j3 != 0) {
                    aFh1vSDK2.getMonetizationNetwork.put("rfr_wait", Long.valueOf(jCurrentTimeMillis - j3));
                    aFh1vSDK2.getCurrencyIso4217Code.getMediationNetwork("ddl", JSONObjectInstrumentation.toString(new JSONObject(aFh1vSDK2.getMonetizationNetwork)));
                } else {
                    AFLogger.afInfoLog("Metrics: ddlEnd[0] ts is missing");
                }
                if (this.AFKeystoreWrapper != this.AFInAppEventParameterName) {
                    return getCurrencyIso4217Code();
                }
                DeepLinkResult deepLinkResult4 = new DeepLinkResult(null, null);
                this.copy.getMediationNetwork(deepLinkResult4, this.hashCode.component3);
                this.hashCode.getRevenue(deepLinkResult4);
                return AFe1rSDK.SUCCESS;
            } catch (Exception e2) {
                e = e2;
                aFe1rSDK = currencyIso4217Code;
                Throwable cause = e.getCause();
                if (cause instanceof InterruptedException ? true : cause instanceof InterruptedIOException) {
                    AFLogger.afErrorLogForExcManagerOnly("[DDL] Timeout", new TimeoutException());
                    AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, "Timeout, didn't manage to find deferred deeplink after " + this.AFLogger + " attempt(s) within " + this.hashCode.component3 + " milliseconds", false, 4, null);
                    DeepLinkResult deepLinkResult5 = new DeepLinkResult(null, DeepLinkResult.Error.TIMEOUT);
                    this.copy.getMediationNetwork(deepLinkResult5, this.hashCode.component3);
                    this.hashCode.getRevenue(deepLinkResult5);
                    return AFe1rSDK.TIMEOUT;
                }
                if (cause instanceof IOException) {
                    AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, "Http Exception: the request was not sent to the server", false, 4, null);
                    DeepLinkResult deepLinkResult6 = new DeepLinkResult(null, DeepLinkResult.Error.NETWORK);
                    this.copy.getMediationNetwork(deepLinkResult6, this.hashCode.component3);
                    this.hashCode.getRevenue(deepLinkResult6);
                    return aFe1rSDK;
                }
                AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, "Unexpected Exception: " + e, false, 4, null);
                DeepLinkResult deepLinkResult7 = new DeepLinkResult(null, DeepLinkResult.Error.UNEXPECTED);
                this.copy.getMediationNetwork(deepLinkResult7, this.hashCode.component3);
                this.hashCode.getRevenue(deepLinkResult7);
                return aFe1rSDK;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0142  */
    @Override // com.appsflyer.internal.AFe1dSDK
    @NotNull
    public final AFd1nSDK<AFa1mSDK> getRevenue(@NotNull String str) {
        Map mapG;
        String[] strArr;
        str.getClass();
        int i2 = this.AFLogger + 1;
        this.AFLogger = i2;
        AFg1gSDK.d$default(AFLogger.INSTANCE, AFg1cSDK.DDL, androidx.camera.camera2.internal.l.i(i2, "Preparing request "), false, 4, null);
        Map<String, Object> map = this.component2.AFAdRevenueData;
        if (this.AFLogger == 1) {
            map.put("is_first", Boolean.valueOf(this.equals.getMonetizationNetwork.AFAdRevenueData("appsFlyerCount", 0) == 0));
            map.put("lang", Locale.getDefault().getLanguage() + "-" + Locale.getDefault().getCountry());
            map.put("os", Build.VERSION.RELEASE);
            map.put("type", Build.MODEL);
            map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, AFb1iSDK.getRevenue(this.equals.getMonetizationNetwork));
            AFb1uSDK aFb1uSDK = this.copydefault.getRevenue;
            if (aFb1uSDK != null && (strArr = aFb1uSDK.getMediationNetwork) != null) {
                map.put("sharing_filter", strArr);
            }
            AFh1oSDK aFh1oSDK = this.equals.getCurrencyIso4217Code.component3;
            Map<String, String> mapAFAdRevenueData = AFAdRevenueData(aFh1oSDK != null ? new AFb1mSDK(aFh1oSDK.getRevenue, aFh1oSDK.component3) : null);
            if (mapAFAdRevenueData != null) {
                map.put("gaid", mapAFAdRevenueData);
            }
            Map<String, String> mapAFAdRevenueData2 = AFAdRevenueData(AFb1jSDK.getMediationNetwork(this.equals.getRevenue.getMonetizationNetwork));
            if (mapAFAdRevenueData2 != null) {
                map.put("oaid", mapAFAdRevenueData2);
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS", Locale.US);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        map.put("timestamp", simpleDateFormat.format(new Date(jCurrentTimeMillis)));
        map.put("request_count", Integer.valueOf(this.AFLogger));
        List<AFj1qSDK> list = this.AFInAppEventType;
        ArrayList arrayList = new ArrayList();
        for (AFj1qSDK aFj1qSDK : list) {
            if (aFj1qSDK.component4 == AFj1qSDK.AFa1ySDK.FINISHED) {
                Object obj = aFj1qSDK.AFAdRevenueData.get("referrer");
                String str2 = obj instanceof String ? (String) obj : null;
                if (str2 != null) {
                    Object obj2 = aFj1qSDK.AFAdRevenueData.get("source");
                    obj2.getClass();
                    mapG = p0.g(new Pair("source", (String) obj2), new Pair("value", str2));
                } else {
                    mapG = null;
                }
            } else {
                mapG = null;
            }
            if (mapG != null) {
                arrayList.add(mapG);
            }
        }
        if (!arrayList.isEmpty()) {
            map.put("referrers", arrayList);
        }
        AFa1pSDK aFa1pSDK = this.component2;
        AFj1fSDK aFj1fSDK = new AFj1fSDK(this.equals, null, 2, null);
        String mediationNetwork = ((AFe1dSDK) this).component3.getMediationNetwork();
        Object obj3 = this.component2.AFAdRevenueData.get("timestamp");
        obj3.getClass();
        aFa1pSDK.component1 = aFj1fSDK.AFAdRevenueData(mediationNetwork, (String) obj3);
        AFh1vSDK aFh1vSDK = this.copy;
        int i3 = this.AFLogger;
        if (i3 <= 0 || i3 > 2) {
            AFLogger.afErrorLogForExcManagerOnly("Unexpected ddl requestCount - start", new IllegalStateException("Metrics: Unexpected ddl requestCount = ".concat(String.valueOf(i3))));
        } else {
            int i4 = i3 - 1;
            aFh1vSDK.component1[i4] = System.currentTimeMillis();
            if (i4 == 0) {
                long j2 = aFh1vSDK.component3;
                if (j2 != 0) {
                    aFh1vSDK.getMonetizationNetwork.put("from_fg", Long.valueOf(aFh1vSDK.component1[i4] - j2));
                    aFh1vSDK.getCurrencyIso4217Code.getMediationNetwork("ddl", JSONObjectInstrumentation.toString(new JSONObject(aFh1vSDK.getMonetizationNetwork)));
                } else {
                    AFLogger.afInfoLog("Metrics: fg ts is missing");
                }
            }
        }
        AFd1nSDK<AFa1mSDK> aFd1nSDKAFAdRevenueData = this.component4.AFAdRevenueData(this.component2);
        aFd1nSDKAFAdRevenueData.getClass();
        return aFd1nSDKAFAdRevenueData;
    }

    private static boolean getMonetizationNetwork(AFj1qSDK aFj1qSDK) {
        Object obj = aFj1qSDK.AFAdRevenueData.get("click_ts");
        Long l2 = obj instanceof Long ? (Long) obj : null;
        if (l2 != null) {
            if (System.currentTimeMillis() - TimeUnit.SECONDS.toMillis(l2.longValue()) < 86400000) {
                return true;
            }
        }
        return false;
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    public final long getMonetizationNetwork() {
        return this.hashCode.component3;
    }

    @Override // com.appsflyer.internal.AFe1dSDK, com.appsflyer.internal.AFe1sSDK
    public final boolean getMediationNetwork() {
        return false;
    }
}
