package in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget;

import com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo;
import com.swiggy.gandalf.widgets.v2.PeriodicFrequencyCapping;
import com.swiggy.gandalf.widgets.v2.PeriodicFrequencyCappingInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c frequencyCappingInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c periodicFrequencyCappingTransformer;

    public f(g gVar, in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.periodicFrequencyCappingTransformer = gVar;
        this.frequencyCappingInfoTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo = (PeriodicFrequencyCappingInfo) obj;
        periodicFrequencyCappingInfo.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.periodicFrequencyCappingTransformer;
        PeriodicFrequencyCapping periodic_frequency_capping = periodicFrequencyCappingInfo.getPeriodic_frequency_capping();
        if (periodic_frequency_capping == null) {
            periodic_frequency_capping = new PeriodicFrequencyCapping(0, 0, null, 7, null);
        }
        in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget.PeriodicFrequencyCapping periodicFrequencyCapping = (in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget.PeriodicFrequencyCapping) cVar.transform(periodic_frequency_capping);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.frequencyCappingInfoTransformer;
        FrequencyCappingInfo frequency_capping_info = periodicFrequencyCappingInfo.getFrequency_capping_info();
        if (frequency_capping_info == null) {
            frequency_capping_info = new FrequencyCappingInfo(0, null, null, null, null, 31, null);
        }
        return new in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget.PeriodicFrequencyCappingInfo(periodicFrequencyCapping, (in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo) cVar2.transform(frequency_capping_info));
    }
}
