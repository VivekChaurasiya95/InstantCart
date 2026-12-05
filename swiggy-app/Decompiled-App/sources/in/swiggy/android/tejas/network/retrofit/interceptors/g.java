package in.swiggy.android.tejas.network.retrofit.interceptors;

import android.app.Application;
import com.facebook.network.connectionclass.ConnectionQuality;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Interceptor {

    @NotNull
    private Application mApp;

    public g(Application application) {
        application.getClass();
        this.mApp = application;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        String strName;
        chain.getClass();
        Request request = chain.request();
        ConnectionQuality connectionQualityC = com.bumptech.glide.manager.q.d().c(this.mApp);
        in.swiggy.android.tejas.network.utils.i iVar = in.swiggy.android.tejas.network.utils.i.INSTANCE;
        Request.Builder builderNewBuilder = request.newBuilder();
        if (connectionQualityC == null || (strName = connectionQualityC.name()) == null) {
            strName = "UNKNOWN";
        }
        iVar.getClass();
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "X-NETWORK-QUALITY", strName);
        return chain.proceed(OkHttp3Instrumentation.build(builderNewBuilder));
    }
}
