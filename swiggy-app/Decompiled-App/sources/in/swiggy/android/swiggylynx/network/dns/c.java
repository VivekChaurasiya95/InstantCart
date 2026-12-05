package in.swiggy.android.swiggylynx.network.dns;

import okhttp3.Dns;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c implements dagger.internal.e {
    public static OkHttpClient a(Dns dns, OkHttpClient.Builder builder) {
        dns.getClass();
        builder.dns(dns);
        OkHttpClient okHttpClientBuild = builder.build();
        com.facebook.appevents.internal.e.i(okHttpClientBuild);
        return okHttpClientBuild;
    }
}
