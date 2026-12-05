package g;

import com.payu.threedsui.constants.UIConstant;
import java.net.URL;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final URL f27460a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f27461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SecureRandom f27462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27463e;

    public g(int i2, URL url, long j2) {
        this.f27463e = 0;
        this.f27460a = url;
        long jMin = UIConstant.DOUBLE_CLICK_TIME_INTERVAL;
        if (j2 < UIConstant.DOUBLE_CLICK_TIME_INTERVAL) {
            Locale locale = Locale.ENGLISH;
        } else {
            jMin = Math.min(j2, 78000L);
        }
        this.b = jMin;
        this.f27461c = System.currentTimeMillis() + jMin;
        this.f27462d = new SecureRandom();
        this.f27463e = i2;
    }

    public final g a(URL url) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.f27461c;
        boolean z = jCurrentTimeMillis < j2;
        boolean z2 = j2 - jCurrentTimeMillis < 78000;
        if (z && z2) {
            return this;
        }
        int iMin = (int) Math.min(this.b * 2, 60000L);
        Locale locale = Locale.ENGLISH;
        int i2 = this.f27463e + 1;
        this.f27463e = i2;
        long jNextInt = iMin;
        HashMap map = h.f27464f;
        int iMin2 = (int) Math.min(2147483647L, (60 * jNextInt) / 100);
        if (iMin2 != 0) {
            jNextInt = (jNextInt - ((long) (iMin2 / 2))) + ((long) this.f27462d.nextInt(iMin2));
        }
        return new g(i2, url, (int) jNextInt);
    }
}
