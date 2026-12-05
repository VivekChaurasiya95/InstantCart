package g;

import com.payu.threedsui.constants.UIConstant;
import java.io.IOException;
import java.net.URL;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Locale;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap f27464f = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27468e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27467d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SecureRandom f27465a = new SecureRandom();
    public final int b = 1000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f27466c = 64000;

    public h() {
        int i2 = this.f27467d;
        int i3 = 1;
        for (int i4 = 0; i4 < i2 && this.b * i3 * 2 <= this.f27466c; i4++) {
            i3 *= 2;
        }
        this.f27468e = i3;
    }

    public static int a(HttpsURLConnection httpsURLConnection) throws IOException {
        int responseCode = httpsURLConnection.getResponseCode();
        URL url = httpsURLConnection.getURL();
        if (responseCode == 429 || (responseCode >= 500 && responseCode <= 599)) {
            Locale locale = Locale.ENGLISH;
            b(url);
            return responseCode;
        }
        HashMap map = f27464f;
        synchronized (map) {
            map.remove(url.getHost() + url.getPath());
        }
        return responseCode;
    }

    public static void b(URL url) {
        String str = url.getHost() + url.getPath();
        HashMap map = f27464f;
        synchronized (map) {
            try {
                g gVar = (g) map.get(str);
                map.put(str, gVar == null ? new g(1, url, UIConstant.DOUBLE_CLICK_TIME_INTERVAL) : gVar.a(url));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
