package in.swiggy.android.widget.compact.item.v2.compose.factory;

import in.swiggy.android.widget.rig.compose.factory.t;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f69767a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f69768c;

    public f(d dVar, g gVar, t tVar) {
        this.f69767a = dVar;
        this.b = gVar;
        this.f69768c = tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f69767a.equals(fVar.f69767a) && this.b.equals(fVar.b) && Intrinsics.e(this.f69768c, fVar.f69768c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f69767a.hashCode() * 31)) * 31;
        t tVar = this.f69768c;
        return iHashCode + (tVar == null ? 0 : tVar.hashCode());
    }

    public final String toString() {
        return "CompactItemV2HostActions(showDishDetails=" + this.f69767a + ", openCart=" + this.b + ", onPositiveQuantity=" + this.f69768c + ")";
    }
}
