package in.swiggy.android.tejas.network.retrofit.di;

import okhttp3.Cache;
import okhttp3.Dns;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d implements dagger.internal.e {
    public static OkHttpClient a(Dns dns, Cache cache, OkHttpClient.Builder builder) {
        c.INSTANCE.getClass();
        dns.getClass();
        cache.getClass();
        builder.getClass();
        builder.dns(dns);
        builder.cache(cache);
        builder.retryOnConnectionFailure(true);
        in.swiggy.android.tejas.network.utils.m.INSTANCE.getClass();
        in.swiggy.android.tejas.network.utils.m.a(builder);
        OkHttpClient okHttpClientBuild = builder.build();
        com.facebook.appevents.internal.e.i(okHttpClientBuild);
        return okHttpClientBuild;
    }
}
