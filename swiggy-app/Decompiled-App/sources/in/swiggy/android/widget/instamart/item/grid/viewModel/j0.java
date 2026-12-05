package in.swiggy.android.widget.instamart.item.grid.viewModel;

import com.swiggy.im.v1.ItemCollectionCard;
import in.swiggy.android.widget.instamart.item.component.YGTIViewTypes;

/* JADX INFO: loaded from: classes8.dex */
public final class j0 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ItemCollectionCard.ViewType viewType = (ItemCollectionCard.ViewType) obj;
        viewType.getClass();
        return viewType.equals(ItemCollectionCard.ViewType.VIEW_TYPE_YGTI_V5.INSTANCE) ? YGTIViewTypes.VIEW_TYPE_YGTI_V5 : YGTIViewTypes.VIEW_TYPE_YGTI_V3;
    }
}
