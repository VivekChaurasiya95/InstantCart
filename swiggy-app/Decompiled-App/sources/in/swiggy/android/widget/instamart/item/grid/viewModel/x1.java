package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.view.View;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.instamart.item.component.OpenXSmallItemV3Component;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class x1 extends h1 {
    public final Function0 e2;
    public final in.swiggy.android.widget.instamart.item.dependencies.a f2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function2 function2, kotlin.jvm.functions.d dVar, Function1 function1, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.widget.instamart.item.kit.model.a aVar2, in.swiggy.android.commonsui.exoplayerpool.c cVar, WidgetVariant widgetVariant, in.swiggy.android.imCart.y yVar, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.listingkit.handlers.c cVar2, Function1 function3, ObservableInt observableInt, boolean z, boolean z2, boolean z3, in.swiggy.android.widget.instamart.item.dependencies.a aVar3) {
        super(iMProductWithAnalytics, analyticsData, function2, dVar, function1, kVar, i2, i3, aVar, str, map, businessLine, bVar, function0, aVar2, cVar, widgetVariant, yVar, kVar2, false, cVar2, function3, observableInt, false, z, z2, z3, aVar3, 12582912);
        j4.t(iMProductWithAnalytics, kVar, aVar, str, businessLine);
        cVar.getClass();
        widgetVariant.getClass();
        kVar2.getClass();
        observableInt.getClass();
        aVar3.getClass();
        this.e2 = function0;
        this.f2 = aVar3;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.h1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final in.swiggy.android.widget.instamart.item.dependencies.a T0() {
        return this.f2;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.h1, in.swiggy.android.widget.instamart.item.grid.viewModel.w1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final List f1(View view) {
        view.getClass();
        ArrayList arrayList = new ArrayList();
        OpenXSmallItemV3Component openXSmallItemV3Component = view instanceof OpenXSmallItemV3Component ? (OpenXSmallItemV3Component) view : null;
        if (openXSmallItemV3Component == null) {
            return arrayList;
        }
        arrayList.add(new in.swiggy.android.mndutils.model.j(openXSmallItemV3Component.getEntryView(), "IM_PDP_QUICK_OVERLAY_ENTRY_VIEW"));
        return arrayList;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.h1
    public final List p2(List list) {
        return ((ArrayList) list).size() > 1 ? kotlin.collections.z.c(CollectionsKt.U(list)) : list;
    }
}
