package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Container.TextStyle textStyleDecode = null;
        Container.TextStyle textStyleDecode2 = null;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Container.Header(strDecode, strDecode2, textStyleDecode, textStyleDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                textStyleDecode = Container.TextStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                textStyleDecode2 = Container.TextStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Container.Header header = (Container.Header) obj;
        if (!Intrinsics.e(header.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, header.getTitle());
        }
        if (!Intrinsics.e(header.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, header.getSubtitle());
        }
        if (header.getTitle_style() != null) {
            Container.TextStyle.ADAPTER.encodeWithTag(protoWriter, 3, header.getTitle_style());
        }
        if (header.getSubtitle_style() != null) {
            Container.TextStyle.ADAPTER.encodeWithTag(protoWriter, 4, header.getSubtitle_style());
        }
        protoWriter.writeBytes(header.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Container.Header header = (Container.Header) obj;
        int iE = header.unknownFields().e();
        if (!Intrinsics.e(header.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, header.getTitle());
        }
        if (!Intrinsics.e(header.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, header.getSubtitle());
        }
        if (header.getTitle_style() != null) {
            iE += Container.TextStyle.ADAPTER.encodedSizeWithTag(3, header.getTitle_style());
        }
        return header.getSubtitle_style() != null ? Container.TextStyle.ADAPTER.encodedSizeWithTag(4, header.getSubtitle_style()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Container.Header header = (Container.Header) obj;
        Container.TextStyle title_style = header.getTitle_style();
        Container.TextStyle textStyleRedact = title_style != null ? Container.TextStyle.ADAPTER.redact(title_style) : null;
        Container.TextStyle subtitle_style = header.getSubtitle_style();
        return Container.Header.a(header, textStyleRedact, subtitle_style != null ? Container.TextStyle.ADAPTER.redact(subtitle_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Container.Header header = (Container.Header) obj;
        reverseProtoWriter.writeBytes(header.unknownFields());
        if (header.getSubtitle_style() != null) {
            Container.TextStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, header.getSubtitle_style());
        }
        if (header.getTitle_style() != null) {
            Container.TextStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, header.getTitle_style());
        }
        if (!Intrinsics.e(header.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, header.getSubtitle());
        }
        if (Intrinsics.e(header.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, header.getTitle());
    }
}
