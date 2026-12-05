package in.swiggy.android.tejas.network.retrofit.interceptors;

import java.io.IOException;
import java.lang.reflect.Method;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import retrofit2.Invocation;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws InterruptedException, IOException {
        Method method;
        in.swiggy.android.tejas.network.utils.d dVar;
        Response responseProceed;
        chain.getClass();
        Request request = chain.request();
        Invocation invocation = (Invocation) request.tag(Invocation.class);
        if (invocation == null || (method = invocation.method()) == null || (dVar = (in.swiggy.android.tejas.network.utils.d) method.getAnnotation(in.swiggy.android.tejas.network.utils.d.class)) == null) {
            return chain.proceed(request);
        }
        int iMaxRetries = dVar.maxRetries();
        int i2 = 0;
        if (iMaxRetries < 0) {
            iMaxRetries = 0;
        }
        while (true) {
            responseProceed = chain.proceed(request);
            if (responseProceed.getIsSuccessful() || i2 >= iMaxRetries) {
                break;
            }
            responseProceed.close();
            if (dVar.delayMs() > 0) {
                long jDelayMs = dVar.delayMs();
                long jMaxDelayMs = dVar.maxDelayMs();
                long jPow = (long) (Math.pow(2.0d, i2) * jDelayMs);
                if (jMaxDelayMs > 0) {
                    jPow = Math.min(jPow, jMaxDelayMs);
                }
                Thread.sleep(jPow);
            }
            i2++;
        }
        return responseProceed;
    }
}
