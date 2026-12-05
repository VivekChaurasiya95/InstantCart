package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.presentation.food.v2.VariantGroup;
import com.swiggy.presentation.food.v2.VariantVariation;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import java.util.ArrayList;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class v implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c variationTransformer;

    public v(x xVar) {
        this.variationTransformer = xVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        VariantGroup variantGroup = (VariantGroup) obj;
        variantGroup.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = variantGroup.getVariations().iterator();
        while (it.hasNext()) {
            Variation variation = (Variation) this.variationTransformer.transform((VariantVariation) it.next());
            if (variation != null) {
                arrayList.add(variation);
            }
        }
        in.swiggy.android.tejas.commons.oldapi.models.menu.VariantGroup variantGroup2 = new in.swiggy.android.tejas.commons.oldapi.models.menu.VariantGroup();
        variantGroup2.mId = variantGroup.getGroup_id();
        variantGroup2.mName = variantGroup.getName();
        variantGroup2.mVariations = arrayList;
        return variantGroup2;
    }
}
