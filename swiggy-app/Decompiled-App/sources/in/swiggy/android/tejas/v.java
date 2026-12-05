package in.swiggy.android.tejas;

import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public abstract class v implements dagger.internal.e {
    public static Retrofit a(Retrofit.Builder builder, in.swiggy.android.tejas.api.a aVar) {
        s.INSTANCE.getClass();
        aVar.getClass();
        return com.google.android.gms.internal.mlkit_genai_prompt.a.k(((in.swiggy.android.dependencyconfig.b) aVar).b, builder, "https://fulfillment-middleware.swiggy.com");
    }
}
