package in.swiggy.android.network.interceptors;

import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        chain.getClass();
        Request request = chain.request();
        return !StringsKt.K(request.getUrl().getUrl(), "/api/v1/entity/ENTITY_DINEOUT_MENU", false) ? chain.proceed(request) : chain.proceed(request).newBuilder().header("Cache-Control", "public, max-age=21600").removeHeader("Pragma").build();
    }
}
