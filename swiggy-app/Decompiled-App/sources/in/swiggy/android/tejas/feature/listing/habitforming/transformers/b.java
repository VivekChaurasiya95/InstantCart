package in.swiggy.android.tejas.feature.listing.habitforming.transformers;

import com.swiggy.presentation.food.v2.AnimationType;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        AnimationType animationType = (AnimationType) obj;
        animationType.getClass();
        int f27078a = animationType.getF27078a();
        if (f27078a != 0) {
            return f27078a != 1 ? in.swiggy.android.tejas.commons.feature.listing.habitforming.models.AnimationType.ANIMATION_INVALID : in.swiggy.android.tejas.commons.feature.listing.habitforming.models.AnimationType.ANIMATION_TYPE_MILESTONE_UNLOCKED;
        }
        return in.swiggy.android.tejas.commons.feature.listing.habitforming.models.AnimationType.ANIMATION_INVALID;
    }
}
