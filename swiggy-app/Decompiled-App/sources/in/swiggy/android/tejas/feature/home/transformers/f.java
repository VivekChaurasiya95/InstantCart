package in.swiggy.android.tejas.feature.home.transformers;

import com.swiggy.gandalf.widgets.v2.PeriodicFrequencyCappingConfig;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpPeriodicFrequencyCap;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements in.swiggy.android.tejas.commons.transformers.c {
    public static PopUpPeriodicFrequencyCap a(PeriodicFrequencyCappingConfig periodicFrequencyCappingConfig) {
        periodicFrequencyCappingConfig.getClass();
        if (periodicFrequencyCappingConfig.equals(new PeriodicFrequencyCappingConfig(0, 0, null, null, 15, null))) {
            return null;
        }
        return new PopUpPeriodicFrequencyCap(periodicFrequencyCappingConfig.getCount(), periodicFrequencyCappingConfig.getDays(), periodicFrequencyCappingConfig.getEnd_timestamp());
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((PeriodicFrequencyCappingConfig) obj);
    }
}
