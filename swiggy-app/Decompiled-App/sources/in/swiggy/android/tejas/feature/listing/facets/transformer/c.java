package in.swiggy.android.tejas.feature.listing.facets.transformer;

import com.swiggy.gandalf.widgets.v2.FacetWidget;
import in.swiggy.android.tejas.feature.listing.facets.model.j;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FacetWidget.FilterToolTip filterToolTip = (FacetWidget.FilterToolTip) obj;
        filterToolTip.getClass();
        boolean enabled = filterToolTip.getEnabled();
        String display_text = filterToolTip.getDisplay_text();
        String tooltip_frequency = filterToolTip.getTooltip_frequency();
        String image_id = filterToolTip.getImage_id();
        FacetWidget.FtueBehaviour ftue_behaviour = filterToolTip.getFtue_behaviour();
        Boolean boolValueOf = ftue_behaviour != null ? Boolean.valueOf(ftue_behaviour.getEnabled()) : null;
        FacetWidget.FtueBehaviour ftue_behaviour2 = filterToolTip.getFtue_behaviour();
        return new in.swiggy.android.tejas.feature.listing.facets.model.g(enabled, display_text, tooltip_frequency, image_id, new j(boolValueOf, ftue_behaviour2 != null ? Boolean.valueOf(ftue_behaviour2.getShould_auto_scroll()) : null));
    }
}
