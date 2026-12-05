package com.wibmo.threeds2.sdk.util;

import android.app.Activity;
import android.content.Context;
import androidx.core.view.d2;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threedsbase.constants.APIConstants;
import com.wibmo.threeds2.sdk.g;
import java.io.InputStream;
import java.net.URL;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Cache;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MediaType f27276a;
    public static boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static OkHttpClient f27277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Cache f27278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static SSLSocketFactory f27279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static TrustManager[] f27280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static SSLContext f27281g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f27282h;

    static {
        MediaType.parse("application/json; charset=utf-8");
        f27276a = MediaType.parse("application/jose; charset=utf-8");
        MediaType.parse("application/x-www-form-urlencoded; charset=utf-8");
        b = false;
        f27277c = null;
        f27278d = null;
        f27282h = 0L;
    }

    public static void a(Activity activity) {
        if (!b || f27278d == null) {
            try {
                f27278d = new Cache(activity.getDir("service_api_cache", 0), 20971520L);
                b(activity);
                TrustManager[] trustManagerArr = f27280f;
                X509TrustManager x509TrustManager = trustManagerArr != null ? (X509TrustManager) trustManagerArr[0] : null;
                OkHttpClient.Builder builderCache = new OkHttpClient.Builder().cache(f27278d);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                OkHttpClient.Builder timeout = builderCache.connectTimeout(30L, timeUnit).writeTimeout(30L, timeUnit).readTimeout(30L, timeUnit);
                if (x509TrustManager != null) {
                    timeout.sslSocketFactory(f27279e, x509TrustManager);
                } else {
                    timeout.sslSocketFactory(f27279e);
                }
                if (activity.getResources().getBoolean(com.wibmo.threeds2.sdk.a.wibmo_sdk_3ds_log_http)) {
                    HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
                    httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
                    timeout.addInterceptor(httpLoggingInterceptor);
                }
                f27277c = timeout.build();
                b = true;
            } catch (Exception e2) {
                LogInstrumentation.e("3dssdk.JsonUtil", LoggingConstants.LOGGING_ERROR_KEY + e2, e2);
                b = false;
            }
        }
    }

    public static void b(Context context) throws Throwable {
        if (f27281g == null && f27279e == null) {
            f27281g = SSLContext.getInstance(APIConstants.TLS_V1_2);
            InputStream inputStream = null;
            if (f27280f == null) {
                if (context.getResources().getBoolean(com.wibmo.threeds2.sdk.a.wibmo_sdk_3ds_test_mode)) {
                    int i2 = g.trust_wsdk_bks_star_ens_uat;
                    char[] charArray = "password".toCharArray();
                    try {
                        KeyStore keyStore = KeyStore.getInstance("BKS");
                        context.getResources().getResourceName(i2);
                        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i2);
                        try {
                            keyStore.load(inputStreamOpenRawResource, charArray);
                            Enumeration<String> enumerationAliases = keyStore.aliases();
                            while (enumerationAliases.hasMoreElements()) {
                                enumerationAliases.nextElement();
                            }
                            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                            trustManagerFactory.init(keyStore);
                            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                            if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
                                throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
                            }
                            if (inputStreamOpenRawResource != null) {
                                inputStreamOpenRawResource.close();
                            }
                            f27280f = trustManagers;
                        } catch (Throwable th) {
                            th = th;
                            inputStream = inputStreamOpenRawResource;
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    TrustManagerFactory trustManagerFactory2 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                    trustManagerFactory2.init((KeyStore) null);
                    TrustManager[] trustManagers2 = trustManagerFactory2.getTrustManagers();
                    if (trustManagers2.length != 1 || !(trustManagers2[0] instanceof X509TrustManager)) {
                        d2.n(Arrays.toString(trustManagers2), "Unexpected default trust managers:");
                        return;
                    }
                    f27280f = trustManagers2;
                }
            }
            f27281g.init(null, new X509TrustManager[]{new a()}, new SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(f27281g.getSocketFactory());
        }
        if (f27279e == null) {
            f27279e = f27281g.getSocketFactory();
        }
    }

    public static String c(String str, byte[] bArr, MediaType mediaType) {
        String str2 = new String(bArr, "utf-8");
        int iIndexOf = str2.indexOf("p=");
        int iIndexOf2 = str2.indexOf("&", iIndexOf);
        if (iIndexOf != -1 && iIndexOf2 != -1) {
            str2.substring(iIndexOf + 2, iIndexOf2);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            URL url = new URL(str);
            RequestBody requestBodyCreate = RequestBody.create(mediaType, bArr);
            Request.Builder builder = new Request.Builder();
            builder.url(url);
            builder.addHeader("Cache-Control", "no-cache");
            builder.post(requestBodyCreate);
            Request requestBuild = OkHttp3Instrumentation.build(builder);
            if (!b) {
                LogInstrumentation.w("3dssdk.JsonUtil", "WibmoSDK okhttpinit was false;");
            }
            OkHttpClient okHttpClient = f27277c;
            Response responseExecute = (okHttpClient == null ? okHttpClient.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClient, requestBuild)).execute();
            if (responseExecute.getCode() == 200) {
                return responseExecute.getBody().string();
            }
            LogInstrumentation.e("3dssdk.JsonUtil", "Bad res code: " + responseExecute.getCode());
            LogInstrumentation.e("3dssdk.JsonUtil", "Url was: " + str.toString());
            LogInstrumentation.e("3dssdk.JsonUtil", "HTTP response: " + responseExecute.getMessage() + ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE + responseExecute.getBody().string());
            return null;
        } finally {
            f27282h = System.currentTimeMillis() - jCurrentTimeMillis;
        }
    }
}
