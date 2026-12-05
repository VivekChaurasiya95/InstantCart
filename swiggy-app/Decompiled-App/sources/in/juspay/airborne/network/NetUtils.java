package in.juspay.airborne.network;

import android.content.Context;
import androidx.activity.a;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.util.Constants;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import in.juspay.airborne.TrackerCallback;
import in.juspay.airborne.security.HyperSSLSocketFactory;
import in.swiggy.android.tejas.oldapi.models.order.t;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLEncoder;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.g;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class NetUtils {
    private static final String HTTP_CACHE_NAME = "hyper-http-cache";
    private static final String TAG = "NetUtils";
    private int connectionTimeout;
    private int readTimeout;
    private String sessionId;
    private SSLSocketFactory sslSocketFactory;
    private static final MediaType MEDIA_TYPE_TEXT = MediaType.parse("text/plain");
    public static OkHttpClient DEFAULT_HTTP_CLIENT = null;
    private boolean trackMetrics = false;
    private final NetworkSummarizer networkSummarizer = new NetworkSummarizer();

    public NetUtils(int i2, int i3, boolean z, Context context) throws NoSuchAlgorithmException, KeyManagementException {
        this.connectionTimeout = i2;
        this.readTimeout = i3;
        if (DEFAULT_HTTP_CLIENT == null) {
            DEFAULT_HTTP_CLIENT = buildHttpClient(context);
        }
        OkHttpClient.Builder builderNewBuilder = DEFAULT_HTTP_CLIENT.newBuilder();
        long j2 = i3;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        builderNewBuilder.readTimeout(j2, timeUnit).connectTimeout(i2, timeUnit).build();
        this.sslSocketFactory = new JuspaySSLSocketFactory();
    }

    private OkHttpClient buildHttpClient(Context context) {
        return new OkHttpClient.Builder().cache(new Cache(context.getDir(HTTP_CACHE_NAME, 0), 10485760L)).followSslRedirects(false).build();
    }

    private RequestBody createRequestBody(@NonNull final byte[] bArr, final String str) {
        return new RequestBody() { // from class: in.juspay.airborne.network.NetUtils.1
            @Override // okhttp3.RequestBody
            /* JADX INFO: renamed from: contentType */
            public MediaType get$contentType() {
                String str2 = str;
                return (str2 == null || MediaType.parse(str2) == null) ? NetUtils.MEDIA_TYPE_TEXT : MediaType.parse(str);
            }

            @Override // okhttp3.RequestBody
            public void writeTo(@NonNull g gVar) throws IOException {
                gVar.write(bArr);
            }
        };
    }

    private Response doMethod(@NonNull String str, @NonNull String str2, Map<String, String> map, Map<String, String> map2, byte[] bArr, String str3, JSONObject jSONObject, String str4) throws IOException {
        X509TrustManager x509TrustManager;
        String strGenerateQueryString = generateQueryString(map);
        StringBuilder sb = new StringBuilder(str2);
        if (!strGenerateQueryString.isEmpty()) {
            str2 = l.v(sb, "?", strGenerateQueryString);
        }
        Request.Builder builderUrl = new Request.Builder().url(str2);
        if (str4 != null) {
            builderUrl.tag(str4);
        }
        if (map2 != null) {
            setHeaders(builderUrl, map2);
        }
        setHeaders(builderUrl, getDefaultSDKHeaders());
        if (bArr != null) {
            String contentType = getContentType(map2);
            if (contentType != null) {
                str3 = contentType;
            }
            builderUrl.method(str, createRequestBody(bArr, str3));
        } else {
            builderUrl.method(str, null);
        }
        OkHttpClient.Builder builderNewBuilder = DEFAULT_HTTP_CLIENT.newBuilder();
        if (jSONObject != null) {
            setOptions(builderNewBuilder, jSONObject);
        }
        SSLSocketFactory sSLSocketFactory = this.sslSocketFactory;
        if (sSLSocketFactory != null && (x509TrustManager = HyperSSLSocketFactory.DEFAULT_TRUST_MANAGER) != null) {
            builderNewBuilder.sslSocketFactory(sSLSocketFactory, x509TrustManager);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        OkHttpClient okHttpClientBuild = builderNewBuilder.build();
        Request requestBuild = builderUrl == null ? builderUrl.build() : OkHttp3Instrumentation.build(builderUrl);
        Response responseExecute = (okHttpClientBuild == null ? okHttpClientBuild.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClientBuild, requestBuild)).execute();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        String str5 = "CACHE-MISS";
        if (str.equalsIgnoreCase(APIConstants.HTTP_REQUEST_TYPE_GET)) {
            Response networkResponse = responseExecute.getNetworkResponse();
            int code = networkResponse != null ? networkResponse.getCode() : -1;
            if (responseExecute.getCacheResponse() != null && code == 304) {
                str5 = "CONDITIONAL-HIT";
            } else if (responseExecute.getCacheResponse() != null && code == -1) {
                str5 = "CACHE-HIT";
            }
            int code2 = responseExecute.getCode();
            String strHeader = responseExecute.header("x-cache");
            StringBuilder sbR = a.r(code2, "GET ", str2, " ", " -> ");
            sbR.append(jCurrentTimeMillis2);
            sbR.append(" ms [");
            sbR.append(str5);
            sbR.append("] [x-cache: ");
            sbR.append(strHeader);
            sbR.append("]");
            LogInstrumentation.d(TAG, sbR.toString());
        } else {
            int code3 = responseExecute.getCode();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(" ");
            sb2.append(str2);
            sb2.append(" ");
            sb2.append(code3);
            LogInstrumentation.d(TAG, androidx.compose.ui.unit.a.k(jCurrentTimeMillis2, " -> ", " ms", sb2));
        }
        if (!str5.equalsIgnoreCase("CACHE-HIT") && this.trackMetrics) {
            this.networkSummarizer.addMetric(responseExecute, jCurrentTimeMillis2);
        }
        return responseExecute;
    }

    private String getContentType(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        String str = map.get("content-type");
        return str == null ? map.get(Constants.Network.CONTENT_TYPE_HEADER) : str;
    }

    private void setHeaders(@NonNull Request.Builder builder, Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null && value != null && (!key.equalsIgnoreCase("accept-encoding") || !value.equalsIgnoreCase("gzip"))) {
                    builder.header(key, value);
                }
            }
        }
    }

    private void setOptions(OkHttpClient.Builder builder, JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("connectionTimeout", this.connectionTimeout);
        int iOptInt2 = jSONObject.optInt("readTimeout", this.readTimeout);
        int iOptInt3 = jSONObject.optInt("writeTimeout", -1);
        boolean zOptBoolean = jSONObject.optBoolean("retryOnConnectionFailure", true);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (iOptInt != -1) {
            builder.connectTimeout(iOptInt, timeUnit);
        }
        if (iOptInt2 != -1) {
            builder.readTimeout(iOptInt2, timeUnit);
        }
        if (iOptInt3 != -1) {
            builder.writeTimeout(iOptInt3, timeUnit);
        }
        builder.retryOnConnectionFailure(zOptBoolean);
    }

    public void cancelAPICall(String str, @NonNull TrackerCallback trackerCallback) {
        try {
            for (Call call : DEFAULT_HTTP_CLIENT.getDispatcher().runningCalls()) {
                if (str.equals(call.request().tag())) {
                    call.cancel();
                    trackerCallback.track("action", "network", "info", "cancel_api", "Cancelling api call from running calls", new JSONObject().put("tag", str));
                    return;
                }
            }
            for (Call call2 : DEFAULT_HTTP_CLIENT.getDispatcher().queuedCalls()) {
                if (str.equals(call2.request().tag())) {
                    call2.cancel();
                    trackerCallback.track("action", "network", "info", "cancel_api", "Cancelling api call from queued calls", new JSONObject().put("tag", str));
                    return;
                }
            }
            try {
                trackerCallback.track("action", "network", "info", "cancel_api", "Not able to Cancel api call from queued/running calls", new JSONObject().put("tag", str));
            } catch (Exception unused) {
            }
        } catch (Exception e2) {
            trackerCallback.trackAndLogException(TAG, "action", "system", "cancel_api", w.k("Exception while Cancelling API with tag ", str), e2);
        }
    }

    public Response deleteUrl(URL url, Map<String, String> map, JSONObject jSONObject) throws IOException {
        return doDelete(url, generateQueryString(map).getBytes(), "application/x-www-form-urlencoded", null, jSONObject, null);
    }

    public Response doDelete(URL url, byte[] bArr, String str, Map<String, String> map, JSONObject jSONObject, String str2) throws IOException {
        return doMethod("DELETE", url.toString(), null, map, bArr, str, jSONObject, str2);
    }

    public Response doGet(@NonNull String str, Map<String, String> map) throws IOException {
        return doMethod(APIConstants.HTTP_REQUEST_TYPE_GET, str, null, map, null, null, null, null);
    }

    public Response doHead(@NonNull String str, Map<String, String> map, Map<String, String> map2, JSONObject jSONObject, String str2) throws IOException {
        return doMethod("HEAD", str, map2, map, null, null, jSONObject, str2);
    }

    public Response doPost(URL url, byte[] bArr, String str, Map<String, String> map, JSONObject jSONObject, String str2) throws IOException {
        return doMethod(APIConstants.HTTP_REQUEST_TYPE_POST, url.toString(), null, map, bArr, str, jSONObject, str2);
    }

    public Response doPut(URL url, byte[] bArr, Map<String, String> map, JSONObject jSONObject, String str) throws Exception {
        return doMethod("PUT", url.toString(), null, map, bArr, null, jSONObject, str);
    }

    public byte[] fetchIfModified(String str, Map<String, String> map) throws IOException {
        Response responseDoGet = doGet(str, map, null, new JSONObject(), null);
        if (responseDoGet.getCode() == 200) {
            return new JuspayHttpsResponse(responseDoGet).responsePayload;
        }
        return null;
    }

    @Keep
    public String generateQueryString(Map<String, String> map) throws UnsupportedEncodingException {
        StringBuilder sb = new StringBuilder();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (sb.length() > 0) {
                    sb.append('&');
                }
                sb.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
                sb.append('=');
                sb.append(URLEncoder.encode(entry.getValue(), "UTF-8"));
            }
        }
        return sb.toString();
    }

    public Map<String, String> getDefaultSDKHeaders() {
        return new HashMap();
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public SSLSocketFactory getSslSocketFactory() {
        return this.sslSocketFactory;
    }

    public Response postForm(URL url, Map<String, String> map, JSONObject jSONObject) throws IOException {
        return doPost(url, generateQueryString(map).getBytes(), "application/x-www-form-urlencoded", null, jSONObject, null);
    }

    public <T> Response postJson(URL url, T t, JSONObject jSONObject) throws IOException {
        return doPost(url, t.toString().getBytes(), "application/json", null, jSONObject, null);
    }

    public void postMetrics(String str, String str2, String str3, boolean z) throws IOException {
        try {
            NetworkSummarizer networkSummarizer = this.networkSummarizer;
            if (str2 == null) {
                str2 = this.sessionId;
            }
            NetworkSummarizer.Summary summaryPublishSummary = networkSummarizer.publishSummary(str2, str3, z);
            HashMap map = new HashMap();
            JSONObject json = summaryPublishSummary.toJSON();
            map.put(t.TYPE_SUMMARY, json == null ? json.toString() : JSONObjectInstrumentation.toString(json));
            doMethod(APIConstants.HTTP_REQUEST_TYPE_GET, str, map, null, null, null, null, null).close();
        } catch (Exception unused) {
        }
    }

    public Response postUrl(URL url, Map<String, String> map, JSONObject jSONObject) throws IOException {
        return doPost(url, generateQueryString(map).getBytes(), "application/x-www-form-urlencoded", null, jSONObject, null);
    }

    public void setConnectionTimeout(int i2) {
        this.connectionTimeout = i2;
    }

    public void setReadTimeout(int i2) {
        this.readTimeout = i2;
    }

    public void setSessionId(@NonNull String str) {
        this.sessionId = str;
    }

    public void setSslSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.sslSocketFactory = sSLSocketFactory;
    }

    public void setTrackMetrics(boolean z) {
        this.trackMetrics = z;
    }

    public Response doGet(@NonNull String str) throws IOException {
        return doGet(str, null, null, null, null);
    }

    public Response doGet(@NonNull String str, Map<String, String> map, Map<String, String> map2, JSONObject jSONObject, String str2) throws IOException {
        return doMethod(APIConstants.HTTP_REQUEST_TYPE_GET, str, map2, map, null, null, jSONObject, str2);
    }

    public Response deleteUrl(URL url, Map<String, String> map, Map<String, String> map2, JSONObject jSONObject, String str) throws IOException {
        return doDelete(url, generateQueryString(map2).getBytes(), "application/json", map, jSONObject, str);
    }

    public Response postUrl(URL url, Map<String, String> map, Map<String, String> map2, JSONObject jSONObject, String str) throws IOException {
        return doPost(url, generateQueryString(map2).getBytes(), "application/json", map, jSONObject, str);
    }

    public Response deleteUrl(URL url, Map<String, String> map, String str, JSONObject jSONObject, String str2) throws IOException {
        return doDelete(url, str.getBytes(), "application/x-www-form-urlencoded", map, jSONObject, str2);
    }

    public Response postUrl(URL url, Map<String, String> map, String str, JSONObject jSONObject, String str2) throws IOException {
        return doPost(url, str.getBytes(), "application/x-www-form-urlencoded", map, jSONObject, str2);
    }

    public Response deleteUrl(URL url, JSONObject jSONObject) throws IOException {
        return doDelete(url, null, "application/x-www-form-urlencoded", null, jSONObject, null);
    }

    public Response postUrl(URL url, JSONObject jSONObject) throws IOException {
        return doPost(url, null, "application/x-www-form-urlencoded", null, jSONObject, null);
    }
}
