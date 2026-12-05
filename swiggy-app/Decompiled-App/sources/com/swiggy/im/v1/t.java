package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CompositeMediaLayoutCard(arrayList, itemStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(CardInfo.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CompositeMediaLayoutCard compositeMediaLayoutCard = (CompositeMediaLayoutCard) obj;
        CardInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, compositeMediaLayoutCard.getInfo());
        if (compositeMediaLayoutCard.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 2, compositeMediaLayoutCard.getStyle());
        }
        protoWriter.writeBytes(compositeMediaLayoutCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CompositeMediaLayoutCard compositeMediaLayoutCard = (CompositeMediaLayoutCard) obj;
        int iEncodedSizeWithTag = CardInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, compositeMediaLayoutCard.getInfo()) + compositeMediaLayoutCard.unknownFields().e();
        return compositeMediaLayoutCard.getStyle() != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(2, compositeMediaLayoutCard.getStyle()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CompositeMediaLayoutCard compositeMediaLayoutCard = (CompositeMediaLayoutCard) obj;
        List listM256redactElements = Internal.m256redactElements(compositeMediaLayoutCard.getInfo(), CardInfo.ADAPTER);
        ImageInfoLayoutCard.ItemStyle style = compositeMediaLayoutCard.getStyle();
        return new CompositeMediaLayoutCard(listM256redactElements, style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CompositeMediaLayoutCard compositeMediaLayoutCard = (CompositeMediaLayoutCard) obj;
        reverseProtoWriter.writeBytes(compositeMediaLayoutCard.unknownFields());
        if (compositeMediaLayoutCard.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, compositeMediaLayoutCard.getStyle());
        }
        CardInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, compositeMediaLayoutCard.getInfo());
    }
}
