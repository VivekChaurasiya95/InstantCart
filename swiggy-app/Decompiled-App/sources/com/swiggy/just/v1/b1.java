package com.swiggy.just.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation.PreBookInfo(arrayList, arrayList2, arrayList3, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(Variation.PreBookInfo.PriceDetails.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                arrayList2.add(Variation.PreBookInfo.PriceDetails.ADAPTER.decode(protoReader));
            } else if (iNextTag == 3) {
                arrayList3.add(Variation.PreBookInfo.PriceDetails.ADAPTER.decode(protoReader));
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation.PreBookInfo preBookInfo = (Variation.PreBookInfo) obj;
        ProtoAdapter<Variation.PreBookInfo.PriceDetails> protoAdapter = Variation.PreBookInfo.PriceDetails.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, preBookInfo.getPrice_details());
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, preBookInfo.getBooking_price_details());
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, preBookInfo.getPending_price_details());
        if (preBookInfo.getShow_half_card()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(preBookInfo.getShow_half_card()));
        }
        protoWriter.writeBytes(preBookInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation.PreBookInfo preBookInfo = (Variation.PreBookInfo) obj;
        int iE = preBookInfo.unknownFields().e();
        ProtoAdapter<Variation.PreBookInfo.PriceDetails> protoAdapter = Variation.PreBookInfo.PriceDetails.ADAPTER;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(3, preBookInfo.getPending_price_details()) + protoAdapter.asRepeated().encodedSizeWithTag(2, preBookInfo.getBooking_price_details()) + protoAdapter.asRepeated().encodedSizeWithTag(1, preBookInfo.getPrice_details()) + iE;
        return preBookInfo.getShow_half_card() ? ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(preBookInfo.getShow_half_card())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Variation.PreBookInfo preBookInfo = (Variation.PreBookInfo) obj;
        List<Variation.PreBookInfo.PriceDetails> price_details = preBookInfo.getPrice_details();
        ProtoAdapter<Variation.PreBookInfo.PriceDetails> protoAdapter = Variation.PreBookInfo.PriceDetails.ADAPTER;
        return Variation.PreBookInfo.a(preBookInfo, Internal.m256redactElements(price_details, protoAdapter), Internal.m256redactElements(preBookInfo.getBooking_price_details(), protoAdapter), Internal.m256redactElements(preBookInfo.getPending_price_details(), protoAdapter), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation.PreBookInfo preBookInfo = (Variation.PreBookInfo) obj;
        reverseProtoWriter.writeBytes(preBookInfo.unknownFields());
        if (preBookInfo.getShow_half_card()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(preBookInfo.getShow_half_card()));
        }
        ProtoAdapter<Variation.PreBookInfo.PriceDetails> protoAdapter = Variation.PreBookInfo.PriceDetails.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 3, preBookInfo.getPending_price_details());
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 2, preBookInfo.getBooking_price_details());
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 1, preBookInfo.getPrice_details());
    }
}
