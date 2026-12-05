package retrofit2;

import androidx.camera.camera2.internal.l;
import com.google.gson.internal.c;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.util.Objects;
import okhttp3.Headers;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public final class Response<T> {
    private final T body;
    private final ResponseBody errorBody;
    private final okhttp3.Response rawResponse;

    private Response(okhttp3.Response response, T t, ResponseBody responseBody) {
        this.rawResponse = response;
        this.body = t;
        this.errorBody = responseBody;
    }

    public static <T> Response<T> error(int i2, ResponseBody responseBody) {
        Objects.requireNonNull(responseBody, "body == null");
        if (i2 < 400) {
            c.t(l.i(i2, "code < 400: "));
            return null;
        }
        okhttp3.Response.Builder builderProtocol = OkHttp3Instrumentation.body(new okhttp3.Response.Builder(), new OkHttpCall.NoContentResponseBody(responseBody.contentType(), responseBody.contentLength())).code(i2).message("Response.error()").protocol(Protocol.HTTP_1_1);
        Request.Builder builderUrl = new Request.Builder().url("http://localhost/");
        return error(responseBody, builderProtocol.request(builderUrl == null ? builderUrl.build() : OkHttp3Instrumentation.build(builderUrl)).build());
    }

    public static <T> Response<T> success(T t) {
        okhttp3.Response.Builder builderProtocol = new okhttp3.Response.Builder().code(200).message(in.swiggy.android.tejas.oldapi.models.googleplace.c.OK_RESPONSE).protocol(Protocol.HTTP_1_1);
        Request.Builder builderUrl = new Request.Builder().url("http://localhost/");
        return success(t, builderProtocol.request(builderUrl == null ? builderUrl.build() : OkHttp3Instrumentation.build(builderUrl)).build());
    }

    public T body() {
        return this.body;
    }

    public int code() {
        return this.rawResponse.getCode();
    }

    public ResponseBody errorBody() {
        return this.errorBody;
    }

    public Headers headers() {
        return this.rawResponse.getHeaders();
    }

    public boolean isSuccessful() {
        return this.rawResponse.getIsSuccessful();
    }

    public String message() {
        return this.rawResponse.getMessage();
    }

    public String toString() {
        return this.rawResponse.toString();
    }

    public static <T> Response<T> success(T t, okhttp3.Response response) {
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.getIsSuccessful()) {
            return new Response<>(response, t, null);
        }
        c.t("rawResponse must be successful response");
        return null;
    }

    public static <T> Response<T> error(ResponseBody responseBody, okhttp3.Response response) {
        Objects.requireNonNull(responseBody, "body == null");
        Objects.requireNonNull(response, "rawResponse == null");
        if (!response.getIsSuccessful()) {
            return new Response<>(response, null, responseBody);
        }
        c.t("rawResponse should not be successful response");
        return null;
    }
}
