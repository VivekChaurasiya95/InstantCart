package in.swiggy.android.discovery.gifting;

import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.ui.graphics.q;
import androidx.compose.ui.n;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.compose.tooltip.ArrowDirection;
import in.swiggy.android.dls.compose.tooltip.ArrowPosition;
import in.swiggy.android.dls.compose.tooltip.j;
import in.swiggy.android.dls.compose.tooltip.k;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.widget.menu.header.compose.j0;
import in.swiggy.android.widget.menu.header.compose.k0;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41971a;
    public final /* synthetic */ long b;

    public /* synthetic */ d(long j2, int i2) {
        this.f41971a = 2;
        this.b = j2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f41971a;
        n nVar = n.b;
        long j2 = this.b;
        byte b = 0;
        int i3 = 1;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(14789497, new d(j2, i3, b), i0Var), i0Var, 54);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    Object objU = i0Var2.U();
                    w0 w0Var = l.f6605a;
                    if (objU == w0Var) {
                        objU = new in.swiggy.android.discovery.fragment.c(1);
                        i0Var2.t0(objU);
                    }
                    Function0 function0 = (Function0) objU;
                    ArrowPosition arrowPosition = ArrowPosition.START;
                    ArrowDirection arrowDirection = ArrowDirection.NORTH;
                    k kVar = new k(TextColor.TEXT_COLOR_HIGH_EMPHASIS, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, "Delivering here. Want to gift directly?\nJust add recipient’s address.");
                    i0Var2.j0(468356887);
                    w wVar = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    long jQ0 = wVar.Q0();
                    in.swiggy.android.dls.icon.compose.b bVar = v.f60257a;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dls.icon.compose.b(i.dls_generic_clear_light_16dp);
                        v.f60257a = bVar;
                    }
                    in.swiggy.android.dls.icon.compose.b bVar2 = bVar;
                    Object objU2 = i0Var2.U();
                    if (objU2 == w0Var) {
                        objU2 = new c(function0, 0);
                        i0Var2.t0(objU2);
                    }
                    j jVar = new j(bVar2, null, false, "Delivering here. Want to gift directly?\nJust add recipient’s address.", (Function1) objU2);
                    Object objU3 = i0Var2.U();
                    if (objU3 == w0Var) {
                        objU3 = new c(function0, 1);
                        i0Var2.t0(objU3);
                    }
                    in.swiggy.android.dls.compose.tooltip.e.a(null, null, new in.swiggy.android.dls.compose.tooltip.i(arrowPosition, arrowDirection, true, null, kVar, jQ0, this.b, 6000L, jVar, (Function1) objU3), i0Var2, 0, 3);
                } else {
                    i0Var2.c0();
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.commons.utils.c.h(j2, (m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 3:
                m mVar3 = (m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    p.a(com.google.android.play.core.appupdate.b.A0(j0.ic_menu_header_back_arrow, i0Var3, 0), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, k0.menu_header_go_back_content_description), n2.o(nVar, 20.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new q(j2, 5), i0Var3, 392, 56);
                } else {
                    i0Var3.c0();
                }
                break;
            case 4:
                m mVar4 = (m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                i0 i0Var4 = (i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    in.swiggy.android.widget.menu.header.compose.b.b(j2, null, i0Var4, 0);
                } else {
                    i0Var4.c0();
                }
                break;
            default:
                m mVar5 = (m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                i0 i0Var5 = (i0) mVar5;
                if (i0Var5.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    r.a(p.c(n2.g(n2.s(nVar, 50.0f), 22.0f), com.moengage.pushbase.a.z(a0.j(new androidx.compose.ui.graphics.a0(j2), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j2, 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), androidx.compose.foundation.shape.g.d(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 6), 4), i0Var5, 0);
                } else {
                    i0Var5.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ d(long j2, int i2, byte b) {
        this.f41971a = i2;
        this.b = j2;
    }
}
