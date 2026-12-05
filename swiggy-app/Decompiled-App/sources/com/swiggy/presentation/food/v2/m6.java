package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextMessage textMessageDecode = null;
        Icon iconDecode = null;
        CustomBackground customBackgroundDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MarkerComms(textMessageDecode, iconDecode, customBackgroundDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textMessageDecode = TextMessage.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                iconDecode = Icon.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                customBackgroundDecode = CustomBackground.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MarkerComms markerComms = (MarkerComms) obj;
        if (markerComms.getMessage() != null) {
            TextMessage.ADAPTER.encodeWithTag(protoWriter, 1, markerComms.getMessage());
        }
        if (markerComms.getIcon() != null) {
            Icon.ADAPTER.encodeWithTag(protoWriter, 2, markerComms.getIcon());
        }
        if (markerComms.getBackground() != null) {
            CustomBackground.ADAPTER.encodeWithTag(protoWriter, 3, markerComms.getBackground());
        }
        protoWriter.writeBytes(markerComms.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MarkerComms markerComms = (MarkerComms) obj;
        int iE = markerComms.unknownFields().e();
        if (markerComms.getMessage() != null) {
            iE += TextMessage.ADAPTER.encodedSizeWithTag(1, markerComms.getMessage());
        }
        if (markerComms.getIcon() != null) {
            iE += Icon.ADAPTER.encodedSizeWithTag(2, markerComms.getIcon());
        }
        return markerComms.getBackground() != null ? CustomBackground.ADAPTER.encodedSizeWithTag(3, markerComms.getBackground()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MarkerComms markerComms = (MarkerComms) obj;
        TextMessage message = markerComms.getMessage();
        TextMessage textMessageRedact = message != null ? TextMessage.ADAPTER.redact(message) : null;
        Icon icon = markerComms.getIcon();
        Icon iconRedact = icon != null ? Icon.ADAPTER.redact(icon) : null;
        CustomBackground background = markerComms.getBackground();
        return new MarkerComms(textMessageRedact, iconRedact, background != null ? CustomBackground.ADAPTER.redact(background) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MarkerComms markerComms = (MarkerComms) obj;
        reverseProtoWriter.writeBytes(markerComms.unknownFields());
        if (markerComms.getBackground() != null) {
            CustomBackground.ADAPTER.encodeWithTag(reverseProtoWriter, 3, markerComms.getBackground());
        }
        if (markerComms.getIcon() != null) {
            Icon.ADAPTER.encodeWithTag(reverseProtoWriter, 2, markerComms.getIcon());
        }
        if (markerComms.getMessage() != null) {
            TextMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 1, markerComms.getMessage());
        }
    }
}
