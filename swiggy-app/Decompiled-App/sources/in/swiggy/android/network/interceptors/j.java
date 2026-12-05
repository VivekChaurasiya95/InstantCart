package in.swiggy.android.network.interceptors;

import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f60235a;

    public j(in.swiggy.android.repositories.interfaces.a aVar) {
        aVar.getClass();
        this.f60235a = aVar;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        chain.getClass();
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        in.swiggy.android.tejas.network.utils.i iVar = in.swiggy.android.tejas.network.utils.i.INSTANCE;
        String strL = ((in.swiggy.android.repositories.saveablecontexts.f) this.f60235a).L();
        strL.getClass();
        String string = StringsKt.u0(strL).toString();
        iVar.getClass();
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, string);
        return chain.proceed(OkHttp3Instrumentation.build(builderNewBuilder));
    }
}
