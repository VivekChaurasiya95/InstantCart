package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Deal.StatusComm(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Deal.StatusComm statusComm = (Deal.StatusComm) obj;
        if (!Intrinsics.e(statusComm.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, statusComm.getText());
        }
        if (!Intrinsics.e(statusComm.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, statusComm.getText_color());
        }
        if (!Intrinsics.e(statusComm.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, statusComm.getIcon());
        }
        protoWriter.writeBytes(statusComm.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Deal.StatusComm statusComm = (Deal.StatusComm) obj;
        int iE = statusComm.unknownFields().e();
        if (!Intrinsics.e(statusComm.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, statusComm.getText());
        }
        if (!Intrinsics.e(statusComm.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, statusComm.getText_color());
        }
        return !Intrinsics.e(statusComm.getIcon(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, statusComm.getIcon()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Deal.StatusComm.a((Deal.StatusComm) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Deal.StatusComm statusComm = (Deal.StatusComm) obj;
        reverseProtoWriter.writeBytes(statusComm.unknownFields());
        if (!Intrinsics.e(statusComm.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, statusComm.getIcon());
        }
        if (!Intrinsics.e(statusComm.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, statusComm.getText_color());
        }
        if (Intrinsics.e(statusComm.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, statusComm.getText());
    }
}
