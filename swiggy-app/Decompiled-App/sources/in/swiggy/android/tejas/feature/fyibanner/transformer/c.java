package in.swiggy.android.tejas.feature.fyibanner.transformer;

import com.swiggy.gandalf.widgets.v2.FYIBanner;
import in.swiggy.android.tejas.commons.feature.fyibanner.model.TextLine;
import in.swiggy.android.tejas.commons.feature.fyibanner.model.TextStyle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textStyleTransformer;

    public c(d dVar) {
        this.textStyleTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FYIBanner.RenderableInfo renderableInfo = (FYIBanner.RenderableInfo) obj;
        renderableInfo.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.textStyleTransformer;
        FYIBanner.TextStyle text_style = renderableInfo.getText_style();
        if (text_style == null) {
            text_style = new FYIBanner.TextStyle(null, null, 3, null);
        }
        TextStyle textStyle = (TextStyle) cVar.transform(text_style);
        if (textStyle != null) {
            return new TextLine(renderableInfo.getText(), textStyle);
        }
        return null;
    }
}
