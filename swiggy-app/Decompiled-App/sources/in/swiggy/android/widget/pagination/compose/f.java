package in.swiggy.android.widget.pagination.compose;

import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.m;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76083a;
    public final /* synthetic */ String b;

    public /* synthetic */ f(String str) {
        this.f76083a = 0;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f76083a;
        String str = this.b;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var.T);
                    k kVarM = i0Var.m();
                    n nVar = n.b;
                    q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    p.a(com.google.android.play.core.appupdate.b.A0(i.icon_refresh_black_36, i0Var, 0), this.b, androidx.compose.foundation.layout.k.k(n2.o(w.f3660a.a(nVar, androidx.compose.ui.b.f6882e), 36.0f), 5.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 8, 120);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.quick.item.compose.e.k(str, (m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                s.a(str, (m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.restaurant.license.compose.c.a(str, (m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.restaurant.license.compose.c.a(str, (m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                o.j(str, (m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                o.j(str, (m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widgetlist.menufooter.di.a.a(str, (m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ f(String str, int i2, int i3) {
        this.f76083a = i3;
        this.b = str;
    }
}
