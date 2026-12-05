package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BlackZone(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        BlackZone blackZone = (BlackZone) obj;
        if (!Intrinsics.e(blackZone.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, blackZone.getTitle());
        }
        if (!Intrinsics.e(blackZone.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, blackZone.getMessage());
        }
        protoWriter.writeBytes(blackZone.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BlackZone blackZone = (BlackZone) obj;
        int iE = blackZone.unknownFields().e();
        if (!Intrinsics.e(blackZone.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, blackZone.getTitle());
        }
        return !Intrinsics.e(blackZone.getMessage(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, blackZone.getMessage()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return BlackZone.a((BlackZone) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BlackZone blackZone = (BlackZone) obj;
        reverseProtoWriter.writeBytes(blackZone.unknownFields());
        if (!Intrinsics.e(blackZone.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, blackZone.getMessage());
        }
        if (Intrinsics.e(blackZone.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, blackZone.getTitle());
    }
}
