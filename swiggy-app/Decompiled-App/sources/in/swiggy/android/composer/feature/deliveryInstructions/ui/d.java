package in.swiggy.android.composer.feature.deliveryInstructions.ui;

import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.material.c0;
import androidx.compose.material.d0;
import androidx.compose.material.r5;
import androidx.compose.material.s5;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.z2;
import androidx.compose.ui.g;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37881a = 0;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.track.deliveryInstructions.a f37882c;

    public /* synthetic */ d(String str, in.swiggy.android.track.deliveryInstructions.a aVar) {
        this.b = str;
        this.f37882c = aVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f37881a;
        in.swiggy.android.track.deliveryInstructions.a aVar = this.f37882c;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    g gVar = androidx.compose.ui.b.f6882e;
                    n nVar = n.b;
                    q qVarK = k.k(nVar, 45.0f);
                    z0 z0VarD = r.d(gVar, false);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    q qVarD = j.d(i0Var, qVarK);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    Function2 function2 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
                    Function2 function3 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var, kVarM, function3);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function4 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
                    Function1 function1 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var, function1);
                    Function2 function5 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD, function5);
                    z2 z2Var = d0.f5512a;
                    q qVarK2 = k.k(p.d(nVar, ((c0) i0Var.k(z2Var)).e(), androidx.compose.ui.graphics.i0.b), 20.0f);
                    a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    q qVarD2 = j.d(i0Var, qVarK2);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                    androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
                    androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
                    long jD = ((c0) i0Var.k(z2Var)).d();
                    z2 z2Var2 = s5.b;
                    in.swiggy.android.commons.utils.c.p(this.b, null, jD, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, ((r5) i0Var.k(z2Var2)).f5933j, false, i0Var, 0, 0, 196602);
                    String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.got_it);
                    long jF = ((c0) i0Var.k(z2Var)).f();
                    b1 b1Var = ((r5) i0Var.k(z2Var2)).f5932i;
                    q qVarO = k.o(new androidx.compose.foundation.layout.b1(androidx.compose.ui.b.o), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    boolean zG = i0Var.g(aVar);
                    Object objU = i0Var.U();
                    if (zG || objU == l.f6605a) {
                        objU = new in.swiggy.android.compose.cartcrouton.f(aVar, 11);
                        i0Var.t0(objU);
                    }
                    in.swiggy.android.commons.utils.c.p(strA, p.k(qVarO, false, null, null, null, (Function0) objU, 15), jF, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, b1Var, false, i0Var, 0, 0, 196600);
                    i0Var.s(true);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                com.google.common.util.concurrent.c.b(this.b, aVar, (m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ d(String str, in.swiggy.android.track.deliveryInstructions.a aVar, int i2) {
        this.b = str;
        this.f37882c = aVar;
    }
}
