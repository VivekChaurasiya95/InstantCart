package in.swiggy.android.tejas.feature.listing.instamart.transformers;

import com.swiggy.gandalf.widgets.v2.SkuSlotInfo;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuSkuSlotInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SkuSlotInfo skuSlotInfo = (SkuSlotInfo) obj;
        skuSlotInfo.getClass();
        return new MartMenuSkuSlotInfo(skuSlotInfo.getIs_avail(), skuSlotInfo.getMessage());
    }
}
