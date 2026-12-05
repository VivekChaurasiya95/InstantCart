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
public final class b extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        protoReader.getClass();
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AssignRewardOffersResponse(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(AssignRewardOffersResponse.AssignRewardOfferResponse.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AssignRewardOffersResponse assignRewardOffersResponse = (AssignRewardOffersResponse) obj;
        protoWriter.getClass();
        assignRewardOffersResponse.getClass();
        AssignRewardOffersResponse.AssignRewardOfferResponse.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, assignRewardOffersResponse.getResponses());
        protoWriter.writeBytes(assignRewardOffersResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AssignRewardOffersResponse assignRewardOffersResponse = (AssignRewardOffersResponse) obj;
        assignRewardOffersResponse.getClass();
        return AssignRewardOffersResponse.AssignRewardOfferResponse.ADAPTER.asRepeated().encodedSizeWithTag(1, assignRewardOffersResponse.getResponses()) + assignRewardOffersResponse.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AssignRewardOffersResponse assignRewardOffersResponse = (AssignRewardOffersResponse) obj;
        assignRewardOffersResponse.getClass();
        List listM256redactElements = Internal.m256redactElements(assignRewardOffersResponse.getResponses(), AssignRewardOffersResponse.AssignRewardOfferResponse.ADAPTER);
        ByteString byteString = ByteString.f88811d;
        listM256redactElements.getClass();
        byteString.getClass();
        return new AssignRewardOffersResponse(listM256redactElements, byteString);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AssignRewardOffersResponse assignRewardOffersResponse = (AssignRewardOffersResponse) obj;
        reverseProtoWriter.getClass();
        assignRewardOffersResponse.getClass();
        reverseProtoWriter.writeBytes(assignRewardOffersResponse.unknownFields());
        AssignRewardOffersResponse.AssignRewardOfferResponse.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, assignRewardOffersResponse.getResponses());
    }
}
