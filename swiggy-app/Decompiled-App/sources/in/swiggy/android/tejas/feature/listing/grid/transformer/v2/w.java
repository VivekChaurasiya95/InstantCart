package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.Layout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class w implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Layout.Ordering ordering = (Layout.Ordering) obj;
        ordering.getClass();
        return Intrinsics.e(ordering, Layout.Ordering.ORDERING_ROW_WISE.INSTANCE) ? GridItemOrdering.ROW_WISE : GridItemOrdering.COLUMN_WISE;
    }
}
