package in.swiggy.android.network.interceptors;

import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f60213a;

    public b(in.swiggy.android.repositories.interfaces.a aVar) {
        aVar.getClass();
        this.f60213a = aVar;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        chain.getClass();
        Request request = chain.request();
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) this.f60213a;
        if (fVar.j()) {
            in.swiggy.android.tejas.network.utils.i iVar = in.swiggy.android.tejas.network.utils.i.INSTANCE;
            Request.Builder builderNewBuilder = request.newBuilder();
            String strQ = fVar.q();
            strQ.getClass();
            iVar.getClass();
            in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "x-swiggy-auth", strQ);
            request = OkHttp3Instrumentation.build(builderNewBuilder);
        }
        Response responseProceed = chain.proceed(request);
        if (com.google.android.play.core.appupdate.b.v0(Response.header$default(responseProceed, "x-clear-swiggy-auth", null, 2, null))) {
            fVar.d0("");
            return responseProceed;
        }
        if (com.google.android.play.core.appupdate.b.v0(Response.header$default(responseProceed, "x-swiggy-auth", null, 2, null))) {
            fVar.d0(Response.header$default(responseProceed, "x-swiggy-auth", null, 2, null));
        }
        return responseProceed;
    }
}
