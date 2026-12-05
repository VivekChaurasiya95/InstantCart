package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import j$.time.Instant;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Instant instantDecode = null;
        TextBoxV2 textBoxV2Decode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CriticalCommsWidget.OverlaySection(strDecode, instantDecode, textBoxV2Decode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                instantDecode = ProtoAdapter.INSTANT.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                textBoxV2Decode = TextBoxV2.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CriticalCommsWidget.OverlaySection overlaySection = (CriticalCommsWidget.OverlaySection) obj;
        if (!Intrinsics.e(overlaySection.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, overlaySection.getImage());
        }
        if (overlaySection.getEnd_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(protoWriter, 2, overlaySection.getEnd_time());
        }
        if (overlaySection.getText() != null) {
            TextBoxV2.ADAPTER.encodeWithTag(protoWriter, 3, overlaySection.getText());
        }
        protoWriter.writeBytes(overlaySection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CriticalCommsWidget.OverlaySection overlaySection = (CriticalCommsWidget.OverlaySection) obj;
        int iE = overlaySection.unknownFields().e();
        if (!Intrinsics.e(overlaySection.getImage(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, overlaySection.getImage());
        }
        if (overlaySection.getEnd_time() != null) {
            iE += ProtoAdapter.INSTANT.encodedSizeWithTag(2, overlaySection.getEnd_time());
        }
        return overlaySection.getText() != null ? TextBoxV2.ADAPTER.encodedSizeWithTag(3, overlaySection.getText()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CriticalCommsWidget.OverlaySection overlaySection = (CriticalCommsWidget.OverlaySection) obj;
        Instant end_time = overlaySection.getEnd_time();
        Instant instantRedact = end_time != null ? ProtoAdapter.INSTANT.redact(end_time) : null;
        TextBoxV2 text = overlaySection.getText();
        return CriticalCommsWidget.OverlaySection.a(overlaySection, instantRedact, text != null ? TextBoxV2.ADAPTER.redact(text) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CriticalCommsWidget.OverlaySection overlaySection = (CriticalCommsWidget.OverlaySection) obj;
        reverseProtoWriter.writeBytes(overlaySection.unknownFields());
        if (overlaySection.getText() != null) {
            TextBoxV2.ADAPTER.encodeWithTag(reverseProtoWriter, 3, overlaySection.getText());
        }
        if (overlaySection.getEnd_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(reverseProtoWriter, 2, overlaySection.getEnd_time());
        }
        if (Intrinsics.e(overlaySection.getImage(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, overlaySection.getImage());
    }
}
