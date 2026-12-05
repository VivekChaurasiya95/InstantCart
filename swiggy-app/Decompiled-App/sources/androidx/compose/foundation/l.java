package androidx.compose.foundation;

import androidx.compose.foundation.layout.z2;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.compose.screen.host.hc;
import in.swiggy.android.compose.screen.host.vb;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.feature.vegmode.VegPopupSelectionFragment;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetsRowType;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3520a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3522d;

    public /* synthetic */ l(Object obj, Object obj2, boolean z, int i2, int i3) {
        this.f3520a = i3;
        this.f3521c = obj;
        this.f3522d = obj2;
        this.b = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        in.swiggy.android.widget.discovery.facets.compose.kit.k kVar;
        List list;
        List list2;
        int i2 = this.f3520a;
        int i3 = 0;
        in.swiggy.android.widget.discovery.facets.compose.t tVar = null;
        Object obj3 = this.f3522d;
        boolean z = this.b;
        Object obj4 = this.f3521c;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                f2.b((androidx.compose.ui.q) obj4, z, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(7));
                return Unit.f87273a;
            case 1:
                String str = (String) obj4;
                in.swiggy.address.requestAddress.actionHandler.a aVar = (in.swiggy.address.requestAddress.actionHandler.a) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(1 & iIntValue, (iIntValue & 3) != 2)) {
                    boolean zG = i0Var.g(str);
                    Object objU = i0Var.U();
                    androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zG || objU == w0Var) {
                        objU = str == null ? in.swiggy.android.dls.compose.superbutton.d.f44487a : in.swiggy.android.dls.compose.superbutton.e.f44492a;
                        i0Var.t0(objU);
                    }
                    in.swiggy.android.dls.compose.superbutton.f fVar = (in.swiggy.android.dls.compose.superbutton.f) objU;
                    boolean zH = i0Var.h(z);
                    Object objU2 = i0Var.U();
                    if (zH || objU2 == w0Var) {
                        objU2 = z ? in.swiggy.android.dls.compose.superbutton.v.f44518a : in.swiggy.android.dls.compose.superbutton.w.f44519a;
                        i0Var.t0(objU2);
                    }
                    in.swiggy.android.dls.compose.superbutton.x xVar = (in.swiggy.android.dls.compose.superbutton.x) objU2;
                    in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
                    ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
                    boolean zI = i0Var.i(aVar);
                    Object objU3 = i0Var.U();
                    if (zI || objU3 == w0Var) {
                        objU3 = new in.swiggy.address.requestAddress.ui.c(aVar, 0);
                        i0Var.t0(objU3);
                    }
                    in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(oVar, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, fVar, xVar, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, "Share address", (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) objU3, 1792), z2.k(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 5)), null, null, null, null, i0Var, 0, 60);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.accounts.components.ui.header.g.b((androidx.compose.ui.graphics.m0) obj4, (androidx.compose.foundation.shape.f) obj3, z, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.accounts.components.ui.pastOrdersServiceLines.a.a((in.swiggy.android.accounts.components.data.pastOrdersServiceLines.b) obj4, (Haptic) obj3, z, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).getClass();
                hc.d((vb) obj4, z, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.settings.ui.f.l((String) obj4, z, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 6:
                VegPopupSelectionFragment vegPopupSelectionFragment = (VegPopupSelectionFragment) obj4;
                AppType appType = (AppType) obj3;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    in.swiggy.android.feature.vegmode.n nVar = (in.swiggy.android.feature.vegmode.n) androidx.compose.runtime.t.d(vegPopupSelectionFragment.v1().f50624h, i0Var2, 0).getValue();
                    if (nVar == null) {
                        i0Var2.j0(-621487232);
                    } else {
                        i0Var2.j0(-621487231);
                        vegPopupSelectionFragment.O = nVar instanceof in.swiggy.android.feature.vegmode.m;
                        androidx.compose.runtime.j.a(in.swiggy.android.feature.vegmode.w.f50632a.a(Boolean.valueOf(z)), androidx.compose.runtime.internal.g.d(1484177592, new in.swiggy.android.feature.vegmode.s(nVar, appType), i0Var2), i0Var2, 56);
                    }
                    i0Var2.s(false);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 7:
                ((Integer) obj2).getClass();
                in.swiggy.android.track.v4.ui.orderinfo.widgets.h.c((in.swiggy.android.track.v4.data.trackactions.e) obj4, z, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 8:
                in.swiggy.android.widget.discovery.facets.compose.kit.l lVar = (in.swiggy.android.widget.discovery.facets.compose.kit.l) obj4;
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj3;
                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                String str2 = (String) obj2;
                discoveryFacetsRowType.getClass();
                str2.getClass();
                int i4 = in.swiggy.android.widget.discovery.facets.compose.p.b[discoveryFacetsRowType.ordinal()];
                if (i4 == 1) {
                    kVar = lVar.f70691d;
                } else {
                    if (i4 != 2) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    kVar = lVar.f70692e;
                }
                int i5 = -1;
                if (kVar != null && (list2 = kVar.b) != null) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.e(((in.swiggy.android.widget.discovery.facets.compose.kit.b) it.next()).f70641a, str2)) {
                            i5 = i3;
                        } else {
                            i3++;
                        }
                    }
                }
                in.swiggy.android.widget.discovery.facets.compose.kit.b bVar = (kVar == null || (list = kVar.b) == null) ? null : (in.swiggy.android.widget.discovery.facets.compose.kit.b) CollectionsKt.W(i5, list);
                if (z && bVar != null) {
                    tVar = new in.swiggy.android.widget.discovery.facets.compose.t(discoveryFacetsRowType, bVar.y, i5, kVar.f70687e);
                } else if (bVar != null) {
                    switch (in.swiggy.android.widget.discovery.facets.compose.p.f70722a[bVar.f70649j.ordinal()]) {
                        case 1:
                        case 5:
                        case 6:
                            bVar = null;
                        case 2:
                        case 3:
                        case 4:
                        case 7:
                        case 8:
                            if (bVar != null) {
                                tVar = new in.swiggy.android.widget.discovery.facets.compose.t(discoveryFacetsRowType, str2, i5, kVar.f70687e);
                            }
                            break;
                        default:
                            androidx.work.impl.model.p.j();
                            return null;
                    }
                }
                h1Var.setValue(tVar);
                return Unit.f87273a;
            case 9:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.horizontal.menu.item.compose.f.h((in.swiggy.android.widget.horizontal.menu.item.compose.kit.l) obj3, z, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 10:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.horizontal.menu.item.v2.compose.d.c((in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.f) obj3, z, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.horizontal.menu.item.v2.compose.d.h((in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit.q) obj3, z, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 12:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.cross.sell.compose.i.e((in.swiggy.android.widget.menu.cross.sell.compose.kit.n) obj4, z, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rig.compose.t0.m((in.swiggy.android.widget.rig.compose.kit.a0) obj4, z, (Function2) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ l(Object obj, boolean z, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f3520a = i3;
        this.f3522d = obj;
        this.b = z;
        this.f3521c = qVar;
    }

    public /* synthetic */ l(Object obj, boolean z, Object obj2, int i2) {
        this.f3520a = i2;
        this.f3521c = obj;
        this.b = z;
        this.f3522d = obj2;
    }

    public /* synthetic */ l(Object obj, boolean z, kotlin.f fVar, int i2, int i3) {
        this.f3520a = i3;
        this.f3521c = obj;
        this.b = z;
        this.f3522d = fVar;
    }
}
