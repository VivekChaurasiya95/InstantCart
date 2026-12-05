package in.swiggy.android.tejas;

import in.swiggy.android.swiggylynx.ui.LynxData;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public abstract class i0 implements dagger.internal.e {
    public static Retrofit a(Retrofit.Builder builder, in.swiggy.android.tejas.api.a aVar) {
        s.INSTANCE.getClass();
        aVar.getClass();
        return com.google.android.gms.internal.mlkit_genai_prompt.a.k(((in.swiggy.android.dependencyconfig.b) aVar).b, builder, LynxData.DEFAULT_URL);
    }
}
