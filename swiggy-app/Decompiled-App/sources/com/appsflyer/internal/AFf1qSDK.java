package com.appsflyer.internal;

import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class AFf1qSDK extends AFe1sSDK<AFf1nSDK> {
    public final AFf1mSDK areAllFieldsValid;
    public AFf1nSDK component1;
    private final AFf1pSDK component2;
    public AFi1vSDK component3;
    private final AFc1pSDK component4;
    private final AFf1gSDK copy;
    private final AFf1lSDK copydefault;
    private final String equals;
    private final AFf1iSDK hashCode;
    private final AFd1oSDK toString;

    public AFf1qSDK(@NonNull AFf1pSDK aFf1pSDK, @NonNull AFc1pSDK aFc1pSDK, @NonNull AFf1gSDK aFf1gSDK, @NonNull AFf1lSDK aFf1lSDK, @NonNull AFd1oSDK aFd1oSDK, @NonNull AFf1iSDK aFf1iSDK, @NonNull String str, AFf1mSDK aFf1mSDK) {
        super(AFe1mSDK.RC_CDN, new AFe1mSDK[0], "UpdateRemoteConfiguration");
        this.component1 = null;
        this.component2 = aFf1pSDK;
        this.component4 = aFc1pSDK;
        this.copy = aFf1gSDK;
        this.copydefault = aFf1lSDK;
        this.toString = aFd1oSDK;
        this.hashCode = aFf1iSDK;
        this.equals = str;
        this.areAllFieldsValid = aFf1mSDK;
    }

    private void AFAdRevenueData(String str, long j2, AFi1ySDK aFi1ySDK, String str2, AFd1aSDK<AFi1wSDK> aFd1aSDK) {
        getRevenue(str, j2, aFd1aSDK, aFd1aSDK != null ? aFd1aSDK.getBody() : null, aFi1ySDK, str2 != null ? str2 : null, null);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0066 A[Catch: all -> 0x0150, IOException -> 0x0153, TryCatch #6 {IOException -> 0x0153, all -> 0x0150, blocks: (B:15:0x005e, B:17:0x0066, B:19:0x00a5, B:21:0x00c0, B:24:0x00cd, B:26:0x00d9, B:32:0x014a, B:46:0x016b, B:48:0x017d, B:50:0x0183, B:52:0x01a3), top: B:70:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:19:0x00a5 A[Catch: all -> 0x0150, IOException -> 0x0153, TryCatch #6 {IOException -> 0x0153, all -> 0x0150, blocks: (B:15:0x005e, B:17:0x0066, B:19:0x00a5, B:21:0x00c0, B:24:0x00cd, B:26:0x00d9, B:32:0x014a, B:46:0x016b, B:48:0x017d, B:50:0x0183, B:52:0x01a3), top: B:70:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0183 A[Catch: all -> 0x0150, IOException -> 0x0153, TryCatch #6 {IOException -> 0x0153, all -> 0x0150, blocks: (B:15:0x005e, B:17:0x0066, B:19:0x00a5, B:21:0x00c0, B:24:0x00cd, B:26:0x00d9, B:32:0x014a, B:46:0x016b, B:48:0x017d, B:50:0x0183, B:52:0x01a3), top: B:70:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:52:0x01a3 A[Catch: all -> 0x0150, IOException -> 0x0153, TRY_LEAVE, TryCatch #6 {IOException -> 0x0153, all -> 0x0150, blocks: (B:15:0x005e, B:17:0x0066, B:19:0x00a5, B:21:0x00c0, B:24:0x00cd, B:26:0x00d9, B:32:0x014a, B:46:0x016b, B:48:0x017d, B:50:0x0183, B:52:0x01a3), top: B:70:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:70:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private AFf1nSDK component1() throws InterruptedException, InterruptedIOException {
        String revenue;
        AFLogger aFLogger;
        AFg1cSDK aFg1cSDK;
        AFd1aSDK<AFi1wSDK> mediationNetwork;
        String mediationNetwork2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = this.equals;
        String mediationNetwork3 = this.copy.getMediationNetwork();
        if (mediationNetwork3 == null || mediationNetwork3.trim().length() == 0) {
            AFLogger.INSTANCE.w(AFg1cSDK.REMOTE_CONTROL, "Dev key is not set, SDK is not started.");
        } else {
            if (str == null) {
                AFLogger.INSTANCE.w(AFg1cSDK.REMOTE_CONTROL, "Can't create CDN token, domain or version is not provided.");
            } else {
                revenue = AFj1cSDK.getRevenue(TextUtils.join("\u2063", new String[]{"appsflyersdk.com", str, this.component4.getRevenue.getMonetizationNetwork.getPackageName()}), mediationNetwork3);
            }
            if (revenue == null) {
                AFLogger.INSTANCE.v(AFg1cSDK.REMOTE_CONTROL, "can't create CDN token, skipping fetch config");
                return AFf1nSDK.FAILURE;
            }
            try {
                if (this.hashCode.getMediationNetwork()) {
                    AFLogger.INSTANCE.d(AFg1cSDK.REMOTE_CONTROL, "active config is valid, skipping fetch");
                    return AFf1nSDK.USE_CACHED;
                }
                aFLogger = AFLogger.INSTANCE;
                aFg1cSDK = AFg1cSDK.REMOTE_CONTROL;
                aFLogger.i(aFg1cSDK, "Cached config is expired, updating...");
                mediationNetwork = ((AFd1nSDK) AFd1oSDK.getCurrencyIso4217Code(new Object[]{this.toString, Boolean.valueOf(this.hashCode.getMonetizationNetwork()), Boolean.valueOf(this.hashCode.getRevenue()), revenue, 1500}, 662152322, -662152320, 1500)).getMediationNetwork();
                if (mediationNetwork.isSuccessful()) {
                    AFAdRevenueData(revenue, jCurrentTimeMillis, null, null, mediationNetwork);
                    StringBuilder sb = new StringBuilder("failed to fetch remote config from CDN with status code: ");
                    sb.append(mediationNetwork.getStatusCode());
                    aFLogger.w(aFg1cSDK, sb.toString());
                    return AFf1nSDK.FAILURE;
                }
                AFi1wSDK body = mediationNetwork.getBody();
                String currencyIso4217Code = mediationNetwork.getCurrencyIso4217Code("x-amz-meta-af-auth-v1");
                String currencyIso4217Code2 = mediationNetwork.getCurrencyIso4217Code("CF-Cache-Status");
                mediationNetwork2 = this.copy.getMediationNetwork();
                if (mediationNetwork2 != null || mediationNetwork2.trim().length() == 0) {
                    aFLogger.w(aFg1cSDK, "Dev key is not set, SDK is not started.");
                    return AFf1nSDK.FAILURE;
                }
                AFi1uSDK revenue2 = this.component2.getRevenue(body, currencyIso4217Code, revenue, mediationNetwork2);
                if (!revenue2.getRevenue()) {
                    AFAdRevenueData(revenue, jCurrentTimeMillis, revenue2.AFAdRevenueData, currencyIso4217Code2, mediationNetwork);
                    aFLogger.w(aFg1cSDK, "fetched config is not valid (MITM?) refuse to use it.");
                    return AFf1nSDK.FAILURE;
                }
                long jAFAdRevenueData = this.hashCode.AFAdRevenueData();
                StringBuilder sb2 = new StringBuilder("using max-age fallback: ");
                sb2.append(jAFAdRevenueData);
                sb2.append(" seconds");
                aFLogger.v(aFg1cSDK, sb2.toString());
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                AFf1lSDK aFf1lSDK = this.copydefault;
                String str2 = revenue;
                try {
                    try {
                        aFf1lSDK.getMonetizationNetwork.getMediationNetwork("af_remote_config", Base64.encodeToString(body.getCurrencyIso4217Code.getBytes(Charset.defaultCharset()), 2));
                        aFf1lSDK.AFAdRevenueData = aFf1lSDK.getCurrencyIso4217Code;
                        aFf1lSDK.getMonetizationNetwork.getMonetizationNetwork("af_rc_timestamp", jCurrentTimeMillis2);
                        aFf1lSDK.getMonetizationNetwork.getMonetizationNetwork("af_rc_max_age", jAFAdRevenueData);
                        aFf1lSDK.getCurrencyIso4217Code = body;
                        aFf1lSDK.getMediationNetwork = jCurrentTimeMillis2;
                        aFf1lSDK.getRevenue = jAFAdRevenueData;
                        StringBuilder sb3 = new StringBuilder("Config successfully updated, timeToLive: ");
                        sb3.append(jAFAdRevenueData);
                        sb3.append(" seconds");
                        aFLogger.d(aFg1cSDK, sb3.toString());
                        AFAdRevenueData(str2, jCurrentTimeMillis, revenue2.AFAdRevenueData, currencyIso4217Code2, mediationNetwork);
                        return AFf1nSDK.SUCCESS;
                    } catch (IOException e2) {
                        e = e2;
                        revenue = str2;
                        jCurrentTimeMillis = jCurrentTimeMillis;
                        IOException iOException = e;
                        AFLogger aFLogger2 = AFLogger.INSTANCE;
                        AFg1cSDK aFg1cSDK2 = AFg1cSDK.REMOTE_CONTROL;
                        StringBuilder sb4 = new StringBuilder("failed to fetch remote config: ");
                        sb4.append(iOException.getMessage());
                        aFLogger2.e(aFg1cSDK2, sb4.toString(), iOException, true, false, false);
                        getRevenue(revenue, jCurrentTimeMillis, iOException instanceof ParsingException ? ((ParsingException) iOException).getRawResponse() : null, null, null, null, iOException);
                        if (iOException.getCause() instanceof InterruptedIOException) {
                            throw ((InterruptedIOException) iOException.getCause());
                        }
                        return AFf1nSDK.FAILURE;
                    } catch (Throwable th) {
                        th = th;
                        revenue = str2;
                        jCurrentTimeMillis = jCurrentTimeMillis;
                        Throwable th2 = th;
                        AFLogger aFLogger3 = AFLogger.INSTANCE;
                        AFg1cSDK aFg1cSDK3 = AFg1cSDK.REMOTE_CONTROL;
                        StringBuilder sb5 = new StringBuilder("failed to update remote config: ");
                        sb5.append(th2.getMessage());
                        aFLogger3.e(aFg1cSDK3, sb5.toString(), th2, true, false, false);
                        getRevenue(revenue, jCurrentTimeMillis, null, null, null, null, th2);
                        if (th2.getCause() instanceof InterruptedException) {
                            throw ((InterruptedException) th2.getCause());
                        }
                        return AFf1nSDK.FAILURE;
                    }
                } catch (IOException e3) {
                    e = e3;
                    revenue = str2;
                } catch (Throwable th3) {
                    th = th3;
                    revenue = str2;
                }
            } catch (IOException e4) {
                e = e4;
            } catch (Throwable th4) {
                th = th4;
            }
        }
        revenue = null;
        if (revenue == null) {
            AFLogger.INSTANCE.v(AFg1cSDK.REMOTE_CONTROL, "can't create CDN token, skipping fetch config");
            return AFf1nSDK.FAILURE;
        }
        if (this.hashCode.getMediationNetwork()) {
            AFLogger.INSTANCE.d(AFg1cSDK.REMOTE_CONTROL, "active config is valid, skipping fetch");
            return AFf1nSDK.USE_CACHED;
        }
        aFLogger = AFLogger.INSTANCE;
        aFg1cSDK = AFg1cSDK.REMOTE_CONTROL;
        aFLogger.i(aFg1cSDK, "Cached config is expired, updating...");
        mediationNetwork = ((AFd1nSDK) AFd1oSDK.getCurrencyIso4217Code(new Object[]{this.toString, Boolean.valueOf(this.hashCode.getMonetizationNetwork()), Boolean.valueOf(this.hashCode.getRevenue()), revenue, 1500}, 662152322, -662152320, 1500)).getMediationNetwork();
        if (mediationNetwork.isSuccessful()) {
            AFAdRevenueData(revenue, jCurrentTimeMillis, null, null, mediationNetwork);
            StringBuilder sb6 = new StringBuilder("failed to fetch remote config from CDN with status code: ");
            sb6.append(mediationNetwork.getStatusCode());
            aFLogger.w(aFg1cSDK, sb6.toString());
            return AFf1nSDK.FAILURE;
        }
        AFi1wSDK body2 = mediationNetwork.getBody();
        String currencyIso4217Code3 = mediationNetwork.getCurrencyIso4217Code("x-amz-meta-af-auth-v1");
        String currencyIso4217Code4 = mediationNetwork.getCurrencyIso4217Code("CF-Cache-Status");
        mediationNetwork2 = this.copy.getMediationNetwork();
        if (mediationNetwork2 != null) {
        }
        aFLogger.w(aFg1cSDK, "Dev key is not set, SDK is not started.");
        return AFf1nSDK.FAILURE;
    }

    private void getRevenue(String str, long j2, AFd1aSDK<?> aFd1aSDK, AFi1wSDK aFi1wSDK, AFi1ySDK aFi1ySDK, String str2, Throwable th) {
        long j3;
        int statusCode;
        Throwable th2;
        if (aFd1aSDK != null) {
            j3 = aFd1aSDK.getRevenue.getRevenue;
            statusCode = aFd1aSDK.getStatusCode();
        } else {
            j3 = 0;
            statusCode = 0;
        }
        int i2 = statusCode;
        if (th instanceof HttpException) {
            Throwable cause = th.getCause();
            j3 = ((HttpException) th).getMetrics().getRevenue;
            th2 = cause;
        } else {
            th2 = th;
        }
        this.component3 = new AFi1vSDK(aFi1wSDK != null ? aFi1wSDK.getRevenue : null, str, j3, System.currentTimeMillis() - j2, i2, aFi1ySDK, str2, th2);
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    @NonNull
    public final AFe1rSDK getCurrencyIso4217Code() throws Exception {
        try {
            AFf1nSDK aFf1nSDKComponent1 = component1();
            this.component1 = aFf1nSDKComponent1;
            return aFf1nSDKComponent1 == AFf1nSDK.FAILURE ? AFe1rSDK.FAILURE : AFe1rSDK.SUCCESS;
        } catch (InterruptedIOException e2) {
            e = e2;
            AFLogger.INSTANCE.e(AFg1cSDK.REMOTE_CONTROL, "RC update config failed", e, false, false, false);
            this.component1 = AFf1nSDK.FAILURE;
            return AFe1rSDK.TIMEOUT;
        } catch (InterruptedException e3) {
            e = e3;
            AFLogger.INSTANCE.e(AFg1cSDK.REMOTE_CONTROL, "RC update config failed", e, false, false, false);
            this.component1 = AFf1nSDK.FAILURE;
            return AFe1rSDK.TIMEOUT;
        } catch (SocketTimeoutException unused) {
            this.component1 = AFf1nSDK.FAILURE;
            return AFe1rSDK.TIMEOUT;
        }
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public final boolean getMediationNetwork() {
        return false;
    }

    @Override // com.appsflyer.internal.AFe1sSDK
    public final long getMonetizationNetwork() {
        return 1500L;
    }
}
