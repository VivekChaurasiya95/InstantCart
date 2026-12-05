package com.swiggy.discountgateway.reward.v1;

import com.google.rpc.Status;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        protoReader.getClass();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        RewardOffer rewardOfferDecode = null;
        Status statusDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new UnlockRewardOffersResponse.UnlockRewardOfferResponse(strDecode, rewardOfferDecode, statusDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                rewardOfferDecode = RewardOffer.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                statusDecode = Status.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        UnlockRewardOffersResponse.UnlockRewardOfferResponse unlockRewardOfferResponse = (UnlockRewardOffersResponse.UnlockRewardOfferResponse) obj;
        protoWriter.getClass();
        unlockRewardOfferResponse.getClass();
        if (!Intrinsics.e(unlockRewardOfferResponse.getReward_offer_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, unlockRewardOfferResponse.getReward_offer_id());
        }
        if (unlockRewardOfferResponse.getReward_offer() != null) {
            RewardOffer.ADAPTER.encodeWithTag(protoWriter, 2, unlockRewardOfferResponse.getReward_offer());
        }
        if (unlockRewardOfferResponse.getStatus() != null) {
            Status.ADAPTER.encodeWithTag(protoWriter, 3, unlockRewardOfferResponse.getStatus());
        }
        protoWriter.writeBytes(unlockRewardOfferResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        UnlockRewardOffersResponse.UnlockRewardOfferResponse unlockRewardOfferResponse = (UnlockRewardOffersResponse.UnlockRewardOfferResponse) obj;
        unlockRewardOfferResponse.getClass();
        int iE = unlockRewardOfferResponse.unknownFields().e();
        if (!Intrinsics.e(unlockRewardOfferResponse.getReward_offer_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, unlockRewardOfferResponse.getReward_offer_id());
        }
        if (unlockRewardOfferResponse.getReward_offer() != null) {
            iE += RewardOffer.ADAPTER.encodedSizeWithTag(2, unlockRewardOfferResponse.getReward_offer());
        }
        return unlockRewardOfferResponse.getStatus() != null ? Status.ADAPTER.encodedSizeWithTag(3, unlockRewardOfferResponse.getStatus()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        UnlockRewardOffersResponse.UnlockRewardOfferResponse unlockRewardOfferResponse = (UnlockRewardOffersResponse.UnlockRewardOfferResponse) obj;
        unlockRewardOfferResponse.getClass();
        RewardOffer reward_offer = unlockRewardOfferResponse.getReward_offer();
        RewardOffer rewardOfferRedact = reward_offer != null ? RewardOffer.ADAPTER.redact(reward_offer) : null;
        Status status = unlockRewardOfferResponse.getStatus();
        return UnlockRewardOffersResponse.UnlockRewardOfferResponse.a(unlockRewardOfferResponse, rewardOfferRedact, status != null ? Status.ADAPTER.redact(status) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        UnlockRewardOffersResponse.UnlockRewardOfferResponse unlockRewardOfferResponse = (UnlockRewardOffersResponse.UnlockRewardOfferResponse) obj;
        reverseProtoWriter.getClass();
        unlockRewardOfferResponse.getClass();
        reverseProtoWriter.writeBytes(unlockRewardOfferResponse.unknownFields());
        if (unlockRewardOfferResponse.getStatus() != null) {
            Status.ADAPTER.encodeWithTag(reverseProtoWriter, 3, unlockRewardOfferResponse.getStatus());
        }
        if (unlockRewardOfferResponse.getReward_offer() != null) {
            RewardOffer.ADAPTER.encodeWithTag(reverseProtoWriter, 2, unlockRewardOfferResponse.getReward_offer());
        }
        if (Intrinsics.e(unlockRewardOfferResponse.getReward_offer_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, unlockRewardOfferResponse.getReward_offer_id());
    }
}
