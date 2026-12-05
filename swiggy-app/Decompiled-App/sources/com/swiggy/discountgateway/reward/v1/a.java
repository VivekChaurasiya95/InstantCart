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
public final class a extends ProtoAdapter {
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
                return new AssignRewardOffersResponse.AssignRewardOfferResponse(strDecode, rewardOfferDecode, statusDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        AssignRewardOffersResponse.AssignRewardOfferResponse assignRewardOfferResponse = (AssignRewardOffersResponse.AssignRewardOfferResponse) obj;
        protoWriter.getClass();
        assignRewardOfferResponse.getClass();
        if (!Intrinsics.e(assignRewardOfferResponse.getReward_offer_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, assignRewardOfferResponse.getReward_offer_id());
        }
        if (assignRewardOfferResponse.getReward_offer() != null) {
            RewardOffer.ADAPTER.encodeWithTag(protoWriter, 2, assignRewardOfferResponse.getReward_offer());
        }
        if (assignRewardOfferResponse.getStatus() != null) {
            Status.ADAPTER.encodeWithTag(protoWriter, 3, assignRewardOfferResponse.getStatus());
        }
        protoWriter.writeBytes(assignRewardOfferResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AssignRewardOffersResponse.AssignRewardOfferResponse assignRewardOfferResponse = (AssignRewardOffersResponse.AssignRewardOfferResponse) obj;
        assignRewardOfferResponse.getClass();
        int iE = assignRewardOfferResponse.unknownFields().e();
        if (!Intrinsics.e(assignRewardOfferResponse.getReward_offer_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, assignRewardOfferResponse.getReward_offer_id());
        }
        if (assignRewardOfferResponse.getReward_offer() != null) {
            iE += RewardOffer.ADAPTER.encodedSizeWithTag(2, assignRewardOfferResponse.getReward_offer());
        }
        return assignRewardOfferResponse.getStatus() != null ? Status.ADAPTER.encodedSizeWithTag(3, assignRewardOfferResponse.getStatus()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AssignRewardOffersResponse.AssignRewardOfferResponse assignRewardOfferResponse = (AssignRewardOffersResponse.AssignRewardOfferResponse) obj;
        assignRewardOfferResponse.getClass();
        RewardOffer reward_offer = assignRewardOfferResponse.getReward_offer();
        RewardOffer rewardOfferRedact = reward_offer != null ? RewardOffer.ADAPTER.redact(reward_offer) : null;
        Status status = assignRewardOfferResponse.getStatus();
        return AssignRewardOffersResponse.AssignRewardOfferResponse.a(assignRewardOfferResponse, rewardOfferRedact, status != null ? Status.ADAPTER.redact(status) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AssignRewardOffersResponse.AssignRewardOfferResponse assignRewardOfferResponse = (AssignRewardOffersResponse.AssignRewardOfferResponse) obj;
        reverseProtoWriter.getClass();
        assignRewardOfferResponse.getClass();
        reverseProtoWriter.writeBytes(assignRewardOfferResponse.unknownFields());
        if (assignRewardOfferResponse.getStatus() != null) {
            Status.ADAPTER.encodeWithTag(reverseProtoWriter, 3, assignRewardOfferResponse.getStatus());
        }
        if (assignRewardOfferResponse.getReward_offer() != null) {
            RewardOffer.ADAPTER.encodeWithTag(reverseProtoWriter, 2, assignRewardOfferResponse.getReward_offer());
        }
        if (Intrinsics.e(assignRewardOfferResponse.getReward_offer_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, assignRewardOfferResponse.getReward_offer_id());
    }
}
