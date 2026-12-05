package in.swiggy.android.tejas.feature.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.VisibilityType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class t implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        VisibilityType visibilityType = (VisibilityType) obj;
        visibilityType.getClass();
        if (Intrinsics.e(visibilityType, VisibilityType.VISIBILITY_TYPE_INVALID.INSTANCE)) {
            return in.swiggy.android.tejas.feature.restaurant.model.VisibilityType.VISIBILITY_TYPE_INVALID;
        }
        if (Intrinsics.e(visibilityType, VisibilityType.VISIBILITY_TYPE_INLINE.INSTANCE)) {
            return in.swiggy.android.tejas.feature.restaurant.model.VisibilityType.VISIBILITY_TYPE_INLINE;
        }
        if (Intrinsics.e(visibilityType, VisibilityType.VISIBILITY_TYPE_ALL_HALF_CARD.INSTANCE)) {
            return in.swiggy.android.tejas.feature.restaurant.model.VisibilityType.VISIBILITY_TYPE_ALL_HALF_CARD;
        }
        if (Intrinsics.e(visibilityType, VisibilityType.VISIBILITY_TYPE_INLINE_AND_ALL_HALF_CARD.INSTANCE)) {
            return in.swiggy.android.tejas.feature.restaurant.model.VisibilityType.VISIBILITY_TYPE_INLINE_AND_ALL_HALF_CARD;
        }
        if (visibilityType instanceof VisibilityType.Unrecognized) {
            return in.swiggy.android.tejas.feature.restaurant.model.VisibilityType.VISIBILITY_TYPE_INVALID;
        }
        androidx.work.impl.model.p.j();
        return null;
    }
}
