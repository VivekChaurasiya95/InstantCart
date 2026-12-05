package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        AddressEditStateDetails addressEditStateDetailsDecode = null;
        long jLongValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AddressEditStateResponse(jLongValue, strDecode, addressEditStateDetailsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                addressEditStateDetailsDecode = AddressEditStateDetails.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AddressEditStateResponse addressEditStateResponse = (AddressEditStateResponse) obj;
        if (addressEditStateResponse.getStatus_code() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(addressEditStateResponse.getStatus_code()));
        }
        if (!Intrinsics.e(addressEditStateResponse.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, addressEditStateResponse.getStatus_message());
        }
        if (addressEditStateResponse.getInfo() != null) {
            AddressEditStateDetails.ADAPTER.encodeWithTag(protoWriter, 3, addressEditStateResponse.getInfo());
        }
        protoWriter.writeBytes(addressEditStateResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AddressEditStateResponse addressEditStateResponse = (AddressEditStateResponse) obj;
        int iE = addressEditStateResponse.unknownFields().e();
        if (addressEditStateResponse.getStatus_code() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(addressEditStateResponse.getStatus_code()));
        }
        if (!Intrinsics.e(addressEditStateResponse.getStatus_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, addressEditStateResponse.getStatus_message());
        }
        return addressEditStateResponse.getInfo() != null ? AddressEditStateDetails.ADAPTER.encodedSizeWithTag(3, addressEditStateResponse.getInfo()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AddressEditStateResponse addressEditStateResponse = (AddressEditStateResponse) obj;
        AddressEditStateDetails info = addressEditStateResponse.getInfo();
        return AddressEditStateResponse.a(addressEditStateResponse, info != null ? AddressEditStateDetails.ADAPTER.redact(info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AddressEditStateResponse addressEditStateResponse = (AddressEditStateResponse) obj;
        reverseProtoWriter.writeBytes(addressEditStateResponse.unknownFields());
        if (addressEditStateResponse.getInfo() != null) {
            AddressEditStateDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 3, addressEditStateResponse.getInfo());
        }
        if (!Intrinsics.e(addressEditStateResponse.getStatus_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, addressEditStateResponse.getStatus_message());
        }
        if (addressEditStateResponse.getStatus_code() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(addressEditStateResponse.getStatus_code()));
        }
    }
}
