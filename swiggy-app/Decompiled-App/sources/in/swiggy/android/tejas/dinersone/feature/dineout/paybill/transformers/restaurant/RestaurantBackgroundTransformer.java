package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.restaurant;

import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.presentation.dinersone.v1.RestaurantInfo;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.info.RestaurantInfoBackground;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/restaurant/RestaurantBackgroundTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantInfo$Background;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/info/RestaurantInfoBackground;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/DimensionTransformer;", "dimensionTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/DimensionTransformer;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/RestaurantInfo$Background;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/info/RestaurantInfoBackground;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/DimensionTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantBackgroundTransformer implements c {

    @NotNull
    private final DimensionTransformer dimensionTransformer;

    public RestaurantBackgroundTransformer(@NotNull DimensionTransformer dimensionTransformer) {
        dimensionTransformer.getClass();
        this.dimensionTransformer = dimensionTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public RestaurantInfoBackground transform(@NotNull RestaurantInfo.Background t) {
        t.getClass();
        DimensionTransformer dimensionTransformer = this.dimensionTransformer;
        Dimension height = t.getHeight();
        if (height == null) {
            height = new Dimension(null, b.DEFAULT_ASPECT_RATIO, null, null, 15, null);
        }
        return new RestaurantInfoBackground(t.getImage(), t.getColor(), dimensionTransformer.transform(height));
    }
}
