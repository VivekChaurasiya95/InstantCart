package in.swiggy.android.compose.screen.host;

import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class yf implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35952a;

    public /* synthetic */ yf(int i2) {
        this.f35952a = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f35952a;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        iCompare = 0;
        int iCompare = 0;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                ag.d((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 1:
                in.swiggy.android.listingkit.interfaces.t tVar = (in.swiggy.android.listingkit.interfaces.t) obj2;
                tVar.getClass();
                tVar.a0();
                return Unit.f87273a;
            case 2:
                in.swiggy.android.listingkit.interfaces.t tVar2 = (in.swiggy.android.listingkit.interfaces.t) obj2;
                tVar2.getClass();
                tVar2.a0();
                return Unit.f87273a;
            case 3:
                ((in.swiggy.android.compose.search.result.filters.i0) obj).getClass();
                ((in.swiggy.android.compose.search.result.filters.g0) obj2).getClass();
                return Unit.f87273a;
            case 4:
                ((in.swiggy.android.compose.search.result.filters.i0) obj).getClass();
                ((String) obj2).getClass();
                return Unit.f87273a;
            case 5:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (!i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 6:
                int iIntValue2 = ((Integer) obj).intValue();
                in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) obj2;
                h0Var.getClass();
                String str = h0Var.f69891d;
                return str == null ? androidx.camera.camera2.internal.l.i(iIntValue2, "search-result-transient-") : str;
            case 7:
                int iIntValue3 = ((Integer) obj).intValue();
                in.swiggy.android.widget.compose.kit.h0 h0Var2 = (in.swiggy.android.widget.compose.kit.h0) obj2;
                h0Var2.getClass();
                String str2 = h0Var2.f69891d;
                return str2 == null ? androidx.camera.camera2.internal.l.i(iIntValue3, "search-result-transient-") : str2;
            case 8:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (!i0Var2.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 9:
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (!i0Var3.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 10:
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var4.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var4, in.swiggy.android.composer.d.share_reason_placeholder);
                    i0Var4.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var4.s(false);
                    long jM1 = wVar.M1();
                    i0Var4.j0(1076531830);
                    in.swiggy.android.dls.compose.theme.g0 g0Var = (in.swiggy.android.dls.compose.theme.g0) i0Var4.k(in.swiggy.android.dls.compose.theme.l0.f44793a);
                    i0Var4.s(false);
                    in.swiggy.android.commons.utils.c.p(strA, null, jM1, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, in.swiggy.android.composer.common.g.k(g0Var.f44743l, i0Var4), false, i0Var4, 0, 0, 196602);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.deliveryInstructions.ui.a.c((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 12:
                ((String) obj).getClass();
                ((String) obj2).getClass();
                return Unit.f87273a;
            case 13:
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar5;
                if (!i0Var5.Z(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    i0Var5.c0();
                }
                return Unit.f87273a;
            case 14:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.toing.l.d((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 15:
                androidx.compose.runtime.m mVar6 = (androidx.compose.runtime.m) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar6;
                if (i0Var6.Z(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    in.swiggy.android.composer.feature.referral.ui.toing.b.c(24.0f, 54, i0Var6, androidx.compose.foundation.layout.n2.s(nVar, 104.0f));
                } else {
                    i0Var6.c0();
                }
                return Unit.f87273a;
            case 16:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.settings.ui.f.e((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 17:
                androidx.compose.runtime.m mVar7 = (androidx.compose.runtime.m) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) mVar7;
                if (i0Var7.Z(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.feature.egregiouscart.d.f48649c;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp);
                        in.swiggy.android.feature.egregiouscart.d.f48649c = bVar;
                    }
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var7, in.swiggy.android.commonsui.ui.n.button), androidx.compose.foundation.layout.k.k(nVar, 6.0f), IconColor.TEXT_COLOR_HIGH_EMPHASIS, false, i0Var7, 3456, 16);
                } else {
                    i0Var7.c0();
                }
                return Unit.f87273a;
            case 18:
                androidx.compose.runtime.m mVar8 = (androidx.compose.runtime.m) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) mVar8;
                if (i0Var8.Z(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.drawable_pencil, i0Var8, 0), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var8, in.swiggy.android.commonsui.ui.n.button), androidx.compose.foundation.layout.c.a(1.0f, androidx.compose.foundation.layout.n2.o(nVar, 20.0f), false), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var8, 392, 120);
                } else {
                    i0Var8.c0();
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                androidx.compose.runtime.m mVar9 = (androidx.compose.runtime.m) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var9 = (androidx.compose.runtime.i0) mVar9;
                if (i0Var9.Z(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    in.swiggy.android.dls.icon.compose.b bVar2 = in.swiggy.android.widget.rxcards.viewmodels.rig.o.b;
                    if (bVar2 == null) {
                        bVar2 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_delete_filled_20dp);
                        in.swiggy.android.widget.rxcards.viewmodels.rig.o.b = bVar2;
                    }
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var9, in.swiggy.android.commonsui.ui.n.button), androidx.compose.foundation.layout.k.k(nVar, 6.0f), IconColor.COLOR_NEGATIVE, false, i0Var9, 3456, 16);
                } else {
                    i0Var9.c0();
                }
                return Unit.f87273a;
            case 20:
                int iIntValue12 = ((Integer) obj).intValue();
                Pair pair = (Pair) obj2;
                pair.getClass();
                return iIntValue12 + "_" + pair;
            case 21:
                ((Integer) obj2).getClass();
                in.swiggy.android.couponlessoffers.ui.c.a((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 22:
                ((Integer) obj).intValue();
                ((in.swiggy.android.mvvm.base.a) obj2).getClass();
                return Boolean.FALSE;
            case 23:
                ToolTipTargetData toolTipTargetData = (ToolTipTargetData) obj;
                in.swiggy.android.listingkit.interfaces.t tVar3 = (in.swiggy.android.listingkit.interfaces.t) obj2;
                tVar3.getClass();
                if (toolTipTargetData != null) {
                    tVar3.a0();
                }
                return Unit.f87273a;
            case 24:
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
                in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) obj2;
                if ((aVar instanceof in.swiggy.android.dish.customisation.viewmodels.i0) && (aVar2 instanceof in.swiggy.android.dish.customisation.viewmodels.i0)) {
                    iCompare = Boolean.compare(((in.swiggy.android.dish.customisation.viewmodels.i0) aVar2).f43451h.b, ((in.swiggy.android.dish.customisation.viewmodels.i0) aVar).f43451h.b);
                }
                return Integer.valueOf(iCompare);
            case 25:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.griddishfirst.view.di.a.g((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(7));
                return Unit.f87273a;
            case 26:
                ((String) obj).getClass();
                ((String) obj2).getClass();
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Integer) obj).intValue();
                ((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.d) obj2).getClass();
                return Unit.f87273a;
            case 28:
                androidx.compose.runtime.m mVar10 = (androidx.compose.runtime.m) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var10 = (androidx.compose.runtime.i0) mVar10;
                if (i0Var10.Z(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    in.swiggy.android.dls.icon.compose.b bVar3 = in.swiggy.android.feature.egregiouscart.d.b;
                    if (bVar3 == null) {
                        bVar3 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_16dp);
                        in.swiggy.android.feature.egregiouscart.d.b = bVar3;
                    }
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar3, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var10, in.swiggy.android.dosplitbill.b.back), null, IconColor.TEXT_COLOR_HIGHEST_EMPHASIS, false, i0Var10, 3072, 20);
                } else {
                    i0Var10.c0();
                }
                return Unit.f87273a;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.dosplitbill.presentation.ui.e.f((androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ yf(int i2, int i3) {
        this.f35952a = i3;
    }
}
