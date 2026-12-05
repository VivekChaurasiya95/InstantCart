package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6016a;
    public final /* synthetic */ androidx.compose.foundation.layout.a2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.internal.f f6017c;

    public /* synthetic */ v(androidx.compose.foundation.layout.a2 a2Var, androidx.compose.runtime.internal.f fVar, int i2) {
        this.f6016a = i2;
        this.b = a2Var;
        this.f6017c = fVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f6016a;
        androidx.compose.runtime.internal.f fVar = this.f6017c;
        androidx.compose.foundation.layout.a2 a2Var = this.b;
        int i3 = 1;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    q5.a(((r5) i0Var.k(s5.b)).f5934k, androidx.compose.runtime.internal.g.d(165539859, new v(a2Var, fVar, i3), i0Var), i0Var, 48);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.ui.q qVarJ = androidx.compose.foundation.layout.k.j(androidx.compose.foundation.layout.n2.a(androidx.compose.ui.n.b, t.b, t.f5980c), a2Var);
                    androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6888k, i0Var2, 54);
                    int iJ = androidx.compose.runtime.t.j(i0Var2);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarJ);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                    Function2 function2 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iJ))) {
                        defpackage.w.A(iJ, i0Var2, iJ, function2);
                    }
                    androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                    fVar.invoke(androidx.compose.foundation.layout.k2.f3597a, i0Var2, 6);
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
