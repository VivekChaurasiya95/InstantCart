package androidx.compose.foundation.lazy.layout;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 extends androidx.compose.ui.p implements androidx.compose.ui.node.o {
    public k0 o;

    @Override // androidx.compose.ui.p
    public final void S0() {
        this.o.f4019j = this;
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        k0 k0Var = this.o;
        k0Var.e();
        k0Var.b = null;
        k0Var.f4012c = -1;
    }

    @Override // androidx.compose.ui.node.o
    public final void c(androidx.compose.ui.node.h0 h0Var) {
        androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
        ArrayList arrayList = this.o.f4018i;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            d0 d0Var = (d0) arrayList.get(i2);
            androidx.compose.ui.graphics.layer.b bVar2 = d0Var.n;
            if (bVar2 != null) {
                long j2 = d0Var.f3966m;
                long j3 = bVar2.t;
                float f2 = ((int) (j2 >> 32)) - ((int) (j3 >> 32));
                float f3 = ((int) (j2 & 4294967295L)) - ((int) (4294967295L & j3));
                ((androidx.appcompat.app.v) bVar.b.b).B(f2, f3);
                try {
                    com.facebook.appevents.internal.e.o(h0Var, bVar2);
                    ((androidx.appcompat.app.v) bVar.b.b).B(-f2, -f3);
                } catch (Throwable th) {
                    ((androidx.appcompat.app.v) bVar.b.b).B(-f2, -f3);
                    throw th;
                }
            }
        }
        h0Var.a();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g0) && Intrinsics.e(this.o, ((g0) obj).o);
    }

    public final int hashCode() {
        return this.o.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.o + ')';
    }
}
