package in.juspay.airborne.network;

import androidx.annotation.NonNull;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;
import okhttp3.Response;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class JuspayHttpsResponse {
    public final Map<String, List<String>> headers;
    public final int responseCode;
    public final byte[] responsePayload;

    public JuspayHttpsResponse(HttpsURLConnection httpsURLConnection) throws IOException {
        int responseCode = httpsURLConnection.getResponseCode();
        this.responseCode = responseCode;
        this.headers = httpsURLConnection.getHeaderFields();
        InputStream errorStream = ((responseCode < 200 || responseCode >= 300) && responseCode != 302) ? httpsURLConnection.getErrorStream() : httpsURLConnection.getInputStream();
        String contentEncoding = httpsURLConnection.getContentEncoding();
        if (contentEncoding != null && contentEncoding.equals("gzip")) {
            this.responsePayload = decodeGZip(errorStream);
            return;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(errorStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i2 = bufferedInputStream.read(bArr, 0, 1024);
                    if (i2 == -1) {
                        this.responsePayload = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.flush();
                        byteArrayOutputStream.close();
                        bufferedInputStream.close();
                        return;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            bufferedInputStream.close();
            throw th4;
        }
    }

    private static byte[] decodeGZip(InputStream inputStream) throws IOException {
        GZIPInputStream gZIPInputStream = new GZIPInputStream(inputStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i2 = gZIPInputStream.read(bArr);
                    if (i2 < 0) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.flush();
                        byteArrayOutputStream.close();
                        gZIPInputStream.close();
                        return byteArray;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                    try {
                        gZIPInputStream.close();
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            gZIPInputStream.close();
            throw th4;
        }
    }

    @NonNull
    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("responseCode", this.responseCode);
            jSONObject.put("responsePayload", this.responsePayload);
            jSONObject.put("headers", this.headers);
        } catch (Exception unused) {
        }
        return JSONObjectInstrumentation.toString(jSONObject);
    }

    public JuspayHttpsResponse(int i2, @NonNull byte[] bArr, Map<String, List<String>> map) {
        this.responseCode = i2;
        this.responsePayload = bArr;
        this.headers = map;
    }

    public JuspayHttpsResponse(Response response) throws IOException {
        this.responseCode = response.getCode();
        this.headers = response.getHeaders().toMultimap();
        if (response.getBody() != null) {
            String strHeader = response.header("content-encoding");
            if (strHeader != null && strHeader.equalsIgnoreCase("gzip")) {
                this.responsePayload = decodeGZip(response.getBody().byteStream());
            } else {
                this.responsePayload = response.getBody().bytes();
            }
        } else {
            this.responsePayload = null;
        }
        if (response.getBody() != null) {
            response.getBody().close();
        }
    }
}
