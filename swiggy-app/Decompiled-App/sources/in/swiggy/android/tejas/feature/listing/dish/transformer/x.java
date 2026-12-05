package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.presentation.food.v2.DishAttribute;
import com.swiggy.presentation.food.v2.VariantIdentifier;
import com.swiggy.presentation.food.v2.VariantVariation;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuAttributes;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariationIdentifier;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SocialMarkerType;
import in.swiggy.android.tejas.feature.listing.restaurant.transformer.f1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class x implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuAttributeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c socialMarkerTypeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c variationIdentifierTransformer;

    public x(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, f1 f1Var) {
        cVar.getClass();
        cVar2.getClass();
        this.menuAttributeTransformer = cVar;
        this.variationIdentifierTransformer = cVar2;
        this.socialMarkerTypeTransformer = f1Var;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        VariantVariation variantVariation = (VariantVariation) obj;
        variantVariation.getClass();
        Variation variation = new Variation();
        variation.mName = variantVariation.getName();
        variation.mPrice = variantVariation.getPrice();
        variation.mIsDefault = variantVariation.getDefault() == 1;
        variation.mId = variantVariation.getId();
        variation.j(variantVariation.getIs_veg() == 1);
        variation.mIsInStock = variantVariation.getIn_stock() == 1;
        variation.mIsEnabled = variantVariation.getIs_enabled() == 1;
        variation.k(variantVariation.getIs_selected() == 1);
        in.swiggy.android.tejas.commons.transformers.c cVar = this.menuAttributeTransformer;
        DishAttribute item_attribute = variantVariation.getItem_attribute();
        if (item_attribute == null) {
            item_attribute = new DishAttribute(null, null, null, null, null, null, null, null, false, 0, null, null, 4095, null);
        }
        variation.i((MenuAttributes) cVar.transform(item_attribute));
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.variationIdentifierTransformer;
        VariantIdentifier dependant_variation = variantVariation.getDependant_variation();
        if (dependant_variation == null) {
            dependant_variation = new VariantIdentifier(null, null, null, 7, null);
        }
        variation.mDependentVariation = (VariationIdentifier) cVar2.transform(dependant_variation);
        variation.l(variantVariation.getIs_pre_selected() == 1);
        variation.m(variantVariation.getSocial_marker_text());
        SocialMarkerType socialMarkerType = (SocialMarkerType) this.socialMarkerTypeTransformer.transform(variantVariation.getSocial_marker_type());
        if (socialMarkerType == null) {
            socialMarkerType = SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID;
        }
        variation.n(socialMarkerType);
        return variation;
    }
}
