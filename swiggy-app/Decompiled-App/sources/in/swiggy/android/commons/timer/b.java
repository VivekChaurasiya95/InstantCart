package in.swiggy.android.commons.timer;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f31931a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f31932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f31933d;

    public b(long j2, long j3, long j4, long j5) {
        this.f31931a = j2;
        this.b = j3;
        this.f31932c = j4;
        this.f31933d = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f31931a == bVar.f31931a && this.b == bVar.b && this.f31932c == bVar.f31932c && this.f31933d == bVar.f31933d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f31933d) + l.c(l.c(Long.hashCode(this.f31931a) * 31, 31, this.b), 31, this.f31932c);
    }

    public final String toString() {
        StringBuilder sbS = w.s(this.f31931a, "CountDownTimerData(remDays=", ", remHours=");
        sbS.append(this.b);
        l.C(this.f31932c, ", remMinutes=", ", remSeconds=", sbS);
        return w.i(this.f31933d, ")", sbS);
    }
}
