package androidx.camera.camera2.internal;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import in.swiggy.android.mxn.feature.dineout.featureAds.ui.AnimatedFeaturedDineoutWidget;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;
import in.swiggy.dls.componentkit.combinedinventory.paymodal.ui.PayModalOfferWidget;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.BuyDealDateSlotWidget;
import in.swiggy.dls.do_component_kit.offerwidget.v1.OfferPanelV1;
import in.swiggy.dls.do_component_kit.offerwidget.v2.OfferPanelV2;
import in.swiggy.dls.do_component_kit.offerwidget.v3.OfferPanelV3;
import in.swiggy.dls.do_component_kit.pagesection.ui.PageSectionNavigatorTabLayoutV2;
import in.swiggy.dls.do_component_kit.pagesection.ui.PageSectionNavigatorWidgetV2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.function.IntConsumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1132a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1133c;

    public /* synthetic */ m(int i2, Object obj, int i3) {
        this.f1132a = i3;
        this.b = i2;
        this.f1133c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.exoplayer2.audio.g gVar;
        switch (this.f1132a) {
            case 0:
                ((androidx.camera.core.impl.j) this.f1133c).a(this.b);
                return;
            case 1:
                LinkedHashSet<m2> linkedHashSet = (LinkedHashSet) this.f1133c;
                int i2 = this.b;
                for (m2 m2Var : linkedHashSet) {
                    if (i2 == 5) {
                        synchronized (m2Var.p) {
                            try {
                                if (m2Var.m() && m2Var.q != null) {
                                    m2Var.l("Close DeferrableSurfaces for CameraDevice error.");
                                    Iterator it = m2Var.q.iterator();
                                    while (it.hasNext()) {
                                        ((androidx.camera.core.impl.h0) it.next()).a();
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } else {
                        m2Var.getClass();
                    }
                }
                return;
            case 2:
                ((IntConsumer) this.f1133c).accept(this.b);
                return;
            case 3:
                com.google.android.exoplayer2.c cVar = (com.google.android.exoplayer2.c) this.f1133c;
                int i3 = this.b;
                com.google.android.exoplayer2.d dVar = cVar.b;
                if (i3 == -3 || i3 == -2) {
                    if (i3 != -2 && ((gVar = dVar.f17124d) == null || gVar.f16973a != 1)) {
                        dVar.c(3);
                        return;
                    }
                    com.google.android.exoplayer2.b0 b0Var = dVar.f17123c;
                    if (b0Var != null) {
                        com.google.android.exoplayer2.e0 e0Var = b0Var.f17084a;
                        boolean zH = e0Var.H();
                        e0Var.V0(0, zH ? 2 : 1, zH);
                    }
                    dVar.c(2);
                    return;
                }
                if (i3 == -1) {
                    com.google.android.exoplayer2.b0 b0Var2 = dVar.f17123c;
                    if (b0Var2 != null) {
                        com.google.android.exoplayer2.e0 e0Var2 = b0Var2.f17084a;
                        boolean zH2 = e0Var2.H();
                        e0Var2.V0(-1, zH2 ? 2 : 1, zH2);
                    }
                    dVar.a();
                    return;
                }
                if (i3 != 1) {
                    androidx.appcompat.widget.a1.s(38, i3, "Unknown focus change type: ", "AudioFocusManager");
                    return;
                }
                dVar.c(1);
                com.google.android.exoplayer2.b0 b0Var3 = dVar.f17123c;
                if (b0Var3 != null) {
                    com.google.android.exoplayer2.e0 e0Var3 = b0Var3.f17084a;
                    e0Var3.V0(1, 1, e0Var3.H());
                    return;
                }
                return;
            case 4:
                NavigationController.lambda$navigate$2(this.b, (androidx.navigation.h0) this.f1133c, null);
                return;
            case 5:
                in.swiggy.android.blpathways.tutorial.g.a(this.b, (in.swiggy.android.blpathways.tutorial.g) this.f1133c);
                return;
            case 6:
                ((ViewPager2) this.f1133c).i(this.b + 1, false);
                return;
            case 7:
                in.swiggy.android.instamartcommons.imReels.player.d dVar2 = (in.swiggy.android.instamartcommons.imReels.player.d) this.f1133c;
                int i4 = this.b;
                Function1 function1 = dVar2.f55205k;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(i4));
                    return;
                }
                return;
            case 8:
                ((in.swiggy.android.mxn.bindingadapters.d0) this.f1133c).f58301a.scrollBy(this.b, 0);
                return;
            case 9:
                AnimatedFeaturedDineoutWidget animatedFeaturedDineoutWidget = (AnimatedFeaturedDineoutWidget) this.f1133c;
                int i5 = this.b;
                DotIndicator dotIndicator = animatedFeaturedDineoutWidget.f58583k.x;
                dotIndicator.getClass();
                dotIndicator.f(i5, false);
                return;
            case 10:
                in.swiggy.android.track.v4.service.d0 d0Var = (in.swiggy.android.track.v4.service.d0) this.f1133c;
                int i6 = this.b;
                try {
                    BottomSheetBehavior bottomSheetBehavior = d0Var.o;
                    if (bottomSheetBehavior != null) {
                        if (bottomSheetBehavior.F == 3) {
                            d0Var.d().N.y0(i6);
                        } else {
                            bottomSheetBehavior.s(new in.swiggy.android.track.v4.service.c0(bottomSheetBehavior, d0Var, i6));
                            bottomSheetBehavior.L(3);
                        }
                    }
                    return;
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("TrackV4BindingService", e2);
                    return;
                }
            case 11:
                PayModalOfferWidget.n((PayModalOfferWidget) this.f1133c, this.b);
                return;
            case 12:
                BuyDealDateSlotWidget buyDealDateSlotWidget = (BuyDealDateSlotWidget) this.f1133c;
                int i7 = this.b;
                androidx.recyclerview.widget.d1 layoutManager = buyDealDateSlotWidget.f82624e.w.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager == null) {
                    return;
                }
                com.google.android.material.datepicker.z zVar = new com.google.android.material.datepicker.z(buyDealDateSlotWidget.getContext(), 12);
                zVar.f11538a = i7;
                linearLayoutManager.O0(zVar);
                return;
            case 13:
                ((OfferPanelV1) this.f1133c).f83050c.i(this.b, true);
                return;
            case 14:
                ((OfferPanelV2) this.f1133c).f83088c.i(this.b, true);
                return;
            case 15:
                ((OfferPanelV3) this.f1133c).f83160h.i(this.b, true);
                return;
            default:
                int i8 = this.b;
                PageSectionNavigatorTabLayoutV2 pageSectionNavigatorTabLayoutV2 = ((PageSectionNavigatorWidgetV2) this.f1133c).b;
                if (i8 < 0) {
                    int i9 = PageSectionNavigatorWidgetV2.f83197c;
                    return;
                } else {
                    if (i8 < pageSectionNavigatorTabLayoutV2.getTabCount()) {
                        pageSectionNavigatorTabLayoutV2.q(i8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, true);
                        return;
                    }
                    return;
                }
        }
    }

    public /* synthetic */ m(Object obj, int i2, int i3) {
        this.f1132a = i3;
        this.f1133c = obj;
        this.b = i2;
    }
}
