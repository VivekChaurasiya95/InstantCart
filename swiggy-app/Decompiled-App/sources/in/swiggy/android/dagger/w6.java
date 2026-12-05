package in.swiggy.android.dagger;

import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public abstract class w6 implements dagger.internal.e {
    public static in.swiggy.android.dineout.api.e a(Retrofit.Builder builder, in.swiggy.android.tejas.api.a aVar) {
        aVar.getClass();
        ((in.swiggy.android.dependencyconfig.b) aVar).a();
        Object objCreate = builder.baseUrl(in.swiggy.android.tejas.network.retrofit.utils.d.DISCOVERY_API_URL_DEFAULT).build().create(in.swiggy.android.dineout.api.e.class);
        objCreate.getClass();
        return (in.swiggy.android.dineout.api.e) objCreate;
    }
}
