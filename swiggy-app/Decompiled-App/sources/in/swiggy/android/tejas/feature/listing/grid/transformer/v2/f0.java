package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.BorderStyle;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import in.swiggy.android.tejas.commons.events.grid.model.BorderStyleV2;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.OverlayIcon;
import in.swiggy.android.tejas.commons.listing.grid.model.OverlayIconPosition;
import in.swiggy.android.tejas.commons.listing.grid.model.OverlayIconStyle;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final DimensionTransformer dimensionTransformer;

    public f0(in.swiggy.android.tejas.commons.transformers.c cVar, DimensionTransformer dimensionTransformer) {
        cVar.getClass();
        this.ctaTransformer = cVar;
        this.dimensionTransformer = dimensionTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final OverlayIcon transform(ImageInfoLayoutCard.OverlayIcon overlayIcon) {
        OverlayIconPosition overlayIconPosition;
        Dimension height;
        Dimension width;
        overlayIcon.getClass();
        if (Intrinsics.e(overlayIcon, new ImageInfoLayoutCard.OverlayIcon(null, null, null, null, null, null, null, 127, null))) {
            return null;
        }
        ImageInfoLayoutCard.OverlayIcon.Position position = overlayIcon.getPosition();
        if (Intrinsics.e(position, ImageInfoLayoutCard.OverlayIcon.Position.POSITION_TOP_LEFT.INSTANCE)) {
            overlayIconPosition = OverlayIconPosition.POSITION_TOP_LEFT;
        } else if (Intrinsics.e(position, ImageInfoLayoutCard.OverlayIcon.Position.POSITION_TOP_RIGHT.INSTANCE)) {
            overlayIconPosition = OverlayIconPosition.POSITION_TOP_RIGHT;
        } else if (Intrinsics.e(position, ImageInfoLayoutCard.OverlayIcon.Position.POSITION_BOTTOM_LEFT.INSTANCE)) {
            overlayIconPosition = OverlayIconPosition.POSITION_BOTTOM_LEFT;
        } else {
            overlayIconPosition = Intrinsics.e(position, ImageInfoLayoutCard.OverlayIcon.Position.POSITION_BOTTOM_RIGHT.INSTANCE) ? OverlayIconPosition.POSITION_BOTTOM_RIGHT : OverlayIconPosition.POSITION_INVALID;
        }
        OverlayIconPosition overlayIconPosition2 = overlayIconPosition;
        String image_id = overlayIcon.getImage_id();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
        Cta action = overlayIcon.getAction();
        if (action == null) {
            action = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta = (CTA) cVar.transform(action);
        ImageInfoLayoutCard.ItemStyle style = overlayIcon.getStyle();
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimensionTransform = (style == null || (width = style.getWidth()) == null) ? null : this.dimensionTransformer.transform(width);
        ImageInfoLayoutCard.ItemStyle style2 = overlayIcon.getStyle();
        OverlayIconStyle overlayIconStyle = new OverlayIconStyle(dimensionTransform, (style2 == null || (height = style2.getHeight()) == null) ? null : this.dimensionTransformer.transform(height));
        BorderStyle border_style = overlayIcon.getBorder_style();
        String color = border_style != null ? border_style.getColor() : null;
        if (color == null) {
            color = "";
        }
        BorderStyle border_style2 = overlayIcon.getBorder_style();
        float blur_value = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float height2 = border_style2 != null ? border_style2.getHeight() : 0.0f;
        BorderStyle border_style3 = overlayIcon.getBorder_style();
        float opacity = border_style3 != null ? border_style3.getOpacity() : 0.0f;
        BorderStyle border_style4 = overlayIcon.getBorder_style();
        if (border_style4 != null) {
            blur_value = border_style4.getBlur_value();
        }
        return new OverlayIcon(image_id, cta, overlayIconPosition2, overlayIconStyle, new BorderStyleV2(color, height2, blur_value, opacity));
    }
}
