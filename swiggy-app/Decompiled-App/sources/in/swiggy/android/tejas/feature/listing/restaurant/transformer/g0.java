package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.OfferIcon;
import com.swiggy.presentation.food.v2.OfferPresentationInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c offerIconTransformer;

    public g0(f0 f0Var) {
        this.offerIconTransformer = f0Var;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        OfferPresentationInfo offerPresentationInfo = (OfferPresentationInfo) obj;
        offerPresentationInfo.getClass();
        if (offerPresentationInfo.equals(new OfferPresentationInfo(null, null, null, 7, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.transformers.c cVar = this.offerIconTransformer;
        OfferIcon icon = offerPresentationInfo.getIcon();
        if (icon == null) {
            icon = new OfferIcon(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.OfferIcon offerIcon = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.OfferIcon) cVar.transform(icon);
        if (offerIcon != null) {
            return new in.swiggy.android.tejas.commons.oldapi.models.restaurant.OfferPresentationInfo(offerIcon, offerPresentationInfo.getShort_description());
        }
        return null;
    }
}
