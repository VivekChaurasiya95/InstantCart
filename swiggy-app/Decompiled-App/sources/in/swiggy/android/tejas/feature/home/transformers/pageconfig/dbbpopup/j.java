package in.swiggy.android.tejas.feature.home.transformers.pageconfig.dbbpopup;

import com.swiggy.gandalf.widgets.v2.CPPopupWidget;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CPPopupWidget.TextStyle textStyle = (CPPopupWidget.TextStyle) obj;
        textStyle.getClass();
        return new in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.h(textStyle.getText_color());
    }
}
