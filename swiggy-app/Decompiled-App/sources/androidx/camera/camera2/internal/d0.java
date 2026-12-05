package androidx.camera.camera2.internal;

import android.os.SystemClock;
import com.newrelic.agent.android.payload.PayloadController;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements com.google.android.play.core.splitinstall.internal.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1045a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1046c;

    public d0(f0 f0Var, long j2) {
        this.f1046c = f0Var;
        this.b = -1L;
        this.f1045a = j2;
    }

    public int a() {
        if (!((f0) this.f1046c).c()) {
            return 700;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.b == -1) {
            this.b = jUptimeMillis;
        }
        long j2 = jUptimeMillis - this.b;
        if (j2 <= PayloadController.PAYLOAD_REQUEUE_PERIOD_MS) {
            return 1000;
        }
        return j2 <= 300000 ? 2000 : 4000;
    }

    public int b() {
        boolean zC = ((f0) this.f1046c).c();
        long j2 = this.f1045a;
        if (zC) {
            if (j2 > 0) {
                return Math.min((int) j2, 1800000);
            }
            return 1800000;
        }
        if (j2 > 0) {
            return Math.min((int) j2, 10000);
        }
        return 10000;
    }

    @Override // com.google.android.play.core.splitinstall.internal.g
    public void l(MessageDigest[] messageDigestArr, long j2, int i2) throws IOException {
        MappedByteBuffer map = ((FileChannel) this.f1046c).map(FileChannel.MapMode.READ_ONLY, this.f1045a + j2, i2);
        map.load();
        for (MessageDigest messageDigest : messageDigestArr) {
            map.position(0);
            messageDigest.update(map);
        }
    }

    @Override // com.google.android.play.core.splitinstall.internal.g
    public long zza() {
        return this.b;
    }

    public d0(FileChannel fileChannel, long j2, long j3) {
        this.f1046c = fileChannel;
        this.f1045a = j2;
        this.b = j3;
    }
}
