package com.swiggy.discountgateway.reward.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        protoReader.getClass();
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new UnlockRewardOffersResponse(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(UnlockRewardOffersResponse.UnlockRewardOfferResponse.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        UnlockRewardOffersResponse unlockRewardOffersResponse = (UnlockRewardOffersResponse) obj;
        protoWriter.getClass();
        unlockRewardOffersResponse.getClass();
        UnlockRewardOffersResponse.UnlockRewardOfferResponse.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, unlockRewardOffersResponse.getResponses());
        protoWriter.writeBytes(unlockRewardOffersResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        UnlockRewardOffersResponse unlockRewardOffersResponse = (UnlockRewardOffersResponse) obj;
        unlockRewardOffersResponse.getClass();
        return UnlockRewardOffersResponse.UnlockRewardOfferResponse.ADAPTER.asRepeated().encodedSizeWithTag(1, unlockRewardOffersResponse.getResponses()) + unlockRewardOffersResponse.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        UnlockRewardOffersResponse unlockRewardOffersResponse = (UnlockRewardOffersResponse) obj;
        unlockRewardOffersResponse.getClass();
        List listM256redactElements = Internal.m256redactElements(unlockRewardOffersResponse.getResponses(), UnlockRewardOffersResponse.UnlockRewardOfferResponse.ADAPTER);
        ByteString byteString = ByteString.f88811d;
        listM256redactElements.getClass();
        byteString.getClass();
        return new UnlockRewardOffersResponse(listM256redactElements, byteString);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        UnlockRewardOffersResponse unlockRewardOffersResponse = (UnlockRewardOffersResponse) obj;
        reverseProtoWriter.getClass();
        unlockRewardOffersResponse.getClass();
        reverseProtoWriter.writeBytes(unlockRewardOffersResponse.unknownFields());
        UnlockRewardOffersResponse.UnlockRewardOfferResponse.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, unlockRewardOffersResponse.getResponses());
    }
}
