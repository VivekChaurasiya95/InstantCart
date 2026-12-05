package in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie;

import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import in.swiggy.android.tejas.commons.feature.listing.grid.transformer.ProtoDimensionUtil;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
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
    public final Object transform(Object obj) {
        LotteInfoLayoutCard.ItemStyle itemStyle = (LotteInfoLayoutCard.ItemStyle) obj;
        itemStyle.getClass();
        if (Intrinsics.e(itemStyle, new LotteInfoLayoutCard.ItemStyle(null, null, null, 7, null))) {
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
        if (dimension == null || dimension2 == null) {
            return null;
        }
        ProtoDimensionUtil protoDimensionUtil = ProtoDimensionUtil.INSTANCE;
        if (protoDimensionUtil.isTypeInvalid(dimension, dimension) || protoDimensionUtil.isRelativeInvalid(dimension, dimension) || protoDimensionUtil.isRelativeLoop(dimension, dimension)) {
            return null;
        }
        return new ItemStyle(dimension, dimension2, null, null, null, null, 60, null);
    }
}
