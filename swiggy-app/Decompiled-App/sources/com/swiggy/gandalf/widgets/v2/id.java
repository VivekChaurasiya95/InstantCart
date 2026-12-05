package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class id extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        LiteMedia.MediaStyle mediaStyleDecode = null;
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LiteMedia(strDecode, mediaStyleDecode, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                mediaStyleDecode = LiteMedia.MediaStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LiteMedia liteMedia = (LiteMedia) obj;
        if (!Intrinsics.e(liteMedia.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, liteMedia.getId());
        }
        if (liteMedia.getStyle() != null) {
            LiteMedia.MediaStyle.ADAPTER.encodeWithTag(protoWriter, 2, liteMedia.getStyle());
        }
        if (liteMedia.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, liteMedia.getCta());
        }
        protoWriter.writeBytes(liteMedia.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LiteMedia liteMedia = (LiteMedia) obj;
        int iE = liteMedia.unknownFields().e();
        if (!Intrinsics.e(liteMedia.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, liteMedia.getId());
        }
        if (liteMedia.getStyle() != null) {
            iE += LiteMedia.MediaStyle.ADAPTER.encodedSizeWithTag(2, liteMedia.getStyle());
        }
        return liteMedia.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(3, liteMedia.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        LiteMedia liteMedia = (LiteMedia) obj;
        LiteMedia.MediaStyle style = liteMedia.getStyle();
        LiteMedia.MediaStyle mediaStyleRedact = style != null ? LiteMedia.MediaStyle.ADAPTER.redact(style) : null;
        Cta cta = liteMedia.getCta();
        return LiteMedia.a(liteMedia, mediaStyleRedact, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LiteMedia liteMedia = (LiteMedia) obj;
        reverseProtoWriter.writeBytes(liteMedia.unknownFields());
        if (liteMedia.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, liteMedia.getCta());
        }
        if (liteMedia.getStyle() != null) {
            LiteMedia.MediaStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, liteMedia.getStyle());
        }
        if (Intrinsics.e(liteMedia.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, liteMedia.getId());
    }
}
