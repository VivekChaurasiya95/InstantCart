package in.swiggy.android.tejas.feature.listing.facets.transformer;

import com.swiggy.gandalf.widgets.v2.C0211Tooltip;
import com.swiggy.gandalf.widgets.v2.FixedFacetConfig;
import in.swiggy.android.tejas.feature.listing.facets.model.o;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FixedFacetConfig fixedFacetConfig = (FixedFacetConfig) obj;
        fixedFacetConfig.getClass();
        if (fixedFacetConfig.equals(new FixedFacetConfig(null, null, null, 7, null))) {
            return null;
        }
        boolean zE = Intrinsics.e(fixedFacetConfig.getView_type(), FixedFacetConfig.ViewType.VIEW_TYPE_RECTANGLE.INSTANCE);
        C0211Tooltip tooltip = fixedFacetConfig.getTooltip();
        String title = tooltip != null ? tooltip.getTitle() : null;
        if (title == null) {
            title = "";
        }
        C0211Tooltip tooltip2 = fixedFacetConfig.getTooltip();
        return new in.swiggy.android.tejas.feature.listing.facets.model.h(zE, new o(title, tooltip2 != null ? tooltip2.getFrequency() : 0));
    }
}
