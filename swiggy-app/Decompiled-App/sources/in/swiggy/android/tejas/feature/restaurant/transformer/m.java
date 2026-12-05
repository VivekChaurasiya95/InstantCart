package in.swiggy.android.tejas.feature.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.SavingsBreakupItem;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class m implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SavingsBreakupItem savingsBreakupItem = (SavingsBreakupItem) obj;
        savingsBreakupItem.getClass();
        if (Intrinsics.e(savingsBreakupItem, new SavingsBreakupItem(null, null, null, null, null, 31, null))) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.restaurant.model.r(savingsBreakupItem.getTitle(), savingsBreakupItem.getSubtitle(), savingsBreakupItem.getTitle_color(), savingsBreakupItem.getSubtitle_color());
    }
}
