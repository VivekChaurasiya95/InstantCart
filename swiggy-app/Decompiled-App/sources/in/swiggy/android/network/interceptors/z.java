package in.swiggy.android.network.interceptors;

import java.util.concurrent.TimeUnit;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class z implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        chain.getClass();
        boolean zK = StringsKt.K(chain.request().getUrl().encodedPath(), "chat_bot", false);
        boolean zK2 = StringsKt.K(chain.request().getUrl().encodedPath(), "instamart/search", false);
        boolean zK3 = StringsKt.K(chain.request().getUrl().encodedPath(), "ai-search", false);
        if (!zK && !zK2 && !zK3) {
            return chain.proceed(chain.request());
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (zK) {
            return chain.withReadTimeout(40, timeUnit).withConnectTimeout(10, timeUnit).proceed(chain.request());
        }
        return zK2 ? chain.withReadTimeout(20, timeUnit).withConnectTimeout(30, timeUnit).proceed(chain.request()) : chain.withReadTimeout(20, timeUnit).proceed(chain.request());
    }
}
