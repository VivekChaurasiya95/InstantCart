package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.view.View;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.instamart.item.component.OpenFullItemV3Component;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class a1 extends h1 {
    public final Function0 e2;
    public final boolean f2;
    public final boolean g2;
    public final Lazy h2;
    public final Lazy i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function2 function2, kotlin.jvm.functions.d dVar, Function1 function1, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.widget.instamart.item.kit.model.a aVar2, in.swiggy.android.commonsui.exoplayerpool.c cVar, final WidgetVariant widgetVariant, in.swiggy.android.imCart.y yVar, boolean z, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.listingkit.handlers.c cVar2, Function1 function3, ObservableInt observableInt, boolean z2, boolean z3, boolean z4, boolean z5, final in.swiggy.android.widget.instamart.item.dependencies.a aVar3) {
        super(iMProductWithAnalytics, analyticsData, function2, dVar, function1, kVar, i2, i3, aVar, str, map, businessLine, bVar, function0, aVar2, cVar, widgetVariant, yVar, kVar2, z, cVar2, function3, observableInt, z2, z3, z4, z5, aVar3, 12582912);
        j4.t(iMProductWithAnalytics, kVar, aVar, str, businessLine);
        cVar.getClass();
        widgetVariant.getClass();
        kVar2.getClass();
        observableInt.getClass();
        aVar3.getClass();
        this.e2 = function0;
        int i4 = bVar.f74366c;
        final int i5 = 0;
        final int i6 = 1;
        this.f2 = i4 == 0;
        this.g2 = i4 == bVar.b - 1;
        this.h2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.z0
            public final /* synthetic */ a1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int iN2;
                int i7 = i5;
                in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = aVar3;
                WidgetVariant widgetVariant2 = widgetVariant;
                a1 a1Var = this.b;
                switch (i7) {
                    case 0:
                        if (a1Var.f2) {
                            iN = widgetVariant2 == WidgetVariant.VARIANT_SPLIT_CARD_ITEM ? aVar4.f74130h.n(in.swiggy.android.commonsui.ui.g.dimen_6dp) : aVar4.f74130h.n(in.swiggy.android.commonsui.ui.g.dimen_10dp);
                        } else {
                            iN = aVar4.f74130h.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                        }
                        return new ObservableInt(iN);
                    default:
                        if (!a1Var.g2) {
                            iN2 = aVar4.f74130h.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                        } else if (widgetVariant2 == WidgetVariant.VARIANT_SPLIT_CARD_ITEM) {
                            iN2 = aVar4.f74130h.n(in.swiggy.android.commonsui.ui.g.dimen_10dp);
                        } else {
                            ((ObservableInt) a1Var.h2.getF87262a()).f(aVar4.f74130h.n(in.swiggy.android.commonsui.ui.g.dimen_4dp));
                            iN2 = aVar4.f74130h.n(in.swiggy.android.commonsui.ui.g.dimen_14dp);
                        }
                        return new ObservableInt(iN2);
                }
            }
        });
        this.i2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.z0
            public final /* synthetic */ a1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int iN2;
                int i7 = i6;
                in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = aVar3;
                WidgetVariant widgetVariant2 = widgetVariant;
                a1 a1Var = this.b;
                switch (i7) {
                    case 0:
                        if (a1Var.f2) {
                            iN = widgetVariant2 == WidgetVariant.VARIANT_SPLIT_CARD_ITEM ? aVar4.f74130h.n(in.swiggy.android.commonsui.ui.g.dimen_6dp) : aVar4.f74130h.n(in.swiggy.android.commonsui.ui.g.dimen_10dp);
                        } else {
                            iN = aVar4.f74130h.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                        }
                        return new ObservableInt(iN);
                    default:
                        if (!a1Var.g2) {
                            iN2 = aVar4.f74130h.n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                        } else if (widgetVariant2 == WidgetVariant.VARIANT_SPLIT_CARD_ITEM) {
                            iN2 = aVar4.f74130h.n(in.swiggy.android.commonsui.ui.g.dimen_10dp);
                        } else {
                            ((ObservableInt) a1Var.h2.getF87262a()).f(aVar4.f74130h.n(in.swiggy.android.commonsui.ui.g.dimen_4dp));
                            iN2 = aVar4.f74130h.n(in.swiggy.android.commonsui.ui.g.dimen_14dp);
                        }
                        return new ObservableInt(iN2);
                }
            }
        });
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.h1, in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final in.swiggy.dls.im.componentkit.items.n0 F1() {
        in.swiggy.dls.im.componentkit.items.n0 n0VarN2 = n2();
        in.swiggy.dls.im.componentkit.items.a0 a0Var = n2().N;
        return in.swiggy.dls.im.componentkit.items.n0.a(n0VarN2, null, null, null, null, null, null, null, 0, null, null, null, null, false, null, null, null, null, a0Var != null ? in.swiggy.dls.im.componentkit.items.a0.a(a0Var, false, false, null, 2015) : null, null, false, null, null, null, null, false, null, false, false, null, null, null, null, null, false, null, null, -1, -257, 15);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.h1, in.swiggy.android.widget.instamart.item.grid.viewModel.w1
    public final in.swiggy.android.dls.addbutton.w K1() {
        return new in.swiggy.android.dls.addbutton.v(in.swiggy.android.dls.addbutton.r.f43982c);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.h1, in.swiggy.android.widget.instamart.item.grid.viewModel.w1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final List f1(View view) {
        view.getClass();
        ArrayList arrayList = new ArrayList();
        OpenFullItemV3Component openFullItemV3Component = view instanceof OpenFullItemV3Component ? (OpenFullItemV3Component) view : null;
        if (openFullItemV3Component == null) {
            return arrayList;
        }
        arrayList.add(new in.swiggy.android.mndutils.model.j(openFullItemV3Component.getEntryView(), "IM_PDP_QUICK_OVERLAY_ENTRY_VIEW"));
        return arrayList;
    }
}
