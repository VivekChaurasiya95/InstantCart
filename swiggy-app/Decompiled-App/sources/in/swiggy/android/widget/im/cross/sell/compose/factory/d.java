package in.swiggy.android.widget.im.cross.sell.compose.factory;

import defpackage.w;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.im.crossitems.data.CrossSellItemsEntity;
import in.swiggy.android.widget.compose.kit.g0;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements in.swiggy.android.widget.compose.kit.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f73479a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f73480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f73481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f73482e;

    public d(e eVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.mvvm.services.k kVar, dagger.a aVar2, in.swiggy.android.commonsui.utils.dls.j jVar) {
        aVar.getClass();
        kVar.getClass();
        aVar2.getClass();
        jVar.getClass();
        this.f73479a = eVar;
        this.b = aVar;
        this.f73480c = kVar;
        this.f73481d = aVar2;
        this.f73482e = jVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(CrossSellItemsEntity.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, in.swiggy.android.widget.compose.kit.h hVar) {
        listingCardEntity.getClass();
        CrossSellItemsEntity crossSellItemsEntity = listingCardEntity instanceof CrossSellItemsEntity ? (CrossSellItemsEntity) listingCardEntity : null;
        if (crossSellItemsEntity == null) {
            return null;
        }
        return e(crossSellItemsEntity, hVar, null);
    }

    public final h0 e(CrossSellItemsEntity crossSellItemsEntity, in.swiggy.android.widget.compose.kit.h hVar, h hVar2) {
        GridItemOrdering itemOrdering;
        Map<String, String> extraData;
        ContainerStyle containerStyle;
        String screenName = hVar.f69878c;
        h0 h0VarE = null;
        if (StringsKt.T(screenName)) {
            AnalyticsData analytics = crossSellItemsEntity.getData().getAnalytics();
            screenName = analytics != null ? analytics.getScreenName() : null;
            if (screenName == null) {
                screenName = "";
            }
        }
        String str = screenName;
        List items = crossSellItemsEntity.getData().getItems();
        if (items == null) {
            items = EmptyList.f87280a;
        }
        List list = items;
        if (!list.isEmpty()) {
            GridLayout layout = crossSellItemsEntity.getData().getLayout();
            ContainerStyle containerStyle2 = (layout == null || (containerStyle = layout.getContainerStyle()) == null) ? new ContainerStyle(new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null), null, null, null, null, null, null, null, null, 510, null) : containerStyle;
            int rows = layout != null ? layout.getRows() : 1;
            int columns = layout != null ? layout.getColumns() : 0;
            boolean shouldSnap = layout != null ? layout.getShouldSnap() : false;
            float itemSpacing = layout != null ? layout.getItemSpacing() : 0.0f;
            float lineSpacing = layout != null ? layout.getLineSpacing() : 0.0f;
            Padding padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null);
            ContainerStyle containerStyleCopy$default = ContainerStyle.copy$default(containerStyle2, null, "#00000000", null, null, null, null, null, null, null, 509, null);
            if (layout == null || (itemOrdering = layout.getItemOrdering()) == null) {
                itemOrdering = GridItemOrdering.ROW_WISE;
            }
            GridLayout gridLayout = new GridLayout(rows, columns, true, shouldSnap, itemSpacing, lineSpacing, padding, null, containerStyleCopy$default, null, false, null, null, null, null, new WidgetTheme(new ThemeInfo("#00000000", ThemeType.THEME_TYPE_LIGHT), null), itemOrdering, null, null, null, null, null, null, null, 16677504, null);
            ItemWidgetType viewType = crossSellItemsEntity.getData().getViewType();
            e eVar = this.f73479a;
            GridEntity gridEntity = new GridEntity(new CardGrid(null, gridLayout, new in.swiggy.android.tejas.commons.instamart.grid.models.a(viewType, list, new ItemStyle((Dimension) eVar.f73485d.getF87262a(), new Dimension(DimensionType.TYPE_ABSOLUTE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, DimensionReference.RELATIVE_DIMENSION_REFERENCE_INVALID), null, null, null, null, 60, null), null, null, null, null, 2024), w.k("im_cross_sell_row_", crossSellItemsEntity.getWidgetId()), null, null, false, null, null, false, false, null, null, null, 16368, null), crossSellItemsEntity.getWidgetId(), null, null, null, false, null, null, null, 508, null);
            MapBuilder mapBuilder = new MapBuilder();
            AnalyticsData analytics2 = crossSellItemsEntity.getData().getAnalytics();
            if (analytics2 != null && (extraData = analytics2.getExtraData()) != null) {
                mapBuilder.putAll(extraData);
            }
            HashMap map = hVar.f69881f;
            if (map != null) {
                mapBuilder.putAll(map);
            }
            mapBuilder.putAll(hVar.f69885j);
            in.swiggy.android.instamart.models.h hVarA = ((in.swiggy.android.instamart.repository.g) eVar.f73484c.get()).a();
            String str2 = hVarA.f53999a;
            if (str2 != null) {
                if (StringsKt.T(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                }
            }
            mapBuilder.put("ai_search", String.valueOf(hVarA.b));
            MapBuilder mapBuilderB = mapBuilder.b();
            AnalyticsData analytics3 = crossSellItemsEntity.getData().getAnalytics();
            if (analytics3 == null) {
                analytics3 = new AnalyticsData(str, null, null, null, null, null, null, null, 254, null);
            }
            h0VarE = eVar.f73483a.e(gridEntity, in.swiggy.android.widget.compose.kit.h.a(hVar, 0, 0, str, false, null, new HashMap(mapBuilderB), null, null, mapBuilderB, null, null, null, 33553883), analytics3.copyWithExtraParams(mapBuilderB), eVar.b);
        }
        h0 h0Var = h0VarE;
        if (h0Var == null) {
            return null;
        }
        AnalyticsData analytics4 = crossSellItemsEntity.getData().getAnalytics();
        Function0 function0 = hVar.f69882g;
        HashMap map2 = hVar.f69881f;
        Map map3 = hVar.f69880e;
        Object obj = this.f73481d.get();
        obj.getClass();
        c cVar = new c(crossSellItemsEntity, analytics4, function0, map2, map3, h0Var, this.b, this.f73480c, (in.swiggy.android.instamart.repository.g) obj, this.f73482e);
        if (hVar2 != null) {
            boolean z = hVar2.f73493a;
            boolean z2 = hVar2.b;
            cVar.o = z;
            cVar.p = z2;
            in.swiggy.android.widget.im.cross.sell.compose.kit.d dVarG = cVar.g();
            q0 q0Var = cVar.f73478m;
            q0Var.getClass();
            q0Var.l(null, dVarG);
        }
        cVar.i();
        return new h0(cVar.n, new IMCrossSellComposeWidgetFactory$createItemSlot$2(1, cVar, c.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new IMCrossSellComposeWidgetFactory$createItemSlot$3(0, cVar, c.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, new g0(cVar, h0Var), null, null, null, 61432);
    }
}
