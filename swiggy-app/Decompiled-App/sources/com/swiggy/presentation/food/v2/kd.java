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
public final class kd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TrackCroutonWidget(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(TrackCrouton.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TrackCroutonWidget trackCroutonWidget = (TrackCroutonWidget) obj;
        TrackCrouton.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, trackCroutonWidget.getTrack());
        protoWriter.writeBytes(trackCroutonWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TrackCroutonWidget trackCroutonWidget = (TrackCroutonWidget) obj;
        return TrackCrouton.ADAPTER.asRepeated().encodedSizeWithTag(1, trackCroutonWidget.getTrack()) + trackCroutonWidget.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new TrackCroutonWidget(Internal.m256redactElements(((TrackCroutonWidget) obj).getTrack(), TrackCrouton.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TrackCroutonWidget trackCroutonWidget = (TrackCroutonWidget) obj;
        reverseProtoWriter.writeBytes(trackCroutonWidget.unknownFields());
        TrackCrouton.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, trackCroutonWidget.getTrack());
    }
}
