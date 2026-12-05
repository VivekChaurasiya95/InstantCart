package in.swiggy.android.tejas.feature.listing.habitforming.transformers;

import com.swiggy.presentation.food.v2.MileStoneEligibilityCriteria;
import in.swiggy.android.tejas.commons.feature.listing.habitforming.models.CriteriaUnlockNextMilestone;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        MileStoneEligibilityCriteria mileStoneEligibilityCriteria = (MileStoneEligibilityCriteria) obj;
        mileStoneEligibilityCriteria.getClass();
        if (Intrinsics.e(mileStoneEligibilityCriteria, new MileStoneEligibilityCriteria(0L, null, 3, null))) {
            return null;
        }
        return new CriteriaUnlockNextMilestone(mileStoneEligibilityCriteria.getOrders_required());
    }
}
