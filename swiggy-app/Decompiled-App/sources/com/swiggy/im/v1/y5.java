package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new UserPass.Comms(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        UserPass.Comms comms = (UserPass.Comms) obj;
        if (!Intrinsics.e(comms.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, comms.getTitle());
        }
        if (!Intrinsics.e(comms.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, comms.getDescription());
        }
        protoWriter.writeBytes(comms.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        UserPass.Comms comms = (UserPass.Comms) obj;
        int iE = comms.unknownFields().e();
        if (!Intrinsics.e(comms.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, comms.getTitle());
        }
        return !Intrinsics.e(comms.getDescription(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, comms.getDescription()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return UserPass.Comms.a((UserPass.Comms) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        UserPass.Comms comms = (UserPass.Comms) obj;
        reverseProtoWriter.writeBytes(comms.unknownFields());
        if (!Intrinsics.e(comms.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, comms.getDescription());
        }
        if (Intrinsics.e(comms.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, comms.getTitle());
    }
}
