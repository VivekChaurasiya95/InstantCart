package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5415a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5417d;

    public /* synthetic */ a(androidx.compose.runtime.h1 h1Var, androidx.compose.foundation.layout.a2 a2Var, Function2 function2) {
        this.f5415a = 2;
        this.f5417d = h1Var;
        this.b = a2Var;
        this.f5416c = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.compose.runtime.internal.f fVarD;
        int i2 = this.f5415a;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        Object obj3 = this.f5416c;
        Object obj4 = this.b;
        Object obj5 = this.f5417d;
        int i3 = 1;
        byte b = 0;
        switch (i2) {
            case 0:
                Function2 function2 = (Function2) obj3;
                Function2 function3 = (Function2) obj5;
                androidx.compose.runtime.internal.f fVar = (androidx.compose.runtime.internal.f) obj4;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iJ = androidx.compose.runtime.t.j(i0Var);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    Function2 function4 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                        defpackage.w.A(iJ, i0Var, iJ, function4);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.runtime.internal.f fVarD2 = null;
                    if (function2 == null) {
                        i0Var.j0(-97968969);
                        i0Var.s(false);
                        fVarD = null;
                    } else {
                        i0Var.j0(-97968968);
                        fVarD = androidx.compose.runtime.internal.g.d(1737550099, new c(function2, b, b), i0Var);
                        i0Var.s(false);
                    }
                    if (function3 == null) {
                        i0Var.j0(-97547524);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-97547523);
                        fVarD2 = androidx.compose.runtime.internal.g.d(1265552690, new c(function3, i3, b), i0Var);
                        i0Var.s(false);
                    }
                    j.a(fVarD, fVarD2, i0Var, 6);
                    defpackage.w.B(0, fVar, i0Var, true);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj3;
                androidx.compose.foundation.layout.a2 a2Var = (androidx.compose.foundation.layout.a2) obj5;
                androidx.compose.runtime.internal.f fVar2 = (androidx.compose.runtime.internal.f) obj4;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    androidx.compose.runtime.j.a(g0.f5606a.a(Float.valueOf(androidx.compose.ui.graphics.a0.e(((androidx.compose.ui.graphics.a0) h1Var.getValue()).f7017a))), androidx.compose.runtime.internal.g.d(-869936862, new v(a2Var, fVar2, b), i0Var2), i0Var2, 56);
                } else {
                    i0Var2.c0();
                }
                break;
            default:
                androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) obj5;
                androidx.compose.foundation.layout.a2 a2Var2 = (androidx.compose.foundation.layout.a2) obj4;
                Function2 function5 = (Function2) obj3;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    androidx.compose.ui.q qVarG = androidx.compose.ui.layout.f0.g(nVar, "border");
                    long j2 = ((androidx.compose.ui.geometry.e) h1Var2.getValue()).f7003a;
                    int i4 = m2.f5746a;
                    androidx.compose.ui.q qVarC = androidx.compose.ui.draw.h.c(qVarG, new androidx.compose.foundation.lazy.layout.c0(j2, a2Var2, i3));
                    androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, true);
                    int iJ2 = androidx.compose.runtime.t.j(i0Var3);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarC);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function1);
                    } else {
                        i0Var3.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var3, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var3, kVarM2, androidx.compose.ui.node.f.f7796f);
                    Function2 function6 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var3.S || !Intrinsics.e(i0Var3.U(), Integer.valueOf(iJ2))) {
                        defpackage.w.A(iJ2, i0Var3, iJ2, function6);
                    }
                    androidx.compose.runtime.j.r(i0Var3, qVarD2, androidx.compose.ui.node.f.f7794d);
                    if (function5 == null) {
                        i0Var3.j0(-1295979683);
                    } else {
                        i0Var3.j0(235288868);
                        function5.invoke(i0Var3, 0);
                    }
                    i0Var3.s(false);
                    i0Var3.s(true);
                } else {
                    i0Var3.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(Object obj, Object obj2, androidx.compose.runtime.internal.f fVar, int i2) {
        this.f5415a = i2;
        this.f5416c = obj;
        this.f5417d = obj2;
        this.b = fVar;
    }
}
