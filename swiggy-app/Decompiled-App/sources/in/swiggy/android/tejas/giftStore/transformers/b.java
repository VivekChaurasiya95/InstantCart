package in.swiggy.android.tejas.giftStore.transformers;

import com.swiggy.presentation.food.v2.ViewType;
import in.swiggy.android.tejas.giftStore.ProductCardViewType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ViewType viewType = (ViewType) obj;
        viewType.getClass();
        if (Intrinsics.e(viewType, ViewType.VIEW_TYPE_LARGE.INSTANCE)) {
            return ProductCardViewType.VIEW_TYPE_LARGE;
        }
        return Intrinsics.e(viewType, ViewType.VIEW_TYPE_SMALL.INSTANCE) ? ProductCardViewType.VIEW_TYPE_SMALL : ProductCardViewType.VIEW_TYPE_INVALID;
    }
}
