package in.swiggy.android.tejas.feature.menu.header.transformer;

import com.swiggy.presentation.food.v2.CompactMenuHeader;
import in.swiggy.android.tejas.feature.menu.header.model.ViewType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CompactMenuHeader.ViewType viewType = (CompactMenuHeader.ViewType) obj;
        viewType.getClass();
        if (Intrinsics.e(viewType, CompactMenuHeader.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            return ViewType.VIEW_TYPE_INVALID;
        }
        return Intrinsics.e(viewType, CompactMenuHeader.ViewType.VIEW_TYPE_TOING.INSTANCE) ? ViewType.VIEW_TYPE_TOING : ViewType.VIEW_TYPE_INVALID;
    }
}
