package com.swiggy.sand.frequency.frequencyservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        StatusCode statusCodeDecode = StatusCode.STATUS_CODE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new UpdateCounterResponse(statusCodeDecode, arrayList, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    statusCodeDecode = StatusCode.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                arrayList.add(EntityCap.ADAPTER.decode(protoReader));
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        UpdateCounterResponse updateCounterResponse = (UpdateCounterResponse) obj;
        if (!Intrinsics.e(updateCounterResponse.getStatus_code(), StatusCode.STATUS_CODE_INVALID.INSTANCE)) {
            StatusCode.ADAPTER.encodeWithTag(protoWriter, 1, updateCounterResponse.getStatus_code());
        }
        EntityCap.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, updateCounterResponse.getCapped_entities());
        if (!Intrinsics.e(updateCounterResponse.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, updateCounterResponse.getMessage());
        }
        protoWriter.writeBytes(updateCounterResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        UpdateCounterResponse updateCounterResponse = (UpdateCounterResponse) obj;
        int iE = updateCounterResponse.unknownFields().e();
        if (!Intrinsics.e(updateCounterResponse.getStatus_code(), StatusCode.STATUS_CODE_INVALID.INSTANCE)) {
            iE += StatusCode.ADAPTER.encodedSizeWithTag(1, updateCounterResponse.getStatus_code());
        }
        int iEncodedSizeWithTag = EntityCap.ADAPTER.asRepeated().encodedSizeWithTag(2, updateCounterResponse.getCapped_entities()) + iE;
        return !Intrinsics.e(updateCounterResponse.getMessage(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, updateCounterResponse.getMessage()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        UpdateCounterResponse updateCounterResponse = (UpdateCounterResponse) obj;
        return UpdateCounterResponse.a(updateCounterResponse, Internal.m256redactElements(updateCounterResponse.getCapped_entities(), EntityCap.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        UpdateCounterResponse updateCounterResponse = (UpdateCounterResponse) obj;
        reverseProtoWriter.writeBytes(updateCounterResponse.unknownFields());
        if (!Intrinsics.e(updateCounterResponse.getMessage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, updateCounterResponse.getMessage());
        }
        EntityCap.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, updateCounterResponse.getCapped_entities());
        if (Intrinsics.e(updateCounterResponse.getStatus_code(), StatusCode.STATUS_CODE_INVALID.INSTANCE)) {
            return;
        }
        StatusCode.ADAPTER.encodeWithTag(reverseProtoWriter, 1, updateCounterResponse.getStatus_code());
    }
}
