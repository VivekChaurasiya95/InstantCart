package in.swiggy.android.tejas.feature.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.AnimationType;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FacetSelectionBehaviour;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.PrimaryFacetWidget;
import com.swiggy.gandalf.widgets.v2.Tab;
import com.swiggy.gandalf.widgets.v2.TextInfoWithBackground;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridThemeTransformer;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetAnimationType;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetBehaviour;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.PrimaryFacetTextInfoTag;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.ViewType;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gridThemeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c linearGradientTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c mediaItemTransformer;

    @NotNull
    private final f seeAllFacetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTagTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c vegModeFacetTransformer;

    public d(in.swiggy.android.tejas.feature.listing.media.a aVar, s sVar, GridThemeTransformer gridThemeTransformer, in.swiggy.android.tejas.commons.transformers.c cVar, f fVar, in.swiggy.android.tejas.commons.gradient.d dVar, r rVar) {
        cVar.getClass();
        this.mediaItemTransformer = aVar;
        this.vegModeFacetTransformer = sVar;
        this.gridThemeTransformer = gridThemeTransformer;
        this.ctaTransformer = cVar;
        this.seeAllFacetTransformer = fVar;
        this.linearGradientTransformer = dVar;
        this.textInfoTagTransformer = rVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FacetAnimationType facetAnimationType;
        ViewType viewType;
        FacetBehaviour facetBehaviour;
        PrimaryFacetWidget primaryFacetWidget = (PrimaryFacetWidget) obj;
        primaryFacetWidget.getClass();
        Padding widget_padding = primaryFacetWidget.getWidget_padding();
        float item_spacing = primaryFacetWidget.getItem_spacing();
        float bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (item_spacing == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            item_spacing = 10.0f;
        }
        float f2 = item_spacing;
        String id = primaryFacetWidget.getId();
        float left = widget_padding != null ? widget_padding.getLeft() : 0.0f;
        float top = widget_padding != null ? widget_padding.getTop() : 0.0f;
        float right = widget_padding != null ? widget_padding.getRight() : 0.0f;
        if (widget_padding != null) {
            bottom = widget_padding.getBottom();
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Padding padding = new in.swiggy.android.tejas.commons.listing.grid.model.Padding(left, top, right, bottom);
        FacetSelectionBehaviour selection_behaviour = primaryFacetWidget.getSelection_behaviour();
        in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetSelectionBehaviour facetSelectionBehaviour = (!Intrinsics.e(selection_behaviour, FacetSelectionBehaviour.FACET_SELECTION_BEHAVIOUR_INVALID.INSTANCE) && Intrinsics.e(selection_behaviour, FacetSelectionBehaviour.FACET_SELECTION_BEHAVIOUR_DESELECTIONS_DISABLED_ON_SELECTED_FACET.INSTANCE)) ? in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetSelectionBehaviour.FACET_SELECTION_BEHAVIOUR_DESELECTIONS_DISABLED_ON_SELECTED_FACET : in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetSelectionBehaviour.FACET_SELECTION_BEHAVIOUR_INVALID;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetSelectionBehaviour facetSelectionBehaviour2 = facetSelectionBehaviour;
        in.swiggy.android.tejas.commons.transformers.c cVar = this.vegModeFacetTransformer;
        PrimaryFacetWidget.VegModeFacet veg_mode_facet = primaryFacetWidget.getVeg_mode_facet();
        if (veg_mode_facet == null) {
            veg_mode_facet = new PrimaryFacetWidget.VegModeFacet(null, null, null, null, null, null, 63, null);
        }
        in.swiggy.android.tejas.feature.home.model.primaryfilter.h hVar = (in.swiggy.android.tejas.feature.home.model.primaryfilter.h) cVar.transform(veg_mode_facet);
        List<PrimaryFacetWidget.PrimaryFacet> facets = primaryFacetWidget.getFacets();
        ArrayList arrayList = new ArrayList(b0.q(facets, 10));
        for (PrimaryFacetWidget.PrimaryFacet primaryFacet : facets) {
            FacetSelectionBehaviour selection_behaviour2 = primaryFacetWidget.getSelection_behaviour();
            in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetSelectionBehaviour facetSelectionBehaviour3 = (!Intrinsics.e(selection_behaviour2, FacetSelectionBehaviour.FACET_SELECTION_BEHAVIOUR_INVALID.INSTANCE) && Intrinsics.e(selection_behaviour2, FacetSelectionBehaviour.FACET_SELECTION_BEHAVIOUR_DESELECTIONS_DISABLED_ON_SELECTED_FACET.INSTANCE)) ? in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetSelectionBehaviour.FACET_SELECTION_BEHAVIOUR_DESELECTIONS_DISABLED_ON_SELECTED_FACET : in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetSelectionBehaviour.FACET_SELECTION_BEHAVIOUR_INVALID;
            in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetSelectionBehaviour facetSelectionBehaviour4 = facetSelectionBehaviour3;
            String id2 = primaryFacet.getId();
            String label = primaryFacet.getLabel();
            String query = primaryFacet.getQuery();
            boolean is_selected = primaryFacet.getIs_selected();
            in.swiggy.android.tejas.commons.transformers.c cVar2 = this.mediaItemTransformer;
            Tab.MediaDetails media_details = primaryFacet.getMedia_details();
            if (media_details == null) {
                media_details = new Tab.MediaDetails(null, null, null, null, 15, null);
            }
            MediaItem mediaItem = (MediaItem) cVar2.transform(media_details);
            com.swiggy.gandalf.widgets.v2.FacetBehaviour behaviour = primaryFacet.getBehaviour();
            if (Intrinsics.e(behaviour, com.swiggy.gandalf.widgets.v2.FacetBehaviour.FACET_BEHAVIOUR_INVALID.INSTANCE)) {
                facetBehaviour = FacetBehaviour.FACET_BEHAVIOUR_INVALID;
            } else if (Intrinsics.e(behaviour, com.swiggy.gandalf.widgets.v2.FacetBehaviour.FACET_BEHAVIOUR_NEW_PAGE.INSTANCE)) {
                facetBehaviour = FacetBehaviour.FACET_BEHAVIOUR_NEW_PAGE;
            } else {
                facetBehaviour = Intrinsics.e(behaviour, com.swiggy.gandalf.widgets.v2.FacetBehaviour.FACET_BEHAVIOUR_HALFCARD.INSTANCE) ? FacetBehaviour.FACET_BEHAVIOUR_HALF_CARD : FacetBehaviour.FACET_BEHAVIOUR_INVALID;
            }
            FacetBehaviour facetBehaviour2 = facetBehaviour;
            Cta cta = primaryFacet.getCta();
            if (cta == null) {
                cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
            }
            CTA cta2 = (CTA) this.ctaTransformer.transform(cta);
            String link = cta2 != null ? cta2.getLink() : null;
            if (link == null) {
                link = "";
            }
            String str = link;
            boolean default_facet = primaryFacet.getDefault_facet();
            String tab_text_colour = primaryFacet.getTab_text_colour();
            String tab_background_colour = primaryFacet.getTab_background_colour();
            String tab_stroke_colour = primaryFacet.getTab_stroke_colour();
            String unselected_tab_text_colour = primaryFacet.getUnselected_tab_text_colour();
            in.swiggy.android.tejas.commons.transformers.c cVar3 = this.linearGradientTransformer;
            LinearGradient gradient = primaryFacet.getGradient();
            if (gradient == null) {
                gradient = new LinearGradient(null, null, null, null, 15, null);
            }
            in.swiggy.android.tejas.commons.gradient.b bVar = (in.swiggy.android.tejas.commons.gradient.b) cVar3.transform(gradient);
            in.swiggy.android.tejas.commons.transformers.c cVar4 = this.linearGradientTransformer;
            LinearGradient stroke_gradient = primaryFacet.getStroke_gradient();
            if (stroke_gradient == null) {
                stroke_gradient = new LinearGradient(null, null, null, null, 15, null);
            }
            in.swiggy.android.tejas.commons.gradient.b bVar2 = (in.swiggy.android.tejas.commons.gradient.b) cVar4.transform(stroke_gradient);
            in.swiggy.android.tejas.commons.transformers.c cVar5 = this.textInfoTagTransformer;
            TextInfoWithBackground text_info_tag = primaryFacet.getText_info_tag();
            if (text_info_tag == null) {
                text_info_tag = new TextInfoWithBackground(null, null, null, null, null, null, 63, null);
            }
            arrayList.add(new in.swiggy.android.tejas.feature.home.model.primaryfilter.e(id2, label, query, is_selected, mediaItem, facetBehaviour2, str, facetSelectionBehaviour4, default_facet, tab_text_colour, tab_background_colour, tab_stroke_colour, unselected_tab_text_colour, bVar, bVar2, (PrimaryFacetTextInfoTag) cVar5.transform(text_info_tag), primaryFacet.getOperator_()));
        }
        in.swiggy.android.tejas.commons.transformers.c cVar6 = this.gridThemeTransformer;
        Layout.Theme widget_theme = primaryFacetWidget.getWidget_theme();
        if (widget_theme == null) {
            widget_theme = new Layout.Theme(null, null, null, 7, null);
        }
        WidgetTheme widgetTheme = (WidgetTheme) cVar6.transform(widget_theme);
        AnimationType animation_type = primaryFacetWidget.getAnimation_type();
        if (Intrinsics.e(animation_type, AnimationType.ANIMATION_TYPE_INVALID.INSTANCE)) {
            facetAnimationType = FacetAnimationType.ANIMATION_TYPE_INVALID;
        } else if (Intrinsics.e(animation_type, AnimationType.ANIMATION_TYPE_HIDE_SHIMMER.INSTANCE)) {
            facetAnimationType = FacetAnimationType.ANIMATION_TYPE_HIDE_SHIMMER;
        } else if (Intrinsics.e(animation_type, AnimationType.ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION.INSTANCE)) {
            facetAnimationType = FacetAnimationType.ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION;
        } else {
            facetAnimationType = Intrinsics.e(animation_type, AnimationType.ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION_SCROLL_TO_TOP.INSTANCE) ? FacetAnimationType.ANIMATION_TYPE_HIDE_SHIMMER_WITH_FACET_ANIMATION_SCROLL_TO_TOP : FacetAnimationType.ANIMATION_TYPE_INVALID;
        }
        FacetAnimationType facetAnimationType2 = facetAnimationType;
        int horizontal_facet_threshold = (int) primaryFacetWidget.getHorizontal_facet_threshold();
        f fVar = this.seeAllFacetTransformer;
        PrimaryFacetWidget.SeeAllFacet see_all_facet = primaryFacetWidget.getSee_all_facet();
        if (see_all_facet == null) {
            see_all_facet = new PrimaryFacetWidget.SeeAllFacet(null, null, null, null, null, null, null, null, null, null, 1023, null);
        }
        in.swiggy.android.tejas.feature.home.model.primaryfilter.g gVarA = fVar.transform(see_all_facet);
        in.swiggy.android.tejas.commons.transformers.c cVar7 = this.gridThemeTransformer;
        Layout.Theme facet_theme_selected = primaryFacetWidget.getFacet_theme_selected();
        if (facet_theme_selected == null) {
            facet_theme_selected = new Layout.Theme(null, null, null, 7, null);
        }
        WidgetTheme widgetTheme2 = (WidgetTheme) cVar7.transform(facet_theme_selected);
        com.swiggy.gandalf.widgets.v2.ViewType view_type = primaryFacetWidget.getView_type();
        if (Intrinsics.e(view_type, com.swiggy.gandalf.widgets.v2.ViewType.VIEW_TYPE_TABBED_UI.INSTANCE)) {
            viewType = ViewType.VIEW_TYPE_TABBED_UI;
        } else if (Intrinsics.e(view_type, com.swiggy.gandalf.widgets.v2.ViewType.VIEW_TYPE_CIRCLE_WITH_TICK.INSTANCE)) {
            viewType = ViewType.VIEW_TYPE_CIRCLE_WITH_TICK;
        } else if (Intrinsics.e(view_type, com.swiggy.gandalf.widgets.v2.ViewType.VIEW_TYPE_SQUARE_WITH_TICK.INSTANCE)) {
            viewType = ViewType.VIEW_TYPE_SQUARE_WITH_TICK;
        } else {
            viewType = Intrinsics.e(view_type, com.swiggy.gandalf.widgets.v2.ViewType.VIEW_TYPE_SQUARE_WITH_CHECKED.INSTANCE) ? ViewType.VIEW_TYPE_SQUARE_WITH_CHECKED : ViewType.VIEW_TYPE_INVALID;
        }
        return new in.swiggy.android.tejas.feature.home.model.primaryfilter.d(new in.swiggy.android.tejas.feature.home.model.primaryfilter.f(widgetTheme, null, id, hVar, arrayList, padding, f2, true, facetSelectionBehaviour2, facetAnimationType2, horizontal_facet_threshold, gVarA, widgetTheme2, viewType, primaryFacetWidget.getHide_navigation_tabs()));
    }
}
