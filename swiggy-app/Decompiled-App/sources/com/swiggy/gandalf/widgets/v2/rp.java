package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class rp extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ToggleTextOption(textInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ToggleTextOption toggleTextOption = (ToggleTextOption) obj;
        if (toggleTextOption.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, toggleTextOption.getText());
        }
        protoWriter.writeBytes(toggleTextOption.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ToggleTextOption toggleTextOption = (ToggleTextOption) obj;
        int iE = toggleTextOption.unknownFields().e();
        return toggleTextOption.getText() != null ? TextInfo.ADAPTER.encodedSizeWithTag(1, toggleTextOption.getText()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TextInfo text = ((ToggleTextOption) obj).getText();
        return new ToggleTextOption(text != null ? TextInfo.ADAPTER.redact(text) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ToggleTextOption toggleTextOption = (ToggleTextOption) obj;
        reverseProtoWriter.writeBytes(toggleTextOption.unknownFields());
        if (toggleTextOption.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, toggleTextOption.getText());
        }
    }
}
