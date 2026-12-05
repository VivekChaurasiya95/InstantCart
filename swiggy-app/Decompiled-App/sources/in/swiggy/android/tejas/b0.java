package in.swiggy.android.tejas;

import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b0 implements dagger.internal.e {
    public static Retrofit a(Retrofit.Builder builder, in.swiggy.android.tejas.api.a aVar) {
        s.INSTANCE.getClass();
        aVar.getClass();
        ((in.swiggy.android.dependencyconfig.b) aVar).b.getClass();
        builder.baseUrl("https://dash.swiggy.com");
        builder.addConverterFactory(in.swiggy.android.tejas.network.utils.i.f());
        Retrofit retrofitBuild = builder.build();
        retrofitBuild.getClass();
        return retrofitBuild;
    }
}
