package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.OfferIcon;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconSource;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c iconSourceTransformer;

    public f0(a0 a0Var) {
        this.iconSourceTransformer = a0Var;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        OfferIcon offerIcon = (OfferIcon) obj;
        offerIcon.getClass();
        IconSource iconSource = (IconSource) this.iconSourceTransformer.transform(offerIcon.getSource());
        if (iconSource != null) {
            return new in.swiggy.android.tejas.commons.oldapi.models.restaurant.OfferIcon(iconSource, offerIcon.getRelative_url());
        }
        return null;
    }
}
