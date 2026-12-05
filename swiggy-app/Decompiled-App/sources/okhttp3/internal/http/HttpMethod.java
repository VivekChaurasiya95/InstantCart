package okhttp3.internal.http;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.payu.threedsbase.constants.APIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0007¨\u0006\u000e"}, d2 = {"Lokhttp3/internal/http/HttpMethod;", "", "<init>", "()V", "invalidatesCache", "", FirebaseAnalytics.Param.METHOD, "", "requiresRequestBody", "permitsRequestBody", "redirectsWithBody", "redirectsToGet", "isCacheable", AnalyticsAttribute.REQUEST_METHOD_ATTRIBUTE, "okhttp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HttpMethod {

    @NotNull
    public static final HttpMethod INSTANCE = new HttpMethod();

    private HttpMethod() {
    }

    public static final boolean invalidatesCache(@NotNull String method) {
        method.getClass();
        return Intrinsics.e(method, APIConstants.HTTP_REQUEST_TYPE_POST) || Intrinsics.e(method, "PATCH") || Intrinsics.e(method, "PUT") || Intrinsics.e(method, "DELETE") || Intrinsics.e(method, "MOVE");
    }

    public static final boolean permitsRequestBody(@NotNull String method) {
        method.getClass();
        return (Intrinsics.e(method, APIConstants.HTTP_REQUEST_TYPE_GET) || Intrinsics.e(method, "HEAD")) ? false : true;
    }

    public static final boolean requiresRequestBody(@NotNull String method) {
        method.getClass();
        return Intrinsics.e(method, APIConstants.HTTP_REQUEST_TYPE_POST) || Intrinsics.e(method, "PUT") || Intrinsics.e(method, "PATCH") || Intrinsics.e(method, "PROPPATCH") || Intrinsics.e(method, "QUERY") || Intrinsics.e(method, "REPORT");
    }

    public final boolean isCacheable(@NotNull String requestMethod) {
        requestMethod.getClass();
        return Intrinsics.e(requestMethod, APIConstants.HTTP_REQUEST_TYPE_GET) || Intrinsics.e(requestMethod, "QUERY");
    }

    public final boolean redirectsToGet(@NotNull String method) {
        method.getClass();
        return !Intrinsics.e(method, "PROPFIND");
    }

    public final boolean redirectsWithBody(@NotNull String method) {
        method.getClass();
        return Intrinsics.e(method, "PROPFIND");
    }
}
