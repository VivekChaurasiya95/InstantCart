package in.swiggy.android.tejas.feature.menu.vegfilter.transformer;

import com.swiggy.presentation.food.v2.FilterToolTip;
import com.swiggy.presentation.food.v2.FtueBehaviour;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FilterToolTip filterToolTip = (FilterToolTip) obj;
        filterToolTip.getClass();
        if (Intrinsics.e(filterToolTip, new FilterToolTip(false, null, null, null, null, null, 63, null))) {
            return null;
        }
        String display_text = filterToolTip.getDisplay_text();
        boolean enabled = filterToolTip.getEnabled();
        String tooltip_frequency = filterToolTip.getTooltip_frequency();
        String image_id = filterToolTip.getImage_id();
        FtueBehaviour ftue_behaviour = filterToolTip.getFtue_behaviour();
        Boolean boolValueOf = Boolean.valueOf(ftue_behaviour != null ? ftue_behaviour.getEnabled() : false);
        FtueBehaviour ftue_behaviour2 = filterToolTip.getFtue_behaviour();
        return new in.swiggy.android.tejas.feature.menu.vegfilter.model.d(display_text, enabled, tooltip_frequency, image_id, new in.swiggy.android.tejas.feature.menu.vegfilter.model.a(boolValueOf, Boolean.valueOf(ftue_behaviour2 != null ? ftue_behaviour2.getShould_auto_scroll() : false)));
    }
}
