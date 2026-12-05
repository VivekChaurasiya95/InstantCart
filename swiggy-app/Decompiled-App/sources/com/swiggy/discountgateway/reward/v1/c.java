package com.swiggy.discountgateway.reward.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.discountgateway.discountshared.v1.RewardBenefitType;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        protoReader.getClass();
        RewardBenefitType rewardBenefitTypeDecode = RewardBenefitType.REWARD_BENEFIT_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Benefit(rewardBenefitTypeDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    rewardBenefitTypeDecode = RewardBenefitType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Benefit benefit = (Benefit) obj;
        protoWriter.getClass();
        benefit.getClass();
        if (!Intrinsics.e(benefit.getReward_benefit_type(), RewardBenefitType.REWARD_BENEFIT_TYPE_INVALID.INSTANCE)) {
            RewardBenefitType.ADAPTER.encodeWithTag(protoWriter, 1, benefit.getReward_benefit_type());
        }
        if (!Intrinsics.e(benefit.getCoupon_code(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, benefit.getCoupon_code());
        }
        protoWriter.writeBytes(benefit.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Benefit benefit = (Benefit) obj;
        benefit.getClass();
        int iE = benefit.unknownFields().e();
        if (!Intrinsics.e(benefit.getReward_benefit_type(), RewardBenefitType.REWARD_BENEFIT_TYPE_INVALID.INSTANCE)) {
            iE += RewardBenefitType.ADAPTER.encodedSizeWithTag(1, benefit.getReward_benefit_type());
        }
        return !Intrinsics.e(benefit.getCoupon_code(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, benefit.getCoupon_code()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Benefit benefit = (Benefit) obj;
        benefit.getClass();
        return Benefit.a(benefit, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Benefit benefit = (Benefit) obj;
        reverseProtoWriter.getClass();
        benefit.getClass();
        reverseProtoWriter.writeBytes(benefit.unknownFields());
        if (!Intrinsics.e(benefit.getCoupon_code(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, benefit.getCoupon_code());
        }
        if (Intrinsics.e(benefit.getReward_benefit_type(), RewardBenefitType.REWARD_BENEFIT_TYPE_INVALID.INSTANCE)) {
            return;
        }
        RewardBenefitType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, benefit.getReward_benefit_type());
    }
}
