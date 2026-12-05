package in.swiggy.android.tejas.feature.menu.health.transformer;

import com.swiggy.presentation.food.v2.ItemInfoTag;
import in.swiggy.android.tejas.commons.feature.menu.health.model.Info;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ItemInfoTag itemInfoTag = (ItemInfoTag) obj;
        itemInfoTag.getClass();
        if (Intrinsics.e(itemInfoTag, new ItemInfoTag(null, null, null, 7, null))) {
            return null;
        }
        return new Info(itemInfoTag.getTitle(), itemInfoTag.getSubtitle());
    }
}
