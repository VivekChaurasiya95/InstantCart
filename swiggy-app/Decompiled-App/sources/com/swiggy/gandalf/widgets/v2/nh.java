package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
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
public final class nh extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        PathwaysInfoCard.ItemStyle itemStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PathwaysInfoCard(arrayList, itemStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(AnyMessage.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                itemStyleDecode = PathwaysInfoCard.ItemStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PathwaysInfoCard pathwaysInfoCard = (PathwaysInfoCard) obj;
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, pathwaysInfoCard.getInfo());
        if (pathwaysInfoCard.getStyle() != null) {
            PathwaysInfoCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 2, pathwaysInfoCard.getStyle());
        }
        protoWriter.writeBytes(pathwaysInfoCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PathwaysInfoCard pathwaysInfoCard = (PathwaysInfoCard) obj;
        int iEncodedSizeWithTag = AnyMessage.ADAPTER.asRepeated().encodedSizeWithTag(1, pathwaysInfoCard.getInfo()) + pathwaysInfoCard.unknownFields().e();
        return pathwaysInfoCard.getStyle() != null ? PathwaysInfoCard.ItemStyle.ADAPTER.encodedSizeWithTag(2, pathwaysInfoCard.getStyle()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PathwaysInfoCard pathwaysInfoCard = (PathwaysInfoCard) obj;
        List listM256redactElements = Internal.m256redactElements(pathwaysInfoCard.getInfo(), AnyMessage.ADAPTER);
        PathwaysInfoCard.ItemStyle style = pathwaysInfoCard.getStyle();
        return new PathwaysInfoCard(listM256redactElements, style != null ? PathwaysInfoCard.ItemStyle.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PathwaysInfoCard pathwaysInfoCard = (PathwaysInfoCard) obj;
        reverseProtoWriter.writeBytes(pathwaysInfoCard.unknownFields());
        if (pathwaysInfoCard.getStyle() != null) {
            PathwaysInfoCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, pathwaysInfoCard.getStyle());
        }
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, pathwaysInfoCard.getInfo());
    }
}
