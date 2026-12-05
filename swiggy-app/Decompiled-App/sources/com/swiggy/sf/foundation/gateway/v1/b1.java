package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new UserServiceInfo(zBooleanValue, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        UserServiceInfo userServiceInfo = (UserServiceInfo) obj;
        if (userServiceInfo.getSwiggy_one_abuse_breach()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(userServiceInfo.getSwiggy_one_abuse_breach()));
        }
        if (!Intrinsics.e(userServiceInfo.getSwiggy_one_device_limit(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, userServiceInfo.getSwiggy_one_device_limit());
        }
        protoWriter.writeBytes(userServiceInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        UserServiceInfo userServiceInfo = (UserServiceInfo) obj;
        int iE = userServiceInfo.unknownFields().e();
        if (userServiceInfo.getSwiggy_one_abuse_breach()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(userServiceInfo.getSwiggy_one_abuse_breach()));
        }
        return !Intrinsics.e(userServiceInfo.getSwiggy_one_device_limit(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, userServiceInfo.getSwiggy_one_device_limit()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return UserServiceInfo.a((UserServiceInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        UserServiceInfo userServiceInfo = (UserServiceInfo) obj;
        reverseProtoWriter.writeBytes(userServiceInfo.unknownFields());
        if (!Intrinsics.e(userServiceInfo.getSwiggy_one_device_limit(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, userServiceInfo.getSwiggy_one_device_limit());
        }
        if (userServiceInfo.getSwiggy_one_abuse_breach()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(userServiceInfo.getSwiggy_one_abuse_breach()));
        }
    }
}
