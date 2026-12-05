package in.swiggy.android.perfkit;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f61858a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f61859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f61860d;

    public f(long j2, long j3, Long l2, Long l3) {
        this.f61858a = j2;
        this.b = j3;
        this.f61859c = l2;
        this.f61860d = l3;
    }

    public final long a() {
        return this.b;
    }

    public final Long b() {
        return this.f61859c;
    }

    public final long c() {
        return this.f61858a;
    }

    public final Long d() {
        return this.f61860d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f61858a == fVar.f61858a && this.b == fVar.b && this.f61859c.equals(fVar.f61859c) && this.f61860d.equals(fVar.f61860d);
    }

    public final int hashCode() {
        return this.f61860d.hashCode() + ((this.f61859c.hashCode() + l.c(Long.hashCode(this.f61858a) * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = w.s(this.f61858a, "WarmAndHotStartUpMetrics(timeBetweenResumeToFirstDraw=", ", timeBetweenCreateToFirstDraw=");
        sbS.append(this.b);
        sbS.append(", timeBetweenCreatedToResume=");
        sbS.append(this.f61859c);
        sbS.append(", timeBetweenStartToResume=");
        sbS.append(this.f61860d);
        sbS.append(")");
        return sbS.toString();
    }
}
