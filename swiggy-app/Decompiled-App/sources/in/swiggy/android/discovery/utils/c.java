package in.swiggy.android.discovery.utils;

import androidx.compose.material.b2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.compose.tooltip.ArrowDirection;
import in.swiggy.android.dls.compose.tooltip.ArrowPosition;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43056a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ConstraintLayout f43057c;

    public /* synthetic */ c(long j2, ConstraintLayout constraintLayout, int i2) {
        this.f43056a = i2;
        this.b = j2;
        this.f43057c = constraintLayout;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f43056a;
        ConstraintLayout constraintLayout = this.f43057c;
        int i3 = 1;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(-464419186, new c(this.b, constraintLayout, i3), i0Var), i0Var, 54);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    boolean zI = i0Var2.i(constraintLayout);
                    Object objU = i0Var2.U();
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zI || objU == w0Var) {
                        objU = new in.swiggy.android.dataencryption.c(constraintLayout, 8);
                        i0Var2.t0(objU);
                    }
                    Function0 function0 = (Function0) objU;
                    ArrowPosition arrowPosition = ArrowPosition.END;
                    ArrowDirection arrowDirection = ArrowDirection.NORTH;
                    in.swiggy.android.dls.icon.compose.b bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.dls.componentkit.f.dls_ck_wish_list_tag);
                    boolean zG = i0Var2.g(function0);
                    Object objU2 = i0Var2.U();
                    if (zG || objU2 == w0Var) {
                        objU2 = new b2(7, function0);
                        i0Var2.t0(objU2);
                    }
                    in.swiggy.android.dls.compose.tooltip.j jVar = new in.swiggy.android.dls.compose.tooltip.j(bVar, null, false, "One place for all your wishlist favourites!", (Function1) objU2);
                    in.swiggy.android.dls.compose.tooltip.k kVar = new in.swiggy.android.dls.compose.tooltip.k(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, TextStyleV2.BODY2_NEUTRAL_MEDIUM, "One place for all your wishlist favourites!");
                    i0Var2.j0(468356887);
                    w wVar = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    long jD1 = wVar.d1();
                    in.swiggy.android.dls.icon.compose.b bVar2 = com.google.android.play.core.splitinstall.l.f22822c;
                    if (bVar2 == null) {
                        bVar2 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_dark_16dp);
                        com.google.android.play.core.splitinstall.l.f22822c = bVar2;
                    }
                    in.swiggy.android.dls.icon.compose.b bVar3 = bVar2;
                    boolean zG2 = i0Var2.g(function0);
                    Object objU3 = i0Var2.U();
                    if (zG2 || objU3 == w0Var) {
                        objU3 = new b2(8, function0);
                        i0Var2.t0(objU3);
                    }
                    in.swiggy.android.dls.compose.tooltip.j jVar2 = new in.swiggy.android.dls.compose.tooltip.j(bVar3, null, false, "One place for all your wishlist favourites!", (Function1) objU3);
                    boolean zG3 = i0Var2.g(function0);
                    Object objU4 = i0Var2.U();
                    if (zG3 || objU4 == w0Var) {
                        objU4 = new b2(9, function0);
                        i0Var2.t0(objU4);
                    }
                    in.swiggy.android.dls.compose.tooltip.i iVar = new in.swiggy.android.dls.compose.tooltip.i(arrowPosition, arrowDirection, true, jVar, kVar, jD1, this.b, 4000L, jVar2, (Function1) objU4);
                    ThemeColorMode themeColorMode = ThemeColorMode.InstamartLight;
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    in.swiggy.android.notificationkit.processors.b.a(nVar, null, nVar, iVar, true, themeColorMode, g.f43187a, i0Var2, 1794438, 2);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
