package in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget;

import com.swiggy.gandalf.widgets.v2.PeriodicFrequencyCapping;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PeriodicFrequencyCapping periodicFrequencyCapping = (PeriodicFrequencyCapping) obj;
        periodicFrequencyCapping.getClass();
        return new in.swiggy.android.tejas.commons.feature.home.model.pageconfig.floatywidget.PeriodicFrequencyCapping(periodicFrequencyCapping.getFrequency(), periodicFrequencyCapping.getDuration_days());
    }
}
