package in.swiggy.android.tejas;

import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e0 implements dagger.internal.e {
    public static Retrofit a(Retrofit.Builder builder, in.swiggy.android.tejas.api.a aVar) {
        s.INSTANCE.getClass();
        aVar.getClass();
        builder.baseUrl("https://maps.googleapis.com");
        Retrofit retrofitBuild = builder.build();
        retrofitBuild.getClass();
        return retrofitBuild;
    }
}
