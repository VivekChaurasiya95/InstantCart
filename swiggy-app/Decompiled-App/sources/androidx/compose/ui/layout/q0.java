package androidx.compose.ui.layout;

import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 extends androidx.compose.ui.node.d0 {
    public final /* synthetic */ t0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f7692c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(t0 t0Var, Function2 function2, String str) {
        super(str);
        this.b = t0Var;
        this.f7692c = function2;
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final a1 mo3measure3p2s80s(b1 b1Var, List list, long j2) {
        t0 t0Var = this.b;
        o0 o0Var = t0Var.f7705h;
        o0Var.f7685a = b1Var.getLayoutDirection();
        o0Var.b = b1Var.l0();
        o0Var.f7686c = b1Var.s0();
        boolean zM = b1Var.M();
        Function2 function2 = this.f7692c;
        if (zM || t0Var.f7699a.f7809i == null) {
            t0Var.f7701d = 0;
            a1 a1Var = (a1) function2.invoke(o0Var, new androidx.compose.ui.unit.b(j2));
            return new p0(a1Var, t0Var, t0Var.f7701d, a1Var, 1);
        }
        t0Var.f7702e = 0;
        a1 a1Var2 = (a1) function2.invoke(t0Var.f7706i, new androidx.compose.ui.unit.b(j2));
        return new p0(a1Var2, t0Var, t0Var.f7702e, a1Var2, 0);
    }
}
