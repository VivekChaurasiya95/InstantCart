package in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.dls.common_component_kit.model.t;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f80281a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f80282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f80283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f80284e;

    public f(t tVar, long j2, boolean z, boolean z2, d dVar) {
        tVar.getClass();
        this.f80281a = tVar;
        this.b = j2;
        this.f80282c = z;
        this.f80283d = z2;
        this.f80284e = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f80281a, fVar.f80281a) && this.b == fVar.b && this.f80282c == fVar.f80282c && this.f80283d == fVar.f80283d && this.f80284e.equals(fVar.f80284e);
    }

    public final int hashCode() {
        return this.f80284e.hashCode() + w.c(w.c(l.c(this.f80281a.hashCode() * 31, 31, this.b), 31, this.f80282c), 31, this.f80283d);
    }

    public final String toString() {
        return "TimerState(timer=" + this.f80281a + ", remaining=" + this.b + ", isTimerEnabled=" + this.f80282c + ", isExpired=" + this.f80283d + ", item=" + this.f80284e + ")";
    }
}
