package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.SocialMarkerType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class f1 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SocialMarkerType socialMarkerType = (SocialMarkerType) obj;
        socialMarkerType.getClass();
        if (Intrinsics.e(socialMarkerType, SocialMarkerType.SOCIAL_MARKER_TYPE_BESTSELLER.INSTANCE)) {
            return in.swiggy.android.tejas.commons.oldapi.models.restaurant.SocialMarkerType.SOCIAL_MARKER_TYPE_BESTSELLER;
        }
        return Intrinsics.e(socialMarkerType, SocialMarkerType.SOCIAL_MARKER_TYPE_HIGH_PROTEIN.INSTANCE) ? in.swiggy.android.tejas.commons.oldapi.models.restaurant.SocialMarkerType.SOCIAL_MARKER_TYPE_HIGH_PROTEIN : in.swiggy.android.tejas.commons.oldapi.models.restaurant.SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID;
    }
}
