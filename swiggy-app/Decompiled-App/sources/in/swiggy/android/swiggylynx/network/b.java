package in.swiggy.android.swiggylynx.network;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.util.Constants;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final a Companion = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List f64917d = z.c("https://profile.swiggy.com/api/v1/catering/irctc/journey");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OkHttpClient f64918a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f64919c;

    public b(OkHttpClient okHttpClient, IFeatureFlags iFeatureFlags) {
        okHttpClient.getClass();
        iFeatureFlags.getClass();
        this.f64918a = okHttpClient;
        this.b = iFeatureFlags;
        this.f64919c = LazyKt.lazy(new in.swiggy.android.searchresults.shimmer.a(this, 11));
    }

    public static WebResourceResponse b(Response response) {
        Charset charset;
        ResponseBody body = response.getBody();
        String string = null;
        InputStream inputStreamByteStream = body != null ? body.byteStream() : null;
        ResponseBody body2 = response.getBody();
        MediaType mediaType = body2 != null ? body2.getMediaType() : null;
        String type = mediaType != null ? mediaType.getType() : null;
        String subtype = mediaType != null ? mediaType.getSubtype() : null;
        if (type == null || !(!StringsKt.T(type))) {
            type = null;
        }
        if (subtype != null && (!StringsKt.T(subtype))) {
            type = w.m(type, RemoteSettings.FORWARD_SLASH_STRING, subtype);
        }
        String str = type;
        if (mediaType != null && (charset = mediaType.charset(null)) != null) {
            string = charset.toString();
        }
        return new WebResourceResponse(str, string, response.getCode(), response.getMessage(), p0.n(response.getHeaders()), inputStreamByteStream);
    }

    public final Response a(WebResourceRequest webResourceRequest) {
        Headers.Builder builder = new Headers.Builder();
        Map<String, String> requestHeaders = webResourceRequest.getRequestHeaders();
        requestHeaders.getClass();
        for (Map.Entry<String, String> entry : requestHeaders.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            key.getClass();
            value.getClass();
            builder.add(key, value);
        }
        builder.add("engine", "okhttp");
        String str = webResourceRequest.getRequestHeaders().get(Constants.Network.CONTENT_TYPE_HEADER);
        RequestBody requestBodyCreate$default = null;
        MediaType mediaType = str != null ? MediaType.INSTANCE.parse(str) : null;
        String method = webResourceRequest.getMethod();
        method.getClass();
        String upperCase = method.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        int iHashCode = upperCase.hashCode();
        if (iHashCode == 79599 ? upperCase.equals("PUT") : iHashCode == 2461856 ? upperCase.equals(APIConstants.HTTP_REQUEST_TYPE_POST) : iHashCode == 75900968 && upperCase.equals("PATCH")) {
            requestBodyCreate$default = RequestBody.Companion.create$default(RequestBody.INSTANCE, mediaType, new byte[0], 0, 0, 12, (Object) null);
        }
        Request.Builder builder2 = new Request.Builder();
        String string = webResourceRequest.getUrl().toString();
        string.getClass();
        Request.Builder builderUrl = builder2.url(string);
        String method2 = webResourceRequest.getMethod();
        method2.getClass();
        Request.Builder builderHeaders = builderUrl.method(method2, requestBodyCreate$default).headers(builder.build());
        Request requestBuild = builderHeaders == null ? builderHeaders.build() : OkHttp3Instrumentation.build(builderHeaders);
        OkHttpClient okHttpClient = this.f64918a;
        return (okHttpClient == null ? okHttpClient.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClient, requestBuild)).execute();
    }
}
