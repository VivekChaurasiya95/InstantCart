package in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer;

import com.swiggy.gandalf.widgets.v2.BottomBar;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarOverlay;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarOverlayStyle;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.OverlayType;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final DimensionTransformer dimensionTransformer;

    public b(DimensionTransformer dimensionTransformer) {
        this.dimensionTransformer = dimensionTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final BottomBarOverlay transform(BottomBar.Overlay overlay) {
        BottomBarOverlayStyle bottomBarOverlayStyle;
        overlay.getClass();
        if (Intrinsics.e(overlay, new BottomBar.Overlay(null, null, null, null, null, 31, null))) {
            return new BottomBarOverlay(null, null, null, null, 15, null);
        }
        ImageInfoLayoutCard.ItemStyle style = overlay.getStyle();
        if (style == null) {
            style = new ImageInfoLayoutCard.ItemStyle(null, null, null, 7, null);
        }
        if (style.equals(new ImageInfoLayoutCard.ItemStyle(null, null, null, 7, null))) {
            bottomBarOverlayStyle = null;
        } else {
            DimensionTransformer dimensionTransformer = this.dimensionTransformer;
            Dimension width = style.getWidth();
            if (width == null) {
                width = new Dimension(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
            }
            in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimensionTransform = dimensionTransformer.transform(width);
            DimensionTransformer dimensionTransformer2 = this.dimensionTransformer;
            Dimension height = style.getHeight();
            if (height == null) {
                height = new Dimension(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
            }
            bottomBarOverlayStyle = new BottomBarOverlayStyle(dimensionTransform, dimensionTransformer2.transform(height));
        }
        BottomBar.Overlay.OverlayType overlay_type = overlay.getOverlay_type();
        overlay_type.getClass();
        OverlayType overlayType = Intrinsics.e(overlay_type, BottomBar.Overlay.OverlayType.OVERLAY_TYPE_BADGE.INSTANCE) ? OverlayType.OVERLAY_TYPE_BADGE : OverlayType.NONE;
        String background_color = overlay.getBackground_color();
        if (background_color.length() <= 0) {
            background_color = null;
        }
        String text_color = overlay.getText_color();
        return new BottomBarOverlay(overlayType, bottomBarOverlayStyle, background_color, text_color.length() > 0 ? text_color : null);
    }
}
