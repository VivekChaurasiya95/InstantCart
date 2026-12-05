package in.swiggy.android.tejas.feature.scratchcards;

import com.swiggy.discountgateway.discountshared.v1.Callout;
import com.swiggy.discountgateway.discountshared.v1.Cta;
import com.swiggy.discountgateway.discountshared.v1.DiscoveryMedium;
import com.swiggy.discountgateway.discountshared.v1.Image;
import com.swiggy.discountgateway.discountshared.v1.RewardCampaignType;
import com.swiggy.discountgateway.discountshared.v1.ScratchCard;
import com.swiggy.discountgateway.reward.v1.Benefit;
import com.swiggy.discountgateway.reward.v1.RewardOffer;
import in.swiggy.android.tejas.feature.scratchcards.model.y;

/* JADX INFO: loaded from: classes.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {
    public static y a(RewardOffer rewardOffer) {
        Image image;
        Image image2;
        Image image3;
        ScratchCard scratch_card;
        Callout callout;
        ScratchCard scratch_card2;
        ScratchCard scratch_card3;
        Callout callout2;
        ScratchCard scratch_card4;
        Callout callout3;
        ScratchCard scratch_card5;
        Cta cta;
        ScratchCard scratch_card6;
        Cta cta2;
        ScratchCard scratch_card7;
        Callout callout4;
        rewardOffer.getClass();
        String id = rewardOffer.getId();
        String order_id = rewardOffer.getOrder_id();
        DiscoveryMedium discovery_medium = rewardOffer.getDiscovery_medium();
        String title = (discovery_medium == null || (scratch_card7 = discovery_medium.getScratch_card()) == null || (callout4 = scratch_card7.getCallout()) == null) ? null : callout4.getTitle();
        if (title == null) {
            title = "";
        }
        String logo_text = null;
        RewardCampaignType type = rewardOffer.getType();
        RewardOffer.State state = rewardOffer.getState();
        Benefit benefit = rewardOffer.getBenefit();
        String coupon_code = benefit != null ? benefit.getCoupon_code() : null;
        if (coupon_code == null) {
            coupon_code = "";
        }
        DiscoveryMedium discovery_medium2 = rewardOffer.getDiscovery_medium();
        String link = (discovery_medium2 == null || (scratch_card6 = discovery_medium2.getScratch_card()) == null || (cta2 = scratch_card6.getCta()) == null) ? null : cta2.getLink();
        if (link == null) {
            link = "";
        }
        DiscoveryMedium discovery_medium3 = rewardOffer.getDiscovery_medium();
        String text = (discovery_medium3 == null || (scratch_card5 = discovery_medium3.getScratch_card()) == null || (cta = scratch_card5.getCta()) == null) ? null : cta.getText();
        if (text == null) {
            text = "";
        }
        DiscoveryMedium discovery_medium4 = rewardOffer.getDiscovery_medium();
        if (discovery_medium4 == null || (scratch_card4 = discovery_medium4.getScratch_card()) == null || (callout3 = scratch_card4.getCallout()) == null || (image = callout3.getLogo_image()) == null) {
            image = new Image(null, null, null, 7, null);
        }
        DiscoveryMedium discovery_medium5 = rewardOffer.getDiscovery_medium();
        if (discovery_medium5 != null && (scratch_card3 = discovery_medium5.getScratch_card()) != null && (callout2 = scratch_card3.getCallout()) != null) {
            logo_text = callout2.getLogo_text();
        }
        if (logo_text == null) {
            logo_text = "";
        }
        DiscoveryMedium discovery_medium6 = rewardOffer.getDiscovery_medium();
        if (discovery_medium6 == null || (scratch_card2 = discovery_medium6.getScratch_card()) == null || (image2 = scratch_card2.getOverlay_image()) == null) {
            image2 = new Image(null, null, null, 7, null);
        }
        DiscoveryMedium discovery_medium7 = rewardOffer.getDiscovery_medium();
        if (discovery_medium7 == null || (scratch_card = discovery_medium7.getScratch_card()) == null || (callout = scratch_card.getCallout()) == null || (image3 = callout.getBackground_image()) == null) {
            image3 = new Image(null, null, null, 7, null);
        }
        return new y(id, order_id, title, type, state, coupon_code, link, text, image, logo_text, image2, image3, rewardOffer.getReward_campaign_id());
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((RewardOffer) obj);
    }
}
