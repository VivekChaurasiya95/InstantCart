package in.swiggy.android.widget.rig.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j1 f77435a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f77436c;

    public c1(j1 j1Var, long j2, Long l2) {
        this.f77435a = j1Var;
        this.b = j2;
        this.f77436c = l2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return this.f77435a.equals(c1Var.f77435a) && this.b == c1Var.b && Intrinsics.e(this.f77436c, c1Var.f77436c);
    }

    public final int hashCode() {
        int iC = androidx.camera.camera2.internal.l.c(this.f77435a.hashCode() * 31, 31, this.b);
        Long l2 = this.f77436c;
        return iC + (l2 == null ? 0 : l2.hashCode());
    }

    public final String toString() {
        return "RigToingRecordedOccurrence(occurrence=" + this.f77435a + ", firstSeenAtMs=" + this.b + ", lastSeenAtMs=" + this.f77436c + ")";
    }
}
