package in.swiggy.android.tejas.network.retrofit.di;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public abstract class j implements dagger.internal.e {
    public static Retrofit.Builder a(OkHttpClient okHttpClient, OkHttpClient okHttpClient2, in.swiggy.android.commons.utils.a aVar) {
        Retrofit.Builder builderClient;
        g.INSTANCE.getClass();
        okHttpClient.getClass();
        okHttpClient2.getClass();
        aVar.getClass();
        Retrofit.Builder builderM = in.swiggy.android.tejas.network.utils.i.m();
        builderM.converterFactories().clear();
        if (((in.swiggy.android.dependencyconfig.d) aVar).g()) {
            builderM.addConverterFactory(in.swiggy.android.tejas.network.utils.i.j());
            builderClient = builderM.client(okHttpClient2);
        } else {
            builderM.addConverterFactory(in.swiggy.android.tejas.network.utils.i.k());
            builderClient = builderM.client(okHttpClient);
        }
        builderClient.getClass();
        return builderClient;
    }
}
