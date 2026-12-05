package in.swiggy.android.compose.screen.host.composable;

import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.p;
import androidx.compose.foundation.shape.g;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.ui.draw.n;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import in.swiggy.android.dls.i;
import in.swiggy.dls.componentkit.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34765a;
    public final /* synthetic */ long b;

    public /* synthetic */ c(long j2, int i2) {
        this.f34765a = i2;
        this.b = j2;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f34765a;
        long j2 = this.b;
        switch (i2) {
            case 0:
                q qVar = (q) obj;
                ((Integer) obj3).intValue();
                qVar.getClass();
                i0 i0Var = (i0) ((m) obj2);
                i0Var.j0(-561653381);
                q qVarF = p.f(p.d(n.a(qVar, g.b(15.0f)), a0.f7009e, g.b(15.0f)), 2.0f, j2, g.b(15.0f));
                i0Var.s(false);
                return qVarF;
            case 1:
                m mVar = (m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((String) obj).getClass();
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                    p.a(com.google.android.play.core.appupdate.b.A0(f.dls_ck_chevron_right_8dp, i0Var2, 0), null, n2.f3607c, null, o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(j2, 5), i0Var2, 25016, 40);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            default:
                m mVar2 = (m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((String) obj).getClass();
                i0 i0Var3 = (i0) mVar2;
                if (i0Var3.Z(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(i.dls_generic_chevron_right_12dp, i0Var3, 0);
                    androidx.compose.ui.graphics.q qVar2 = new androidx.compose.ui.graphics.q(j2, 5);
                    k0 k0Var = n2.f3607c;
                    Object objU = i0Var3.U();
                    if (objU == l.f6605a) {
                        objU = new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(6);
                        i0Var3.t0(objU);
                    }
                    p.a(cVarA0, null, r.a(k0Var, (Function1) objU), null, o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar2, i0Var3, 24632, 40);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
        }
    }
}
