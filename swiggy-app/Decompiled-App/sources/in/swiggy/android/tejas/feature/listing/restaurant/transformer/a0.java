package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.IconSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a0 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        IconSource iconSource = (IconSource) obj;
        iconSource.getClass();
        if (Intrinsics.e(iconSource, IconSource.ICON_SOURCE_INVALID.INSTANCE)) {
            return in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconSource.ICON_SOURCE_INVALID;
        }
        return Intrinsics.e(iconSource, IconSource.ICON_SOURCE_CLOUDINARY.INSTANCE) ? in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconSource.ICON_SOURCE_CLOUDINARY : in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconSource.ICON_SOURCE_INVALID;
    }
}
