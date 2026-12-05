package com.swiggy.presentation.food.v2;

import com.google.type.LatLng;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        GroupUserType groupUserTypeDecode = GroupUserType.GROUP_USER_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        LatLng latLngDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GroupCartInfo(strDecode, groupUserTypeDecode, iIntValue, strDecode2, latLngDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                try {
                    groupUserTypeDecode = GroupUserType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 3) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 4) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                latLngDecode = LatLng.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GroupCartInfo groupCartInfo = (GroupCartInfo) obj;
        if (!Intrinsics.e(groupCartInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, groupCartInfo.getTitle());
        }
        if (!Intrinsics.e(groupCartInfo.getGroup_user_type(), GroupUserType.GROUP_USER_TYPE_INVALID.INSTANCE)) {
            GroupUserType.ADAPTER.encodeWithTag(protoWriter, 2, groupCartInfo.getGroup_user_type());
        }
        if (groupCartInfo.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(groupCartInfo.getStatus_code()));
        }
        if (!Intrinsics.e(groupCartInfo.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, groupCartInfo.getStatus_message());
        }
        if (groupCartInfo.getHost_location() != null) {
            LatLng.ADAPTER.encodeWithTag(protoWriter, 5, groupCartInfo.getHost_location());
        }
        protoWriter.writeBytes(groupCartInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GroupCartInfo groupCartInfo = (GroupCartInfo) obj;
        int iE = groupCartInfo.unknownFields().e();
        if (!Intrinsics.e(groupCartInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, groupCartInfo.getTitle());
        }
        if (!Intrinsics.e(groupCartInfo.getGroup_user_type(), GroupUserType.GROUP_USER_TYPE_INVALID.INSTANCE)) {
            iE += GroupUserType.ADAPTER.encodedSizeWithTag(2, groupCartInfo.getGroup_user_type());
        }
        if (groupCartInfo.getStatus_code() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(groupCartInfo.getStatus_code()));
        }
        if (!Intrinsics.e(groupCartInfo.getStatus_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, groupCartInfo.getStatus_message());
        }
        return groupCartInfo.getHost_location() != null ? LatLng.ADAPTER.encodedSizeWithTag(5, groupCartInfo.getHost_location()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GroupCartInfo groupCartInfo = (GroupCartInfo) obj;
        LatLng host_location = groupCartInfo.getHost_location();
        return GroupCartInfo.a(groupCartInfo, host_location != null ? LatLng.ADAPTER.redact(host_location) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GroupCartInfo groupCartInfo = (GroupCartInfo) obj;
        reverseProtoWriter.writeBytes(groupCartInfo.unknownFields());
        if (groupCartInfo.getHost_location() != null) {
            LatLng.ADAPTER.encodeWithTag(reverseProtoWriter, 5, groupCartInfo.getHost_location());
        }
        if (!Intrinsics.e(groupCartInfo.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, groupCartInfo.getStatus_message());
        }
        if (groupCartInfo.getStatus_code() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(groupCartInfo.getStatus_code()));
        }
        if (!Intrinsics.e(groupCartInfo.getGroup_user_type(), GroupUserType.GROUP_USER_TYPE_INVALID.INSTANCE)) {
            GroupUserType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, groupCartInfo.getGroup_user_type());
        }
        if (Intrinsics.e(groupCartInfo.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, groupCartInfo.getTitle());
    }
}
