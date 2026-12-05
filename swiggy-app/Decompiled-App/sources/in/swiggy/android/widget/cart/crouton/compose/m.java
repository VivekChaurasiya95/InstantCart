package in.swiggy.android.widget.cart.crouton.compose;

import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.runtime.i0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class m implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69206a = 0;
    public final /* synthetic */ in.swiggy.android.widget.cart.crouton.compose.kit.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f69207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f69208d;

    public /* synthetic */ m(androidx.compose.ui.q qVar, in.swiggy.android.widget.cart.crouton.compose.kit.g gVar, Function1 function1) {
        this.f69208d = qVar;
        this.b = gVar;
        this.f69207c = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f69206a;
        androidx.compose.ui.q qVar = this.f69208d;
        Function1 function1 = this.f69207c;
        in.swiggy.android.widget.cart.crouton.compose.kit.g gVar = this.b;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.ui.q qVarE = n2.e(qVar, 1.0f);
                    long j2 = in.swiggy.android.dls.compose.theme.a.w0;
                    androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.d(qVarE, j2, androidx.compose.foundation.shape.g.b(d.o)), 12.0f, 8.0f);
                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    in.swiggy.android.widget.cart.crouton.compose.kit.f fVar = gVar.b;
                    String str = gVar.f69180c;
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    if (fVar == null) {
                        i0Var.j0(5851938);
                    } else {
                        i0Var.j0(5851939);
                        androidx.transition.h.t(fVar, n2.o(nVar, 20.0f), i0Var, 48);
                        n1.a(i0Var, n2.o(nVar, 8.0f));
                    }
                    i0Var.s(false);
                    com.facebook.internal.x.g(gVar.f69179a, TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, new r1(1.0f, true), 2, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                    if (str != null) {
                        i0Var.j0(6383651);
                        n1.a(i0Var, n2.o(nVar, 8.0f));
                        long j3 = d.t;
                        boolean zG = i0Var.g(gVar) | i0Var.g(function1);
                        Object objU = i0Var.U();
                        if (zG || objU == androidx.compose.runtime.l.f6605a) {
                            objU = new p(0, (Object) gVar, (Object) function1);
                            i0Var.t0(objU);
                        }
                        androidx.transition.h.s(str, j3, j2, (Function0) objU, i0Var, 48);
                    } else {
                        i0Var.j0(2867910);
                    }
                    i0Var.s(false);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                androidx.transition.h.l(gVar, function1, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(385));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ m(in.swiggy.android.widget.cart.crouton.compose.kit.g gVar, Function1 function1, androidx.compose.ui.q qVar, int i2) {
        this.b = gVar;
        this.f69207c = function1;
        this.f69208d = qVar;
    }
}
