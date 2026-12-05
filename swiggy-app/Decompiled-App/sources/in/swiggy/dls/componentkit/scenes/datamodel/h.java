package in.swiggy.dls.componentkit.scenes.datamodel;

import com.google.android.material.shape.o;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f81970a;
    public final k b;

    public h(o oVar, k kVar) {
        oVar.getClass();
        this.f81970a = oVar;
        this.b = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f81970a, hVar.f81970a) && Intrinsics.e(this.b, hVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f81970a.hashCode() * 31;
        k kVar = this.b;
        return iHashCode + (kVar == null ? 0 : kVar.hashCode());
    }

    public final String toString() {
        return "GridItemBorderStyle(shapeAppearanceModel=" + this.f81970a + ", gradiantBorderStyle=" + this.b + ")";
    }
}
