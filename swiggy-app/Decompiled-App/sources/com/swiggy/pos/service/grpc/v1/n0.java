package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class n0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TipWarnMessage(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TipWarnMessage tipWarnMessage = (TipWarnMessage) obj;
        if (!Intrinsics.e(tipWarnMessage.getMin_tip_head_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, tipWarnMessage.getMin_tip_head_message());
        }
        if (!Intrinsics.e(tipWarnMessage.getMax_tip_head_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, tipWarnMessage.getMax_tip_head_message());
        }
        if (!Intrinsics.e(tipWarnMessage.getMin_tip_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, tipWarnMessage.getMin_tip_description());
        }
        if (!Intrinsics.e(tipWarnMessage.getMax_tip_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, tipWarnMessage.getMax_tip_description());
        }
        protoWriter.writeBytes(tipWarnMessage.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TipWarnMessage tipWarnMessage = (TipWarnMessage) obj;
        int iE = tipWarnMessage.unknownFields().e();
        if (!Intrinsics.e(tipWarnMessage.getMin_tip_head_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, tipWarnMessage.getMin_tip_head_message());
        }
        if (!Intrinsics.e(tipWarnMessage.getMax_tip_head_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, tipWarnMessage.getMax_tip_head_message());
        }
        if (!Intrinsics.e(tipWarnMessage.getMin_tip_description(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, tipWarnMessage.getMin_tip_description());
        }
        return !Intrinsics.e(tipWarnMessage.getMax_tip_description(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, tipWarnMessage.getMax_tip_description()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TipWarnMessage.a((TipWarnMessage) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TipWarnMessage tipWarnMessage = (TipWarnMessage) obj;
        reverseProtoWriter.writeBytes(tipWarnMessage.unknownFields());
        if (!Intrinsics.e(tipWarnMessage.getMax_tip_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, tipWarnMessage.getMax_tip_description());
        }
        if (!Intrinsics.e(tipWarnMessage.getMin_tip_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, tipWarnMessage.getMin_tip_description());
        }
        if (!Intrinsics.e(tipWarnMessage.getMax_tip_head_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, tipWarnMessage.getMax_tip_head_message());
        }
        if (Intrinsics.e(tipWarnMessage.getMin_tip_head_message(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, tipWarnMessage.getMin_tip_head_message());
    }
}
