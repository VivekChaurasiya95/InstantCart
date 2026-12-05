package in.swiggy.android.feature.network;

import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        chain.getClass();
        return chain.proceed(chain.request());
    }
}
