package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        long jLongValue = 0;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        String strDecode2 = "";
        long jLongValue2 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CompatibilityFields(jLongValue2, jLongValue, strDecode, strDecode2, zBooleanValue, zBooleanValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    jLongValue2 = ProtoAdapter.INT64.decode(protoReader).longValue();
                    break;
                case 2:
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 6:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CompatibilityFields compatibilityFields = (CompatibilityFields) obj;
        if (compatibilityFields.getUser_created_at() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(compatibilityFields.getUser_created_at()));
        }
        if (compatibilityFields.getUser_updated_at() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(compatibilityFields.getUser_updated_at()));
        }
        if (!Intrinsics.e(compatibilityFields.getUser_updated_by(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, compatibilityFields.getUser_updated_by());
        }
        if (!Intrinsics.e(compatibilityFields.getClient_address_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, compatibilityFields.getClient_address_id());
        }
        if (compatibilityFields.getDefault()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(compatibilityFields.getDefault()));
        }
        if (compatibilityFields.getReverse_geo_code_failed()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(compatibilityFields.getReverse_geo_code_failed()));
        }
        protoWriter.writeBytes(compatibilityFields.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CompatibilityFields compatibilityFields = (CompatibilityFields) obj;
        int iE = compatibilityFields.unknownFields().e();
        if (compatibilityFields.getUser_created_at() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(compatibilityFields.getUser_created_at()));
        }
        if (compatibilityFields.getUser_updated_at() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(compatibilityFields.getUser_updated_at()));
        }
        if (!Intrinsics.e(compatibilityFields.getUser_updated_by(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, compatibilityFields.getUser_updated_by());
        }
        if (!Intrinsics.e(compatibilityFields.getClient_address_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, compatibilityFields.getClient_address_id());
        }
        if (compatibilityFields.getDefault()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(compatibilityFields.getDefault()));
        }
        return compatibilityFields.getReverse_geo_code_failed() ? ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(compatibilityFields.getReverse_geo_code_failed())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return CompatibilityFields.a((CompatibilityFields) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CompatibilityFields compatibilityFields = (CompatibilityFields) obj;
        reverseProtoWriter.writeBytes(compatibilityFields.unknownFields());
        if (compatibilityFields.getReverse_geo_code_failed()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(compatibilityFields.getReverse_geo_code_failed()));
        }
        if (compatibilityFields.getDefault()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(compatibilityFields.getDefault()));
        }
        if (!Intrinsics.e(compatibilityFields.getClient_address_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, compatibilityFields.getClient_address_id());
        }
        if (!Intrinsics.e(compatibilityFields.getUser_updated_by(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, compatibilityFields.getUser_updated_by());
        }
        if (compatibilityFields.getUser_updated_at() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(compatibilityFields.getUser_updated_at()));
        }
        if (compatibilityFields.getUser_created_at() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(compatibilityFields.getUser_created_at()));
        }
    }
}
