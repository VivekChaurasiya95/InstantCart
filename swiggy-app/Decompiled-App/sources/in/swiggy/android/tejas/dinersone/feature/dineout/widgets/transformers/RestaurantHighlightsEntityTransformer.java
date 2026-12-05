package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.gandalf.widgets.v2.ScrollAnchor;
import com.swiggy.presentation.dinersone.v1.RestaurantHighlights;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.RestaurantHighlightsData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.RestaurantHighlightsEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollAnchorData;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.ScrollAnchorTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B%\b\u0007\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/RestaurantHighlightsEntityTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantHighlightsEntity;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantHighlightsData;", "restaurantHighlightsTransformer", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/ScrollAnchorTransformer;", "scrollAnchorTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/ScrollAnchorTransformer;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantHighlightsEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/ScrollAnchorTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantHighlightsEntityTransformer implements c {

    @NotNull
    private final c restaurantHighlightsTransformer;

    @NotNull
    private final ScrollAnchorTransformer scrollAnchorTransformer;

    public RestaurantHighlightsEntityTransformer(@NotNull c cVar, @NotNull ScrollAnchorTransformer scrollAnchorTransformer) {
        cVar.getClass();
        scrollAnchorTransformer.getClass();
        this.restaurantHighlightsTransformer = cVar;
        this.scrollAnchorTransformer = scrollAnchorTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public RestaurantHighlightsEntity transform(@NotNull RestaurantHighlights t) {
        t.getClass();
        ScrollAnchorTransformer scrollAnchorTransformer = this.scrollAnchorTransformer;
        ScrollAnchor scroll_anchor = t.getScroll_anchor();
        if (scroll_anchor == null) {
            scroll_anchor = new ScrollAnchor(null, null, false, 0, null, null, 63, null);
        }
        ScrollAnchorData scrollAnchorDataTransform = scrollAnchorTransformer.transform(scroll_anchor);
        RestaurantHighlightsData restaurantHighlightsData = (RestaurantHighlightsData) this.restaurantHighlightsTransformer.transform(t);
        if (restaurantHighlightsData != null) {
            return new RestaurantHighlightsEntity(restaurantHighlightsData, scrollAnchorDataTransform.getScrollAnchorId());
        }
        return null;
    }
}
