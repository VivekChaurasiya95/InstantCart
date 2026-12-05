package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.model.transformers;

import androidx.work.impl.model.p;
import com.swiggy.presentation.dinersone.v1.RestaurantHighlights;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.RestaurantHighlightsType;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/model/transformers/RestaurantHighlightsTypeTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$RestaurantHighlightsType;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantHighlightsType;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$RestaurantHighlightsType;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RestaurantHighlightsType;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantHighlightsTypeTransformer implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public RestaurantHighlightsType transform(@NotNull RestaurantHighlights.RestaurantHighlightsType t) {
        t.getClass();
        if (Intrinsics.e(t, RestaurantHighlights.RestaurantHighlightsType.RESTAURANT_HIGHLIGHTS_TYPE_INVALID.INSTANCE)) {
            return RestaurantHighlightsType.RESTAURANT_HIGHLIGHTS_TYPE_INVALID;
        }
        if (Intrinsics.e(t, RestaurantHighlights.RestaurantHighlightsType.RESTAURANT_HIGHLIGHTS_TYPE_RESTAURANT.INSTANCE)) {
            return RestaurantHighlightsType.RESTAURANT_HIGHLIGHTS_TYPE_RESTAURANT;
        }
        if (Intrinsics.e(t, RestaurantHighlights.RestaurantHighlightsType.RESTAURANT_HIGHLIGHTS_TYPE_EVENT.INSTANCE)) {
            return RestaurantHighlightsType.RESTAURANT_HIGHLIGHTS_TYPE_EVENT;
        }
        if (t instanceof RestaurantHighlights.RestaurantHighlightsType.Unrecognized) {
            return RestaurantHighlightsType.RESTAURANT_HIGHLIGHTS_TYPE_INVALID;
        }
        p.j();
        return null;
    }
}
