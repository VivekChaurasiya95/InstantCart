package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class hq extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        LinearGradient linearGradientDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TrackToolbarWidget.TopStrip(linearGradientDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TrackToolbarWidget.TopStrip topStrip = (TrackToolbarWidget.TopStrip) obj;
        if (topStrip.getBackground_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 1, topStrip.getBackground_gradient());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 2, topStrip.getComms());
        protoWriter.writeBytes(topStrip.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TrackToolbarWidget.TopStrip topStrip = (TrackToolbarWidget.TopStrip) obj;
        int iE = topStrip.unknownFields().e();
        if (topStrip.getBackground_gradient() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(1, topStrip.getBackground_gradient());
        }
        return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(2, topStrip.getComms()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TrackToolbarWidget.TopStrip topStrip = (TrackToolbarWidget.TopStrip) obj;
        LinearGradient background_gradient = topStrip.getBackground_gradient();
        return TrackToolbarWidget.TopStrip.a(topStrip, background_gradient != null ? LinearGradient.ADAPTER.redact(background_gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TrackToolbarWidget.TopStrip topStrip = (TrackToolbarWidget.TopStrip) obj;
        reverseProtoWriter.writeBytes(topStrip.unknownFields());
        ProtoAdapter.STRING.asRepeated().encodeWithTag(reverseProtoWriter, 2, topStrip.getComms());
        if (topStrip.getBackground_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 1, topStrip.getBackground_gradient());
        }
    }
}
