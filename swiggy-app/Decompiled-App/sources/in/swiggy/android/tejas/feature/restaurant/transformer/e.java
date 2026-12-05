package in.swiggy.android.tejas.feature.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.FacetWidget;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FacetWidget.RangeSelection rangeSelection = (FacetWidget.RangeSelection) obj;
        rangeSelection.getClass();
        try {
            return new in.swiggy.android.tejas.feature.listing.facets.model.l(Long.valueOf(rangeSelection.getMin_value()), Long.valueOf(rangeSelection.getMax_value()), Long.valueOf(rangeSelection.getSelected_min_value()), Long.valueOf(rangeSelection.getSelected_max_value()));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
