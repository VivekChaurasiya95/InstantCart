package in.swiggy.android.widget.menu.cross.sell.compose.factory;

import in.swiggy.android.widget.menu.cross.sell.compose.kit.MenuCrossSellPointerSide;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuCrossSellPointerSide f75064a;
    public final Float b;

    public a(MenuCrossSellPointerSide menuCrossSellPointerSide, Float f2) {
        menuCrossSellPointerSide.getClass();
        this.f75064a = menuCrossSellPointerSide;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f75064a == aVar.f75064a && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f75064a.hashCode() * 31;
        Float f2 = this.b;
        return iHashCode + (f2 == null ? 0 : f2.hashCode());
    }

    public final String toString() {
        return "CrossSellPointerSpec(side=" + this.f75064a + ", horizontalFraction=" + this.b + ")";
    }
}
