package in.swiggy.android.tejas.feature.home.transformers;

import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {
    public static FrequencyCapping a(com.swiggy.gandalf.widgets.v2.FrequencyCapping frequencyCapping) {
        frequencyCapping.getClass();
        if (!frequencyCapping.getCapping_enabled() || frequencyCapping.getCapping_mode().length() == 0) {
            return null;
        }
        return new FrequencyCapping(frequencyCapping.getCapping_enabled(), frequencyCapping.getCapping_mode());
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((com.swiggy.gandalf.widgets.v2.FrequencyCapping) obj);
    }
}
