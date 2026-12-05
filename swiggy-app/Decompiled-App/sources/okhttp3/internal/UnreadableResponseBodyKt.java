package okhttp3.internal;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import kotlin.Metadata;
import okhttp3.Response;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0002"}, d2 = {"stripBody", "Lokhttp3/Response;", "okhttp"}, k = 2, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public abstract class UnreadableResponseBodyKt {
    @NotNull
    public static final Response stripBody(@NotNull Response response) {
        response.getClass();
        Response.Builder builderNewBuilder = response.newBuilder();
        UnreadableResponseBody unreadableResponseBody = new UnreadableResponseBody(response.getBody().getMediaType(), response.getBody().getContentLength());
        return (builderNewBuilder == null ? builderNewBuilder.body(unreadableResponseBody) : OkHttp3Instrumentation.body(builderNewBuilder, unreadableResponseBody)).build();
    }
}
