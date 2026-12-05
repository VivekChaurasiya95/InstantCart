package in.swiggy.android.widget.rig.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77623a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f77624c;

    public j1(int i2, Integer num, String str) {
        this.f77623a = str;
        this.b = i2;
        this.f77624c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return this.f77623a.equals(j1Var.f77623a) && this.b == j1Var.b && Intrinsics.e(this.f77624c, j1Var.f77624c);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.b, this.f77623a.hashCode() * 31, 31);
        Integer num = this.f77624c;
        return iB + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return androidx.appcompat.widget.a1.l(androidx.activity.a.r(this.b, "RigToingVisibleOccurrence(occurrenceKey=", this.f77623a, ", adapterPosition=", ", oneBasedPosition="), this.f77624c, ")");
    }
}
