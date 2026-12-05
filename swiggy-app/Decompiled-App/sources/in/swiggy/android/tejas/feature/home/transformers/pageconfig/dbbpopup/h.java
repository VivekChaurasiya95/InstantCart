package in.swiggy.android.tejas.feature.home.transformers.pageconfig.dbbpopup;

import com.swiggy.gandalf.widgets.v2.CPPopupWidget;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CPPopupWidget.CPPopupFrequencyCapping cPPopupFrequencyCapping = (CPPopupWidget.CPPopupFrequencyCapping) obj;
        cPPopupFrequencyCapping.getClass();
        return new in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.e(cPPopupFrequencyCapping.getFrequency(), cPPopupFrequencyCapping.getDuration_days());
    }
}
