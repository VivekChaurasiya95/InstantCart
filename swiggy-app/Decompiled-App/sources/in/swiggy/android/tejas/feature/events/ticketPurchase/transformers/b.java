package in.swiggy.android.tejas.feature.events.ticketPurchase.transformers;

import com.swiggy.gandalf.widgets.v2.OfferCoupon;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTransformer;

    public b(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.textInfoTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        OfferCoupon offerCoupon = (OfferCoupon) obj;
        offerCoupon.getClass();
        if (offerCoupon.equals(new OfferCoupon(null, null, null, null, null, 31, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.textInfoTransformer;
        TextInfo code = offerCoupon.getCode();
        if (code == null) {
            code = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        return new in.swiggy.android.tejas.feature.events.ticketPurchase.model.d((TextInfoV2) cVar.transform(code), offerCoupon.getBackground_color(), offerCoupon.getLogo(), offerCoupon.getDescription());
    }
}
