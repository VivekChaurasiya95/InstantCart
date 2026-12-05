package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        UserServiceInfo userServiceInfoDecode = null;
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new UserServiceResponse(userServiceInfoDecode, strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                userServiceInfoDecode = UserServiceInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        UserServiceResponse userServiceResponse = (UserServiceResponse) obj;
        if (userServiceResponse.getInfo() != null) {
            UserServiceInfo.ADAPTER.encodeWithTag(protoWriter, 1, userServiceResponse.getInfo());
        }
        if (!Intrinsics.e(userServiceResponse.getTid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, userServiceResponse.getTid());
        }
        if (!Intrinsics.e(userServiceResponse.getSid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, userServiceResponse.getSid());
        }
        if (!Intrinsics.e(userServiceResponse.getDevice_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, userServiceResponse.getDevice_id());
        }
        protoWriter.writeBytes(userServiceResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        UserServiceResponse userServiceResponse = (UserServiceResponse) obj;
        int iE = userServiceResponse.unknownFields().e();
        if (userServiceResponse.getInfo() != null) {
            iE += UserServiceInfo.ADAPTER.encodedSizeWithTag(1, userServiceResponse.getInfo());
        }
        if (!Intrinsics.e(userServiceResponse.getTid(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, userServiceResponse.getTid());
        }
        if (!Intrinsics.e(userServiceResponse.getSid(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, userServiceResponse.getSid());
        }
        return !Intrinsics.e(userServiceResponse.getDevice_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, userServiceResponse.getDevice_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        UserServiceResponse userServiceResponse = (UserServiceResponse) obj;
        UserServiceInfo info = userServiceResponse.getInfo();
        return UserServiceResponse.a(userServiceResponse, info != null ? UserServiceInfo.ADAPTER.redact(info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        UserServiceResponse userServiceResponse = (UserServiceResponse) obj;
        reverseProtoWriter.writeBytes(userServiceResponse.unknownFields());
        if (!Intrinsics.e(userServiceResponse.getDevice_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, userServiceResponse.getDevice_id());
        }
        if (!Intrinsics.e(userServiceResponse.getSid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, userServiceResponse.getSid());
        }
        if (!Intrinsics.e(userServiceResponse.getTid(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, userServiceResponse.getTid());
        }
        if (userServiceResponse.getInfo() != null) {
            UserServiceInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, userServiceResponse.getInfo());
        }
    }
}
