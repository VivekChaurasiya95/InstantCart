package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.presentation.food.v2.ApplicableFacets;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ApplicableFacetsEntity;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ApplicableFacets applicableFacets = (ApplicableFacets) obj;
        applicableFacets.getClass();
        if (Intrinsics.e(applicableFacets, new ApplicableFacets(null, null, 3, null)) || applicableFacets.getFacet_ids().isEmpty()) {
            return null;
        }
        return new ApplicableFacetsEntity(CollectionsKt.E0(applicableFacets.getFacet_ids()));
    }
}
