package in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.utility;

import androidx.camera.camera2.internal.l;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f65530a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f65531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f65532d;

    public d(long j2, boolean z) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        this.f65530a = z;
        this.b = j2;
        this.f65531c = atomicBoolean;
        this.f65532d = atomicBoolean2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f65530a == dVar.f65530a && this.b == dVar.b && Intrinsics.e(this.f65531c, dVar.f65531c) && Intrinsics.e(this.f65532d, dVar.f65532d);
    }

    public final int hashCode() {
        return this.f65532d.hashCode() + ((this.f65531c.hashCode() + l.c(Boolean.hashCode(this.f65530a) * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "ProcessLogCorrelation(isReInitProcessCall=" + this.f65530a + ", createdAtMillis=" + this.b + ", requestLogged=" + this.f65531c + ", responseLogged=" + this.f65532d + ")";
    }
}
