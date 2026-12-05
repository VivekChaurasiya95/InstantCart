package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.presentation.food.v2.ExcludeVariantGroup;
import com.swiggy.presentation.food.v2.ExcludeVariantGroupList;
import com.swiggy.presentation.food.v2.Variant;
import in.swiggy.android.tejas.commons.oldapi.models.menu.GroupVariation;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variants;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class w implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c excludeVariantGroupTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c variantGroupTransformer;

    public w(v vVar, in.swiggy.android.tejas.feature.listing.analytics.transformer.a aVar) {
        this.variantGroupTransformer = vVar;
        this.excludeVariantGroupTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Variant variant = (Variant) obj;
        variant.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = variant.getVariant_groups().iterator();
        while (it.hasNext()) {
            VariantGroup variantGroup = (VariantGroup) this.variantGroupTransformer.transform((com.swiggy.presentation.food.v2.VariantGroup) it.next());
            if (variantGroup != null) {
                arrayList.add(variantGroup);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (ExcludeVariantGroupList excludeVariantGroupList : variant.getExclude_list()) {
            ArrayList arrayList3 = new ArrayList();
            Iterator<T> it2 = excludeVariantGroupList.getExclude_group().iterator();
            while (it2.hasNext()) {
                GroupVariation groupVariation = (GroupVariation) this.excludeVariantGroupTransformer.transform((ExcludeVariantGroup) it2.next());
                if (groupVariation != null) {
                    arrayList3.add(groupVariation);
                }
            }
            if (!arrayList3.isEmpty()) {
                arrayList2.add(arrayList3);
            }
        }
        Variants variants = new Variants();
        variants.mExclusions = arrayList2;
        variants.mVariantGroups = arrayList;
        return variants;
    }
}
