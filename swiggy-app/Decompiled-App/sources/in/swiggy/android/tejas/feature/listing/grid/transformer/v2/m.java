package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.GiftRevealWidget;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.grid.model.GiftRevealCard;
import in.swiggy.android.tejas.commons.listing.grid.model.Offer;
import in.swiggy.android.tejas.commons.listing.grid.model.Timer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class m implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c accessibilityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c offerTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c timerTransformer;

    public m(in.swiggy.android.tejas.commons.transformers.c cVar, d0 d0Var, l0 l0Var, in.swiggy.android.tejas.feature.home.transformers.config.splash.a aVar) {
        cVar.getClass();
        this.accessibilityTransformer = cVar;
        this.offerTransformer = d0Var;
        this.timerTransformer = l0Var;
        this.ctaInfoTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        GiftRevealWidget giftRevealWidget = (GiftRevealWidget) obj;
        giftRevealWidget.getClass();
        String widget_id = giftRevealWidget.getWidget_id();
        String banner_id = giftRevealWidget.getBanner_id();
        String title = giftRevealWidget.getTitle();
        String sub_title = giftRevealWidget.getSub_title();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.accessibilityTransformer;
        ImageInfoLayoutCard.Accessibility accessibility = giftRevealWidget.getAccessibility();
        if (accessibility == null) {
            accessibility = new ImageInfoLayoutCard.Accessibility(null, null, null, 7, null);
        }
        AccessibilityData accessibilityData = (AccessibilityData) cVar.transform(accessibility);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.offerTransformer;
        GiftRevealWidget.OfferBanner offer = giftRevealWidget.getOffer();
        if (offer == null) {
            offer = new GiftRevealWidget.OfferBanner(null, null, null, null, null, 31, null);
        }
        Offer offer2 = (Offer) cVar2.transform(offer);
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.timerTransformer;
        GiftRevealWidget.Timer timer = giftRevealWidget.getTimer();
        if (timer == null) {
            timer = new GiftRevealWidget.Timer(false, 0L, null, null, 15, null);
        }
        Timer timer2 = (Timer) cVar3.transform(timer);
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.ctaInfoTransformer;
        Cta action = giftRevealWidget.getAction();
        if (action == null) {
            action = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new GiftRevealCard(widget_id, banner_id, title, sub_title, offer2, timer2, accessibilityData, (CTAInfo) cVar4.transform(action), giftRevealWidget.getLottie_id());
    }
}
