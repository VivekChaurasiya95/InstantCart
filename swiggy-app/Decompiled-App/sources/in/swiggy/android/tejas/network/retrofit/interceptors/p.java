package in.swiggy.android.tejas.network.retrofit.interceptors;

import in.swiggy.android.commons.exceptions.NetworkConnectionException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Interceptor {

    @NotNull
    private final in.swiggy.android.tejas.network.utils.e networkUtils;

    public p(in.swiggy.android.tejas.network.utils.f fVar) {
        this.networkUtils = fVar;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws NetworkConnectionException {
        chain.getClass();
        Request request = chain.request();
        if (((in.swiggy.android.tejas.network.utils.f) this.networkUtils).a()) {
            return chain.proceed(request);
        }
        throw new NetworkConnectionException();
    }
}
