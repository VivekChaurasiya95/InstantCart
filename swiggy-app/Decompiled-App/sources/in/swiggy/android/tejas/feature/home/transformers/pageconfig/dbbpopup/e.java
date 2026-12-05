package in.swiggy.android.tejas.feature.home.transformers.pageconfig.dbbpopup;

import com.swiggy.gandalf.widgets.v2.CPPopupWidget;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CPPopupWidget.BLInfo bLInfo = (CPPopupWidget.BLInfo) obj;
        bLInfo.getClass();
        return new in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.c(bLInfo.getBl_id(), bLInfo.getIcon_id());
    }
}
