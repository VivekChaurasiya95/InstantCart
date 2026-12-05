package in.swiggy.android.dagger;

import okhttp3.HttpUrl;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public abstract class v6 implements dagger.internal.e {
    public static in.swiggy.android.dineout.api.c a(Retrofit.Builder builder) {
        Object objCreate = builder.baseUrl(HttpUrl.INSTANCE.get("https://dinersone-proxy.swiggy.com")).build().create(in.swiggy.android.dineout.api.c.class);
        objCreate.getClass();
        return (in.swiggy.android.dineout.api.c) objCreate;
    }
}
