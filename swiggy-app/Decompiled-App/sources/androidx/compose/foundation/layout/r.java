package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.collection.p0 f3624a = c(true);
    public static final androidx.collection.p0 b = c(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f3625c = new u(androidx.compose.ui.b.f6879a, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q f3626d = q.b;

    public static final void a(androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-211209833);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, f3626d, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new p(qVar, i2, i4);
        }
    }

    public static final void b(androidx.compose.ui.layout.s1 s1Var, androidx.compose.ui.layout.t1 t1Var, androidx.compose.ui.layout.y0 y0Var, LayoutDirection layoutDirection, int i2, int i3, androidx.compose.ui.c cVar) {
        androidx.compose.ui.c cVar2;
        Object objM = y0Var.m();
        o oVar = objM instanceof o ? (o) objM : null;
        androidx.compose.ui.layout.s1.i(s1Var, t1Var, ((oVar == null || (cVar2 = oVar.o) == null) ? cVar : cVar2).a((((long) t1Var.f7711a) << 32) | (((long) t1Var.b) & 4294967295L), (((long) i2) << 32) | (((long) i3) & 4294967295L), layoutDirection));
    }

    public static final androidx.collection.p0 c(boolean z) {
        androidx.collection.p0 p0Var = new androidx.collection.p0(9);
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
        p0Var.m(gVar, new u(gVar, z));
        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.b;
        p0Var.m(gVar2, new u(gVar2, z));
        androidx.compose.ui.g gVar3 = androidx.compose.ui.b.f6880c;
        p0Var.m(gVar3, new u(gVar3, z));
        androidx.compose.ui.g gVar4 = androidx.compose.ui.b.f6881d;
        p0Var.m(gVar4, new u(gVar4, z));
        androidx.compose.ui.g gVar5 = androidx.compose.ui.b.f6882e;
        p0Var.m(gVar5, new u(gVar5, z));
        androidx.compose.ui.g gVar6 = androidx.compose.ui.b.f6883f;
        p0Var.m(gVar6, new u(gVar6, z));
        androidx.compose.ui.g gVar7 = androidx.compose.ui.b.f6884g;
        p0Var.m(gVar7, new u(gVar7, z));
        androidx.compose.ui.g gVar8 = androidx.compose.ui.b.f6885h;
        p0Var.m(gVar8, new u(gVar8, z));
        androidx.compose.ui.g gVar9 = androidx.compose.ui.b.f6886i;
        p0Var.m(gVar9, new u(gVar9, z));
        return p0Var;
    }

    public static final androidx.compose.ui.layout.z0 d(androidx.compose.ui.c cVar, boolean z) {
        androidx.compose.ui.layout.z0 z0Var = (androidx.compose.ui.layout.z0) (z ? f3624a : b).g(cVar);
        return z0Var == null ? new u(cVar, z) : z0Var;
    }

    public static final u e(androidx.compose.ui.g gVar, boolean z, androidx.compose.runtime.m mVar, int i2) {
        if (gVar.equals(androidx.compose.ui.b.f6879a) && !z) {
            androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
            i0Var.j0(244332343);
            i0Var.s(false);
            return f3625c;
        }
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.j0(244380021);
        boolean z2 = true;
        boolean z3 = (((i2 & 14) ^ 6) > 4 && i0Var2.g(gVar)) || (i2 & 6) == 4;
        if ((((i2 & 112) ^ 48) <= 32 || !i0Var2.h(z)) && (i2 & 48) != 32) {
            z2 = false;
        }
        boolean z4 = z3 | z2;
        Object objU = i0Var2.U();
        if (z4 || objU == androidx.compose.runtime.l.f6605a) {
            objU = new u(gVar, z);
            i0Var2.t0(objU);
        }
        u uVar = (u) objU;
        i0Var2.s(false);
        return uVar;
    }
}
