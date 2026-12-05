package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Padding paddingDecode = null;
        InfoStyle infoStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CtaStyle(paddingDecode, infoStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                paddingDecode = Padding.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                infoStyleDecode = InfoStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CtaStyle ctaStyle = (CtaStyle) obj;
        if (ctaStyle.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 1, ctaStyle.getPadding());
        }
        if (ctaStyle.getStyle() != null) {
            InfoStyle.ADAPTER.encodeWithTag(protoWriter, 2, ctaStyle.getStyle());
        }
        protoWriter.writeBytes(ctaStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CtaStyle ctaStyle = (CtaStyle) obj;
        int iE = ctaStyle.unknownFields().e();
        if (ctaStyle.getPadding() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(1, ctaStyle.getPadding());
        }
        return ctaStyle.getStyle() != null ? InfoStyle.ADAPTER.encodedSizeWithTag(2, ctaStyle.getStyle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CtaStyle ctaStyle = (CtaStyle) obj;
        Padding padding = ctaStyle.getPadding();
        Padding paddingRedact = padding != null ? Padding.ADAPTER.redact(padding) : null;
        InfoStyle style = ctaStyle.getStyle();
        return new CtaStyle(paddingRedact, style != null ? InfoStyle.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CtaStyle ctaStyle = (CtaStyle) obj;
        reverseProtoWriter.writeBytes(ctaStyle.unknownFields());
        if (ctaStyle.getStyle() != null) {
            InfoStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, ctaStyle.getStyle());
        }
        if (ctaStyle.getPadding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 1, ctaStyle.getPadding());
        }
    }
}
