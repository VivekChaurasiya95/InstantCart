package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.presentation.food.v2.AddonCombination;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddOnIdentifier;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        AddonCombination addonCombination = (AddonCombination) obj;
        addonCombination.getClass();
        AddOnIdentifier addOnIdentifier = new AddOnIdentifier();
        addOnIdentifier.mGroupId = addonCombination.getGroup_id();
        addOnIdentifier.mAddOnId = addonCombination.getAddon_id();
        return addOnIdentifier;
    }
}
