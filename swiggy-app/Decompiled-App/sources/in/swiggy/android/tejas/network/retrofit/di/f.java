package in.swiggy.android.tejas.network.retrofit.di;

import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f implements dagger.internal.e {
    public static OkHttpClient.Builder a(OkHttpClient okHttpClient) {
        c.INSTANCE.getClass();
        okHttpClient.getClass();
        OkHttpClient.Builder builderNewBuilder = okHttpClient.newBuilder();
        builderNewBuilder.connectTimeout(30L, TimeUnit.SECONDS);
        TimeUnit timeUnit = TimeUnit.MINUTES;
        builderNewBuilder.readTimeout(3L, timeUnit);
        builderNewBuilder.writeTimeout(5L, timeUnit);
        OkHttpClient.Builder builderRetryOnConnectionFailure = builderNewBuilder.retryOnConnectionFailure(true);
        com.facebook.appevents.internal.e.i(builderRetryOnConnectionFailure);
        return builderRetryOnConnectionFailure;
    }
}
