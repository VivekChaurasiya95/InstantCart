package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class xd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        LotteInfoLayoutCard lotteInfoLayoutCardDecode = null;
        AnimationConfig animationConfigDecode = null;
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LoyaltyActionEntryPoint(lotteInfoLayoutCardDecode, animationConfigDecode, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                lotteInfoLayoutCardDecode = LotteInfoLayoutCard.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                animationConfigDecode = AnimationConfig.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LoyaltyActionEntryPoint loyaltyActionEntryPoint = (LoyaltyActionEntryPoint) obj;
        if (loyaltyActionEntryPoint.getInfo() != null) {
            LotteInfoLayoutCard.ADAPTER.encodeWithTag(protoWriter, 1, loyaltyActionEntryPoint.getInfo());
        }
        if (loyaltyActionEntryPoint.getAnimation_type() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(protoWriter, 2, loyaltyActionEntryPoint.getAnimation_type());
        }
        if (loyaltyActionEntryPoint.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, loyaltyActionEntryPoint.getCta());
        }
        protoWriter.writeBytes(loyaltyActionEntryPoint.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LoyaltyActionEntryPoint loyaltyActionEntryPoint = (LoyaltyActionEntryPoint) obj;
        int iE = loyaltyActionEntryPoint.unknownFields().e();
        if (loyaltyActionEntryPoint.getInfo() != null) {
            iE += LotteInfoLayoutCard.ADAPTER.encodedSizeWithTag(1, loyaltyActionEntryPoint.getInfo());
        }
        if (loyaltyActionEntryPoint.getAnimation_type() != null) {
            iE += AnimationConfig.ADAPTER.encodedSizeWithTag(2, loyaltyActionEntryPoint.getAnimation_type());
        }
        return loyaltyActionEntryPoint.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(3, loyaltyActionEntryPoint.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        LoyaltyActionEntryPoint loyaltyActionEntryPoint = (LoyaltyActionEntryPoint) obj;
        LotteInfoLayoutCard info = loyaltyActionEntryPoint.getInfo();
        LotteInfoLayoutCard lotteInfoLayoutCardRedact = info != null ? LotteInfoLayoutCard.ADAPTER.redact(info) : null;
        AnimationConfig animation_type = loyaltyActionEntryPoint.getAnimation_type();
        AnimationConfig animationConfigRedact = animation_type != null ? AnimationConfig.ADAPTER.redact(animation_type) : null;
        Cta cta = loyaltyActionEntryPoint.getCta();
        return new LoyaltyActionEntryPoint(lotteInfoLayoutCardRedact, animationConfigRedact, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LoyaltyActionEntryPoint loyaltyActionEntryPoint = (LoyaltyActionEntryPoint) obj;
        reverseProtoWriter.writeBytes(loyaltyActionEntryPoint.unknownFields());
        if (loyaltyActionEntryPoint.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, loyaltyActionEntryPoint.getCta());
        }
        if (loyaltyActionEntryPoint.getAnimation_type() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 2, loyaltyActionEntryPoint.getAnimation_type());
        }
        if (loyaltyActionEntryPoint.getInfo() != null) {
            LotteInfoLayoutCard.ADAPTER.encodeWithTag(reverseProtoWriter, 1, loyaltyActionEntryPoint.getInfo());
        }
    }
}
