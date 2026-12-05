package in.swiggy.android.composer.feature.onboarding.compose.giftreveal;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f38040a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f38041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f38042d;

    public h(long j2, long j3, long j4, boolean z) {
        this.f38040a = j2;
        this.b = j3;
        this.f38041c = j4;
        this.f38042d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f38040a == hVar.f38040a && this.b == hVar.b && this.f38041c == hVar.f38041c && this.f38042d == hVar.f38042d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f38042d) + l.c(l.c(Long.hashCode(this.f38040a) * 31, 31, this.b), 31, this.f38041c);
    }

    public final String toString() {
        StringBuilder sbS = w.s(this.f38040a, "TimerExhaustData(hour=", ", minutes=");
        sbS.append(this.b);
        l.C(this.f38041c, ", seconds=", ", expired=", sbS);
        return w.q(sbS, this.f38042d, ")");
    }
}
