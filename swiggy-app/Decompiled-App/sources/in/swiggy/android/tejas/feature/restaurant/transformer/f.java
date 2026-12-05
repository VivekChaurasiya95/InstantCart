package in.swiggy.android.tejas.feature.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.PrimaryFacetWidget;
import com.swiggy.gandalf.widgets.v2.Style;
import com.swiggy.gandalf.widgets.v2.Tab;
import in.swiggy.android.tejas.commons.feature.home.grid.transformers.favourites.WidgetV2StyleTransformer;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetBehaviour;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.ViewType;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final x gridLayoutTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c headerInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c mediaItemTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c widgetV2StyleTransformer;

    public f(in.swiggy.android.tejas.feature.listing.media.a aVar, in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.e eVar, x xVar, WidgetV2StyleTransformer widgetV2StyleTransformer) {
        xVar.getClass();
        this.mediaItemTransformer = aVar;
        this.headerInfoTransformer = eVar;
        this.gridLayoutTransformer = xVar;
        this.widgetV2StyleTransformer = widgetV2StyleTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.feature.home.model.primaryfilter.g transform(PrimaryFacetWidget.SeeAllFacet seeAllFacet) {
        FacetBehaviour facetBehaviour;
        Header header;
        Layout layout;
        Style style;
        PrimaryFacetWidget.SeeAllFacet.GridStyle grid_style;
        PrimaryFacetWidget.SeeAllFacet.GridStyle grid_style2;
        PrimaryFacetWidget.SeeAllFacet.GridStyle grid_style3;
        seeAllFacet.getClass();
        String label = seeAllFacet.getLabel();
        String id = seeAllFacet.getId();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.mediaItemTransformer;
        Tab.MediaDetails media_details = seeAllFacet.getMedia_details();
        if (media_details == null) {
            media_details = new Tab.MediaDetails(null, null, null, null, 15, null);
        }
        MediaItem mediaItem = (MediaItem) cVar.transform(media_details);
        com.swiggy.gandalf.widgets.v2.FacetBehaviour behaviour = seeAllFacet.getBehaviour();
        if (Intrinsics.e(behaviour, com.swiggy.gandalf.widgets.v2.FacetBehaviour.FACET_BEHAVIOUR_INVALID.INSTANCE)) {
            facetBehaviour = FacetBehaviour.FACET_BEHAVIOUR_INVALID;
        } else if (Intrinsics.e(behaviour, com.swiggy.gandalf.widgets.v2.FacetBehaviour.FACET_BEHAVIOUR_NEW_PAGE.INSTANCE)) {
            facetBehaviour = FacetBehaviour.FACET_BEHAVIOUR_NEW_PAGE;
        } else {
            facetBehaviour = Intrinsics.e(behaviour, com.swiggy.gandalf.widgets.v2.FacetBehaviour.FACET_BEHAVIOUR_HALFCARD.INSTANCE) ? FacetBehaviour.FACET_BEHAVIOUR_HALF_CARD : FacetBehaviour.FACET_BEHAVIOUR_INVALID;
        }
        String tab_text_colour = seeAllFacet.getTab_text_colour();
        FacetBehaviour facetBehaviour2 = facetBehaviour;
        String tab_background_colour = seeAllFacet.getTab_background_colour();
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.headerInfoTransformer;
        PrimaryFacetWidget.SeeAllFacet.HalfCardDetails half_card_details = seeAllFacet.getHalf_card_details();
        if (half_card_details == null || (header = half_card_details.getHeader_()) == null) {
            header = new Header(null, null, null, null, null, null, false, null, null, null, null, null, false, false, null, false, null, null, null, null, null, null, null, 8388607, null);
        }
        in.swiggy.android.tejas.commons.reminderWidgetV2.models.c cVar3 = (in.swiggy.android.tejas.commons.reminderWidgetV2.models.c) cVar2.transform(header);
        x xVar = this.gridLayoutTransformer;
        PrimaryFacetWidget.SeeAllFacet.HalfCardDetails half_card_details2 = seeAllFacet.getHalf_card_details();
        if (half_card_details2 == null || (grid_style3 = half_card_details2.getGrid_style()) == null || (layout = grid_style3.getLayout()) == null) {
            layout = new Layout(0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, 268435455, null);
        }
        GridLayout gridLayoutTransform = xVar.transform(layout);
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.widgetV2StyleTransformer;
        PrimaryFacetWidget.SeeAllFacet.HalfCardDetails half_card_details3 = seeAllFacet.getHalf_card_details();
        if (half_card_details3 == null || (grid_style2 = half_card_details3.getGrid_style()) == null || (style = grid_style2.getItem_style()) == null) {
            style = new Style(null, null, null, null, null, 31, null);
        }
        FavouriteItemStyle favouriteItemStyle = (FavouriteItemStyle) cVar4.transform(style);
        PrimaryFacetWidget.SeeAllFacet.HalfCardDetails half_card_details4 = seeAllFacet.getHalf_card_details();
        return new in.swiggy.android.tejas.feature.home.model.primaryfilter.g(label, id, mediaItem, facetBehaviour2, tab_text_colour, tab_background_colour, new in.swiggy.android.tejas.feature.home.model.primaryfilter.c(cVar3, new in.swiggy.android.tejas.feature.home.model.primaryfilter.b(gridLayoutTransform, favouriteItemStyle, (half_card_details4 == null || (grid_style = half_card_details4.getGrid_style()) == null) ? false : grid_style.getSupport_even_items_only()), null, null, ViewType.VIEW_TYPE_INVALID), seeAllFacet.getUnselected_tab_text_colour());
    }
}
