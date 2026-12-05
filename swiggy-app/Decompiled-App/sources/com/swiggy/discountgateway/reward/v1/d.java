package com.swiggy.discountgateway.reward.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.discountgateway.discountshared.v1.BannerType;
import com.swiggy.discountgateway.discountshared.v1.DiscoveryMedium;
import com.swiggy.discountgateway.discountshared.v1.RewardCampaignType;
import com.swiggy.sharedgateway.time.v1.TimeRange;
import j$.time.Instant;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x002c. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        RewardOffer.State state;
        BannerType bannerType;
        String str;
        protoReader.getClass();
        RewardCampaignType rewardCampaignTypeDecode = RewardCampaignType.REWARD_CAMPAIGN_TYPE_INVALID.INSTANCE;
        RewardOffer.State.STATE_INVALID state_invalid = RewardOffer.State.STATE_INVALID.INSTANCE;
        BannerType.BANNER_TYPE_UNSPECIFIED_INVALID banner_type_unspecified_invalid = BannerType.BANNER_TYPE_UNSPECIFIED_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        TimeRange timeRangeDecode = null;
        Benefit benefitDecode = null;
        RewardOfferComm rewardOfferCommDecode = null;
        DiscoveryMedium discoveryMediumDecode = null;
        Instant instantDecode = null;
        Instant instantDecode2 = null;
        BannerType bannerTypeDecode = banner_type_unspecified_invalid;
        String strDecode6 = strDecode5;
        RewardOffer.State stateDecode = state_invalid;
        while (true) {
            RewardCampaignType rewardCampaignType = rewardCampaignTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RewardOffer(strDecode6, rewardCampaignType, stateDecode, timeRangeDecode, benefitDecode, rewardOfferCommDecode, discoveryMediumDecode, strDecode, strDecode2, strDecode3, instantDecode, instantDecode2, strDecode4, strDecode5, bannerTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    rewardCampaignTypeDecode = rewardCampaignType;
                    break;
                case 2:
                    state = stateDecode;
                    bannerType = bannerTypeDecode;
                    str = strDecode6;
                    try {
                        rewardCampaignTypeDecode = RewardCampaignType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        rewardCampaignTypeDecode = rewardCampaignType;
                    }
                    stateDecode = state;
                    strDecode6 = str;
                    bannerTypeDecode = bannerType;
                    break;
                case 3:
                    state = stateDecode;
                    bannerType = bannerTypeDecode;
                    str = strDecode6;
                    try {
                        stateDecode = RewardOffer.State.ADAPTER.decode(protoReader);
                        strDecode6 = str;
                        bannerTypeDecode = bannerType;
                        rewardCampaignTypeDecode = rewardCampaignType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        rewardCampaignTypeDecode = rewardCampaignType;
                        stateDecode = state;
                        strDecode6 = str;
                        bannerTypeDecode = bannerType;
                    }
                    break;
                case 4:
                    timeRangeDecode = TimeRange.ADAPTER.decode(protoReader);
                    rewardCampaignTypeDecode = rewardCampaignType;
                    break;
                case 5:
                    benefitDecode = Benefit.ADAPTER.decode(protoReader);
                    rewardCampaignTypeDecode = rewardCampaignType;
                    break;
                case 6:
                    rewardOfferCommDecode = RewardOfferComm.ADAPTER.decode(protoReader);
                    rewardCampaignTypeDecode = rewardCampaignType;
                    break;
                case 7:
                    discoveryMediumDecode = DiscoveryMedium.ADAPTER.decode(protoReader);
                    rewardCampaignTypeDecode = rewardCampaignType;
                    break;
                case 8:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    rewardCampaignTypeDecode = rewardCampaignType;
                    break;
                case 9:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    rewardCampaignTypeDecode = rewardCampaignType;
                    break;
                case 10:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    rewardCampaignTypeDecode = rewardCampaignType;
                    break;
                case 11:
                    instantDecode = ProtoAdapter.INSTANT.decode(protoReader);
                    rewardCampaignTypeDecode = rewardCampaignType;
                    break;
                case 12:
                    instantDecode2 = ProtoAdapter.INSTANT.decode(protoReader);
                    rewardCampaignTypeDecode = rewardCampaignType;
                    break;
                case 13:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    rewardCampaignTypeDecode = rewardCampaignType;
                    break;
                case 14:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    rewardCampaignTypeDecode = rewardCampaignType;
                    break;
                case 15:
                    try {
                        bannerTypeDecode = BannerType.ADAPTER.decode(protoReader);
                        rewardCampaignTypeDecode = rewardCampaignType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        state = stateDecode;
                        bannerType = bannerTypeDecode;
                        str = strDecode6;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                        rewardCampaignTypeDecode = rewardCampaignType;
                        stateDecode = state;
                        strDecode6 = str;
                        bannerTypeDecode = bannerType;
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    state = stateDecode;
                    bannerType = bannerTypeDecode;
                    str = strDecode6;
                    rewardCampaignTypeDecode = rewardCampaignType;
                    stateDecode = state;
                    strDecode6 = str;
                    bannerTypeDecode = bannerType;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RewardOffer rewardOffer = (RewardOffer) obj;
        protoWriter.getClass();
        rewardOffer.getClass();
        if (!Intrinsics.e(rewardOffer.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, rewardOffer.getId());
        }
        if (!Intrinsics.e(rewardOffer.getType(), RewardCampaignType.REWARD_CAMPAIGN_TYPE_INVALID.INSTANCE)) {
            RewardCampaignType.ADAPTER.encodeWithTag(protoWriter, 2, rewardOffer.getType());
        }
        if (!Intrinsics.e(rewardOffer.getState(), RewardOffer.State.STATE_INVALID.INSTANCE)) {
            RewardOffer.State.ADAPTER.encodeWithTag(protoWriter, 3, rewardOffer.getState());
        }
        if (rewardOffer.getValidity() != null) {
            TimeRange.ADAPTER.encodeWithTag(protoWriter, 4, rewardOffer.getValidity());
        }
        if (rewardOffer.getBenefit() != null) {
            Benefit.ADAPTER.encodeWithTag(protoWriter, 5, rewardOffer.getBenefit());
        }
        if (rewardOffer.getReward_comm() != null) {
            RewardOfferComm.ADAPTER.encodeWithTag(protoWriter, 6, rewardOffer.getReward_comm());
        }
        if (rewardOffer.getDiscovery_medium() != null) {
            DiscoveryMedium.ADAPTER.encodeWithTag(protoWriter, 7, rewardOffer.getDiscovery_medium());
        }
        if (!Intrinsics.e(rewardOffer.getBrand_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, rewardOffer.getBrand_id());
        }
        if (!Intrinsics.e(rewardOffer.getReward_campaign_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, rewardOffer.getReward_campaign_id());
        }
        if (!Intrinsics.e(rewardOffer.getConsumer_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, rewardOffer.getConsumer_id());
        }
        if (rewardOffer.getCreated_at() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(protoWriter, 11, rewardOffer.getCreated_at());
        }
        if (rewardOffer.getUpdated_at() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(protoWriter, 12, rewardOffer.getUpdated_at());
        }
        if (!Intrinsics.e(rewardOffer.getOrder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, rewardOffer.getOrder_id());
        }
        if (!Intrinsics.e(rewardOffer.getBusiness_line_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, rewardOffer.getBusiness_line_id());
        }
        if (!Intrinsics.e(rewardOffer.getBanner_type(), BannerType.BANNER_TYPE_UNSPECIFIED_INVALID.INSTANCE)) {
            BannerType.ADAPTER.encodeWithTag(protoWriter, 15, rewardOffer.getBanner_type());
        }
        protoWriter.writeBytes(rewardOffer.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RewardOffer rewardOffer = (RewardOffer) obj;
        rewardOffer.getClass();
        int iE = rewardOffer.unknownFields().e();
        if (!Intrinsics.e(rewardOffer.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, rewardOffer.getId());
        }
        if (!Intrinsics.e(rewardOffer.getType(), RewardCampaignType.REWARD_CAMPAIGN_TYPE_INVALID.INSTANCE)) {
            iE += RewardCampaignType.ADAPTER.encodedSizeWithTag(2, rewardOffer.getType());
        }
        if (!Intrinsics.e(rewardOffer.getState(), RewardOffer.State.STATE_INVALID.INSTANCE)) {
            iE += RewardOffer.State.ADAPTER.encodedSizeWithTag(3, rewardOffer.getState());
        }
        if (rewardOffer.getValidity() != null) {
            iE += TimeRange.ADAPTER.encodedSizeWithTag(4, rewardOffer.getValidity());
        }
        if (rewardOffer.getBenefit() != null) {
            iE += Benefit.ADAPTER.encodedSizeWithTag(5, rewardOffer.getBenefit());
        }
        if (rewardOffer.getReward_comm() != null) {
            iE += RewardOfferComm.ADAPTER.encodedSizeWithTag(6, rewardOffer.getReward_comm());
        }
        if (rewardOffer.getDiscovery_medium() != null) {
            iE += DiscoveryMedium.ADAPTER.encodedSizeWithTag(7, rewardOffer.getDiscovery_medium());
        }
        if (!Intrinsics.e(rewardOffer.getBrand_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, rewardOffer.getBrand_id());
        }
        if (!Intrinsics.e(rewardOffer.getReward_campaign_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, rewardOffer.getReward_campaign_id());
        }
        if (!Intrinsics.e(rewardOffer.getConsumer_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, rewardOffer.getConsumer_id());
        }
        if (rewardOffer.getCreated_at() != null) {
            iE += ProtoAdapter.INSTANT.encodedSizeWithTag(11, rewardOffer.getCreated_at());
        }
        if (rewardOffer.getUpdated_at() != null) {
            iE += ProtoAdapter.INSTANT.encodedSizeWithTag(12, rewardOffer.getUpdated_at());
        }
        if (!Intrinsics.e(rewardOffer.getOrder_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(13, rewardOffer.getOrder_id());
        }
        if (!Intrinsics.e(rewardOffer.getBusiness_line_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(14, rewardOffer.getBusiness_line_id());
        }
        return !Intrinsics.e(rewardOffer.getBanner_type(), BannerType.BANNER_TYPE_UNSPECIFIED_INVALID.INSTANCE) ? BannerType.ADAPTER.encodedSizeWithTag(15, rewardOffer.getBanner_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RewardOffer rewardOffer = (RewardOffer) obj;
        rewardOffer.getClass();
        TimeRange validity = rewardOffer.getValidity();
        TimeRange timeRangeRedact = validity != null ? TimeRange.ADAPTER.redact(validity) : null;
        Benefit benefit = rewardOffer.getBenefit();
        Benefit benefitRedact = benefit != null ? Benefit.ADAPTER.redact(benefit) : null;
        RewardOfferComm reward_comm = rewardOffer.getReward_comm();
        RewardOfferComm rewardOfferCommRedact = reward_comm != null ? RewardOfferComm.ADAPTER.redact(reward_comm) : null;
        DiscoveryMedium discovery_medium = rewardOffer.getDiscovery_medium();
        DiscoveryMedium discoveryMediumRedact = discovery_medium != null ? DiscoveryMedium.ADAPTER.redact(discovery_medium) : null;
        Instant created_at = rewardOffer.getCreated_at();
        Instant instantRedact = created_at != null ? ProtoAdapter.INSTANT.redact(created_at) : null;
        Instant updated_at = rewardOffer.getUpdated_at();
        return RewardOffer.a(rewardOffer, timeRangeRedact, benefitRedact, rewardOfferCommRedact, discoveryMediumRedact, instantRedact, updated_at != null ? ProtoAdapter.INSTANT.redact(updated_at) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RewardOffer rewardOffer = (RewardOffer) obj;
        reverseProtoWriter.getClass();
        rewardOffer.getClass();
        reverseProtoWriter.writeBytes(rewardOffer.unknownFields());
        if (!Intrinsics.e(rewardOffer.getBanner_type(), BannerType.BANNER_TYPE_UNSPECIFIED_INVALID.INSTANCE)) {
            BannerType.ADAPTER.encodeWithTag(reverseProtoWriter, 15, rewardOffer.getBanner_type());
        }
        if (!Intrinsics.e(rewardOffer.getBusiness_line_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, rewardOffer.getBusiness_line_id());
        }
        if (!Intrinsics.e(rewardOffer.getOrder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, rewardOffer.getOrder_id());
        }
        if (rewardOffer.getUpdated_at() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(reverseProtoWriter, 12, rewardOffer.getUpdated_at());
        }
        if (rewardOffer.getCreated_at() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(reverseProtoWriter, 11, rewardOffer.getCreated_at());
        }
        if (!Intrinsics.e(rewardOffer.getConsumer_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, rewardOffer.getConsumer_id());
        }
        if (!Intrinsics.e(rewardOffer.getReward_campaign_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, rewardOffer.getReward_campaign_id());
        }
        if (!Intrinsics.e(rewardOffer.getBrand_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, rewardOffer.getBrand_id());
        }
        if (rewardOffer.getDiscovery_medium() != null) {
            DiscoveryMedium.ADAPTER.encodeWithTag(reverseProtoWriter, 7, rewardOffer.getDiscovery_medium());
        }
        if (rewardOffer.getReward_comm() != null) {
            RewardOfferComm.ADAPTER.encodeWithTag(reverseProtoWriter, 6, rewardOffer.getReward_comm());
        }
        if (rewardOffer.getBenefit() != null) {
            Benefit.ADAPTER.encodeWithTag(reverseProtoWriter, 5, rewardOffer.getBenefit());
        }
        if (rewardOffer.getValidity() != null) {
            TimeRange.ADAPTER.encodeWithTag(reverseProtoWriter, 4, rewardOffer.getValidity());
        }
        if (!Intrinsics.e(rewardOffer.getState(), RewardOffer.State.STATE_INVALID.INSTANCE)) {
            RewardOffer.State.ADAPTER.encodeWithTag(reverseProtoWriter, 3, rewardOffer.getState());
        }
        if (!Intrinsics.e(rewardOffer.getType(), RewardCampaignType.REWARD_CAMPAIGN_TYPE_INVALID.INSTANCE)) {
            RewardCampaignType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, rewardOffer.getType());
        }
        if (Intrinsics.e(rewardOffer.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, rewardOffer.getId());
    }
}
