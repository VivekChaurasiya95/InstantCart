package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.presentation.food.v2.VariantIdentifier;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariationIdentifier;

/* JADX INFO: loaded from: classes7.dex */
public final class z implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        VariantIdentifier variantIdentifier = (VariantIdentifier) obj;
        variantIdentifier.getClass();
        VariationIdentifier variationIdentifier = new VariationIdentifier();
        variationIdentifier.d(variantIdentifier.getGroup_id());
        variationIdentifier.e(variantIdentifier.getVariation_id());
        return variationIdentifier;
    }
}
