package com.moengage.core.internal.rest.interceptor;

import android.net.Uri;
import com.google.android.gms.cloudmessaging.l;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.rest.g;
import com.moengage.core.internal.rest.h;
import com.moengage.core.internal.rest.o;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.serialization.json.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f24549a;
    public long b;

    public static void b(l lVar, HttpURLConnection httpURLConnection, z zVar, boolean z) throws IOException {
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty(APIConstants.ACCEPT_CHARSET, "UTF-8");
        httpURLConnection.setRequestProperty("Content-type", "application/json");
        OutputStream outputStream = httpURLConnection.getOutputStream();
        if (zVar != null) {
            lVar.a("Core_RestClient_CallServerInterceptor", "addBody(): Request Body: \n " + zVar);
            String string = zVar.toString();
            Charset charsetForName = Charset.forName("UTF-8");
            charsetForName.getClass();
            byte[] bytes = string.getBytes(charsetForName);
            bytes.getClass();
            if (z) {
                lVar.a("Core_RestClient_CallServerInterceptor", "addBody(): Request Body: Encoding Request Body With Gzip");
                GZIPOutputStream gZIPOutputStream = null;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream2.write(bytes);
                    gZIPOutputStream2.flush();
                    gZIPOutputStream2.close();
                    bytes = byteArrayOutputStream.toByteArray();
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = gZIPOutputStream2;
                    try {
                        throw new IOException(th);
                    } catch (Throwable th2) {
                        if (gZIPOutputStream != null) {
                            try {
                                gZIPOutputStream.close();
                            } catch (Throwable unused) {
                            }
                        }
                        throw th2;
                    }
                }
            }
            outputStream.write(bytes);
        }
        outputStream.close();
    }

    public static void c(l lVar, HttpURLConnection httpURLConnection, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            lVar.a("Core_RestClient_CallServerInterceptor", w.n("addHeaders() ", str, " : ", str2));
            httpURLConnection.addRequestProperty(str, str2);
        }
    }

    public static String d(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    com.facebook.appevents.c.j(inputStream, null);
                    return sb.toString();
                }
                sb.append(line);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.facebook.appevents.c.j(inputStream, th);
                    throw th2;
                }
            }
        }
    }

    public static g e(l lVar, HttpURLConnection httpURLConnection) throws IOException {
        String strD;
        String string;
        String string2;
        int responseCode = httpURLConnection.getResponseCode();
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        lVar.a("Core_RestClient_CallServerInterceptor", "getResponse(): Connection Response headers: " + headerFields);
        boolean z = responseCode == 200 || responseCode == 207;
        com.moengage.core.internal.rest.d dVar = null;
        if (z) {
            InputStream inputStream = httpURLConnection.getInputStream();
            inputStream.getClass();
            if (x.q(httpURLConnection.getContentEncoding(), "gzip", true)) {
                lVar.a("Core_RestClient_CallServerInterceptor", "getInputStream(): Decoding Request Body With Gzip");
                inputStream = new GZIPInputStream(inputStream);
            }
            strD = d(inputStream);
            StringBuilder sbR = w.r(responseCode, "getResponse(): Code: ", " body: \n ");
            try {
                string2 = JSONObjectInstrumentation.toString(new JSONObject(strD), 4);
                string2.getClass();
            } catch (JSONException unused) {
                string2 = strD;
            }
            sbR.append(string2);
            lVar.a("Core_RestClient_CallServerInterceptor", sbR.toString());
        } else {
            InputStream errorStream = httpURLConnection.getErrorStream();
            errorStream.getClass();
            if (x.q(httpURLConnection.getContentEncoding(), "gzip", true)) {
                lVar.a("Core_RestClient_CallServerInterceptor", "getInputStream(): Decoding Request Body With Gzip");
                errorStream = new GZIPInputStream(errorStream);
            }
            strD = d(errorStream);
            StringBuilder sbR2 = w.r(responseCode, "getResponse(): Code: ", " body: \n ");
            try {
                string = JSONObjectInstrumentation.toString(new JSONObject(strD), 4);
                string.getClass();
            } catch (JSONException unused2) {
                string = strD;
            }
            sbR2.append(string);
            lVar.b("Core_RestClient_CallServerInterceptor", sbR2.toString(), null);
        }
        System.currentTimeMillis();
        lVar.a("Core_RestClient_CallServerInterceptor", "getResponse(): Connection Response stream read complete: " + System.currentTimeMillis());
        if (z) {
            headerFields.getClass();
            return new o(strD, headerFields);
        }
        h hVar = (h) ((androidx.work.impl.model.e) lVar.f20559d).b;
        String str = (String) hVar.b.get("MOENGAGE-AUTH-TOKEN");
        String str2 = (String) hVar.b.get("MOENGAGE-USER-IDENTIFIER");
        if (str != null && !StringsKt.T(str) && str2 != null && !StringsKt.T(str2)) {
            dVar = new com.moengage.core.internal.rest.d(str, str2);
        }
        headerFields.getClass();
        return new com.moengage.core.internal.rest.l(responseCode, strD, headerFields, dVar);
    }

    @Override // com.moengage.core.internal.rest.interceptor.e
    public final com.google.android.play.core.integrity.d a(l lVar) {
        HttpURLConnection httpURLConnection;
        com.google.android.play.core.integrity.d dVar;
        StringBuilder sb;
        HttpURLConnection httpURLConnection2;
        lVar.a("Core_RestClient_CallServerInterceptor", "intercept(): Will try server call ");
        try {
            h hVar = (h) ((androidx.work.impl.model.e) lVar.f20559d).b;
            Uri uri = hVar.f24531e;
            Map map = hVar.b;
            String string = uri.toString();
            string.getClass();
            URL url = new URL(string);
            lVar.a("Core_RestClient_CallServerInterceptor", "intercept(): Request url: ".concat(string));
            this.f24549a = System.currentTimeMillis();
            lVar.a("Core_RestClient_CallServerInterceptor", "intercept(): Connection opened: " + this.f24549a);
            if ("https".equals(hVar.f24531e.getScheme())) {
                URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(url.openConnection());
                uRLConnectionOpenConnection.getClass();
                httpURLConnection2 = (HttpsURLConnection) uRLConnectionOpenConnection;
            } else {
                URLConnection uRLConnectionOpenConnection2 = URLConnectionInstrumentation.openConnection(url.openConnection());
                uRLConnectionOpenConnection2.getClass();
                httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection2;
            }
            httpURLConnection = httpURLConnection2;
            try {
                c(lVar, httpURLConnection, map);
                if (!((t) lVar.f20560e).b.d().f23937c && hVar.f24536j) {
                    lVar.a("Core_RestClient_CallServerInterceptor", "setting connection close header");
                    httpURLConnection.setRequestProperty("Connection", "close");
                }
                httpURLConnection.setRequestProperty("Content-type", hVar.f24530d);
                httpURLConnection.setRequestMethod(hVar.f24528a.toString());
                int i2 = hVar.f24532f * 1000;
                httpURLConnection.setConnectTimeout(i2);
                httpURLConnection.setReadTimeout(i2);
                boolean zE = Intrinsics.e(map.get("Content-Encoding"), "gzip");
                z zVar = hVar.f24529c;
                if (zVar != null && !zVar.f88705a.isEmpty()) {
                    b(lVar, httpURLConnection, zVar, zE);
                }
                dVar = lVar.f(new androidx.work.impl.model.e(hVar, e(lVar, httpURLConnection)));
                httpURLConnection.disconnect();
                this.b = System.currentTimeMillis();
                lVar.a("Core_RestClient_CallServerInterceptor", w.i(this.b, " ms", new StringBuilder("intercept(): Connection disconnected: ")));
                sb = new StringBuilder("intercept(): Connect to disconnect time: ");
            } catch (Throwable th) {
                th = th;
                try {
                    lVar.b("Core_RestClient_CallServerInterceptor", "intercept(): ", th);
                    dVar = new com.google.android.play.core.integrity.d(new com.moengage.core.internal.rest.l(-100, "", p0.c(), null));
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    this.b = System.currentTimeMillis();
                    lVar.a("Core_RestClient_CallServerInterceptor", w.i(this.b, " ms", new StringBuilder("intercept(): Connection disconnected: ")));
                    sb = new StringBuilder("intercept(): Connect to disconnect time: ");
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    this.b = System.currentTimeMillis();
                    lVar.a("Core_RestClient_CallServerInterceptor", w.i(this.b, " ms", new StringBuilder("intercept(): Connection disconnected: ")));
                    lVar.a("Core_RestClient_CallServerInterceptor", w.i(this.b - this.f24549a, " milliseconds", new StringBuilder("intercept(): Connect to disconnect time: ")));
                }
            }
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection = null;
        }
        String strI = w.i(this.b - this.f24549a, " milliseconds", sb);
        return dVar;
    }
}
