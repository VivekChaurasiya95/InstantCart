package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.presentation.food.v2.AddonChoice;
import com.swiggy.presentation.food.v2.AddonGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c addonTransformer;

    public b(c cVar) {
        this.addonTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        AddonGroup addonGroup = (AddonGroup) obj;
        addonGroup.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = addonGroup.getChoices().iterator();
        while (it.hasNext()) {
            Addon addon = (Addon) this.addonTransformer.transform((AddonChoice) it.next());
            if (addon != null) {
                arrayList.add(addon);
            }
        }
        in.swiggy.android.tejas.commons.oldapi.models.menu.AddonGroup addonGroup2 = new in.swiggy.android.tejas.commons.oldapi.models.menu.AddonGroup();
        addonGroup2.mId = addonGroup.getGroup_id();
        addonGroup2.mName = addonGroup.getGroup_name();
        addonGroup2.mMaxAddons = addonGroup.getMax_addons();
        addonGroup2.mMinAddons = addonGroup.getMin_addons();
        addonGroup2.mMaxFreeAddons = addonGroup.getMax_free_addons();
        addonGroup2.mChoices = arrayList;
        addonGroup2.availabilityMessage = addonGroup.getAvailability_message();
        return addonGroup2;
    }
}
