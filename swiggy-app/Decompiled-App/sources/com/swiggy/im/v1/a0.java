package com.swiggy.im.v1;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CustomizedItemCard(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(AnyMessage.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CustomizedItemCard customizedItemCard = (CustomizedItemCard) obj;
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, customizedItemCard.getCards());
        protoWriter.writeBytes(customizedItemCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CustomizedItemCard customizedItemCard = (CustomizedItemCard) obj;
        return AnyMessage.ADAPTER.asRepeated().encodedSizeWithTag(1, customizedItemCard.getCards()) + customizedItemCard.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new CustomizedItemCard(Internal.m256redactElements(((CustomizedItemCard) obj).getCards(), AnyMessage.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CustomizedItemCard customizedItemCard = (CustomizedItemCard) obj;
        reverseProtoWriter.writeBytes(customizedItemCard.unknownFields());
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, customizedItemCard.getCards());
    }
}
