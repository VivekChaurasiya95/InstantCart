package in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet;

import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c frequencyCappingTransformer;

    public f(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.frequencyCappingTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final FrequencyCappingInfo transform(com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo frequencyCappingInfo) {
        frequencyCappingInfo.getClass();
        int count = frequencyCappingInfo.getCount();
        String entity_id = frequencyCappingInfo.getEntity_id();
        String entity_type = frequencyCappingInfo.getEntity_type();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.frequencyCappingTransformer;
        FrequencyCapping frequency_capping = frequencyCappingInfo.getFrequency_capping();
        if (frequency_capping == null) {
            frequency_capping = new FrequencyCapping(false, null, null, 7, null);
        }
        return new FrequencyCappingInfo(count, entity_id, entity_type, (in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping) cVar.transform(frequency_capping));
    }
}
