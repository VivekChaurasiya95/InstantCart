package in.swiggy.android.tejas.feature.scenes.grid.transformers;

import com.swiggy.gandalf.widgets.v2.ContentBox;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.feature.container.transformers.ContainerStyleTransformer;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.ContentBoxEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorderStyle;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.o;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c containerStyleTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c widgetBorderStyleTransformer;

    public a(in.swiggy.android.tejas.commons.transformers.c cVar, ContainerStyleTransformer containerStyleTransformer, o oVar) {
        cVar.getClass();
        this.textInfoTransformer = cVar;
        this.containerStyleTransformer = containerStyleTransformer;
        this.widgetBorderStyleTransformer = oVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ContentBox contentBox = (ContentBox) obj;
        contentBox.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.textInfoTransformer;
        TextInfo text = contentBox.getText();
        if (text == null) {
            text = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2 = (TextInfoV2) cVar.transform(text);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.textInfoTransformer;
        TextInfo subtext = contentBox.getSubtext();
        if (subtext == null) {
            subtext = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV3 = (TextInfoV2) cVar2.transform(subtext);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.textInfoTransformer;
        TextInfo tertiary_text = contentBox.getTertiary_text();
        if (tertiary_text == null) {
            tertiary_text = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV4 = (TextInfoV2) cVar3.transform(tertiary_text);
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.containerStyleTransformer;
        Layout.ContainerStyle container_style = contentBox.getContainer_style();
        if (container_style == null) {
            container_style = new Layout.ContainerStyle(null, null, null, null, null, null, null, 127, null);
        }
        ContainerStyle containerStyle = (ContainerStyle) cVar4.transform(container_style);
        in.swiggy.android.tejas.commons.transformers.c cVar5 = this.widgetBorderStyleTransformer;
        Layout.WidgetBorderStyle border_style = contentBox.getBorder_style();
        if (border_style == null) {
            border_style = new Layout.WidgetBorderStyle(null, null, null, null, null, 31, null);
        }
        return new ContentBoxEntity(textInfoV2, textInfoV3, textInfoV4, containerStyle, (WidgetBorderStyle) cVar5.transform(border_style));
    }
}
