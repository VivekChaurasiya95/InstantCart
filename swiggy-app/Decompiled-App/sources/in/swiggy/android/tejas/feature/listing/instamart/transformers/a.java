package in.swiggy.android.tejas.feature.listing.instamart.transformers;

import com.swiggy.gandalf.widgets.v2.CartAllowedQuantity;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuCartAllowedQuantity;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CartAllowedQuantity cartAllowedQuantity = (CartAllowedQuantity) obj;
        cartAllowedQuantity.getClass();
        return new MartMenuCartAllowedQuantity(cartAllowedQuantity.getTotal(), cartAllowedQuantity.getMessage());
    }
}
