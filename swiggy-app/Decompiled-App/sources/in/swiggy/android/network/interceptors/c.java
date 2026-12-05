package in.swiggy.android.network.interceptors;

import android.os.SystemClock;
import com.amazonaws.waf.mobilesdk.publicmodel.SDKError;
import com.amazonaws.waf.mobilesdk.publicmodel.WAFToken;
import com.amazonaws.waf.mobilesdk.token.WAFTokenProvider;
import com.amazonaws.waf.mobilesdk.token.WAFTokenResultCallback;
import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.network.waf.d f60226a;
    public final ConcurrentHashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f60227c;

    public c(in.swiggy.android.network.waf.d dVar) {
        dVar.getClass();
        this.f60226a = dVar;
        this.b = new ConcurrentHashMap();
        this.f60227c = new AtomicBoolean(false);
    }

    public static Request a(Request request) {
        Request.Builder builderAddHeader = request.newBuilder().addHeader("faw-flags", "1354");
        return builderAddHeader == null ? builderAddHeader.build() : OkHttp3Instrumentation.build(builderAddHeader);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0048  */
    public final Response b(Interceptor.Chain chain, int i2) throws IOException {
        String value;
        Long lValueOf;
        Request requestA;
        String str;
        Request request = chain.request();
        in.swiggy.android.network.waf.d dVar = this.f60226a;
        Lazy lazy = dVar.f60300l;
        ConcurrentHashMap concurrentHashMap = dVar.f60297i;
        Boolean bool = (Boolean) lazy.getF87262a();
        bool.getClass();
        if (com.facebook.appevents.j.C(bool)) {
            return chain.proceed(a(request));
        }
        String host = request.getUrl().getHost();
        String strEncodedPath = request.getUrl().encodedPath();
        boolean z = i2 != 0;
        host.getClass();
        WAFTokenProvider wAFTokenProvider = (WAFTokenProvider) concurrentHashMap.get(host);
        if (wAFTokenProvider == null) {
            value = null;
        } else if (z) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            wAFTokenProvider.onTokenReady(new WAFTokenResultCallback() { // from class: in.swiggy.android.network.waf.a
                @Override // com.amazonaws.waf.mobilesdk.token.WAFTokenResultCallback
                public final void onTokenResult(WAFToken wAFToken, SDKError sDKError) {
                    ref$ObjectRef.f87429a = wAFToken != null ? wAFToken.getValue() : null;
                    countDownLatch.countDown();
                }
            });
            try {
                if (countDownLatch.await(3L, TimeUnit.SECONDS)) {
                    value = (String) ref$ObjectRef.f87429a;
                } else {
                    value = null;
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            WAFToken token = wAFTokenProvider.getToken();
            if (token != null) {
                value = token.getValue();
            } else {
                value = null;
            }
        }
        if (value == null || StringsKt.T(value)) {
            ConcurrentHashMap concurrentHashMap2 = this.b;
            Object atomicBoolean = concurrentHashMap2.get(host);
            if (atomicBoolean == null) {
                atomicBoolean = new AtomicBoolean(false);
                concurrentHashMap2.put(host, atomicBoolean);
            }
            if (((AtomicBoolean) atomicBoolean).compareAndSet(false, true)) {
                IFeatureFlags iFeatureFlags = dVar.b;
                String value2 = iFeatureFlags.getValue("disc_waf_integration_url");
                if (value2 == null) {
                    value2 = "https://b67f7794189c.edge.sdk.awswaf.com/b67f7794189c/81993554fef1/";
                }
                String value3 = iFeatureFlags.getValue("dash_waf_integration_url");
                if (value3 == null) {
                    value3 = "https://b67f7794189c.edge.sdk.awswaf.com/b67f7794189c/7b9f3ea016ba/";
                }
                String value4 = iFeatureFlags.getValue("profile_waf_integration_url");
                if (value4 == null) {
                    value4 = "https://b67f7794189c.edge.sdk.awswaf.com/b67f7794189c/344426cad026/";
                }
                MapBuilder mapBuilder = new MapBuilder();
                mapBuilder.put("disc.swiggy.com", value2);
                mapBuilder.put("dash.swiggy.com", value3);
                mapBuilder.put("profile.swiggy.com", value4);
                String str2 = mapBuilder.b().containsKey(host) ? "token_not_ready" : "no_provider_for_host";
                Long l2 = (Long) dVar.f60299k.get(host);
                if (l2 != null) {
                    lValueOf = Long.valueOf(SystemClock.elapsedRealtime() - l2.longValue());
                } else {
                    lValueOf = null;
                }
                in.swiggy.android.network.waf.e eVarB = dVar.b();
                eVarB.getClass();
                strEncodedPath.getClass();
                LinkedHashMap linkedHashMapI = p0.i(new Pair("domain", host), new Pair(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, str2));
                if (strEncodedPath.length() > 0) {
                    linkedHashMapI.put(AnalyticsAttribute.REQUEST_PATH_ATTRIBUTE, strEncodedPath);
                }
                if (lValueOf != null) {
                    linkedHashMapI.put("elapsedSinceProviderInitMs", lValueOf);
                }
                eVarB.f60302a.a("aws_waf_missing_token", linkedHashMapI);
            }
            requestA = a(request);
        } else {
            Request.Builder builderAddHeader = request.newBuilder().addHeader("faw-flags", "1354").addHeader("x-aws-waf-token", value);
            requestA = builderAddHeader == null ? builderAddHeader.build() : OkHttp3Instrumentation.build(builderAddHeader);
        }
        Response responseProceed = chain.proceed(requestA);
        if (responseProceed.getCode() == 202) {
            String strHeader$default = Response.header$default(responseProceed, "x-amzn-waf-action", null, 2, null);
            str = strHeader$default != null ? strHeader$default : "";
            in.swiggy.android.network.waf.e eVarB2 = dVar.b();
            eVarB2.getClass();
            strEncodedPath.getClass();
            eVarB2.f60302a.a("aws_waf_action", p0.i(new Pair("domain", host), new Pair("action", str), new Pair("retryCount", Integer.valueOf(i2)), new Pair(AnalyticsAttribute.REQUEST_PATH_ATTRIBUTE, strEncodedPath)));
            if (i2 == 0 && (str.equals("challenge") || ((value == null || StringsKt.T(value)) && concurrentHashMap.containsKey(host)))) {
                return b(chain, i2 + 1);
            }
            if (i2 > 0 && ((Boolean) dVar.f60301m.getF87262a()).booleanValue()) {
                return responseProceed.newBuilder().code(in.swiggy.android.tejas.r.ERROR_CODE_INTERNAL_SECONDARY).build();
            }
        } else if (responseProceed.getCode() == 403) {
            in.swiggy.android.network.waf.e eVarB3 = dVar.b();
            String strHeader$default2 = Response.header$default(responseProceed, "X-Amzn-Waf-Rate-Limit", null, 2, null);
            str = strHeader$default2 != null ? strHeader$default2 : "";
            eVarB3.getClass();
            strEncodedPath.getClass();
            eVarB3.f60302a.a("aws_waf_label", p0.i(new Pair("domain", host), new Pair(Constants.ScionAnalytics.PARAM_LABEL, str), new Pair("retryCount", Integer.valueOf(i2)), new Pair(AnalyticsAttribute.REQUEST_PATH_ATTRIBUTE, strEncodedPath)));
        } else if (responseProceed.getIsSuccessful()) {
            try {
                c(host, responseProceed, strEncodedPath);
            } catch (Exception e2) {
                LogInstrumentation.e("AWSWAF", "Failed to log WAF rate-limit response", e2);
            }
        }
        return responseProceed;
    }

    public final void c(String str, Response response, String str2) {
        String strHeader$default = Response.header$default(response, "X-Amzn-Waf-Rate-Limit", null, 2, null);
        if (strHeader$default == null || StringsKt.T(strHeader$default) || !this.f60227c.compareAndSet(false, true)) {
            return;
        }
        in.swiggy.android.network.waf.e eVarB = this.f60226a.b();
        eVarB.getClass();
        str2.getClass();
        LinkedHashMap linkedHashMapI = p0.i(new Pair("domain", str), new Pair(Constants.ScionAnalytics.PARAM_LABEL, strHeader$default));
        if (str2.length() > 0) {
            linkedHashMapI.put(AnalyticsAttribute.REQUEST_PATH_ATTRIBUTE, str2);
        }
        eVarB.f60302a.a("aws_waf_rate_limit_on_success", linkedHashMapI);
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws Exception {
        chain.getClass();
        String strEncodedPath = chain.request().getUrl().encodedPath();
        try {
            return b(chain, 0);
        } catch (Exception e2) {
            this.f60226a.b().a("interceptor", String.valueOf(e2.getMessage()), strEncodedPath);
            if (e2 instanceof IOException) {
                throw e2;
            }
            return chain.proceed(a(chain.request()));
        }
    }
}
