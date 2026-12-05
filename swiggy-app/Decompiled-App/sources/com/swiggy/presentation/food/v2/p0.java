package com.swiggy.presentation.food.v2;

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
public final class p0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Style styleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new COCList(arrayList, styleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(COCList.Collection.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                styleDecode = Style.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        COCList cOCList = (COCList) obj;
        COCList.Collection.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, cOCList.getCollection_list());
        if (cOCList.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 2, cOCList.getStyle());
        }
        protoWriter.writeBytes(cOCList.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        COCList cOCList = (COCList) obj;
        int iEncodedSizeWithTag = COCList.Collection.ADAPTER.asRepeated().encodedSizeWithTag(1, cOCList.getCollection_list()) + cOCList.unknownFields().e();
        return cOCList.getStyle() != null ? Style.ADAPTER.encodedSizeWithTag(2, cOCList.getStyle()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        COCList cOCList = (COCList) obj;
        List listM256redactElements = Internal.m256redactElements(cOCList.getCollection_list(), COCList.Collection.ADAPTER);
        Style style = cOCList.getStyle();
        return new COCList(listM256redactElements, style != null ? Style.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        COCList cOCList = (COCList) obj;
        reverseProtoWriter.writeBytes(cOCList.unknownFields());
        if (cOCList.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 2, cOCList.getStyle());
        }
        COCList.Collection.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, cOCList.getCollection_list());
    }
}
