package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.presentation.food.v2.AddonCombination;
import com.swiggy.presentation.food.v2.DishCustomisation;
import com.swiggy.presentation.food.v2.VariantCombination;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddonVariantCombination;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DishCustomisation dishCustomisation = (DishCustomisation) obj;
        dishCustomisation.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (AddonCombination addonCombination : dishCustomisation.getAddons()) {
            arrayList.add(new AddonVariantCombination(addonCombination.getGroup_id(), addonCombination.getAddon_id(), addonCombination.getIs_available()));
        }
        for (VariantCombination variantCombination : dishCustomisation.getVariants()) {
            arrayList2.add(new AddonVariantCombination(variantCombination.getGroup_id(), variantCombination.getVariant_id(), variantCombination.getIs_available()));
        }
        return new in.swiggy.android.tejas.commons.oldapi.models.menu.DishCustomisation(arrayList2, arrayList, dishCustomisation.getIs_available(), dishCustomisation.getVeg_classifier(), dishCustomisation.getTotal_price_in_paise(), Integer.valueOf(dishCustomisation.getQuantity()));
    }
}
