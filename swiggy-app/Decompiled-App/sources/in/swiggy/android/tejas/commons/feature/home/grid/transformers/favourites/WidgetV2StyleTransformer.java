package in.swiggy.android.tejas.commons.feature.home.grid.transformers.favourites;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.Style;
import in.swiggy.android.tejas.commons.feature.listing.grid.transformer.ProtoDimensionUtil;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionTypeKt;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/grid/transformers/favourites/WidgetV2StyleTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/Style;", "Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "dimensionTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/Style;)Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", ComposeSessionReplayConstants.CSS.WIDTH, "", "isWidthValid", "(Lcom/swiggy/gandalf/widgets/v2/Dimension;)Z", ComposeSessionReplayConstants.CSS.HEIGHT, "isHeightValid", "dimension", "isInValidType", "Lcom/swiggy/presentation/food/v2/LayoutAlignment;", "remoteLayoutAlignment", "Lin/swiggy/android/tejas/commons/listing/grid/model/LayoutAlignment;", "validLayoutAlignment", "(Lcom/swiggy/presentation/food/v2/LayoutAlignment;)Lin/swiggy/android/tejas/commons/listing/grid/model/LayoutAlignment;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class WidgetV2StyleTransformer implements c {

    @NotNull
    private final c dimensionTransformer;

    public WidgetV2StyleTransformer(@NotNull c cVar) {
        cVar.getClass();
        this.dimensionTransformer = cVar;
    }

    public final boolean isHeightValid(@NotNull Dimension height) {
        height.getClass();
        return !isInValidType(height);
    }

    public final boolean isInValidType(@NotNull Dimension dimension) {
        dimension.getClass();
        return Intrinsics.e(DimensionTypeKt.getName(dimension.getType()), DimensionTypeKt.getName(Dimension.Type.TYPE_INVALID.INSTANCE)) || (dimension.getType() instanceof Dimension.Type.Unrecognized);
    }

    public final boolean isWidthValid(@NotNull Dimension width) {
        width.getClass();
        return !isInValidType(width);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public FavouriteItemStyle transform(@NotNull Style t) {
        t.getClass();
        if (Intrinsics.e(t, new Style(null, null, null, null, null, 31, null))) {
            return null;
        }
        c cVar = this.dimensionTransformer;
        Dimension width = t.getWidth();
        if (width == null) {
            width = new Dimension(null, b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension = (in.swiggy.android.tejas.commons.listing.grid.model.Dimension) cVar.transform(width);
        c cVar2 = this.dimensionTransformer;
        Dimension height = t.getHeight();
        if (height == null) {
            height = new Dimension(null, b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        in.swiggy.android.tejas.commons.listing.grid.model.Dimension dimension2 = (in.swiggy.android.tejas.commons.listing.grid.model.Dimension) cVar2.transform(height);
        if (dimension == null || dimension2 == null || !ProtoDimensionUtil.INSTANCE.validateDimensions(dimension, dimension2)) {
            return null;
        }
        return new FavouriteItemStyle(dimension, dimension2, LayoutAlignment.valueOf("LAYOUT_ALIGNMENT_LEFT"), false);
    }

    @NotNull
    public final LayoutAlignment validLayoutAlignment(@NotNull com.swiggy.presentation.food.v2.LayoutAlignment remoteLayoutAlignment) {
        remoteLayoutAlignment.getClass();
        return (Intrinsics.e(WidgetV2StyleTransformerKt.getName(remoteLayoutAlignment), WidgetV2StyleTransformerKt.getName(com.swiggy.presentation.food.v2.LayoutAlignment.LAYOUT_ALIGNMENT_INVALID.INSTANCE)) || (remoteLayoutAlignment instanceof com.swiggy.presentation.food.v2.LayoutAlignment.Unrecognized)) ? LayoutAlignment.valueOf(WidgetV2StyleTransformerKt.getName(com.swiggy.presentation.food.v2.LayoutAlignment.LAYOUT_ALIGNMENT_LEFT.INSTANCE)) : LayoutAlignment.valueOf(WidgetV2StyleTransformerKt.getName(remoteLayoutAlignment));
    }
}
