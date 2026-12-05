package in.swiggy.android.track.v4.data.mapwidget.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f66507a;
    public final e b;

    public f(e eVar, e eVar2) {
        this.f66507a = eVar;
        this.b = eVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f66507a, fVar.f66507a) && Intrinsics.e(this.b, fVar.b);
    }

    public final int hashCode() {
        e eVar = this.f66507a;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        e eVar2 = this.b;
        return iHashCode + (eVar2 != null ? eVar2.hashCode() : 0);
    }

    public final String toString() {
        return "TextBlock(title=" + this.f66507a + ", subtitle=" + this.b + ")";
    }
}
