package in.swiggy.android.network.lottie;

import in.swiggy.android.commons.utils.w;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import kotlin.text.r;
import okhttp3.MediaType;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements com.airbnb.lottie.network.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60280a = 1;
    public final Object b;

    public d(Response response) {
        response.getClass();
        this.b = response;
    }

    public static String a(HttpURLConnection httpURLConnection) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                    sb.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
                throw th;
            }
        }
        bufferedReader.close();
        return sb.toString();
    }

    @Override // com.airbnb.lottie.network.b
    public final String J0() {
        int i2 = this.f60280a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Response response = (Response) obj;
                if (response.getIsSuccessful()) {
                    return null;
                }
                return r.c("\n                Unable to fetch " + response.getRequest().getUrl() + ".\n                Failed with " + response.getCode() + " " + response.getMessage() + "\n            ");
            default:
                HttpURLConnection httpURLConnection = (HttpURLConnection) obj;
                try {
                    if (isSuccessful()) {
                        return null;
                    }
                    return "Unable to fetch " + httpURLConnection.getURL() + ". Failed with " + httpURLConnection.getResponseCode() + "\n" + a(httpURLConnection);
                } catch (IOException | NullPointerException e2) {
                    com.airbnb.lottie.utils.d.c("get error failed ", e2);
                    return e2.getMessage();
                }
        }
    }

    @Override // com.airbnb.lottie.network.b
    public final String K() {
        MediaType mediaTypeContentType;
        int i2 = this.f60280a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ResponseBody body = ((Response) obj).getBody();
                if (body == null || (mediaTypeContentType = body.getMediaType()) == null) {
                    return null;
                }
                return mediaTypeContentType.getMediaType();
            default:
                return ((HttpURLConnection) obj).getContentType();
        }
    }

    @Override // com.airbnb.lottie.network.b
    public final InputStream R() throws IOException {
        int i2 = this.f60280a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ResponseBody body = ((Response) obj).getBody();
                if (body != null) {
                    return body.byteStream();
                }
                kotlinx.io.a.B("Response body is null");
                return null;
            default:
                return ((HttpURLConnection) obj).getInputStream();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i2 = this.f60280a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Response response = (Response) obj;
                try {
                    ResponseBody body = response.getBody();
                    if (body != null) {
                        body.close();
                    }
                    response.close();
                } catch (Exception e2) {
                    w.l(d.class.getSimpleName(), e2);
                    return;
                }
                break;
            default:
                ((HttpURLConnection) obj).disconnect();
                break;
        }
    }

    @Override // com.airbnb.lottie.network.b
    public final boolean isSuccessful() {
        int i2 = this.f60280a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((Response) obj).getIsSuccessful();
            default:
                try {
                    return ((HttpURLConnection) obj).getResponseCode() / 100 == 2;
                } catch (IOException unused) {
                }
                break;
        }
    }

    public d(HttpURLConnection httpURLConnection) {
        this.b = httpURLConnection;
    }
}
