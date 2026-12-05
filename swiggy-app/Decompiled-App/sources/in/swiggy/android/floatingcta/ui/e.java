package in.swiggy.android.floatingcta.ui;

import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.s;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import com.swiggy.android.dw.renderer.compose.view.w;
import in.swiggy.android.tejas.r;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50755a = 0;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f50756c;

    public /* synthetic */ e(d0 d0Var, y2 y2Var) {
        this.b = d0Var;
        this.f50756c = y2Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        d0 d0Var;
        q qVar;
        w0 w0Var;
        int i2 = this.f50755a;
        Object obj3 = this.f50756c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                d0 d0Var2 = (d0) obj4;
                y2 y2Var = (y2) obj3;
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    c2 c2VarB = k.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1);
                    n nVar = n.b;
                    q qVarE = n2.e(nVar, 1.0f);
                    long jC = a0.c(0.45f, a0.f7009e, 14);
                    boolean zA = d0Var2.f3764j.a();
                    Object objU = i0Var.U();
                    w0 w0Var2 = l.f6605a;
                    if (objU == w0Var2) {
                        objU = t.p(Boolean.FALSE);
                        i0Var.t0(objU);
                    }
                    h1 h1Var = (h1) objU;
                    if (((Boolean) h1Var.getValue()).booleanValue()) {
                        f2 = 1.0f;
                    }
                    y2 y2VarB = androidx.compose.animation.core.e.b(f2, ((Boolean) h1Var.getValue()).booleanValue() ? androidx.compose.animation.core.c.i(0, 0, null, 6) : androidx.compose.animation.core.c.i(r.ERROR_CODE_BAD_REQUEST, 0, null, 6), null, null, i0Var, 0, 28);
                    Boolean boolValueOf = Boolean.valueOf(zA);
                    boolean zH = i0Var.h(zA) | i0Var.e(1000);
                    Object objU2 = i0Var.U();
                    if (zH || objU2 == w0Var2) {
                        objU2 = new FloatingCtaExpandedCardKt$verticalScrollIndicator$1$1(zA, h1Var, null);
                        i0Var.t0(objU2);
                    }
                    j.g(i0Var, boolValueOf, (Function2) objU2);
                    boolean zG = i0Var.g(y2VarB) | i0Var.g(d0Var2) | i0Var.d(4.0f) | i0Var.d(32.0f) | i0Var.f(jC);
                    Object objU3 = i0Var.U();
                    if (zG || objU3 == w0Var2) {
                        d0Var = d0Var2;
                        qVar = qVarE;
                        w0Var = w0Var2;
                        w wVar = new w(d0Var, jC, y2VarB, 4);
                        i0Var.t0(wVar);
                        objU3 = wVar;
                    } else {
                        d0Var = d0Var2;
                        qVar = qVarE;
                        w0Var = w0Var2;
                    }
                    q qVarThen = qVar.then(androidx.compose.ui.draw.h.c(nVar, (Function1) objU3));
                    boolean zG2 = i0Var.g(y2Var);
                    Object objU4 = i0Var.U();
                    if (zG2 || objU4 == w0Var) {
                        objU4 = new defpackage.r(y2Var, 12);
                        i0Var.t0(objU4);
                    }
                    s.a(qVarThen, d0Var, c2VarB, null, null, null, false, null, (Function1) objU4, i0Var, 384, 504);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                d.b((in.swiggy.android.floatingcta.g) obj4, (q) obj3, (m) obj, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e(in.swiggy.android.floatingcta.g gVar, q qVar, int i2) {
        this.b = gVar;
        this.f50756c = qVar;
    }
}
