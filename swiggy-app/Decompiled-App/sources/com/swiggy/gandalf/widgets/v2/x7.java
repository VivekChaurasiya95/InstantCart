package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        int iIntValue = 0;
        FloatingProgressButton.ButtonMeta buttonMetaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FloatingProgressButton.Button(textInfoDecode, iIntValue, buttonMetaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                buttonMetaDecode = FloatingProgressButton.ButtonMeta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FloatingProgressButton.Button button = (FloatingProgressButton.Button) obj;
        if (button.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, button.getText());
        }
        if (button.getCorner_radius() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(button.getCorner_radius()));
        }
        if (button.getMeta() != null) {
            FloatingProgressButton.ButtonMeta.ADAPTER.encodeWithTag(protoWriter, 3, button.getMeta());
        }
        protoWriter.writeBytes(button.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FloatingProgressButton.Button button = (FloatingProgressButton.Button) obj;
        int iE = button.unknownFields().e();
        if (button.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, button.getText());
        }
        if (button.getCorner_radius() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(button.getCorner_radius()));
        }
        return button.getMeta() != null ? FloatingProgressButton.ButtonMeta.ADAPTER.encodedSizeWithTag(3, button.getMeta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FloatingProgressButton.Button button = (FloatingProgressButton.Button) obj;
        TextInfo text = button.getText();
        TextInfo textInfoRedact = text != null ? TextInfo.ADAPTER.redact(text) : null;
        FloatingProgressButton.ButtonMeta meta = button.getMeta();
        return FloatingProgressButton.Button.a(button, textInfoRedact, meta != null ? FloatingProgressButton.ButtonMeta.ADAPTER.redact(meta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FloatingProgressButton.Button button = (FloatingProgressButton.Button) obj;
        reverseProtoWriter.writeBytes(button.unknownFields());
        if (button.getMeta() != null) {
            FloatingProgressButton.ButtonMeta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, button.getMeta());
        }
        if (button.getCorner_radius() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(button.getCorner_radius()));
        }
        if (button.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, button.getText());
        }
    }
}
