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
public final class od extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        LotteInfoLayoutCard.ItemStyle itemStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LotteInfoLayoutCard(arrayList, itemStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(LotteInfoLayoutCard.LotteCardInfo.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                itemStyleDecode = LotteInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LotteInfoLayoutCard lotteInfoLayoutCard = (LotteInfoLayoutCard) obj;
        LotteInfoLayoutCard.LotteCardInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, lotteInfoLayoutCard.getInfo());
        if (lotteInfoLayoutCard.getStyle() != null) {
            LotteInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 2, lotteInfoLayoutCard.getStyle());
        }
        protoWriter.writeBytes(lotteInfoLayoutCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LotteInfoLayoutCard lotteInfoLayoutCard = (LotteInfoLayoutCard) obj;
        int iEncodedSizeWithTag = LotteInfoLayoutCard.LotteCardInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, lotteInfoLayoutCard.getInfo()) + lotteInfoLayoutCard.unknownFields().e();
        return lotteInfoLayoutCard.getStyle() != null ? LotteInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(2, lotteInfoLayoutCard.getStyle()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        LotteInfoLayoutCard lotteInfoLayoutCard = (LotteInfoLayoutCard) obj;
        List listM256redactElements = Internal.m256redactElements(lotteInfoLayoutCard.getInfo(), LotteInfoLayoutCard.LotteCardInfo.ADAPTER);
        LotteInfoLayoutCard.ItemStyle style = lotteInfoLayoutCard.getStyle();
        return new LotteInfoLayoutCard(listM256redactElements, style != null ? LotteInfoLayoutCard.ItemStyle.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LotteInfoLayoutCard lotteInfoLayoutCard = (LotteInfoLayoutCard) obj;
        reverseProtoWriter.writeBytes(lotteInfoLayoutCard.unknownFields());
        if (lotteInfoLayoutCard.getStyle() != null) {
            LotteInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, lotteInfoLayoutCard.getStyle());
        }
        LotteInfoLayoutCard.LotteCardInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, lotteInfoLayoutCard.getInfo());
    }
}
