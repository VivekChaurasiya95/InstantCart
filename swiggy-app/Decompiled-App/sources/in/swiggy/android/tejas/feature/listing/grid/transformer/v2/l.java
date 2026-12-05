package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.GiftRevealWidget;
import in.swiggy.android.tejas.commons.listing.grid.model.GiftRevealCard;
import in.swiggy.android.tejas.commons.listing.grid.model.GiftRevealCardEntity;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class l implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c giftRevealTransformer;

    public l(m mVar) {
        this.giftRevealTransformer = mVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GiftRevealWidget giftRevealWidget = (GiftRevealWidget) obj;
        giftRevealWidget.getClass();
        GiftRevealCard giftRevealCard = (GiftRevealCard) this.giftRevealTransformer.transform(giftRevealWidget);
        if (giftRevealCard != null) {
            return new GiftRevealCardEntity(giftRevealCard);
        }
        return null;
    }
}
