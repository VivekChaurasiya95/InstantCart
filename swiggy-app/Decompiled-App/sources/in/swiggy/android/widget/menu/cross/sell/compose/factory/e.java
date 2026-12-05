package in.swiggy.android.widget.menu.cross.sell.compose.factory;

import in.swiggy.android.widget.compose.kit.h0;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f75080a;
    public final h0 b;

    public e(f fVar, h0 h0Var) {
        this.f75080a = fVar;
        this.b = h0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            return this.f75080a.equals(eVar.f75080a) && this.b == eVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f75080a.hashCode() * 31);
    }

    public final String toString() {
        return "MenuCrossSellOutgoingRow(placement=" + this.f75080a + ", slot=" + this.b + ")";
    }
}
