package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Slot(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        Slot slot = (Slot) obj;
        if (!Intrinsics.e(slot.getFrom(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, slot.getFrom());
        }
        if (!Intrinsics.e(slot.getTo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, slot.getTo());
        }
        protoWriter.writeBytes(slot.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Slot slot = (Slot) obj;
        int iE = slot.unknownFields().e();
        if (!Intrinsics.e(slot.getFrom(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, slot.getFrom());
        }
        return !Intrinsics.e(slot.getTo(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, slot.getTo()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Slot.a((Slot) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Slot slot = (Slot) obj;
        reverseProtoWriter.writeBytes(slot.unknownFields());
        if (!Intrinsics.e(slot.getTo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, slot.getTo());
        }
        if (Intrinsics.e(slot.getFrom(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, slot.getFrom());
    }
}
