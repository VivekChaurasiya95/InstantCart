package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.presentation.food.v2.VariantPricing;
import com.swiggy.presentation.food.v2.VariantsV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.CombinationalPricingModel;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantGroup;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class y implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c combinationalPricingTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c variantGroupTransformer;

    public y(v vVar, e eVar) {
        this.variantGroupTransformer = vVar;
        this.combinationalPricingTransformer = eVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        VariantsV2 variantsV2 = (VariantsV2) obj;
        variantsV2.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = variantsV2.getVariant_groups().iterator();
        while (it.hasNext()) {
            VariantGroup variantGroup = (VariantGroup) this.variantGroupTransformer.transform((com.swiggy.presentation.food.v2.VariantGroup) it.next());
            if (variantGroup != null) {
                arrayList.add(variantGroup);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = variantsV2.getPricing_models().iterator();
        while (it2.hasNext()) {
            CombinationalPricingModel combinationalPricingModel = (CombinationalPricingModel) this.combinationalPricingTransformer.transform((VariantPricing) it2.next());
            if (combinationalPricingModel != null) {
                arrayList2.add(combinationalPricingModel);
            }
        }
        in.swiggy.android.tejas.commons.oldapi.models.menu.VariantsV2 variantsV3 = new in.swiggy.android.tejas.commons.oldapi.models.menu.VariantsV2();
        variantsV3.mVariantGroups = arrayList;
        variantsV3.mPricingList = arrayList2;
        return variantsV3;
    }
}
