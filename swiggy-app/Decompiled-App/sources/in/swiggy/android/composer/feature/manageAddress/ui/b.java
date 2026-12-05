package in.swiggy.android.composer.feature.manageAddress.ui;

import androidx.appcompat.app.c0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38004a;
    public final /* synthetic */ m0 b;

    public /* synthetic */ b(m0 m0Var, int i2) {
        this.f38004a = i2;
        this.b = m0Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38004a;
        n nVar = n.b;
        m0 m0Var = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                in.swiggy.android.foodcartcommons.services.c.a(m0Var, (m) obj, j.t(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                com.payu.otpparser.d.d(m0Var, (m) obj, j.t(1));
                break;
            case 2:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Float fValueOf = Float.valueOf(0.55f);
                    m0 m0Var2 = this.b;
                    in.swiggy.android.track.v4.ui.orderinfo.widgets.e.k(m0Var2, null, fValueOf, 36.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 3456, 50);
                    i0Var.j0(1043118094);
                    n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, false, (d0) i0Var.k(e0.f44707a), nVar, 16.0f));
                    i0Var.j0(-913904338);
                    for (int i3 = 0; i3 < 3; i3++) {
                        i0Var.j0(1043118094);
                        z2 z2Var = e0.f44707a;
                        n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, false, (d0) i0Var.k(z2Var), nVar, 8.0f));
                        q qVarE = n2.e(nVar, 1.0f);
                        i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                        int iHashCode = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var.m();
                        q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                        j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                        j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                        j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                        in.swiggy.android.track.v4.ui.orderinfo.widgets.e.k(m0Var2, new androidx.compose.ui.unit.g(12.0f), null, 16.0f, 2.0f, null, i0Var, 27696, 36);
                        i0Var.j0(1043118094);
                        d0 d0Var = (d0) i0Var.k(z2Var);
                        i0Var.s(false);
                        d0Var.getClass();
                        n1.a(i0Var, n2.s(nVar, 8.0f));
                        in.swiggy.android.track.v4.ui.orderinfo.widgets.e.k(m0Var2, null, Float.valueOf((i3 * 0.08f) + 0.5f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 3072, 50);
                        n1.a(i0Var, new r1(1.0f, true));
                        in.swiggy.android.track.v4.ui.orderinfo.widgets.e.k(m0Var2, new androidx.compose.ui.unit.g(36.0f), null, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 3120, 52);
                        i0Var.s(true);
                        i0Var.j0(1043118094);
                        n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, false, (d0) i0Var.k(z2Var), nVar, 8.0f));
                    }
                    i0Var.s(false);
                    i0Var.j0(1043118094);
                    n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, false, (d0) i0Var.k(e0.f44707a), nVar, 32.0f));
                    in.swiggy.android.track.v4.ui.orderinfo.widgets.e.k(m0Var2, null, Float.valueOf(0.4f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 3456, 50);
                } else {
                    i0Var.c0();
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.track.v4.ui.orderinfo.widgets.e.j(m0Var, (m) obj, j.t(1));
                break;
            case 4:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    androidx.compose.ui.unit.g gVar = new androidx.compose.ui.unit.g(160.0f);
                    m0 m0Var3 = this.b;
                    in.swiggy.android.track.v4.ui.orderinfo.widgets.e.k(m0Var3, gVar, null, 46.0f, 48.0f, null, i0Var2, 27696, 36);
                    i0Var2.j0(1043118094);
                    n1.a(i0Var2, com.swiggy.gandalf.widgets.v2.h.k(i0Var2, false, (d0) i0Var2.k(e0.f44707a), nVar, 16.0f));
                    in.swiggy.android.track.v4.ui.orderinfo.widgets.e.k(m0Var3, new androidx.compose.ui.unit.g(160.0f), null, 46.0f, 48.0f, null, i0Var2, 27696, 36);
                } else {
                    i0Var2.c0();
                }
                break;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.android.track.v4.ui.orderinfo.widgets.e.h(m0Var, (m) obj, j.t(1));
                break;
            case 6:
                m mVar3 = (m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    Float fValueOf2 = Float.valueOf(0.65f);
                    m0 m0Var4 = this.b;
                    in.swiggy.android.track.v4.ui.orderinfo.widgets.e.k(m0Var4, null, fValueOf2, 36.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 3456, 50);
                    i0Var3.j0(1043118094);
                    z2 z2Var2 = e0.f44707a;
                    n1.a(i0Var3, com.swiggy.gandalf.widgets.v2.h.k(i0Var3, false, (d0) i0Var3.k(z2Var2), nVar, 16.0f));
                    i0Var3.j0(1043118094);
                    d0 d0Var2 = (d0) i0Var3.k(z2Var2);
                    i0Var3.s(false);
                    d0Var2.getClass();
                    i2 i2VarA2 = g2.a(new androidx.compose.foundation.layout.h(8.0f, true, new c0(false)), androidx.compose.ui.b.f6887j, i0Var3, 0);
                    int iHashCode2 = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                    q qVarD2 = androidx.compose.ui.j.d(i0Var3, nVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var3.n0();
                    if (i0Var3.S) {
                        i0Var3.l(function1);
                    } else {
                        i0Var3.w0();
                    }
                    j.r(i0Var3, i2VarA2, androidx.compose.ui.node.f.f7797g);
                    j.r(i0Var3, kVarM2, androidx.compose.ui.node.f.f7796f);
                    j.r(i0Var3, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                    j.r(i0Var3, qVarD2, androidx.compose.ui.node.f.f7794d);
                    i0Var3.j0(-565868710);
                    for (int i4 = 0; i4 < 4; i4++) {
                        in.swiggy.android.track.v4.ui.orderinfo.widgets.e.k(m0Var4, new androidx.compose.ui.unit.g(76.0f), null, 88.0f, 16.0f, null, i0Var3, 27696, 36);
                    }
                    i0Var3.s(false);
                    i0Var3.s(true);
                } else {
                    i0Var3.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.track.v4.ui.orderinfo.widgets.e.i(m0Var, (m) obj, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(m0 m0Var, int i2, int i3) {
        this.f38004a = i3;
        this.b = m0Var;
    }
}
