package in.swiggy.android.tejas.network.retrofit.interceptors;

import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.util.Constants;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements Interceptor {

    @NotNull
    private final String acceptType = "application/x-protobuf";

    @NotNull
    private final String contentType = "application/x-protobuf";

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        chain.getClass();
        in.swiggy.android.tejas.network.utils.i iVar = in.swiggy.android.tejas.network.utils.i.INSTANCE;
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        String str = this.acceptType;
        iVar.getClass();
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "Accept", str);
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, Constants.Network.CONTENT_TYPE_HEADER, this.contentType);
        return chain.proceed(OkHttp3Instrumentation.build(builderNewBuilder));
    }
}
