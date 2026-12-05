package in.swiggy.android.composer.feature.appUpdate;

import androidx.camera.core.impl.utils.p;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.material.c0;
import androidx.compose.material.d0;
import androidx.compose.material.t2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.ui.b;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.font.t;
import com.google.android.play.core.splitinstall.o;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.c;
import in.swiggy.android.dls.compose.theme.g0;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dosplitbill.presentation.ui.e;
import in.swiggy.android.widget.grid.open.item.v4.compose.y;
import in.swiggy.android.widget.horizontal.menu.item.v2.compose.d;
import in.swiggy.android.widget.menu.cross.sell.compose.i;
import in.swiggy.android.widget.menu.header.compose.h0;
import in.swiggy.android.widget.rxcards.viewmodels.rig.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37811a;
    public final /* synthetic */ String b;

    public /* synthetic */ a(String str, int i2) {
        this.f37811a = i2;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f37811a;
        w0 w0Var = l.f6605a;
        n nVar = n.b;
        String str = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                p.f(str, (m) obj, j.t(1));
                break;
            case 1:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k0 k0Var = n2.f3607c;
                    a0 a0VarA = z.a(k.f3589e, b.n, i0Var, 54);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var, k0Var);
                    g.N0.getClass();
                    Function0 function0 = f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    j.r(i0Var, a0VarA, f.f7797g);
                    j.r(i0Var, kVarM, f.f7796f);
                    j.r(i0Var, Integer.valueOf(iHashCode), f.f7800j);
                    j.q(i0Var, f.f7801k);
                    j.r(i0Var, qVarD, f.f7794d);
                    t2.a(null, ((c0) i0Var.k(d0.f5512a)).f(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0L, 0, i0Var, 0, 29);
                    c.p(this.b, k.k(nVar, 36.0f), 0L, com.google.android.gms.dynamite.f.o0(16), t.f8453g, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, null, false, i0Var, 199728, 0, 261588);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                o.g(str, (m) obj, j.t(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.pop.m.f(str, (m) obj, j.t(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.settings.ui.f.d(str, (m) obj, j.t(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.settings.ui.f.j(str, (m) obj, j.t(1));
                break;
            case 6:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    i0Var2.j0(468356887);
                    w wVar = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    long jT0 = wVar.T0();
                    i0Var2.j0(1076531830);
                    g0 g0Var = (g0) i0Var2.k(l0.f44793a);
                    i0Var2.s(false);
                    b1 b1VarK = in.swiggy.android.composer.common.g.k(g0Var.r, i0Var2);
                    q qVarO = k.o(n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    Object objU = i0Var2.U();
                    if (objU == w0Var) {
                        objU = new in.swiggy.android.composer.feature.remindNudge.c(8);
                        i0Var2.t0(objU);
                    }
                    c.p(this.b, r.a(qVarO, (Function1) objU), jT0, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, b1VarK, false, i0Var2, 0, 0, 196600);
                } else {
                    i0Var2.c0();
                }
                break;
            case 7:
                m mVar3 = (m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    i0Var3.j0(468356887);
                    w wVar2 = (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var3.s(false);
                    long jT1 = wVar2.T0();
                    i0Var3.j0(1076531830);
                    g0 g0Var2 = (g0) i0Var3.k(l0.f44793a);
                    i0Var3.s(false);
                    b1 b1VarK2 = in.swiggy.android.composer.common.g.k(g0Var2.f44735d, i0Var3);
                    q qVarN = k.n(nVar, 32.0f, 8.0f, 32.0f, 30.0f);
                    Object objU2 = i0Var3.U();
                    if (objU2 == w0Var) {
                        objU2 = new in.swiggy.android.composer.feature.remindNudge.c(17);
                        i0Var3.t0(objU2);
                    }
                    c.p(this.b, r.b(qVarN, false, (Function1) objU2), jT1, 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 2, false, 2, 0, null, b1VarK2, false, i0Var3, 0, 3120, 185848);
                } else {
                    i0Var3.c0();
                }
                break;
            case 8:
                ((Integer) obj2).getClass();
                e.e(str, (m) obj, j.t(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                h.a(str, (m) obj, j.t(1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                in.swiggy.android.search.query.compose.a.d(str, (m) obj, j.t(1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.android.track.v4.ui.orderinfo.widgets.h.b(str, (m) obj, j.t(49));
                break;
            case 12:
                ((Integer) obj2).getClass();
                in.swiggy.android.track.v4.ui.orderinfo.widgets.h.b(str, (m) obj, j.t(49));
                break;
            case 13:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.dish.compose.t.b(str, (m) obj, j.t(1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.entity.masthead.compose.m.j(str, (m) obj, j.t(1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.dish.first.compose.j.h(str, (m) obj, j.t(1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.dish.first.compose.t.c(str, (m) obj, j.t(1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                y.j(str, (m) obj, j.t(1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.horizontal.menu.item.compose.f.d(str, (m) obj, j.t(1));
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).getClass();
                d.e(str, (m) obj, j.t(1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.loud.offer.compose.a.b(str, (m) obj, j.t(1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.loud.offer.compose.a.b(str, (m) obj, j.t(1));
                break;
            case 22:
                ((Integer) obj2).getClass();
                in.swiggy.android.feature.fingerprint.e.r(str, (m) obj, j.t(1));
                break;
            case 23:
                ((Integer) obj2).getClass();
                i.m(str, (m) obj, j.t(1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                i.q(str, (m) obj, j.t(1));
                break;
            case 25:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.filter.badge.compose.p.i(str, (m) obj, j.t(1));
                break;
            case 26:
                ((Integer) obj2).getClass();
                h0.X(str, (m) obj, j.t(7));
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Integer) obj2).getClass();
                h0.X(str, (m) obj, j.t(7));
                break;
            case 28:
                ((Integer) obj2).getClass();
                h0.A(str, (m) obj, j.t(7));
                break;
            default:
                ((Integer) obj2).getClass();
                h0.A(str, (m) obj, j.t(7));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(String str, int i2, int i3) {
        this.f37811a = i3;
        this.b = str;
    }
}
