package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.CategoryOrderValueConstraints;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.CartOrderabilityNudgeBanner;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class n implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CategoryOrderValueConstraints categoryOrderValueConstraints = (CategoryOrderValueConstraints) obj;
        categoryOrderValueConstraints.getClass();
        if (Intrinsics.e(categoryOrderValueConstraints, new CategoryOrderValueConstraints(null, 0L, null, null, null, 31, null))) {
            return null;
        }
        return new CartOrderabilityNudgeBanner(Long.valueOf(categoryOrderValueConstraints.getMin_order_value()), categoryOrderValueConstraints.getMin_order_icon(), categoryOrderValueConstraints.getMin_order_value_message(), categoryOrderValueConstraints.getMin_order_value_crouton_message());
    }
}
