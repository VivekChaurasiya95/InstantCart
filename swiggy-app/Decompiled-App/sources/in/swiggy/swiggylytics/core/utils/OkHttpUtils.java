package in.swiggy.swiggylytics.core.utils;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.swiggylytics.core.interceptors.GzipInterceptor;
import in.swiggy.swiggylytics.core.interfaces.IConfigManager;
import in.swiggy.swiggylytics.core.interfaces.ILogger;
import in.swiggy.swiggylytics.core.interfaces.SwiggyOkHttpClientBuilderProvider;
import in.swiggy.swiggylytics.core.models.NetworkResponse;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class OkHttpUtils {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static OkHttpClient f85716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static OkHttpUtils f85717e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaType f85718a = MediaType.parse("application/json; charset=utf-8");
    public final OkHttpClient b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ILogger f85719c;

    public OkHttpUtils(OkHttpClient okHttpClient, IConfigManager iConfigManager, ILogger iLogger, Context context) {
        this.b = okHttpClient == null ? a(iConfigManager, context) : okHttpClient;
        this.f85719c = iLogger;
    }

    public static OkHttpClient a(final IConfigManager iConfigManager, Context context) {
        if (f85716d == null) {
            Object applicationContext = context != null ? context.getApplicationContext() : null;
            if ((applicationContext instanceof SwiggyOkHttpClientBuilderProvider ? ((SwiggyOkHttpClientBuilderProvider) applicationContext).c() : null) != null) {
                Object applicationContext2 = context != null ? context.getApplicationContext() : null;
                OkHttpClient.Builder builderC = applicationContext2 instanceof SwiggyOkHttpClientBuilderProvider ? ((SwiggyOkHttpClientBuilderProvider) applicationContext2).c() : null;
                Objects.requireNonNull(builderC);
                OkHttpClient.Builder builderRetryOnConnectionFailure = builderC.retryOnConnectionFailure(true);
                long jD = iConfigManager != null ? iConfigManager.d() : 15000L;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                OkHttpClient.Builder builderAddInterceptor = builderRetryOnConnectionFailure.connectTimeout(jD, timeUnit).readTimeout(iConfigManager != null ? iConfigManager.d() : 15000L, timeUnit).writeTimeout(iConfigManager != null ? iConfigManager.d() : 15000L, timeUnit).addInterceptor(new Interceptor() { // from class: in.swiggy.swiggylytics.core.utils.a
                    @Override // okhttp3.Interceptor
                    public final Response intercept(Interceptor.Chain chain) throws IOException {
                        Request.Builder builderAddHeader = chain.request().newBuilder().addHeader(Constants.Network.CONTENT_TYPE_HEADER, "application/json");
                        Request requestBuild = builderAddHeader == null ? builderAddHeader.build() : OkHttp3Instrumentation.build(builderAddHeader);
                        Response responseProceed = chain.proceed(requestBuild);
                        IConfigManager iConfigManager2 = iConfigManager;
                        int iK = iConfigManager2 != null ? iConfigManager2.k() : 2;
                        int i2 = 0;
                        while (!responseProceed.getIsSuccessful() && i2 < iK) {
                            i2++;
                            responseProceed = chain.proceed(requestBuild);
                        }
                        return responseProceed;
                    }
                });
                builderAddInterceptor.addInterceptor(new GzipInterceptor(context));
                f85716d = builderAddInterceptor.build();
            }
        }
        return f85716d;
    }

    public final NetworkResponse b(String str, String str2) {
        Request.Builder builderPost = new Request.Builder().url(str).post(RequestBody.create(this.f85718a, str2));
        Request requestBuild = builderPost == null ? builderPost.build() : OkHttp3Instrumentation.build(builderPost);
        OkHttpClient okHttpClient = this.b;
        Response responseExecute = (okHttpClient == null ? okHttpClient.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClient, requestBuild)).execute();
        int code = responseExecute.getCode();
        if (responseExecute.getBody() != null) {
            responseExecute.getBody().string();
        }
        NetworkResponse networkResponse = new NetworkResponse();
        networkResponse.f85628a = code;
        return networkResponse;
    }
}
