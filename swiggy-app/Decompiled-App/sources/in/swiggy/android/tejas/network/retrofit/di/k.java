package in.swiggy.android.tejas.network.retrofit.di;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public abstract class k implements dagger.internal.e {
    public static Retrofit.Builder a(OkHttpClient.Builder builder) {
        g.INSTANCE.getClass();
        Retrofit.Builder builderClient = in.swiggy.android.tejas.network.utils.i.m().client(builder.build());
        builderClient.getClass();
        return builderClient;
    }
}
