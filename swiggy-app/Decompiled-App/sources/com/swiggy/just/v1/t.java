package com.swiggy.just.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Macro.Header(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Macro.Header header = (Macro.Header) obj;
        if (!Intrinsics.e(header.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, header.getIcon());
        }
        if (!Intrinsics.e(header.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, header.getTitle());
        }
        protoWriter.writeBytes(header.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Macro.Header header = (Macro.Header) obj;
        int iE = header.unknownFields().e();
        if (!Intrinsics.e(header.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, header.getIcon());
        }
        return !Intrinsics.e(header.getTitle(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, header.getTitle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Macro.Header.a((Macro.Header) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Macro.Header header = (Macro.Header) obj;
        reverseProtoWriter.writeBytes(header.unknownFields());
        if (!Intrinsics.e(header.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, header.getTitle());
        }
        if (Intrinsics.e(header.getIcon(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, header.getIcon());
    }
}
