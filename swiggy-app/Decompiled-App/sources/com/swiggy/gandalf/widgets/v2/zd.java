package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class zd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        StylizedText stylizedTextDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MapOverlay(stylizedTextDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                stylizedTextDecode = StylizedText.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(TextBlock.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MapOverlay mapOverlay = (MapOverlay) obj;
        if (mapOverlay.getTitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 1, mapOverlay.getTitle());
        }
        TextBlock.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, mapOverlay.getCallouts());
        protoWriter.writeBytes(mapOverlay.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MapOverlay mapOverlay = (MapOverlay) obj;
        int iE = mapOverlay.unknownFields().e();
        if (mapOverlay.getTitle() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(1, mapOverlay.getTitle());
        }
        return TextBlock.ADAPTER.asRepeated().encodedSizeWithTag(2, mapOverlay.getCallouts()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MapOverlay mapOverlay = (MapOverlay) obj;
        StylizedText title = mapOverlay.getTitle();
        return new MapOverlay(title != null ? StylizedText.ADAPTER.redact(title) : null, Internal.m256redactElements(mapOverlay.getCallouts(), TextBlock.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MapOverlay mapOverlay = (MapOverlay) obj;
        reverseProtoWriter.writeBytes(mapOverlay.unknownFields());
        TextBlock.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, mapOverlay.getCallouts());
        if (mapOverlay.getTitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 1, mapOverlay.getTitle());
        }
    }
}
