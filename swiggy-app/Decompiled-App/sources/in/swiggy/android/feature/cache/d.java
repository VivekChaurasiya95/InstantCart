package in.swiggy.android.feature.cache;

import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f47808a;

    public d(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.f47808a = sharedPreferences;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        chain.getClass();
        Request request = chain.request();
        SharedPreferences sharedPreferences = this.f47808a;
        sharedPreferences.getClass();
        String string = sharedPreferences.getString("cached_current_allotment", null);
        if (string == null) {
            string = "";
        }
        if (string.equals("new_experiment")) {
            Request.Builder builderAddHeader = request.newBuilder().removeHeader("Cache-Control").addHeader("Cache-Control", "no-store");
            request = builderAddHeader == null ? builderAddHeader.build() : OkHttp3Instrumentation.build(builderAddHeader);
        }
        return chain.proceed(request);
    }
}
