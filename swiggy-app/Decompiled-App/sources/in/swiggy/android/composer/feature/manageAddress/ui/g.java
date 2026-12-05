package in.swiggy.android.composer.feature.manageAddress.ui;

import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38009a;
    public final /* synthetic */ in.swiggy.android.composer.feature.manageAddress.state.g b;

    public /* synthetic */ g(in.swiggy.android.composer.feature.manageAddress.state.g gVar) {
        this.f38009a = 0;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38009a;
        in.swiggy.android.composer.feature.manageAddress.state.g gVar = this.b;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    n nVar = n.b;
                    q qVarO = k.o(androidx.compose.ui.draw.n.c(n2.w(n2.e(f0.g(nVar, "share_address_info_card"), 1.0f), null, 3), com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.bg_top_pointed_call_out, i0Var, 0), null, o.f7681d, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 54), 16.0f, 5.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                    i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 54);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    q qVarD = j.d(i0Var, qVarO);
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
                    p.a(com.google.android.play.core.appupdate.b.A0(i.dls_ic_info_16dp, i0Var, 0), null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 124);
                    n1.a(i0Var, n2.s(nVar, 12.0f));
                    String str = gVar.f37998d;
                    b1 b1Var = (b1) in.swiggy.android.widget.list.label.di.a.B().f1365c;
                    long jO0 = com.google.android.gms.dynamite.f.o0(13);
                    i0Var.j0(468356887);
                    w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    in.swiggy.android.commons.utils.c.p(str, null, wVar.j(), jO0, null, 0L, new androidx.compose.ui.text.style.j(5), 0L, 0, false, 0, 0, null, b1Var, false, i0Var, 3072, 0, 196082);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                c.d(gVar, (m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                ((Integer) obj2).getClass();
                c.c(gVar, (m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ g(in.swiggy.android.composer.feature.manageAddress.state.g gVar, int i2, int i3) {
        this.f38009a = i3;
        this.b = gVar;
    }
}
