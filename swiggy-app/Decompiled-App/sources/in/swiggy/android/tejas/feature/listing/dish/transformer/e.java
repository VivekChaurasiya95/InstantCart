package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.type.Money;
import com.swiggy.presentation.food.v2.AddonCombination;
import com.swiggy.presentation.food.v2.VariantIdentifier;
import com.swiggy.presentation.food.v2.VariantPricing;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddOnIdentifier;
import in.swiggy.android.tejas.commons.oldapi.models.menu.CombinationalPricingModel;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariationIdentifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c addOnIdentifierTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c moneyTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c variationIdentifierTransformer;

    public e(in.swiggy.android.tejas.commons.transformers.c cVar, a aVar, in.swiggy.android.tejas.generic.a aVar2) {
        cVar.getClass();
        this.variationIdentifierTransformer = cVar;
        this.addOnIdentifierTransformer = aVar;
        this.moneyTransformer = aVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        VariantPricing variantPricing = (VariantPricing) obj;
        variantPricing.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = variantPricing.getVariations().iterator();
        while (it.hasNext()) {
            VariationIdentifier variationIdentifier = (VariationIdentifier) this.variationIdentifierTransformer.transform((VariantIdentifier) it.next());
            if (variationIdentifier != null) {
                arrayList.add(variationIdentifier);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        List<AddonCombination> addon_combinations = variantPricing.getAddon_combinations();
        if (addon_combinations != null) {
            Iterator<T> it2 = addon_combinations.iterator();
            while (it2.hasNext()) {
                AddOnIdentifier addOnIdentifier = (AddOnIdentifier) this.addOnIdentifierTransformer.transform((AddonCombination) it2.next());
                if (addOnIdentifier != null) {
                    arrayList2.add(addOnIdentifier);
                }
            }
        }
        CombinationalPricingModel combinationalPricingModel = new CombinationalPricingModel();
        combinationalPricingModel.mVariationList = arrayList;
        combinationalPricingModel.mAddOnList = arrayList2;
        combinationalPricingModel.mPrice = variantPricing.getPrice();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.moneyTransformer;
        Money final_price = variantPricing.getFinal_price();
        if (final_price == null) {
            final_price = new Money(null, 0L, 0, null, 15, null);
        }
        in.swiggy.android.tejas.generic.datamodel.a aVar = (in.swiggy.android.tejas.generic.datamodel.a) cVar.transform(final_price);
        combinationalPricingModel.mFinalPrice = aVar != null ? aVar.a() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        return combinationalPricingModel;
    }
}
