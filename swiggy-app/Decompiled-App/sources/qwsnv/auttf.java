package qwsnv;

import android.content.Context;
import android.util.Base64;
import com.chuckerteam.chucker.api.ChuckerInterceptor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.text.Charsets;
import okhttp3.CacheControl;
import okhttp3.CertificatePinner;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public final class auttf implements jmjou.rmqfk, jmjou {

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public jmjou.jmjou f90875irjuc;

    @Override // jmjou.rmqfk
    public final void init(jmjou.jmjou jmjouVar, jmjou.jmjou.chmha chmhaVar) {
        this.f90875irjuc = jmjouVar;
    }

    @Override // qwsnv.jmjou
    public final void irjuc(@NotNull String str, @NotNull Map map, @NotNull String str2, @NotNull qwsnv qwsnvVar) throws JSONException {
        ChuckerInterceptor chuckerInterceptorBuild;
        Context context;
        str.getClass();
        map.getClass();
        str2.getClass();
        qwsnvVar.getClass();
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        builder.connectTimeout(15000L, timeUnit);
        builder.readTimeout(15000L, timeUnit);
        if (this.f90875irjuc == null || (context = jmjou.jmjou.f87239irjuc) == null) {
            chuckerInterceptorBuild = null;
        } else {
            ChuckerInterceptor.Builder builder2 = new ChuckerInterceptor.Builder(context);
            builder2.alwaysReadResponseBody(true);
            chuckerInterceptorBuild = builder2.build();
        }
        if (chuckerInterceptorBuild != null) {
            builder.addInterceptor(chuckerInterceptorBuild);
        }
        CertificatePinner.Builder builder3 = new CertificatePinner.Builder();
        builder3.add("phonepe.com", "sha256/47DEQpj8HBSa+/TImW+5JCeuQeRkm5NMpJWZG3hSuFU=");
        builder3.add("phonepe.com", "sha256/9Bwm9kIBsrAcvjMPTDjBzKtSD8OnnsGZPwlTJDMKteA=");
        builder3.add("phonepe.com", "sha256/8Rw90Ej3Ttt8RRkrg+WYDS9n7IS03bk5bjP/UXPtaY8=");
        builder3.add("phonepe.com", "sha256/Ko8tivDrEjiY90yGasP6ZpBU4jwXvHqVvQI0GS3GNdA=");
        CertificatePinner certificatePinnerBuild = builder3.build();
        certificatePinnerBuild.getClass();
        builder.certificatePinner(certificatePinnerBuild);
        OkHttpClient okHttpClientBuild = builder.build();
        okHttpClientBuild.getClass();
        Headers.Builder builder4 = new Headers.Builder();
        for (String str3 : map.keySet()) {
            builder4.add(str3, (String) map.get(str3));
        }
        Headers headersBuild = builder4.build();
        headersBuild.getClass();
        MediaType mediaType = MediaType.parse("application/json; charset=utf-8");
        JSONObject jSONObject = new JSONObject(str2);
        if (jSONObject.has("request")) {
            byte[] bArrDecode = Base64.decode(jSONObject.getString("request"), 0);
            bArrDecode.getClass();
            jSONObject.put("xSPNVdecodedRequest", new JSONObject(new String(bArrDecode, Charsets.UTF_8)));
        }
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        RequestBody requestBodyCreate = RequestBody.create(mediaType, string);
        Request.Builder builder5 = new Request.Builder();
        builder5.url(str);
        builder5.headers(headersBuild);
        builder5.cacheControl(new CacheControl.Builder().noCache().build());
        builder5.post(requestBodyCreate);
        Request requestBuild = OkHttp3Instrumentation.build(builder5);
        requestBuild.getClass();
        (okHttpClientBuild == null ? okHttpClientBuild.newCall(requestBuild) : OkHttp3Instrumentation.newCall(okHttpClientBuild, requestBuild)).enqueue(new dphej(qwsnvVar));
    }

    @Override // jmjou.rmqfk
    public final boolean isCachingAllowed() {
        return false;
    }
}
