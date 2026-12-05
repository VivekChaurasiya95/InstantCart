package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class n extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        Address addressDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CreateAddressResponse(strDecode, iIntValue, addressDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                addressDecode = Address.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CreateAddressResponse createAddressResponse = (CreateAddressResponse) obj;
        if (!Intrinsics.e(createAddressResponse.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, createAddressResponse.getId());
        }
        if (createAddressResponse.getVersion() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(createAddressResponse.getVersion()));
        }
        if (createAddressResponse.getAddress() != null) {
            Address.ADAPTER.encodeWithTag(protoWriter, 3, createAddressResponse.getAddress());
        }
        protoWriter.writeBytes(createAddressResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CreateAddressResponse createAddressResponse = (CreateAddressResponse) obj;
        int iE = createAddressResponse.unknownFields().e();
        if (!Intrinsics.e(createAddressResponse.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, createAddressResponse.getId());
        }
        if (createAddressResponse.getVersion() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(createAddressResponse.getVersion()));
        }
        return createAddressResponse.getAddress() != null ? Address.ADAPTER.encodedSizeWithTag(3, createAddressResponse.getAddress()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CreateAddressResponse createAddressResponse = (CreateAddressResponse) obj;
        Address address = createAddressResponse.getAddress();
        return CreateAddressResponse.a(createAddressResponse, address != null ? Address.ADAPTER.redact(address) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CreateAddressResponse createAddressResponse = (CreateAddressResponse) obj;
        reverseProtoWriter.writeBytes(createAddressResponse.unknownFields());
        if (createAddressResponse.getAddress() != null) {
            Address.ADAPTER.encodeWithTag(reverseProtoWriter, 3, createAddressResponse.getAddress());
        }
        if (createAddressResponse.getVersion() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(createAddressResponse.getVersion()));
        }
        if (Intrinsics.e(createAddressResponse.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, createAddressResponse.getId());
    }
}
