package in.swiggy.android.composer.feature.onboarding.compose.giftreveal;

import androidx.camera.core.impl.utils.p;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n2;
import androidx.compose.material.k1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.j;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import com.facebook.appevents.codeless.i;
import com.facebook.internal.x;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.grid.open.item.v4.compose.y;
import in.swiggy.android.widget.menu.header.compose.h0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38027a;
    public final /* synthetic */ q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f38028c;

    public /* synthetic */ b(String str, q qVar) {
        this.f38027a = 15;
        this.f38028c = str;
        this.b = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38027a;
        String str = this.f38028c;
        q qVar = this.b;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    q qVarD = j.d(i0Var, qVar);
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
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.warning, i0Var, 0);
                    i0Var.j0(468356887);
                    w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    k1.b(cVarA0, null, null, wVar.j(), i0Var, 56, 4);
                    x.f(this.f38028c, TextStyle.BODY3_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, n2.e(k.o(n.b, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1.0f), 0, new androidx.compose.ui.text.style.j(5), 0, false, null, false, i0Var, 3504, 976);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                g.d(androidx.compose.runtime.j.t(7), (m) obj, qVar, str);
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.toing.a.b(androidx.compose.runtime.j.t(1), (m) obj, qVar, str);
                break;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.feature.home.bookinghud.f.a(androidx.compose.runtime.j.t(1), (m) obj, qVar, str);
                break;
            case 4:
                ((Integer) obj2).getClass();
                k.a.k(androidx.compose.runtime.j.t(1), (m) obj, qVar, str);
                break;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.android.track.v4.ui.orderinfo.widgets.e.c(androidx.compose.runtime.j.t(1), (m) obj, qVar, str);
                break;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.compact.item.compose.h.e(androidx.compose.runtime.j.t(49), (m) obj, qVar, str);
                break;
            case 7:
                ((Integer) obj2).getClass();
                p.c(androidx.compose.runtime.j.t(49), (m) obj, qVar, str);
                break;
            case 8:
                ((Integer) obj2).getClass();
                y.q(androidx.compose.runtime.j.t(49), (m) obj, qVar, str);
                break;
            case 9:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.horizontal.menu.item.compose.f.e(androidx.compose.runtime.j.t(1), (m) obj, qVar, str);
                break;
            case 10:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.horizontal.menu.item.v2.compose.d.f(androidx.compose.runtime.j.t(1), (m) obj, qVar, str);
                break;
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.android.feature.fingerprint.e.f(androidx.compose.runtime.j.t(49), (m) obj, qVar, str);
                break;
            case 12:
                ((Integer) obj2).getClass();
                h0.T(androidx.compose.runtime.j.t(1), (m) obj, qVar, str);
                break;
            case 13:
                ((Integer) obj2).getClass();
                h0.T(androidx.compose.runtime.j.t(1), (m) obj, qVar, str);
                break;
            case 14:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.multisizemxn.item.n.b(androidx.compose.runtime.j.t(1), (m) obj, qVar, str);
                break;
            case 15:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    x.g(this.f38028c, TextStyleV2.SUBHEADING1_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGH_EMPHASIS, this.b, 0, null, 0, false, null, false, null, null, null, i0Var2, 805306800, 0, 7664);
                } else {
                    i0Var2.c0();
                }
                break;
            case 16:
                ((Integer) obj2).getClass();
                i.f(androidx.compose.runtime.j.t(49), (m) obj, qVar, str);
                break;
            case 17:
                ((Integer) obj2).getClass();
                i.h(androidx.compose.runtime.j.t(1), (m) obj, qVar, str);
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.searchsuggestion.nudge.compose.g.b(androidx.compose.runtime.j.t(49), (m) obj, qVar, str);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(q qVar, String str, int i2, int i3) {
        this.f38027a = i3;
        this.b = qVar;
        this.f38028c = str;
    }

    public /* synthetic */ b(q qVar, String str) {
        this.f38027a = 0;
        this.b = qVar;
        this.f38028c = str;
    }

    public /* synthetic */ b(String str, q qVar, int i2, int i3) {
        this.f38027a = i3;
        this.f38028c = str;
        this.b = qVar;
    }
}
