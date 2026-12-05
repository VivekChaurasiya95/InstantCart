package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.GradientStyle;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionTypeKt;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class s implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c fontTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.gradient.a gradientStyleTransformer;

    public s(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.gradient.a aVar) {
        cVar.getClass();
        this.fontTransformer = cVar;
        this.gradientStyleTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final HeaderStyling transform(Header.HeaderStyle headerStyle) {
        ItemStyle itemStyle;
        headerStyle.getClass();
        if (headerStyle.equals(new Header.HeaderStyle(null, 0, 0, null, null, null, 0, null, false, null, null, null, null, null, 16383, null))) {
            return null;
        }
        LabelFont labelFont = (LabelFont) this.fontTransformer.transform(headerStyle.getTitle_font_name());
        ImageInfoLayoutCard.ItemStyle image_style = headerStyle.getImage_style();
        if (image_style != null) {
            Dimension width = image_style.getWidth();
            if (width == null) {
                width = new Dimension(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
            }
            Dimension height = image_style.getHeight();
            if (height == null) {
                height = new Dimension(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
            }
            itemStyle = new ItemStyle(new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(DimensionType.valueOf(DimensionTypeKt.getName(width.getType())), width.getValue_(), DimensionReference.valueOf(DimensionTypeKt.getName(width.getReference()))), new in.swiggy.android.tejas.commons.listing.grid.model.Dimension(DimensionType.valueOf(DimensionTypeKt.getName(height.getType())), height.getValue_(), DimensionReference.valueOf(DimensionTypeKt.getName(height.getReference()))), null, null, null, null, 60, null);
        } else {
            itemStyle = null;
        }
        LabelFont labelFont2 = (LabelFont) this.fontTransformer.transform(headerStyle.getSubtitle_font_name());
        Padding padding = headerStyle.getPadding();
        float bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float left = padding != null ? padding.getLeft() : 0.0f;
        Padding padding2 = headerStyle.getPadding();
        float top = padding2 != null ? padding2.getTop() : 0.0f;
        Padding padding3 = headerStyle.getPadding();
        float right = padding3 != null ? padding3.getRight() : 0.0f;
        Padding padding4 = headerStyle.getPadding();
        if (padding4 != null) {
            bottom = padding4.getBottom();
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Padding padding5 = new in.swiggy.android.tejas.commons.listing.grid.model.Padding(left, top, right, bottom);
        Integer numValueOf = Integer.valueOf(headerStyle.getSubtitle_size());
        String title_color = headerStyle.getTitle_color();
        String subtitle_color = headerStyle.getSubtitle_color();
        boolean show_separator = headerStyle.getShow_separator();
        Integer numValueOf2 = Integer.valueOf(headerStyle.getSubtitle_top_padding());
        in.swiggy.android.tejas.commons.gradient.a aVar = this.gradientStyleTransformer;
        GradientStyle gradient_style = headerStyle.getGradient_style();
        if (gradient_style == null) {
            gradient_style = new GradientStyle(null, 0, null, 0, 0, null, 63, null);
        }
        aVar.getClass();
        return new HeaderStyling(padding5, numValueOf, title_color, subtitle_color, labelFont, labelFont2, show_separator, numValueOf2, itemStyle, null, null, in.swiggy.android.tejas.commons.gradient.a.a(gradient_style), 1536, null);
    }
}
