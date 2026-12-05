package in.swiggy.android.tejas.feature.scratchcards.model;

import com.swiggy.discountgateway.discountshared.v1.Callout;
import com.swiggy.discountgateway.discountshared.v1.Cta;
import com.swiggy.discountgateway.discountshared.v1.DiscoveryMedium;
import com.swiggy.discountgateway.discountshared.v1.Faq;
import com.swiggy.discountgateway.discountshared.v1.Image;
import com.swiggy.discountgateway.discountshared.v1.RewardBenefitType;
import com.swiggy.discountgateway.discountshared.v1.ScratchCard;
import com.swiggy.discountgateway.reward.v1.Benefit;
import com.swiggy.discountgateway.reward.v1.RewardOffer;
import com.swiggy.discountgateway.reward.v1.RewardOfferComm;
import com.swiggy.sharedgateway.time.v1.TimeRange;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes7.dex */
public abstract class d0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v2, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r21v0, types: [java.util.List] */
    public static final c0 a(RewardOffer rewardOffer) {
        List<String> tnc;
        List<String> claim_details;
        ?? arrayList;
        Cta cta;
        Cta cta2;
        Cta cta3;
        Cta.Type cta_type;
        List<Faq> faqs;
        Callout callout;
        Callout callout2;
        Image logo_image;
        Callout callout3;
        Image logo_image2;
        Image.LinkType link_type;
        Callout callout4;
        ScratchCard scratch_card;
        Cta cta4;
        ScratchCard scratch_card2;
        Cta cta5;
        ScratchCard scratch_card3;
        Cta cta6;
        Cta.Type cta_type2;
        ScratchCard scratch_card4;
        Callout callout5;
        ScratchCard scratch_card5;
        Callout callout6;
        Image logo_image3;
        ScratchCard scratch_card6;
        Callout callout7;
        Image logo_image4;
        Image.LinkType link_type2;
        ScratchCard scratch_card7;
        Callout callout8;
        DiscoveryMedium.Type discovery_medium_type;
        RewardBenefitType reward_benefit_type;
        Instant end_time;
        Instant start_time;
        String id = rewardOffer.getId();
        int f26884a = rewardOffer.getType().getF26884a();
        int f26884a2 = rewardOffer.getState().getF26884a();
        TimeRange validity = rewardOffer.getValidity();
        long epochSecond = 0;
        k0 k0Var = new k0(String.valueOf((validity == null || (start_time = validity.getStart_time()) == null) ? 0L : start_time.getEpochSecond()));
        TimeRange validity2 = rewardOffer.getValidity();
        if (validity2 != null && (end_time = validity2.getEnd_time()) != null) {
            epochSecond = end_time.getEpochSecond();
        }
        n0 n0Var = new n0(k0Var, new k0(String.valueOf(epochSecond)));
        Benefit benefit = rewardOffer.getBenefit();
        int f26884a3 = (benefit == null || (reward_benefit_type = benefit.getReward_benefit_type()) == null) ? 0 : reward_benefit_type.getF26884a();
        Benefit benefit2 = rewardOffer.getBenefit();
        String coupon_code = benefit2 != null ? benefit2.getCoupon_code() : null;
        if (coupon_code == null) {
            coupon_code = "";
        }
        c cVar = new c(f26884a3, coupon_code);
        DiscoveryMedium discovery_medium = rewardOffer.getDiscovery_medium();
        int f26884a4 = (discovery_medium == null || (discovery_medium_type = discovery_medium.getDiscovery_medium_type()) == null) ? 0 : discovery_medium_type.getF26884a();
        DiscoveryMedium discovery_medium2 = rewardOffer.getDiscovery_medium();
        String logo_text = (discovery_medium2 == null || (scratch_card7 = discovery_medium2.getScratch_card()) == null || (callout8 = scratch_card7.getCallout()) == null) ? null : callout8.getLogo_text();
        if (logo_text == null) {
            logo_text = "";
        }
        DiscoveryMedium discovery_medium3 = rewardOffer.getDiscovery_medium();
        int f26884a5 = (discovery_medium3 == null || (scratch_card6 = discovery_medium3.getScratch_card()) == null || (callout7 = scratch_card6.getCallout()) == null || (logo_image4 = callout7.getLogo_image()) == null || (link_type2 = logo_image4.getLink_type()) == null) ? 0 : link_type2.getF26884a();
        DiscoveryMedium discovery_medium4 = rewardOffer.getDiscovery_medium();
        String link = (discovery_medium4 == null || (scratch_card5 = discovery_medium4.getScratch_card()) == null || (callout6 = scratch_card5.getCallout()) == null || (logo_image3 = callout6.getLogo_image()) == null) ? null : logo_image3.getLink();
        u uVar = new u(f26884a5, link == null ? "" : link);
        DiscoveryMedium discovery_medium5 = rewardOffer.getDiscovery_medium();
        String title = (discovery_medium5 == null || (scratch_card4 = discovery_medium5.getScratch_card()) == null || (callout5 = scratch_card4.getCallout()) == null) ? null : callout5.getTitle();
        if (title == null) {
            title = "";
        }
        f fVar = new f(logo_text, uVar, title);
        DiscoveryMedium discovery_medium6 = rewardOffer.getDiscovery_medium();
        int f26884a6 = (discovery_medium6 == null || (scratch_card3 = discovery_medium6.getScratch_card()) == null || (cta6 = scratch_card3.getCta()) == null || (cta_type2 = cta6.getCta_type()) == null) ? 0 : cta_type2.getF26884a();
        DiscoveryMedium discovery_medium7 = rewardOffer.getDiscovery_medium();
        String link2 = (discovery_medium7 == null || (scratch_card2 = discovery_medium7.getScratch_card()) == null || (cta5 = scratch_card2.getCta()) == null) ? null : cta5.getLink();
        if (link2 == null) {
            link2 = "";
        }
        DiscoveryMedium discovery_medium8 = rewardOffer.getDiscovery_medium();
        String text = (discovery_medium8 == null || (scratch_card = discovery_medium8.getScratch_card()) == null || (cta4 = scratch_card.getCta()) == null) ? null : cta4.getText();
        if (text == null) {
            text = "";
        }
        l lVar = new l(f26884a4, new o(new h0(fVar, new i(f26884a6, link2, text))));
        RewardOfferComm reward_comm = rewardOffer.getReward_comm();
        String logo_text2 = (reward_comm == null || (callout4 = reward_comm.getCallout()) == null) ? null : callout4.getLogo_text();
        if (logo_text2 == null) {
            logo_text2 = "";
        }
        RewardOfferComm reward_comm2 = rewardOffer.getReward_comm();
        int f26884a7 = (reward_comm2 == null || (callout3 = reward_comm2.getCallout()) == null || (logo_image2 = callout3.getLogo_image()) == null || (link_type = logo_image2.getLink_type()) == null) ? 0 : link_type.getF26884a();
        RewardOfferComm reward_comm3 = rewardOffer.getReward_comm();
        String link3 = (reward_comm3 == null || (callout2 = reward_comm3.getCallout()) == null || (logo_image = callout2.getLogo_image()) == null) ? null : logo_image.getLink();
        if (link3 == null) {
            link3 = "";
        }
        u uVar2 = new u(f26884a7, link3);
        RewardOfferComm reward_comm4 = rewardOffer.getReward_comm();
        String title2 = (reward_comm4 == null || (callout = reward_comm4.getCallout()) == null) ? null : callout.getTitle();
        if (title2 == null) {
            title2 = "";
        }
        f fVar2 = new f(logo_text2, uVar2, title2);
        RewardOfferComm reward_comm5 = rewardOffer.getReward_comm();
        if (reward_comm5 == null || (tnc = reward_comm5.getTnc()) == null) {
            tnc = EmptyList.f87280a;
        }
        List<String> list = tnc;
        RewardOfferComm reward_comm6 = rewardOffer.getReward_comm();
        if (reward_comm6 == null || (claim_details = reward_comm6.getClaim_details()) == null) {
            claim_details = EmptyList.f87280a;
        }
        List<String> list2 = claim_details;
        RewardOfferComm reward_comm7 = rewardOffer.getReward_comm();
        if (reward_comm7 == null || (faqs = reward_comm7.getFaqs()) == null) {
            arrayList = EmptyList.f87280a;
        } else {
            List<Faq> list3 = faqs;
            arrayList = new ArrayList(kotlin.collections.b0.q(list3, 10));
            for (Faq faq : list3) {
                arrayList.add(new r(faq.getQuestion(), faq.getAnswer()));
            }
        }
        ?? r21 = arrayList;
        RewardOfferComm reward_comm8 = rewardOffer.getReward_comm();
        int f26884a8 = (reward_comm8 == null || (cta3 = reward_comm8.getCta()) == null || (cta_type = cta3.getCta_type()) == null) ? 0 : cta_type.getF26884a();
        RewardOfferComm reward_comm9 = rewardOffer.getReward_comm();
        String link4 = (reward_comm9 == null || (cta2 = reward_comm9.getCta()) == null) ? null : cta2.getLink();
        if (link4 == null) {
            link4 = "";
        }
        RewardOfferComm reward_comm10 = rewardOffer.getReward_comm();
        String text2 = (reward_comm10 == null || (cta = reward_comm10.getCta()) == null) ? null : cta.getText();
        x xVar = new x(fVar2, list, list2, r21, new i(f26884a8, link4, text2 != null ? text2 : ""));
        String brand_id = rewardOffer.getBrand_id();
        String reward_campaign_id = rewardOffer.getReward_campaign_id();
        String consumer_id = rewardOffer.getConsumer_id();
        String order_id = rewardOffer.getOrder_id();
        Instant created_at = rewardOffer.getCreated_at();
        k0 k0Var2 = new k0(String.valueOf(created_at != null ? Long.valueOf(created_at.getEpochSecond()) : null));
        Instant updated_at = rewardOffer.getUpdated_at();
        return new c0(id, f26884a, f26884a2, n0Var, cVar, lVar, xVar, brand_id, reward_campaign_id, consumer_id, order_id, k0Var2, new k0(String.valueOf(updated_at != null ? Long.valueOf(updated_at.getEpochSecond()) : null)));
    }

    public static final String b(c0 c0Var) {
        kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
        aVar.getClass();
        return kotlin.text.x.t(aVar.d(c0.Companion.serializer(), c0Var), "\"", "\\\"", false);
    }
}
