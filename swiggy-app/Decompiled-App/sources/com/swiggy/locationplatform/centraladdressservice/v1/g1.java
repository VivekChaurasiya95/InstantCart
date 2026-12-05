package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        UserType userTypeDecode = UserType.USER_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new UploaderInfo(strDecode, strDecode2, userTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    userTypeDecode = UserType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        UploaderInfo uploaderInfo = (UploaderInfo) obj;
        if (!Intrinsics.e(uploaderInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, uploaderInfo.getId());
        }
        if (!Intrinsics.e(uploaderInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, uploaderInfo.getName());
        }
        if (!Intrinsics.e(uploaderInfo.getUser_type(), UserType.USER_TYPE_INVALID.INSTANCE)) {
            UserType.ADAPTER.encodeWithTag(protoWriter, 3, uploaderInfo.getUser_type());
        }
        protoWriter.writeBytes(uploaderInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        UploaderInfo uploaderInfo = (UploaderInfo) obj;
        int iE = uploaderInfo.unknownFields().e();
        if (!Intrinsics.e(uploaderInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, uploaderInfo.getId());
        }
        if (!Intrinsics.e(uploaderInfo.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, uploaderInfo.getName());
        }
        return !Intrinsics.e(uploaderInfo.getUser_type(), UserType.USER_TYPE_INVALID.INSTANCE) ? UserType.ADAPTER.encodedSizeWithTag(3, uploaderInfo.getUser_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return UploaderInfo.a((UploaderInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        UploaderInfo uploaderInfo = (UploaderInfo) obj;
        reverseProtoWriter.writeBytes(uploaderInfo.unknownFields());
        if (!Intrinsics.e(uploaderInfo.getUser_type(), UserType.USER_TYPE_INVALID.INSTANCE)) {
            UserType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, uploaderInfo.getUser_type());
        }
        if (!Intrinsics.e(uploaderInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, uploaderInfo.getName());
        }
        if (Intrinsics.e(uploaderInfo.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, uploaderInfo.getId());
    }
}
