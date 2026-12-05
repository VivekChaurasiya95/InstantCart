package in.swiggy.android.tejas.feature.menu.vegfilter.transformer;

import androidx.work.impl.model.p;
import com.swiggy.presentation.food.v2.Filter;
import com.swiggy.presentation.food.v2.FilterAttributes;
import com.swiggy.presentation.food.v2.FilterToolTip;
import in.swiggy.android.tejas.feature.menu.filter.model.MenuFilterType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c tooltipTransformer;

    public b(c cVar) {
        this.tooltipTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FilterToolTip filterToolTip;
        MenuFilterType menuFilterType;
        Filter filter = (Filter) obj;
        filter.getClass();
        if (Intrinsics.e(filter, new Filter(null, false, null, null, null, null, 63, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.tooltipTransformer;
        FilterAttributes attributes = filter.getAttributes();
        if (attributes == null || (filterToolTip = attributes.getTooltip()) == null) {
            filterToolTip = new FilterToolTip(false, null, null, null, null, null, 63, null);
        }
        in.swiggy.android.tejas.feature.menu.vegfilter.model.d dVar = (in.swiggy.android.tejas.feature.menu.vegfilter.model.d) cVar.transform(filterToolTip);
        FilterAttributes attributes2 = filter.getAttributes();
        String display_text = attributes2 != null ? attributes2.getDisplay_text() : null;
        String str = display_text == null ? "" : display_text;
        FilterAttributes attributes3 = filter.getAttributes();
        String display_image = attributes3 != null ? attributes3.getDisplay_image() : null;
        String str2 = display_image == null ? "" : display_image;
        FilterAttributes attributes4 = filter.getAttributes();
        String unselected_display_image = attributes4 != null ? attributes4.getUnselected_display_image() : null;
        String str3 = unselected_display_image == null ? "" : unselected_display_image;
        boolean is_selected = filter.getIs_selected();
        String filter_id = filter.getFilter_id();
        Filter.FilterType filter_type = filter.getFilter_type();
        if (Intrinsics.e(filter_type, Filter.FilterType.FILTER_TYPE_INVALID.INSTANCE)) {
            menuFilterType = MenuFilterType.FILTER_TYPE_INVALID;
        } else if (Intrinsics.e(filter_type, Filter.FilterType.FILTER_TYPE_NORMAL.INSTANCE)) {
            menuFilterType = MenuFilterType.FILTER_TYPE_NORMAL;
        } else if (Intrinsics.e(filter_type, Filter.FilterType.FILTER_TYPE_VEG_TOGGLE.INSTANCE)) {
            menuFilterType = MenuFilterType.FILTER_TYPE_VEG_TOGGLE;
        } else if (Intrinsics.e(filter_type, Filter.FilterType.FILTER_TYPE_PURE_VEG_DISPLAY.INSTANCE)) {
            menuFilterType = MenuFilterType.FILTER_TYPE_PURE_VEG_DISPLAY;
        } else if (Intrinsics.e(filter_type, Filter.FilterType.FILTER_TYPE_NON_VEG_TOGGLE.INSTANCE)) {
            menuFilterType = MenuFilterType.FILTER_TYPE_NON_VEG_TOGGLE;
        } else if (Intrinsics.e(filter_type, Filter.FilterType.FILTER_TYPE_IMAGE_VIEW_TOGGLE_ENLARGED.INSTANCE)) {
            menuFilterType = MenuFilterType.FILTER_TYPE_IMAGE_VIEW_TOGGLE_ENLARGED;
        } else {
            if (!(filter_type instanceof Filter.FilterType.Unrecognized)) {
                p.j();
                return null;
            }
            menuFilterType = MenuFilterType.FILTER_TYPE_INVALID;
        }
        MenuFilterType menuFilterType2 = menuFilterType;
        String description = filter.getDescription();
        FilterAttributes attributes5 = filter.getAttributes();
        return new in.swiggy.android.tejas.feature.menu.vegfilter.model.c(menuFilterType2, dVar, str, str2, str3, filter_id, description, is_selected, attributes5 != null ? attributes5.getDisable_cross_sell_on_selection() : false);
    }
}
