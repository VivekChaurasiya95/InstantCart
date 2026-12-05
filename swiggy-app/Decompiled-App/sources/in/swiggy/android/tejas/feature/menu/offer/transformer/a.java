package in.swiggy.android.tejas.feature.menu.offer.transformer;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.im.v1.OfferHalfCard;
import com.swiggy.presentation.food.v2.HabitMilestoneInfo;
import com.swiggy.presentation.food.v2.Offer;
import com.swiggy.presentation.food.v2.OfferInfo;
import com.swiggy.presentation.food.v2.OfferInfoWithStyle;
import com.swiggy.rng.growth.offersfoodbusiness.v1.LoyaltyDiscoverPresentationInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.listing.habitforming.transformers.e;
import in.swiggy.android.tejas.feature.listing.restaurant.transformer.i1;
import in.swiggy.android.tejas.feature.menu.offer.model.OfferHalfCardInfo;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c habitMilestoneInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c loudOfferEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c offerHalfCardInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c swiggyOneInfoTransformer;

    public a(b bVar, c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, e eVar, i1 i1Var) {
        cVar2.getClass();
        this.loudOfferEntityTransformer = bVar;
        this.offerHalfCardInfoTransformer = cVar;
        this.ctaTransformer = cVar2;
        this.habitMilestoneInfoTransformer = eVar;
        this.swiggyOneInfoTransformer = i1Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:21:0x00be A[Catch: Exception -> 0x00f3, TryCatch #0 {Exception -> 0x00f3, blocks: (B:16:0x00ac, B:18:0x00b2, B:21:0x00be, B:23:0x00c4, B:25:0x00ca, B:28:0x00d6), top: B:42:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d6 A[Catch: Exception -> 0x00f3, TRY_LEAVE, TryCatch #0 {Exception -> 0x00f3, blocks: (B:16:0x00ac, B:18:0x00b2, B:21:0x00be, B:23:0x00c4, B:25:0x00ca, B:28:0x00d6), top: B:42:0x00ac }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x002c A[SYNTHETIC] */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        OfferHalfCard offerHalfCard;
        OfferHalfCardInfo offerHalfCardInfo;
        Cta cta;
        OfferHalfCard offerHalfCard2;
        AnyMessage additional_info;
        OfferInfoWithStyle offerInfoWithStyle = (OfferInfoWithStyle) obj;
        offerInfoWithStyle.getClass();
        if (offerInfoWithStyle.equals(new OfferInfoWithStyle(null, null, null, null, null, 31, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Offer offer : offerInfoWithStyle.getOffers()) {
            in.swiggy.android.tejas.commons.transformers.c cVar = this.loudOfferEntityTransformer;
            OfferInfo info = offer.getInfo();
            if (info == null) {
                info = new OfferInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, 16777215, null);
            }
            in.swiggy.android.tejas.feature.menu.offer.model.b bVar = (in.swiggy.android.tejas.feature.menu.offer.model.b) cVar.transform(info);
            in.swiggy.android.tejas.commons.transformers.c cVar2 = this.ctaTransformer;
            Cta cta2 = offer.getCta();
            if (cta2 == null) {
                cta2 = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
            }
            CTA cta3 = (CTA) cVar2.transform(cta2);
            if (cta3 != null) {
                try {
                    AnyMessage ctaInfo = cta3.getCtaInfo();
                    if (ctaInfo != null) {
                        offerHalfCard = (OfferHalfCard) ctaInfo.unpackOrNull(OfferHalfCard.ADAPTER);
                    } else {
                        offerHalfCard = null;
                    }
                    if (offerHalfCard == null) {
                        cta = offer.getCta();
                        if (cta != null || (additional_info = cta.getAdditional_info()) == null) {
                            offerHalfCard2 = null;
                        } else {
                            offerHalfCard2 = (OfferHalfCard) additional_info.unpackOrNull(OfferHalfCard.ADAPTER);
                        }
                        if (offerHalfCard2 != null) {
                            in.swiggy.android.tejas.commons.transformers.c cVar3 = this.offerHalfCardInfoTransformer;
                            Cta cta4 = offer.getCta();
                            cta4.getClass();
                            AnyMessage additional_info2 = cta4.getAdditional_info();
                            additional_info2.getClass();
                            offerHalfCardInfo = (OfferHalfCardInfo) cVar3.transform(additional_info2.unpack(OfferHalfCard.ADAPTER));
                        }
                    }
                } catch (Exception unused) {
                }
                if (bVar != null) {
                    arrayList.add(new in.swiggy.android.tejas.feature.menu.offer.model.c(bVar, cta3, offerHalfCardInfo));
                }
            } else {
                offerHalfCard = null;
                if (offerHalfCard == null) {
                    cta = offer.getCta();
                    if (cta != null) {
                        offerHalfCard2 = null;
                    } else {
                        offerHalfCard2 = null;
                    }
                    if (offerHalfCard2 != null) {
                        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.offerHalfCardInfoTransformer;
                        Cta cta5 = offer.getCta();
                        cta5.getClass();
                        AnyMessage additional_info3 = cta5.getAdditional_info();
                        additional_info3.getClass();
                        offerHalfCardInfo = (OfferHalfCardInfo) cVar4.transform(additional_info3.unpack(OfferHalfCard.ADAPTER));
                    }
                }
                if (bVar != null) {
                    arrayList.add(new in.swiggy.android.tejas.feature.menu.offer.model.c(bVar, cta3, offerHalfCardInfo));
                }
            }
            offerHalfCardInfo = null;
            if (bVar != null) {
                arrayList.add(new in.swiggy.android.tejas.feature.menu.offer.model.c(bVar, cta3, offerHalfCardInfo));
            }
        }
        in.swiggy.android.tejas.commons.transformers.c cVar5 = this.habitMilestoneInfoTransformer;
        HabitMilestoneInfo habit_milestone_info = offerInfoWithStyle.getHabit_milestone_info();
        if (habit_milestone_info == null) {
            habit_milestone_info = new HabitMilestoneInfo(null, null, 3, null);
        }
        in.swiggy.android.tejas.feature.listing.habitforming.models.HabitMilestoneInfo habitMilestoneInfo = (in.swiggy.android.tejas.feature.listing.habitforming.models.HabitMilestoneInfo) cVar5.transform(habit_milestone_info);
        in.swiggy.android.tejas.commons.transformers.c cVar6 = this.swiggyOneInfoTransformer;
        LoyaltyDiscoverPresentationInfo loyalty_discover_presentation_info = offerInfoWithStyle.getLoyalty_discover_presentation_info();
        if (loyalty_discover_presentation_info == null) {
            loyalty_discover_presentation_info = new LoyaltyDiscoverPresentationInfo(null, null, null, null, null, null, null, null, 255, null);
        }
        return new in.swiggy.android.tejas.feature.menu.offer.model.a(arrayList, (SwiggyOneInfo) cVar6.transform(loyalty_discover_presentation_info), habitMilestoneInfo);
    }
}
