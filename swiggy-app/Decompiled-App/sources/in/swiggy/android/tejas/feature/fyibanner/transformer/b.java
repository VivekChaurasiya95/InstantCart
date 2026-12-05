package in.swiggy.android.tejas.feature.fyibanner.transformer;

import com.swiggy.gandalf.widgets.v2.FreeDeliveryInfo;
import in.swiggy.android.tejas.commons.feature.listing.fyibanner.model.FreeDeliveryInfoData;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FreeDeliveryInfo freeDeliveryInfo = (FreeDeliveryInfo) obj;
        freeDeliveryInfo.getClass();
        return new FreeDeliveryInfoData(freeDeliveryInfo.getColor(), freeDeliveryInfo.getBgcolor(), freeDeliveryInfo.getText(), freeDeliveryInfo.getCount(), freeDeliveryInfo.getImage_id());
    }
}
