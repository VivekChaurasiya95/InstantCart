package in.swiggy.android.screenshotcapture.internal.upload;

import com.newrelic.agent.android.payload.PayloadController;
import kotlin.random.Random;

/* JADX INFO: loaded from: classes6.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63314a;
    public long b;

    public static void a(s sVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i2 = sVar.f63314a;
        int i3 = i2 + 1;
        sVar.f63314a = i3;
        if (i3 < 2) {
            return;
        }
        int i4 = i2 - 1;
        if (i4 > 8) {
            i4 = 8;
        }
        long j2 = 10000 << i4;
        if (j2 > PayloadController.PAYLOAD_REQUEUE_PERIOD_MS) {
            j2 = 120000;
        }
        long j3 = (long) (j2 * 0.2d);
        Random.f87473a.getClass();
        sVar.b = Random.b.f((2 * j3) + 1) + (j2 - j3) + jCurrentTimeMillis;
    }
}
