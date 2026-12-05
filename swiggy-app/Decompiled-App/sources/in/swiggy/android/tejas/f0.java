package in.swiggy.android.tejas;

import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public abstract class f0 implements dagger.internal.e {
    public static Retrofit a(Retrofit.Builder builder, in.swiggy.android.tejas.api.a aVar) {
        s.INSTANCE.getClass();
        aVar.getClass();
        ((in.swiggy.android.dependencyconfig.b) aVar).a();
        builder.baseUrl(in.swiggy.android.tejas.network.retrofit.utils.d.DISCOVERY_API_URL_DEFAULT);
        Retrofit retrofitBuild = builder.build();
        retrofitBuild.getClass();
        return retrofitBuild;
    }
}
