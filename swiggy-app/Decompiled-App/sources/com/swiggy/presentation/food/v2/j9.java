package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RawCrossSellItems(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(RawItem.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RawCrossSellItems rawCrossSellItems = (RawCrossSellItems) obj;
        RawItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, rawCrossSellItems.getRaw_child_items());
        protoWriter.writeBytes(rawCrossSellItems.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RawCrossSellItems rawCrossSellItems = (RawCrossSellItems) obj;
        return RawItem.ADAPTER.asRepeated().encodedSizeWithTag(1, rawCrossSellItems.getRaw_child_items()) + rawCrossSellItems.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new RawCrossSellItems(Internal.m256redactElements(((RawCrossSellItems) obj).getRaw_child_items(), RawItem.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RawCrossSellItems rawCrossSellItems = (RawCrossSellItems) obj;
        reverseProtoWriter.writeBytes(rawCrossSellItems.unknownFields());
        RawItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, rawCrossSellItems.getRaw_child_items());
    }
}
