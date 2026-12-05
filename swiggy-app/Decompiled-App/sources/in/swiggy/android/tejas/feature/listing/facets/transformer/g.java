package in.swiggy.android.tejas.feature.listing.facets.transformer;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.FacetWidget;
import com.swiggy.gandalf.widgets.v2.FixedFacetConfig;
import com.swiggy.gandalf.widgets.v2.GridElements;
import com.swiggy.gandalf.widgets.v2.InlineViewFilterSortWidget;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.MoreFilter;
import com.swiggy.gandalf.widgets.v2.PmmConfig;
import com.swiggy.gandalf.widgets.v2.QuickFacetConfig;
import com.swiggy.gandalf.widgets.v2.SortConfig;
import com.swiggy.gandalf.widgets.v2.SortViewConfig;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.feature.listing.facets.model.CardFacetType;
import in.swiggy.android.tejas.feature.listing.facets.model.MultiLevelFacetType;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import in.swiggy.android.tejas.feature.listing.facets.model.k;
import in.swiggy.android.tejas.feature.listing.facets.model.m;
import in.swiggy.android.tejas.feature.listing.facets.model.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final AnalyticsTransformer analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c facetGroupTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c fixedFacetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gridMediaCardTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c layoutTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c sortItemTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c sortViewConfigTransformer;

    public g(b bVar, i iVar, f fVar, in.swiggy.android.tejas.feature.restaurant.transformer.g gVar, in.swiggy.android.tejas.commons.transformers.c cVar, AnalyticsTransformer analyticsTransformer, in.swiggy.android.tejas.feature.listing.grid.transformer.v2.media.b bVar2) {
        cVar.getClass();
        this.facetGroupTransformer = bVar;
        this.sortItemTransformer = iVar;
        this.fixedFacetTransformer = fVar;
        this.sortViewConfigTransformer = gVar;
        this.layoutTransformer = cVar;
        this.analyticsTransformer = analyticsTransformer;
        this.gridMediaCardTransformer = bVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Object next;
        Object next2;
        Layout.Theme.ThemeInfo.ThemeType theme;
        Layout.Theme widget_theme;
        Layout.Theme.ThemeInfo default_mode;
        List<Object> info;
        GridElements pmm_asset;
        AnyMessage info_with_style;
        MediaInfoLayoutCard mediaInfoLayoutCard;
        List<Object> info2;
        AnyMessage info_with_style2;
        MediaInfoLayoutCard mediaInfoLayoutCard2;
        InlineViewFilterSortWidget inlineViewFilterSortWidget = (InlineViewFilterSortWidget) obj;
        inlineViewFilterSortWidget.getClass();
        if (!inlineViewFilterSortWidget.equals(new InlineViewFilterSortWidget(null, 0, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null))) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = inlineViewFilterSortWidget.getFacet_list().iterator();
            boolean z = false;
            while (it.hasNext()) {
                in.swiggy.android.tejas.feature.listing.facets.model.e eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) this.facetGroupTransformer.transform((FacetWidget.Facet) it.next());
                if (eVar != null) {
                    arrayList.add(eVar);
                    boolean z2 = eVar.d() == MultiLevelFacetType.FACET_TYPE_FIXED;
                    Iterator it2 = eVar.e().iterator();
                    z = z2 | z;
                    while (it2.hasNext()) {
                        z |= ((in.swiggy.android.tejas.feature.listing.facets.model.d) it2.next()).a().getFacetType() == MultiLevelFacetType.FACET_TYPE_FIXED;
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it3 = inlineViewFilterSortWidget.getSort_configs().iterator();
            while (it3.hasNext()) {
                n nVar = (n) this.sortItemTransformer.transform((SortConfig) it3.next());
                if (nVar != null) {
                    arrayList2.add(nVar);
                }
            }
            int restaurant_count = inlineViewFilterSortWidget.getRestaurant_count();
            MoreFilter more_filter = inlineViewFilterSortWidget.getMore_filter();
            String label = more_filter != null ? more_filter.getLabel() : null;
            String str = label == null ? "" : label;
            MoreFilter more_filter2 = inlineViewFilterSortWidget.getMore_filter();
            String icon = more_filter2 != null ? more_filter2.getIcon() : null;
            String str2 = icon == null ? "" : icon;
            MoreFilter more_filter3 = inlineViewFilterSortWidget.getMore_filter();
            String placeholder = more_filter3 != null ? more_filter3.getPlaceholder() : null;
            String str3 = placeholder == null ? "" : placeholder;
            MoreFilter more_filter4 = inlineViewFilterSortWidget.getMore_filter();
            k kVar = new k(more_filter4 != null ? more_filter4.getThreshold() : 0L, str, str2, str3);
            UIType uIType = Intrinsics.e(inlineViewFilterSortWidget.getUi_type(), InlineViewFilterSortWidget.UIType.UI_TYPE_SWIGGYAI.INSTANCE) ? UIType.SWIGGY_AI : UIType.DEFAULT;
            GridElements ftue_loader = inlineViewFilterSortWidget.getFtue_loader();
            GridMediaSection gridMediaSection = (ftue_loader == null || (info_with_style2 = ftue_loader.getInfo_with_style()) == null || (mediaInfoLayoutCard2 = (MediaInfoLayoutCard) info_with_style2.unpackOrNull(MediaInfoLayoutCard.ADAPTER)) == null) ? null : (GridMediaSection) this.gridMediaCardTransformer.transform(mediaInfoLayoutCard2);
            if (gridMediaSection != null && (info2 = gridMediaSection.getInfo()) != null) {
                Iterator<T> it4 = info2.iterator();
                do {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                } while (!(next instanceof RemoteLottieEntity));
            } else {
                next = null;
                break;
            }
            RemoteLottieEntity remoteLottieEntity = next instanceof RemoteLottieEntity ? (RemoteLottieEntity) next : null;
            PmmConfig pmm_config = inlineViewFilterSortWidget.getPmm_config();
            GridMediaSection gridMediaSection2 = (pmm_config == null || (pmm_asset = pmm_config.getPmm_asset()) == null || (info_with_style = pmm_asset.getInfo_with_style()) == null || (mediaInfoLayoutCard = (MediaInfoLayoutCard) info_with_style.unpackOrNull(MediaInfoLayoutCard.ADAPTER)) == null) ? null : (GridMediaSection) this.gridMediaCardTransformer.transform(mediaInfoLayoutCard);
            if (gridMediaSection2 != null && (info = gridMediaSection2.getInfo()) != null) {
                Iterator<T> it5 = info.iterator();
                do {
                    if (!it5.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it5.next();
                } while (!(next2 instanceof GridImageItem));
            } else {
                next2 = null;
                break;
            }
            GridImageItem gridImageItem = next2 instanceof GridImageItem ? (GridImageItem) next2 : null;
            PmmConfig pmm_config2 = inlineViewFilterSortWidget.getPmm_config();
            m mVar = new m(gridImageItem, pmm_config2 != null ? pmm_config2.getPmm_scroll_threshold() : 0, gridMediaSection2 != null ? gridMediaSection2.getStyle() : null);
            AnalyticsTransformer analyticsTransformer = this.analyticsTransformer;
            Analytics analytics = inlineViewFilterSortWidget.getAnalytics();
            if (analytics == null) {
                analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
            }
            AnalyticsData analyticsDataTransform = analyticsTransformer.transform(analytics);
            if (!arrayList.isEmpty() || !arrayList2.isEmpty()) {
                int result_count = inlineViewFilterSortWidget.getResult_count();
                in.swiggy.android.tejas.commons.transformers.c cVar = this.fixedFacetTransformer;
                FixedFacetConfig fixed_facet_config = inlineViewFilterSortWidget.getFixed_facet_config();
                if (fixed_facet_config == null) {
                    fixed_facet_config = new FixedFacetConfig(null, null, null, 7, null);
                }
                in.swiggy.android.tejas.feature.listing.facets.model.h hVar = (in.swiggy.android.tejas.feature.listing.facets.model.h) cVar.transform(fixed_facet_config);
                QuickFacetConfig quick_facet_config = inlineViewFilterSortWidget.getQuick_facet_config();
                String title = quick_facet_config != null ? quick_facet_config.getTitle() : null;
                String str4 = title != null ? title : "";
                in.swiggy.android.tejas.commons.transformers.c cVar2 = this.layoutTransformer;
                Layout layout = inlineViewFilterSortWidget.getLayout();
                if (layout == null) {
                    layout = new Layout(0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, 268435455, null);
                }
                GridLayout gridLayout = (GridLayout) cVar2.transform(layout);
                in.swiggy.android.tejas.commons.transformers.c cVar3 = this.sortViewConfigTransformer;
                SortViewConfig sort_view_config = inlineViewFilterSortWidget.getSort_view_config();
                if (sort_view_config == null) {
                    sort_view_config = new SortViewConfig(null, null, 3, null);
                }
                in.swiggy.android.tejas.feature.restaurant.model.i iVar = (in.swiggy.android.tejas.feature.restaurant.model.i) cVar3.transform(sort_view_config);
                k kVar2 = inlineViewFilterSortWidget.getMore_filter() != null ? kVar : null;
                Layout layout2 = inlineViewFilterSortWidget.getLayout();
                if (layout2 == null || (widget_theme = layout2.getWidget_theme()) == null || (default_mode = widget_theme.getDefault_mode()) == null || (theme = default_mode.getTheme()) == null) {
                    theme = Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_LIGHT.INSTANCE;
                }
                return new in.swiggy.android.tejas.feature.listing.facets.model.b(new in.swiggy.android.tejas.feature.listing.facets.model.a(arrayList, arrayList2, analyticsDataTransform, restaurant_count, result_count, hVar, str4, z, gridLayout, iVar, (in.swiggy.android.tejas.feature.listing.facets.model.c) null, (CardFacetType) null, kVar2, uIType, remoteLottieEntity, theme, mVar, 6144), "null");
            }
        }
        return null;
    }
}
