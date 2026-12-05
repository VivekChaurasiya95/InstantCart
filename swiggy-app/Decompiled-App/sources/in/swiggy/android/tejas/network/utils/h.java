package in.swiggy.android.tejas.network.utils;

import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        return i.a(chain);
    }
}
