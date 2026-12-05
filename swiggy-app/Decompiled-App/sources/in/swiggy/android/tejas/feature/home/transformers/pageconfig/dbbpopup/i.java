package in.swiggy.android.tejas.feature.home.transformers.pageconfig.dbbpopup;

import com.swiggy.gandalf.widgets.v2.CPPopupWidget;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textStyleTransformer;

    public i(j jVar) {
        this.textStyleTransformer = jVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CPPopupWidget.RenderableInfo renderableInfo = (CPPopupWidget.RenderableInfo) obj;
        renderableInfo.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.textStyleTransformer;
        CPPopupWidget.TextStyle text_style = renderableInfo.getText_style();
        if (text_style == null) {
            text_style = new CPPopupWidget.TextStyle(null, null, 3, null);
        }
        in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.h hVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.h) cVar.transform(text_style);
        if (hVar != null) {
            return new in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g(renderableInfo.getText(), hVar);
        }
        return null;
    }
}
