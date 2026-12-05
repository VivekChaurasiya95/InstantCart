package in.swiggy.android.tejas.feature.home.grid.transformers.favourites;

import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.presentation.food.v2.Style;
import in.swiggy.android.tejas.commons.feature.listing.grid.transformer.ProtoDimensionUtil;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import in.swiggy.android.tejas.commons.transformers.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c dimensionTransformer;

    public a(c cVar) {
        cVar.getClass();
        this.dimensionTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final FavouriteItemStyle transform(Style style) {
        LayoutAlignment layoutAlignmentValueOf;
        boolean z;
        style.getClass();
        if (style.equals(new Style(null, null, null, false, null, null, null, null, 255, null))) {
            return null;
        }
        c cVar = this.dimensionTransformer;
        Dimension width = style.getWidth();
        if (width == null) {
            width = new Dimension(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension = (in.swiggy.android.tejas.commons.listing.grid.model.Dimension) cVar.transform(width);
        c cVar2 = this.dimensionTransformer;
        Dimension height = style.getHeight();
        if (height == null) {
            height = new Dimension(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension2 = (in.swiggy.android.tejas.commons.listing.grid.model.Dimension) cVar2.transform(height);
        com.swiggy.presentation.food.v2.LayoutAlignment layout_alignment = style.getLayout_alignment();
        layout_alignment.getClass();
        if (layout_alignment.getF26884a() == com.swiggy.presentation.food.v2.LayoutAlignment.LAYOUT_ALIGNMENT_INVALID.INSTANCE.f27105a || ((z = layout_alignment instanceof com.swiggy.presentation.food.v2.LayoutAlignment.Unrecognized))) {
            com.swiggy.presentation.food.v2.LayoutAlignment.LAYOUT_ALIGNMENT_LEFT.INSTANCE.getClass();
            layoutAlignmentValueOf = LayoutAlignment.valueOf("LAYOUT_ALIGNMENT_LEFT");
        } else {
            layoutAlignmentValueOf = LayoutAlignment.valueOf(z ? "UNRECOGNIZED" : layout_alignment.toString());
        }
        if (dimension == null || dimension2 == null || !ProtoDimensionUtil.INSTANCE.validateDimensions(dimension, dimension2)) {
            return null;
        }
        return new FavouriteItemStyle(dimension, dimension2, layoutAlignmentValueOf, style.getAdaptive());
    }
}
