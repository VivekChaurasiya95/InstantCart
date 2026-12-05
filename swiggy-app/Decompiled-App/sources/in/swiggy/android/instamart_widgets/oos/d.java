package in.swiggy.android.instamart_widgets.oos;

import androidx.databinding.ObservableInt;
import in.swiggy.address.formV2.ui.buildingPhoto.e;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.im.oos.data.OutOfStockEntity;
import in.swiggy.android.widget.instamart.item.grid.viewModel.f0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.b f54740a;

    public d(dagger.b bVar) {
        bVar.getClass();
        this.f54740a = bVar;
    }

    public final c a(OutOfStockEntity outOfStockEntity, BusinessLine businessLine, String str, AnalyticsData analyticsData, Function0 function0, HashMap map, HashMap map2, k kVar) {
        ItemWidgetType itemWidgetTypeK;
        List items;
        List listSubList;
        List items2;
        ItemStyle style;
        Map<String, String> mapC;
        outOfStockEntity.getClass();
        businessLine.getClass();
        str.getClass();
        kVar.getClass();
        c cVar = new c(outOfStockEntity, businessLine, str, analyticsData, function0, map, map2, kVar);
        this.f54740a.injectMembers(cVar);
        OutOfStockEntity outOfStockEntity2 = cVar.f54730d;
        String title = outOfStockEntity2.getData().getTitle();
        if (title == null) {
            title = "";
        }
        cVar.E.f(title);
        String actionText = outOfStockEntity2.getData().getActionText();
        cVar.F.f(actionText != null ? actionText : "");
        int i2 = in.swiggy.android.instamart_widgets.b.shadow_ambient_1;
        k kVar2 = cVar.f54737k;
        kVar2.a(i2);
        kVar2.a(in.swiggy.android.instamart_widgets.b.shadow_spot_1);
        in.swiggy.android.commons.utils.contextservice.c cVar2 = cVar.f54739m;
        if (cVar2 == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        int iD = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).b.d() - kVar2.n(g.dimen_24dp);
        j jVar = cVar.f54738l;
        if (jVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        cVar.A = j.a(jVar, BusinessLine.Instamart, Integer.valueOf(iD), Integer.valueOf(iD / 2), false, false, 992);
        String backgroundImage = outOfStockEntity2.getData().getBackgroundImage();
        if (backgroundImage != null) {
            cVar.D.f(backgroundImage);
        }
        HashMap map3 = cVar.f54735i;
        if (map3 != null) {
            AnalyticsData analyticsData2 = cVar.f54733g;
            if (analyticsData2 == null || (mapC = analyticsData2.getExtraData()) == null) {
                mapC = p0.c();
            }
            map3.putAll(mapC);
        }
        in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar = cVar.s;
        if (aVar == null) {
            Intrinsics.l("instamartDependenciesProvider");
            throw null;
        }
        in.swiggy.android.mxn.feature.floatingwidget.view.a aVar2 = aVar.f74370a;
        if (aVar == null) {
            Intrinsics.l("instamartDependenciesProvider");
            throw null;
        }
        in.swiggy.android.widget.instamart.item.dependencies.a aVar3 = aVar.b;
        in.swiggy.android.tejas.commons.instamart.grid.models.a items3 = outOfStockEntity2.getData().getItems();
        if (items3 == null || (itemWidgetTypeK = items3.k()) == null) {
            itemWidgetTypeK = ItemWidgetType.VIEW_TYPE_FULL_WIDTH_ITEM_COLLECTION;
        }
        ItemWidgetType itemWidgetType = itemWidgetTypeK;
        e eVar = new e(cVar, 10);
        in.swiggy.android.imCart.listeners.k kVar3 = (in.swiggy.android.imCart.listeners.k) cVar.L.getF87262a();
        GridItemOrdering gridItemOrdering = GridItemOrdering.ROW_WISE;
        in.swiggy.android.tejas.commons.instamart.grid.models.a items4 = outOfStockEntity2.getData().getItems();
        Dimension width = (items4 == null || (style = items4.getStyle()) == null) ? null : style.getWidth();
        in.swiggy.android.tejas.commons.instamart.grid.models.a items5 = outOfStockEntity2.getData().getItems();
        cVar.B = in.swiggy.android.mxn.feature.floatingwidget.view.a.b(aVar2, cVar.f54735i, itemWidgetType, 0, 0, 0, cVar.f54732f, "-", eVar, null, kVar3, 1, cVar.K, gridItemOrdering, cVar.f54734h, null, aVar3, in.swiggy.android.instamart.utils.b.b(width, (items5 == null || (items2 = items5.getItems()) == null) ? 0 : items2.size()));
        ObservableInt observableInt = new ObservableInt();
        in.swiggy.android.tejas.commons.instamart.grid.models.a items6 = outOfStockEntity2.getData().getItems();
        if (items6 != null && (items = items6.getItems()) != null && (listSubList = items.subList(0, cVar.K)) != null) {
            int i3 = 0;
            for (Object obj : listSubList) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    a0.p();
                    throw null;
                }
                IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) obj;
                f0 f0Var = cVar.B;
                if (f0Var == null) {
                    Intrinsics.l("genericInstamartItemViewModelFactory");
                    throw null;
                }
                ObservableInt observableInt2 = observableInt;
                cVar.M.add(f0Var.j(i3, observableInt2, cVar.f54731e, iMProductWithAnalytics, null));
                observableInt = observableInt2;
                i3 = i4;
            }
        }
        cVar.z = true;
        return cVar;
    }
}
