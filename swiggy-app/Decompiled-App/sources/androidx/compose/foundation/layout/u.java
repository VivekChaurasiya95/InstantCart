package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes.dex */
public final class u implements androidx.compose.ui.layout.z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.c f3652a;
    public final boolean b;

    public u(androidx.compose.ui.c cVar, boolean z) {
        this.f3652a = cVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.f3652a, uVar.f3652a) && this.b == uVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f3652a.hashCode() * 31);
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final androidx.compose.ui.layout.a1 mo3measure3p2s80s(final androidx.compose.ui.layout.b1 b1Var, final List list, long j2) {
        int iK;
        int iJ;
        androidx.compose.ui.layout.t1 t1VarR;
        if (list.isEmpty()) {
            return b1Var.c0(androidx.compose.ui.unit.b.k(j2), androidx.compose.ui.unit.b.j(j2), kotlin.collections.p0.c(), new androidx.activity.n0(23));
        }
        long j3 = this.b ? j2 : j2 & (-8589934589L);
        if (list.size() == 1) {
            final androidx.compose.ui.layout.y0 y0Var = (androidx.compose.ui.layout.y0) list.get(0);
            Object objM = y0Var.m();
            o oVar = objM instanceof o ? (o) objM : null;
            if (oVar != null ? oVar.p : false) {
                iK = androidx.compose.ui.unit.b.k(j2);
                iJ = androidx.compose.ui.unit.b.j(j2);
                int iK2 = androidx.compose.ui.unit.b.k(j2);
                int iJ2 = androidx.compose.ui.unit.b.j(j2);
                if (!((iJ2 >= 0) & (iK2 >= 0))) {
                    androidx.compose.ui.unit.j.a("width and height must be >= 0");
                }
                t1VarR = y0Var.R(androidx.compose.ui.unit.c.h(iK2, iK2, iJ2, iJ2));
            } else {
                t1VarR = y0Var.R(j3);
                iK = Math.max(androidx.compose.ui.unit.b.k(j2), t1VarR.f7711a);
                iJ = Math.max(androidx.compose.ui.unit.b.j(j2), t1VarR.b);
            }
            final int i2 = iJ;
            final int i3 = iK;
            final androidx.compose.ui.layout.t1 t1Var = t1VarR;
            return b1Var.c0(i3, i2, kotlin.collections.p0.c(), new Function1() { // from class: androidx.compose.foundation.layout.s
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    r.b((androidx.compose.ui.layout.s1) obj, t1Var, y0Var, b1Var.getLayoutDirection(), i3, i2, this.f3652a);
                    return Unit.f87273a;
                }
            });
        }
        final androidx.compose.ui.layout.t1[] t1VarArr = new androidx.compose.ui.layout.t1[list.size()];
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.f87427a = androidx.compose.ui.unit.b.k(j2);
        final Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        ref$IntRef2.f87427a = androidx.compose.ui.unit.b.j(j2);
        List list2 = list;
        int size = list2.size();
        boolean z = false;
        for (int i4 = 0; i4 < size; i4++) {
            androidx.compose.ui.layout.y0 y0Var2 = (androidx.compose.ui.layout.y0) list.get(i4);
            Object objM2 = y0Var2.m();
            o oVar2 = objM2 instanceof o ? (o) objM2 : null;
            if (oVar2 != null ? oVar2.p : false) {
                z = true;
            } else {
                androidx.compose.ui.layout.t1 t1VarR2 = y0Var2.R(j3);
                t1VarArr[i4] = t1VarR2;
                ref$IntRef.f87427a = Math.max(ref$IntRef.f87427a, t1VarR2.f7711a);
                ref$IntRef2.f87427a = Math.max(ref$IntRef2.f87427a, t1VarR2.b);
            }
        }
        if (z) {
            int i5 = ref$IntRef.f87427a;
            int i6 = i5 != Integer.MAX_VALUE ? i5 : 0;
            int i7 = ref$IntRef2.f87427a;
            long jA = androidx.compose.ui.unit.c.a(i6, i5, i7 != Integer.MAX_VALUE ? i7 : 0, i7);
            int size2 = list2.size();
            for (int i8 = 0; i8 < size2; i8++) {
                androidx.compose.ui.layout.y0 y0Var3 = (androidx.compose.ui.layout.y0) list.get(i8);
                Object objM3 = y0Var3.m();
                o oVar3 = objM3 instanceof o ? (o) objM3 : null;
                if (oVar3 != null ? oVar3.p : false) {
                    t1VarArr[i8] = y0Var3.R(jA);
                }
            }
        }
        return b1Var.c0(ref$IntRef.f87427a, ref$IntRef2.f87427a, kotlin.collections.p0.c(), new Function1() { // from class: androidx.compose.foundation.layout.t
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.ui.layout.s1 s1Var = (androidx.compose.ui.layout.s1) obj;
                androidx.compose.ui.layout.t1[] t1VarArr2 = t1VarArr;
                int length = t1VarArr2.length;
                int i9 = 0;
                int i10 = 0;
                while (i10 < length) {
                    int i11 = i9;
                    androidx.compose.ui.layout.t1 t1Var2 = t1VarArr2[i10];
                    t1Var2.getClass();
                    r.b(s1Var, t1Var2, (androidx.compose.ui.layout.y0) list.get(i11), b1Var.getLayoutDirection(), ref$IntRef.f87427a, ref$IntRef2.f87427a, this.f3652a);
                    i10++;
                    i9 = i11 + 1;
                }
                return Unit.f87273a;
            }
        });
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BoxMeasurePolicy(alignment=");
        sb.append(this.f3652a);
        sb.append(", propagateMinConstraints=");
        return androidx.camera.camera2.internal.l.x(sb, this.b, ')');
    }
}
