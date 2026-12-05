package in.swiggy.android.widget.compact.item.compose.factory;

import in.swiggy.android.widget.rig.compose.factory.s;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f69671a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f69672c;

    public e(c cVar, g gVar, s sVar) {
        this.f69671a = cVar;
        this.b = gVar;
        this.f69672c = sVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f69671a.equals(eVar.f69671a) && this.b.equals(eVar.b) && Intrinsics.e(this.f69672c, eVar.f69672c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f69671a.hashCode() * 31)) * 31;
        s sVar = this.f69672c;
        return iHashCode + (sVar == null ? 0 : sVar.hashCode());
    }

    public final String toString() {
        return "CompactItemHostActions(showDishDetails=" + this.f69671a + ", openCart=" + this.b + ", onPositiveQuantity=" + this.f69672c + ")";
    }
}
