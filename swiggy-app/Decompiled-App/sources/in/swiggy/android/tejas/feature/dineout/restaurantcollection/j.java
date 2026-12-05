package in.swiggy.android.tejas.feature.dineout.restaurantcollection;

import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.presentation.food.v2.Style;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j {

    @NotNull
    private final DimensionTransformer dimensionTransformer;

    public j(DimensionTransformer dimensionTransformer) {
        this.dimensionTransformer = dimensionTransformer;
    }

    public final DineoutRestaurantCollectionStyle a(Style style) {
        Dimension dimensionTransform;
        Dimension dimensionTransform2;
        if (style == null) {
            return null;
        }
        com.swiggy.gandalf.widgets.v2.Dimension width = style.getWidth();
        Dimension dimension = (width == null || (dimensionTransform2 = this.dimensionTransformer.transform(width)) == null || !in.swiggy.android.widget.list.label.di.a.j(dimensionTransform2)) ? null : dimensionTransform2;
        com.swiggy.gandalf.widgets.v2.Dimension height = style.getHeight();
        Dimension dimension2 = (height == null || (dimensionTransform = this.dimensionTransformer.transform(height)) == null || !in.swiggy.android.widget.list.label.di.a.j(dimensionTransform)) ? null : dimensionTransform;
        String background_color = style.getBackground_color();
        Layout.CornerRadius corner_radius = style.getCorner_radius();
        CornerRadius cornerRadius = corner_radius != null ? new CornerRadius(corner_radius.getTop_left(), corner_radius.getTop_right(), corner_radius.getBottom_left(), corner_radius.getBottom_right()) : null;
        Padding padding = style.getPadding();
        in.swiggy.android.tejas.commons.listing.grid.model.Padding padding2 = padding != null ? new in.swiggy.android.tejas.commons.listing.grid.model.Padding(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom()) : null;
        DineoutRestaurantCollectionStyle dineoutRestaurantCollectionStyle = new DineoutRestaurantCollectionStyle(dimension, dimension2, background_color, cornerRadius, padding2);
        if (dimension == null && dimension2 == null && StringsKt.T(background_color) && cornerRadius == null && padding2 == null) {
            return null;
        }
        return dineoutRestaurantCollectionStyle;
    }
}
