package in.swiggy.android.tejas.feature.listing.facets.transformer;

import com.swiggy.gandalf.widgets.v2.FacetWidget;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionType;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetViewType;
import in.swiggy.android.tejas.feature.listing.facets.model.MultiLevelFacetType;
import in.swiggy.android.tejas.feature.listing.facets.model.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c facetEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c facetTooltipTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c rangeSelectionTransformer;

    public b(a aVar, in.swiggy.android.tejas.feature.restaurant.transformer.e eVar, c cVar) {
        this.facetEntityTransformer = aVar;
        this.rangeSelectionTransformer = eVar;
        this.facetTooltipTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FacetViewType facetViewTypeValueOf;
        FacetSelectionType facetSelectionType;
        boolean z;
        FacetWidget.Facet facet = (FacetWidget.Facet) obj;
        facet.getClass();
        l lVar = null;
        if (!facet.equals(new FacetWidget.Facet(null, null, null, null, false, null, false, 0, null, false, false, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, 0, null, Integer.MAX_VALUE, null)) && !StringsKt.T(facet.getId())) {
            List<FacetWidget.FacetInfo> facet_info = facet.getFacet_info();
            in.swiggy.android.tejas.commons.transformers.c cVar = this.facetEntityTransformer;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = facet_info.iterator();
            while (it.hasNext()) {
                in.swiggy.android.tejas.feature.listing.facets.model.d dVar = (in.swiggy.android.tejas.feature.listing.facets.model.d) cVar.transform((FacetWidget.FacetInfo) it.next());
                if (dVar != null) {
                    arrayList.add(dVar);
                }
            }
            FacetWidget.ViewType view_type = facet.getView_type();
            view_type.getClass();
            if (view_type.getF26884a() == FacetWidget.ViewType.VIEW_TYPE_INVALID.INSTANCE.f26724a || ((z = view_type instanceof FacetWidget.ViewType.Unrecognized))) {
                facetViewTypeValueOf = FacetViewType.valueOf("VIEW_TYPE_FLATTENED");
            } else {
                facetViewTypeValueOf = FacetViewType.valueOf(z ? "UNRECOGNIZED" : view_type.toString());
            }
            FacetViewType facetViewType = facetViewTypeValueOf;
            boolean can_search = facet.getCan_search();
            MultiLevelFacetType multiLevelFacetType = Intrinsics.e(facet.getType(), FacetWidget.Type.TYPE_FIXED.INSTANCE) ? MultiLevelFacetType.FACET_TYPE_FIXED : MultiLevelFacetType.FACET_TYPE_QUICK;
            FacetWidget.FilterToolTip tool_tip = facet.getTool_tip();
            in.swiggy.android.tejas.feature.listing.facets.model.g gVar = tool_tip != null ? (in.swiggy.android.tejas.feature.listing.facets.model.g) this.facetTooltipTransformer.transform(tool_tip) : null;
            FacetWidget.SelectType selection = facet.getSelection();
            FacetWidget.SelectType.SELECT_TYPE_RANGE select_type_range = FacetWidget.SelectType.SELECT_TYPE_RANGE.INSTANCE;
            boolean zE = Intrinsics.e(selection, select_type_range);
            if (!arrayList.isEmpty() || zE) {
                FacetWidget.SelectType selection2 = facet.getSelection();
                if (Intrinsics.e(selection2, FacetWidget.SelectType.SELECT_TYPE_SINGLESELECT.INSTANCE)) {
                    facetSelectionType = FacetSelectionType.SINGLE_SELECT;
                } else {
                    facetSelectionType = Intrinsics.e(selection2, select_type_range) ? FacetSelectionType.RANGE : FacetSelectionType.MULTI_SELECT;
                }
                FacetSelectionType facetSelectionType2 = facetSelectionType;
                String id = facet.getId();
                List list = arrayList;
                if (zE) {
                    list = EmptyList.f87280a;
                }
                List list2 = list;
                String label = facet.getLabel();
                boolean open_filter = facet.getOpen_filter();
                String sub_label = facet.getSub_label();
                String icon = facet.getIcon();
                String selected_icon = facet.getSelected_icon();
                String tool_tip_text = facet.getTool_tip_text();
                String default_selection = facet.getDefault_selection();
                String lottie = facet.getLottie();
                String shadow_color = facet.getShadow_color();
                String highlight_color = facet.getHighlight_color();
                boolean filter_animate = facet.getFilter_animate();
                String selected_text_color = facet.getSelected_text_color();
                String unselected_text_color = facet.getUnselected_text_color();
                if (zE) {
                    in.swiggy.android.tejas.commons.transformers.c cVar2 = this.rangeSelectionTransformer;
                    FacetWidget.RangeSelection range = facet.getRange();
                    if (range == null) {
                        range = new FacetWidget.RangeSelection(0L, 0L, 0L, 0L, null, 31, null);
                    }
                    lVar = (l) cVar2.transform(range);
                }
                return new in.swiggy.android.tejas.feature.listing.facets.model.e(id, list2, facetSelectionType2, label, facetViewType, can_search, open_filter, sub_label, icon, selected_icon, tool_tip_text, default_selection, lottie, shadow_color, highlight_color, filter_animate, selected_text_color, unselected_text_color, multiLevelFacetType, lVar, gVar, facet.getRanking());
            }
        }
        return null;
    }
}
