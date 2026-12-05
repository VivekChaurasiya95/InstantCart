package defpackage;

import androidx.compose.foundation.layout.a2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.k2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.material.q5;
import androidx.compose.material.r5;
import androidx.compose.material.s5;
import androidx.compose.material.t;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.f;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.m;
import androidx.compose.ui.b;
import androidx.compose.ui.j;
import androidx.compose.ui.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f90866a;
    public final /* synthetic */ a2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f90867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f90868d;

    public /* synthetic */ q(a2 a2Var, boolean z, f fVar, int i2) {
        this.f90866a = i2;
        this.b = a2Var;
        this.f90867c = z;
        this.f90868d = fVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f90866a;
        f fVar = this.f90868d;
        boolean z = this.f90867c;
        a2 a2Var = this.b;
        int i3 = 1;
        m mVar = (m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    q5.a(((r5) i0Var.k(s5.b)).f5934k, g.d(-148197656, new q(a2Var, z, fVar, i3), i0Var), i0Var, 48);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.ui.q qVarJ = k.j(n2.a(n.b, t.b, t.f5980c), a2Var);
                    i2 i2VarA = g2.a(z ? k.f3586a : k.f3589e, b.f6888k, i0Var2, 48);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    androidx.compose.ui.q qVarD = j.d(i0Var2, qVarJ);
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
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                    fVar.invoke(k2.f3597a, i0Var2, 6);
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
