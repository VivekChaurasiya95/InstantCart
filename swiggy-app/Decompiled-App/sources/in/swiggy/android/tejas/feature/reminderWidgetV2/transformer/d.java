package in.swiggy.android.tejas.feature.reminderWidgetV2.transformer;

import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Padding;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.FontTransformer;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final FontTransformer fontTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c paddingTransformer;

    public d(f fVar, FontTransformer fontTransformer) {
        this.paddingTransformer = fVar;
        this.fontTransformer = fontTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Header.HeaderStyle headerStyle = (Header.HeaderStyle) obj;
        headerStyle.getClass();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.paddingTransformer;
        Padding padding = headerStyle.getPadding();
        if (padding == null) {
            padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        return new in.swiggy.android.tejas.commons.reminderWidgetV2.models.d((PaddingInfo) cVar.transform(padding), headerStyle.getTitle_color(), this.fontTransformer.transform(headerStyle.getTitle_font_name()), headerStyle.getSubtitle_color(), this.fontTransformer.transform(headerStyle.getSubtitle_font_name()));
    }
}
