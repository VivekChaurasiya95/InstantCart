package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class mb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Padding paddingDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new InlineSeparatorConfig.InlineSeparatorConfigStyle(paddingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                paddingDecode = Padding.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InlineSeparatorConfig.InlineSeparatorConfigStyle inlineSeparatorConfigStyle = (InlineSeparatorConfig.InlineSeparatorConfigStyle) obj;
        if (inlineSeparatorConfigStyle.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 1, inlineSeparatorConfigStyle.getPadding());
        }
        protoWriter.writeBytes(inlineSeparatorConfigStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InlineSeparatorConfig.InlineSeparatorConfigStyle inlineSeparatorConfigStyle = (InlineSeparatorConfig.InlineSeparatorConfigStyle) obj;
        int iE = inlineSeparatorConfigStyle.unknownFields().e();
        return inlineSeparatorConfigStyle.getPadding() != null ? Padding.ADAPTER.encodedSizeWithTag(1, inlineSeparatorConfigStyle.getPadding()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Padding padding = ((InlineSeparatorConfig.InlineSeparatorConfigStyle) obj).getPadding();
        return new InlineSeparatorConfig.InlineSeparatorConfigStyle(padding != null ? Padding.ADAPTER.redact(padding) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InlineSeparatorConfig.InlineSeparatorConfigStyle inlineSeparatorConfigStyle = (InlineSeparatorConfig.InlineSeparatorConfigStyle) obj;
        reverseProtoWriter.writeBytes(inlineSeparatorConfigStyle.unknownFields());
        if (inlineSeparatorConfigStyle.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 1, inlineSeparatorConfigStyle.getPadding());
        }
    }
}
