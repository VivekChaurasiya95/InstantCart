package in.swiggy.android.atlas;

import android.content.Context;
import android.view.View;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.q;
import androidx.navigation.p0;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import in.swiggy.android.compose.screen.host.ag;
import in.swiggy.android.compose.screen.host.bg;
import in.swiggy.android.compose.screen.host.pc;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.compose.tooltip.ArrowDirection;
import in.swiggy.android.dls.compose.tooltip.ArrowPosition;
import in.swiggy.android.dls.compose.tooltip.k;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30456a = 2;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f30457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f30458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f30459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f30460f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f30461g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f30462h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.f f30463i;

    public /* synthetic */ d(d0 d0Var, h1 h1Var, Function1 function1, String str, Function1 function2, boolean z, Function2 function3, Function0 function0, int i2) {
        this.f30457c = d0Var;
        this.f30458d = h1Var;
        this.f30463i = function1;
        this.f30459e = str;
        this.f30460f = function2;
        this.b = z;
        this.f30462h = function3;
        this.f30461g = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f30456a;
        w0 w0Var = l.f6605a;
        boolean z = this.b;
        kotlin.f fVar = this.f30463i;
        Object obj3 = this.f30462h;
        Object obj4 = this.f30461g;
        Object obj5 = this.f30460f;
        Object obj6 = this.f30459e;
        Object obj7 = this.f30458d;
        Object obj8 = this.f30457c;
        switch (i2) {
            case 0:
                LatLng latLng = (LatLng) obj8;
                com.google.maps.android.compose.c cVar = (com.google.maps.android.compose.c) obj7;
                in.swiggy.android.atlas.map.a aVar = (in.swiggy.android.atlas.map.a) obj6;
                in.swiggy.android.atlas.polygon.a aVar2 = (in.swiggy.android.atlas.polygon.a) obj5;
                in.swiggy.android.atlas.tower.a aVar3 = (in.swiggy.android.atlas.tower.a) obj4;
                Function2 function2 = (Function2) obj3;
                Function1 function1 = (Function1) fVar;
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    if (z) {
                        i0Var.j0(-422577188);
                        in.swiggy.android.menupage.fragment.g.a(latLng, (CameraPosition) ((w2) cVar.f23399c).getValue(), i0Var, 0);
                    } else {
                        i0Var.j0(-427128329);
                    }
                    i0Var.s(false);
                    androidx.work.impl.model.e eVar = com.google.maps.android.compose.c.f23397h;
                    g.c(cVar, aVar, i0Var, 8);
                    ArrayList<in.swiggy.android.atlas.polygon.b> arrayList = aVar2 != null ? aVar2.f30480a : null;
                    if (arrayList == null) {
                        i0Var.j0(-422312046);
                    } else {
                        i0Var.j0(-422312045);
                        i0Var.j0(263472243);
                        int i3 = 0;
                        for (in.swiggy.android.atlas.polygon.b bVar : arrayList) {
                            int i4 = i3 + 1;
                            Integer num = aVar2.b;
                            boolean z2 = num != null && num.intValue() == i3;
                            a0 a0Var = aVar2.f30481c;
                            a0 a0Var2 = aVar2.f30482d;
                            boolean zG = i0Var.g(function2) | i0Var.i(bVar);
                            Object objU = i0Var.U();
                            if (zG || objU == w0Var) {
                                objU = new p0(8, function2, bVar);
                                i0Var.t0(objU);
                            }
                            in.swiggy.android.orderdetails.utils.b.d(bVar, i3, z2, a0Var, a0Var2, (Function1) objU, i0Var, 0);
                            i3 = i4;
                        }
                        i0Var.s(false);
                    }
                    i0Var.s(false);
                    if (aVar3 == null) {
                        i0Var.j0(-421747040);
                    } else {
                        i0Var.j0(-421747039);
                        i0Var.j0(263490779);
                        for (in.swiggy.android.atlas.tower.b bVar2 : aVar3.f30488a) {
                            i0Var.g0(1220571419, bVar2.f30491a);
                            boolean zE = Intrinsics.e(bVar2.f30491a, aVar3.b);
                            in.swiggy.android.atlas.tower.c.a(bVar2, zE, zE ? aVar3.f30489c : aVar3.f30490d, function1, i0Var, 0);
                            i0Var.s(false);
                        }
                        i0Var.s(false);
                    }
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                ag.e((bg) obj8, (pc) obj7, this.b, (Function0) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, (Function0) fVar, (m) obj, j.t(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.e.B((d0) obj8, (h1) obj7, (Function1) fVar, (String) obj6, (Function1) obj5, this.b, (Function2) obj3, (Function0) obj4, (m) obj, j.t(49));
                break;
            default:
                ComposeView composeView = (ComposeView) obj8;
                View view = (View) obj7;
                String str = (String) obj6;
                String str2 = (String) obj5;
                String str3 = (String) obj4;
                in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) obj3;
                in.swiggy.android.payment.utility.placeorder.e eVar2 = (in.swiggy.android.payment.utility.placeorder.e) fVar;
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    q qVarU = n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 240.0f, 1, n.b);
                    Context context = composeView.getContext();
                    context.getClass();
                    boolean zI = i0Var2.i(view) | i0Var2.g(str2) | i0Var2.g(str3) | i0Var2.i(aVar4) | i0Var2.g(eVar2);
                    Object objU2 = i0Var2.U();
                    if (zI || objU2 == w0Var) {
                        androidx.activity.compose.c cVar2 = new androidx.activity.compose.c((Object) view, str2, str3, (Object) aVar4, (Object) eVar2, 12);
                        i0Var2.t0(cVar2);
                        objU2 = cVar2;
                    }
                    Function1 function3 = (Function1) objU2;
                    ArrowPosition arrowPosition = z ? ArrowPosition.START : ArrowPosition.END;
                    ArrowDirection arrowDirection = ArrowDirection.NORTH;
                    k kVar = new k(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, TextStyleV2.BODY3_NEUTRAL_MEDIUM, str);
                    i0Var2.j0(468356887);
                    w wVar = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    long jD1 = wVar.d1();
                    in.swiggy.android.commonsui.model.e eVarQ = in.swiggy.android.dovoucher.di.a.q(view);
                    long dimensionPixelSize = (((long) (eVarQ.f32302a - (z ? 0 : context.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_180dp)))) << 32) | (((long) (context.getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_40dp) + eVarQ.b)) & 4294967295L);
                    in.swiggy.android.dls.icon.compose.b bVar3 = com.google.android.play.core.splitinstall.l.f22822c;
                    if (bVar3 == null) {
                        bVar3 = new in.swiggy.android.dls.icon.compose.b(i.dls_generic_clear_dark_16dp);
                        com.google.android.play.core.splitinstall.l.f22822c = bVar3;
                    }
                    in.swiggy.android.dls.icon.compose.b bVar4 = bVar3;
                    boolean zG2 = i0Var2.g(function3);
                    Object objU3 = i0Var2.U();
                    if (zG2 || objU3 == w0Var) {
                        objU3 = new in.swiggy.android.mvvm.lifecycle.b(2, function3);
                        i0Var2.t0(objU3);
                    }
                    in.swiggy.android.dls.compose.tooltip.e.a(qVarU, null, new in.swiggy.android.dls.compose.tooltip.i(arrowPosition, arrowDirection, true, null, kVar, jD1, dimensionPixelSize, 5000L, new in.swiggy.android.dls.compose.tooltip.j(bVar4, null, false, str, (Function1) objU3), function3), i0Var2, 6, 2);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ d(ComposeView composeView, View view, String str, boolean z, String str2, String str3, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.payment.utility.placeorder.e eVar) {
        this.f30457c = composeView;
        this.f30458d = view;
        this.f30459e = str;
        this.b = z;
        this.f30460f = str2;
        this.f30461g = str3;
        this.f30462h = aVar;
        this.f30463i = eVar;
    }

    public /* synthetic */ d(bg bgVar, pc pcVar, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, int i2) {
        this.f30457c = bgVar;
        this.f30458d = pcVar;
        this.b = z;
        this.f30459e = function0;
        this.f30460f = function1;
        this.f30461g = function2;
        this.f30462h = function3;
        this.f30463i = function4;
    }

    public /* synthetic */ d(boolean z, LatLng latLng, com.google.maps.android.compose.c cVar, in.swiggy.android.atlas.map.a aVar, in.swiggy.android.atlas.polygon.a aVar2, in.swiggy.android.atlas.tower.a aVar3, Function2 function2, Function1 function1) {
        this.b = z;
        this.f30457c = latLng;
        this.f30458d = cVar;
        this.f30459e = aVar;
        this.f30460f = aVar2;
        this.f30461g = aVar3;
        this.f30462h = function2;
        this.f30463i = function1;
    }
}
