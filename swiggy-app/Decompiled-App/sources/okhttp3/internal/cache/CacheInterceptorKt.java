package okhttp3.internal.cache;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.payu.threedsbase.constants.APIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.internal.http.HttpMethod;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0002¨\u0006\u0002"}, d2 = {"requestForCache", "Lokhttp3/Request;", "okhttp"}, k = 2, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public abstract class CacheInterceptorKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Request requestForCache(Request request) {
        HttpUrl cacheUrlOverride = request.getCacheUrlOverride();
        if (cacheUrlOverride == null) {
            return request;
        }
        if (!HttpMethod.INSTANCE.isCacheable(request.getMethod()) && !Intrinsics.e(request.getMethod(), APIConstants.HTTP_REQUEST_TYPE_POST)) {
            return request;
        }
        Request.Builder builderCacheUrlOverride = request.newBuilder().get().url(cacheUrlOverride).cacheUrlOverride(null);
        return builderCacheUrlOverride == null ? builderCacheUrlOverride.build() : OkHttp3Instrumentation.build(builderCacheUrlOverride);
    }
}
