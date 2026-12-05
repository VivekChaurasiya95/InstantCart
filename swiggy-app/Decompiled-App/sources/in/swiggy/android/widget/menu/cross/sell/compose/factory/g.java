package in.swiggy.android.widget.menu.cross.sell.compose.factory;

import androidx.appcompat.widget.a1;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f75084a;
    public final h0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f75085c;

    public g(f fVar, h0 h0Var, List list) {
        list.getClass();
        this.f75084a = fVar;
        this.b = h0Var;
        this.f75085c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f75084a, gVar.f75084a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f75085c, gVar.f75085c);
    }

    public final int hashCode() {
        f fVar = this.f75084a;
        int iHashCode = (fVar == null ? 0 : fVar.hashCode()) * 31;
        h0 h0Var = this.b;
        return this.f75085c.hashCode() + ((iHashCode + (h0Var != null ? h0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuCrossSellRenderState(activePlacement=");
        sb.append(this.f75084a);
        sb.append(", activeSlot=");
        sb.append(this.b);
        sb.append(", outgoingRows=");
        return a1.m(sb, this.f75085c, ")");
    }

    public g(List list, int i2) {
        this(null, null, (i2 & 4) != 0 ? EmptyList.f87280a : list);
    }
}
