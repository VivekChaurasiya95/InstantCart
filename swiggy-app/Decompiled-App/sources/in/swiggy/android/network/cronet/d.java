package in.swiggy.android.network.cronet;

import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f60205a;
    public final Lazy b;

    public d(c cVar) {
        cVar.getClass();
        this.f60205a = cVar;
        this.b = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 14));
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Response responseIntercept;
        chain.getClass();
        try {
            com.google.net.cronet.okhttptransport.d dVar = (com.google.net.cronet.okhttptransport.d) this.b.getF87262a();
            if (dVar != null && (responseIntercept = dVar.intercept(chain)) != null) {
                return responseIntercept;
            }
            return chain.proceed(chain.request());
        } catch (Exception e2) {
            c cVar = this.f60205a;
            cVar.getClass();
            if (!(e2 instanceof IOException)) {
                int i2 = cVar.f60204e + 1;
                cVar.f60204e = i2;
                if (i2 > 5) {
                    cVar.b.u();
                    cVar.f60201a.a("cronet_disabled", p0.i(new Pair("message", String.valueOf(e2.getMessage()))));
                }
            }
            return chain.proceed(chain.request());
        }
    }
}
