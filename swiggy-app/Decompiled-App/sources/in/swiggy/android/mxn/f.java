package in.swiggy.android.mxn;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f58433a;
    public final c b;

    public f(e eVar, c cVar) {
        this.f58433a = eVar;
        this.b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f58433a, fVar.f58433a) && Intrinsics.e(this.b, fVar.b);
    }

    public final int hashCode() {
        e eVar = this.f58433a;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        c cVar = this.b;
        return iHashCode + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        return "Outline(radius=" + this.f58433a + ", borders=" + this.b + ")";
    }
}
