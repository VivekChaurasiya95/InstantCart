package com.amazon.android.apay.commonlibrary.instrumentationlib.clients;

import androidx.camera.camera2.internal.l;
import com.facebook.appevents.c;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0003J'\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/amazon/android/apay/commonlibrary/instrumentationlib/clients/HttpsClient;", "", "<init>", "()V", "", "attachmentFileName", "data", "", "buildMessageForMultiPartForm", "(Ljava/lang/String;Ljava/lang/String;)[B", "endpoint", "message", "Ljavax/net/ssl/HttpsURLConnection;", "buildPostConnection", "(Ljava/lang/String;[B)Ljavax/net/ssl/HttpsURLConnection;", "", "closeConnection", "", "postRequestMultiformData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Integer;", "httpsURLConnection", "Ljavax/net/ssl/HttpsURLConnection;", "getHttpsURLConnection", "()Ljavax/net/ssl/HttpsURLConnection;", "setHttpsURLConnection", "(Ljavax/net/ssl/HttpsURLConnection;)V", "Companion", "KuberAndroidSDKCommonLibrary_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class HttpsClient {
    public static final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f14639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f14640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f14641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f14642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f14643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f14644h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f14645i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f14646j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f14647k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f14648l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f14649m;
    public static final String n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HttpsURLConnection f14650a;

    static {
        q.a(HttpsClient.class).f();
        b = "Keep-Alive";
        f14639c = "Cache-Control";
        f14640d = "no-cache";
        f14641e = Constants.Network.ContentType.MULTIPART_FORM_DATA;
        f14642f = "boundary";
        f14643g = "charset";
        f14644h = "UTF-8";
        f14645i = "Content-length";
        f14646j = 10000;
        f14647k = "Content-Disposition";
        f14648l = "form-data";
        f14649m = "name";
        n = "filename";
    }

    public static HttpsURLConnection b(String str, byte[] bArr) throws ProtocolException {
        URLConnection uRLConnectionOpenConnection = URLConnectionInstrumentation.openConnection(new URL(str).openConnection());
        uRLConnectionOpenConnection.getClass();
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
        httpsURLConnection.setUseCaches(false);
        httpsURLConnection.setDoOutput(true);
        httpsURLConnection.setRequestMethod(APIConstants.HTTP_REQUEST_TYPE_POST);
        httpsURLConnection.setRequestProperty("Connection", b);
        httpsURLConnection.setRequestProperty(f14639c, f14640d);
        httpsURLConnection.setRequestProperty(f14643g, f14644h);
        httpsURLConnection.setConnectTimeout(f14646j);
        httpsURLConnection.setRequestProperty(f14645i, String.valueOf(bArr.length));
        try {
            SSLContext sSLContext = SSLContext.getInstance(APIConstants.TLS, "GmsCore_OpenSSL");
            sSLContext.init(null, null, null);
            httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
            return httpsURLConnection;
        } catch (Exception unused) {
            httpsURLConnection.setSSLSocketFactory(SSLContext.getDefault().getSocketFactory());
            return httpsURLConnection;
        }
    }

    public static byte[] c(String str, String str2) {
        StringBuilder sb = new StringBuilder("--*****\r\n");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f14647k);
        sb2.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
        sb2.append(f14648l);
        sb2.append(ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE);
        sb2.append(f14649m);
        sb2.append("=\"file\";");
        String strW = l.w(sb, l.w(sb2, n, "=\"", str, "\"\r\n"), "\r\n", str2, "\r\n--*****--\r\n");
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        byte[] bytes = strW.getBytes(charset);
        bytes.getClass();
        return bytes;
    }

    public final Integer a(String str, String str2, String str3) throws Exception {
        try {
            byte[] bArrC = c(str2, str3);
            HttpsURLConnection httpsURLConnectionB = b(str, bArrC);
            this.f14650a = httpsURLConnectionB;
            httpsURLConnectionB.setRequestProperty(Constants.Network.CONTENT_TYPE_HEADER, f14641e + ';' + f14642f + "=*****");
            HttpsURLConnection httpsURLConnection = this.f14650a;
            DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnection != null ? httpsURLConnection.getOutputStream() : null);
            try {
                dataOutputStream.write(bArrC);
                dataOutputStream.close();
                HttpsURLConnection httpsURLConnection2 = this.f14650a;
                if (httpsURLConnection2 != null) {
                    httpsURLConnection2.getResponseCode();
                }
                HttpsURLConnection httpsURLConnection3 = this.f14650a;
                if (httpsURLConnection3 != null) {
                    return Integer.valueOf(httpsURLConnection3.getResponseCode());
                }
                return null;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    c.j(dataOutputStream, th);
                    throw th2;
                }
            }
        } catch (MalformedURLException e2) {
            throw new Exception(w.D("Unable to form endpoint: ", str, " while sending events form sdk to kds"), e2);
        } catch (IOException e3) {
            throw new Exception(w.n("Unable to upload metric events file from SDK to KDS for endpoint: ", str, " and fileName: ", str2), e3);
        }
    }
}
