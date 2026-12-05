package in.swiggy.android.tejas.feature.listing.habitforming.transformers;

import com.swiggy.presentation.food.v2.AnimationInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        AnimationInfo animationInfo = (AnimationInfo) obj;
        animationInfo.getClass();
        if (Intrinsics.e(animationInfo, new AnimationInfo(null, null, null, null, 15, null))) {
            return null;
        }
        return new in.swiggy.android.tejas.commons.feature.listing.habitforming.models.AnimationInfo(animationInfo.getLottie(), animationInfo.getUnlocked_lottie());
    }
}
