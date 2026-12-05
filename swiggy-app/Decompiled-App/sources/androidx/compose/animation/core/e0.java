package androidx.compose.animation.core;

import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2510a;
    public final w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2512d;

    public e0(int i2, int i3, w wVar) {
        this.f2510a = i2;
        this.b = wVar;
        this.f2511c = ((long) i2) * Constants.Network.MAX_PAYLOAD_SIZE;
        this.f2512d = ((long) i3) * Constants.Network.MAX_PAYLOAD_SIZE;
    }

    @Override // androidx.compose.animation.core.c0
    public final float c(float f2, float f3, long j2, float f4) {
        long j3 = j2 - this.f2512d;
        if (j3 < 0) {
            j3 = 0;
        }
        long j4 = this.f2511c;
        long j5 = j3 > j4 ? j4 : j3;
        if (j5 == 0) {
            return f4;
        }
        return (d(f2, f3, j5, f4) - d(f2, f3, j5 - Constants.Network.MAX_PAYLOAD_SIZE, f4)) * 1000.0f;
    }

    @Override // androidx.compose.animation.core.c0
    public final float d(float f2, float f3, long j2, float f4) {
        long j3 = j2 - this.f2512d;
        if (j3 < 0) {
            j3 = 0;
        }
        long j4 = this.f2511c;
        if (j3 > j4) {
            j3 = j4;
        }
        float fA = this.b.a(this.f2510a == 0 ? 1.0f : j3 / j4);
        return (f3 * fA) + ((1.0f - fA) * f2);
    }

    @Override // androidx.compose.animation.core.c0
    public final long e(float f2, float f3, float f4) {
        return this.f2512d + this.f2511c;
    }
}
