package com.swiggy.gandalf.widgets.v2;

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
public final class r9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        PageOffset pageOffsetDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GroupedCardInfo(arrayList, pageOffsetDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(CardInfo.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                pageOffsetDecode = PageOffset.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GroupedCardInfo groupedCardInfo = (GroupedCardInfo) obj;
        CardInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, groupedCardInfo.getCards());
        if (groupedCardInfo.getPage_offset() != null) {
            PageOffset.ADAPTER.encodeWithTag(protoWriter, 2, groupedCardInfo.getPage_offset());
        }
        protoWriter.writeBytes(groupedCardInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GroupedCardInfo groupedCardInfo = (GroupedCardInfo) obj;
        int iEncodedSizeWithTag = CardInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, groupedCardInfo.getCards()) + groupedCardInfo.unknownFields().e();
        return groupedCardInfo.getPage_offset() != null ? PageOffset.ADAPTER.encodedSizeWithTag(2, groupedCardInfo.getPage_offset()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GroupedCardInfo groupedCardInfo = (GroupedCardInfo) obj;
        List listM256redactElements = Internal.m256redactElements(groupedCardInfo.getCards(), CardInfo.ADAPTER);
        PageOffset page_offset = groupedCardInfo.getPage_offset();
        return new GroupedCardInfo(listM256redactElements, page_offset != null ? PageOffset.ADAPTER.redact(page_offset) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GroupedCardInfo groupedCardInfo = (GroupedCardInfo) obj;
        reverseProtoWriter.writeBytes(groupedCardInfo.unknownFields());
        if (groupedCardInfo.getPage_offset() != null) {
            PageOffset.ADAPTER.encodeWithTag(reverseProtoWriter, 2, groupedCardInfo.getPage_offset());
        }
        CardInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, groupedCardInfo.getCards());
    }
}
