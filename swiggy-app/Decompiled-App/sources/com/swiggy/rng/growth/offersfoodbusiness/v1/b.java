package com.swiggy.rng.growth.offersfoodbusiness.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AggregatedDiscountInfoV4(arrayList, arrayList2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(AggregatedDiscountInfoV3.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList2.add(OfferComm.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = (AggregatedDiscountInfoV4) obj;
        AggregatedDiscountInfoV3.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, aggregatedDiscountInfoV4.getDiscount_infos());
        OfferComm.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, aggregatedDiscountInfoV4.getOffer_comms());
        protoWriter.writeBytes(aggregatedDiscountInfoV4.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = (AggregatedDiscountInfoV4) obj;
        return OfferComm.ADAPTER.asRepeated().encodedSizeWithTag(2, aggregatedDiscountInfoV4.getOffer_comms()) + AggregatedDiscountInfoV3.ADAPTER.asRepeated().encodedSizeWithTag(1, aggregatedDiscountInfoV4.getDiscount_infos()) + aggregatedDiscountInfoV4.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = (AggregatedDiscountInfoV4) obj;
        return new AggregatedDiscountInfoV4(Internal.m256redactElements(aggregatedDiscountInfoV4.getDiscount_infos(), AggregatedDiscountInfoV3.ADAPTER), Internal.m256redactElements(aggregatedDiscountInfoV4.getOffer_comms(), OfferComm.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = (AggregatedDiscountInfoV4) obj;
        reverseProtoWriter.writeBytes(aggregatedDiscountInfoV4.unknownFields());
        OfferComm.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, aggregatedDiscountInfoV4.getOffer_comms());
        AggregatedDiscountInfoV3.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, aggregatedDiscountInfoV4.getDiscount_infos());
    }
}
