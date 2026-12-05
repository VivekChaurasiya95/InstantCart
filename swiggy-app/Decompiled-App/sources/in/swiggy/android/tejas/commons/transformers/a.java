package in.swiggy.android.tejas.commons.transformers;

import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.TooltipV2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c frequencyCappingTransformer;

    public a(c cVar) {
        cVar.getClass();
        this.frequencyCappingTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.a transform(TooltipV2.TooltipFrequency tooltipFrequency) {
        tooltipFrequency.getClass();
        if (tooltipFrequency.equals(new TooltipV2.TooltipFrequency(null, 0, null, null, 15, null))) {
            return null;
        }
        String entity_id = tooltipFrequency.getEntity_id();
        int max_count = tooltipFrequency.getMax_count();
        c cVar = this.frequencyCappingTransformer;
        FrequencyCapping capping_info = tooltipFrequency.getCapping_info();
        if (capping_info == null) {
            capping_info = new FrequencyCapping(false, null, null, 7, null);
        }
        return new in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.a(entity_id, max_count, (in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping) cVar.transform(capping_info));
    }
}
