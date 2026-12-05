package in.swiggy.android.tejas.network.retrofit.di;

import okhttp3.OkHttpClient;
import okhttp3.brotli.BrotliInterceptor;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public abstract class n implements dagger.internal.e {
    public static Retrofit.Builder a(OkHttpClient.Builder builder, in.swiggy.android.tejas.network.retrofit.utils.d dVar) {
        g.INSTANCE.getClass();
        dVar.getClass();
        Retrofit.Builder builderM = in.swiggy.android.tejas.network.utils.i.m();
        if (dVar.i()) {
            builder.addInterceptor(BrotliInterceptor.INSTANCE);
        }
        in.swiggy.android.tejas.network.utils.m.INSTANCE.getClass();
        in.swiggy.android.tejas.network.utils.m.a(builder);
        Retrofit.Builder builderClient = builderM.client(builder.build());
        builderClient.getClass();
        return builderClient;
    }
}
