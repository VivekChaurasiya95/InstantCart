package in.swiggy.android.composer.feature.manageAddress;

import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.material.r5;
import androidx.compose.material.s5;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.z2;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import androidx.compose.ui.text.b1;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.composer.feature.manageAddress.state.g;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37967a;
    public final /* synthetic */ g b;

    public /* synthetic */ c(g gVar, int i2) {
        this.f37967a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f37967a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                m mVar = (m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((androidx.compose.foundation.lazy.d) obj).getClass();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                    in.swiggy.android.composer.feature.manageAddress.ui.c.c(gVar, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                m mVar2 = (m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((v) obj).getClass();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    n nVar = n.b;
                    q qVarK = k.k(n2.w(n2.e(nVar, 1.0f), null, 3), 20.0f);
                    a0 a0VarA = z.a(k.f3589e, androidx.compose.ui.b.n, i0Var2, 54);
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    q qVarD = j.d(i0Var2, qVarK);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    Function2 function2 = f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
                    Function2 function3 = f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    Function2 function4 = f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
                    Function1 function1 = f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function1);
                    Function2 function5 = f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
                    n1.a(i0Var2, n2.g(nVar, 12.0f));
                    q qVarG = f0.g(nVar, "ofo_info_card_title");
                    boolean zG = i0Var2.g(gVar);
                    Object objU = i0Var2.U();
                    if (zG || objU == l.f6605a) {
                        objU = new in.swiggy.android.commonsui.ui.arch.c(gVar, 14);
                        i0Var2.t0(objU);
                    }
                    q qVarB = r.b(qVarG, false, (Function1) objU);
                    String upperCase = gVar.f37996a.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    z2 z2Var = s5.b;
                    in.swiggy.android.commons.utils.c.p(upperCase, qVarB, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.blackGrape70), 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(((r5) i0Var2.k(z2Var)).f5926c, i0Var2), false, i0Var2, 0, 0, 196088);
                    q qVarW = n2.w(h.l(nVar, 12.0f, i0Var2, nVar, 1.0f), null, 3);
                    androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                    androidx.compose.foundation.layout.f fVar2 = k.f3586a;
                    i2 i2VarA = g2.a(fVar2, fVar, i0Var2, 54);
                    int iHashCode2 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                    q qVarD2 = j.d(i0Var2, qVarW);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
                    androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
                    androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
                    androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
                    p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_ofo_info_card_line_1, i0Var2, 0), null, k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 440, 120);
                    in.swiggy.android.commons.utils.c.q(in.swiggy.android.composer.feature.manageAddress.ui.c.e(gVar.b), f0.g(nVar, "ofo_info_card_line_1"), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.blackGrape100_70), 0L, null, 0L, new androidx.compose.ui.text.style.j(5), 0L, 0, false, 0, 0, null, null, in.swiggy.android.composer.common.g.k(b1.b(((r5) i0Var2.k(z2Var)).f5930g, 0L, com.google.android.gms.dynamite.f.o0(13), null, null, 0L, 0, 0L, null, null, 16777213), i0Var2), false, i0Var2, 48, 0, 392696);
                    x0.u(i0Var2, true, nVar, 6.0f, i0Var2);
                    q qVarW2 = n2.w(n2.e(nVar, 1.0f), null, 3);
                    i2 i2VarA2 = g2.a(fVar2, fVar, i0Var2, 54);
                    int iHashCode3 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                    q qVarD3 = j.d(i0Var2, qVarW2);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, i2VarA2, function2);
                    androidx.compose.runtime.j.r(i0Var2, kVarM3, function3);
                    androidx.activity.a.u(iHashCode3, i0Var2, function4, i0Var2, function1);
                    androidx.compose.runtime.j.r(i0Var2, qVarD3, function5);
                    p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_ofo_info_card_line_2, i0Var2, 0), null, k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 440, 120);
                    in.swiggy.android.commons.utils.c.q(in.swiggy.android.composer.feature.manageAddress.ui.c.e(gVar.f37997c), f0.g(nVar, "ofo_info_card_line_2"), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.commonsui.ui.f.blackGrape100_70), 0L, null, 0L, new androidx.compose.ui.text.style.j(5), 0L, 0, false, 0, 0, null, null, in.swiggy.android.composer.common.g.k(b1.b(((r5) i0Var2.k(z2Var)).f5930g, 0L, com.google.android.gms.dynamite.f.o0(13), null, null, 0L, 0, 0L, null, null, 16777213), i0Var2), false, i0Var2, 48, 0, 392696);
                    x0.u(i0Var2, true, nVar, 2.0f, i0Var2);
                    if (gVar.f37999e) {
                        i0Var2.j0(221781329);
                        in.swiggy.android.composer.feature.manageAddress.ui.c.d(gVar, i0Var2, 0);
                        i0Var2.s(false);
                    } else {
                        x0.D(i0Var2, 221961780, nVar, 4.0f, i0Var2);
                        i0Var2.s(false);
                    }
                    i0Var2.s(true);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
