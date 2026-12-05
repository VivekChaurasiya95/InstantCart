package in.swiggy.android.tejas.feature.home.transformers.staggeredgrid;

import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import in.swiggy.android.tejas.commons.feature.listing.grid.transformer.ProtoDimensionUtil;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dimensionTransformer;

    public b(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.dimensionTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final FavouriteItemStyle transform(ImageInfoLayoutCard.ItemStyle itemStyle) {
        itemStyle.getClass();
        if (Intrinsics.e(itemStyle, new ImageInfoLayoutCard.ItemStyle(null, null, null, 7, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.dimensionTransformer;
        Dimension width = itemStyle.getWidth();
        if (width == null) {
            width = new Dimension(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension = (in.swiggy.android.tejas.commons.listing.grid.model.Dimension) cVar.transform(width);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.dimensionTransformer;
        Dimension height = itemStyle.getHeight();
        if (height == null) {
            height = new Dimension(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension2 = (in.swiggy.android.tejas.commons.listing.grid.model.Dimension) cVar2.transform(height);
        if (dimension == null || dimension2 == null || !ProtoDimensionUtil.INSTANCE.validateDimensions(dimension, dimension2)) {
            return null;
        }
        return new FavouriteItemStyle(dimension, dimension2, LayoutAlignment.LAYOUT_ALIGNMENT_LEFT, false);
    }
}
