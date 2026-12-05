package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        StylizedText stylizedTextDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StickyBar(stylizedTextDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                stylizedTextDecode = StylizedText.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StickyBar stickyBar = (StickyBar) obj;
        if (stickyBar.getText() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 1, stickyBar.getText());
        }
        protoWriter.writeBytes(stickyBar.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StickyBar stickyBar = (StickyBar) obj;
        int iE = stickyBar.unknownFields().e();
        return stickyBar.getText() != null ? StylizedText.ADAPTER.encodedSizeWithTag(1, stickyBar.getText()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StylizedText text = ((StickyBar) obj).getText();
        return new StickyBar(text != null ? StylizedText.ADAPTER.redact(text) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StickyBar stickyBar = (StickyBar) obj;
        reverseProtoWriter.writeBytes(stickyBar.unknownFields());
        if (stickyBar.getText() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 1, stickyBar.getText());
        }
    }
}
