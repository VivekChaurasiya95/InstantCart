package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MarkerCard(itemStyleDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(Marker.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MarkerCard markerCard = (MarkerCard) obj;
        if (markerCard.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 1, markerCard.getItem_style());
        }
        Marker.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, markerCard.getMarkers());
        protoWriter.writeBytes(markerCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MarkerCard markerCard = (MarkerCard) obj;
        int iE = markerCard.unknownFields().e();
        if (markerCard.getItem_style() != null) {
            iE += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(1, markerCard.getItem_style());
        }
        return Marker.ADAPTER.asRepeated().encodedSizeWithTag(2, markerCard.getMarkers()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MarkerCard markerCard = (MarkerCard) obj;
        ImageInfoLayoutCard.ItemStyle item_style = markerCard.getItem_style();
        return new MarkerCard(item_style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(item_style) : null, Internal.m256redactElements(markerCard.getMarkers(), Marker.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MarkerCard markerCard = (MarkerCard) obj;
        reverseProtoWriter.writeBytes(markerCard.unknownFields());
        Marker.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, markerCard.getMarkers());
        if (markerCard.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 1, markerCard.getItem_style());
        }
    }
}
