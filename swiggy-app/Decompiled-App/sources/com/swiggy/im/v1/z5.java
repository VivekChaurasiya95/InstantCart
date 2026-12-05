package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        UserPass.Comms commsDecode = null;
        int iIntValue = 0;
        int iIntValue2 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new UserPass(strDecode, iIntValue, iIntValue2, commsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                iIntValue = ProtoAdapter.UINT32.decode(protoReader).intValue();
            } else if (iNextTag == 3) {
                iIntValue2 = ProtoAdapter.UINT32.decode(protoReader).intValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                commsDecode = UserPass.Comms.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        UserPass userPass = (UserPass) obj;
        if (!Intrinsics.e(userPass.getSpin_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, userPass.getSpin_id());
        }
        if (userPass.getMax_usage() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(protoWriter, 2, Integer.valueOf(userPass.getMax_usage()));
        }
        if (userPass.getRedeemed_count() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(protoWriter, 3, Integer.valueOf(userPass.getRedeemed_count()));
        }
        if (userPass.getComms() != null) {
            UserPass.Comms.ADAPTER.encodeWithTag(protoWriter, 4, userPass.getComms());
        }
        protoWriter.writeBytes(userPass.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        UserPass userPass = (UserPass) obj;
        int iE = userPass.unknownFields().e();
        if (!Intrinsics.e(userPass.getSpin_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, userPass.getSpin_id());
        }
        if (userPass.getMax_usage() != 0) {
            iE += ProtoAdapter.UINT32.encodedSizeWithTag(2, Integer.valueOf(userPass.getMax_usage()));
        }
        if (userPass.getRedeemed_count() != 0) {
            iE += ProtoAdapter.UINT32.encodedSizeWithTag(3, Integer.valueOf(userPass.getRedeemed_count()));
        }
        return userPass.getComms() != null ? UserPass.Comms.ADAPTER.encodedSizeWithTag(4, userPass.getComms()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        UserPass userPass = (UserPass) obj;
        UserPass.Comms comms = userPass.getComms();
        return UserPass.a(userPass, comms != null ? UserPass.Comms.ADAPTER.redact(comms) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        UserPass userPass = (UserPass) obj;
        reverseProtoWriter.writeBytes(userPass.unknownFields());
        if (userPass.getComms() != null) {
            UserPass.Comms.ADAPTER.encodeWithTag(reverseProtoWriter, 4, userPass.getComms());
        }
        if (userPass.getRedeemed_count() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(userPass.getRedeemed_count()));
        }
        if (userPass.getMax_usage() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(userPass.getMax_usage()));
        }
        if (Intrinsics.e(userPass.getSpin_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, userPass.getSpin_id());
    }
}
