package in.swiggy.android.overlays.trackCrouton.logs;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f61521a;
    public final long b;

    public i(d dVar, long j2) {
        dVar.getClass();
        this.f61521a = dVar;
        this.b = j2;
    }

    public final d a() {
        return this.f61521a;
    }

    public final long b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f61521a, iVar.f61521a) && this.b == iVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f61521a.hashCode() * 31);
    }

    public final String toString() {
        return "ProcessedLog(log=" + this.f61521a + ", timestampMs=" + this.b + ")";
    }
}
