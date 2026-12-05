package com.swiggy.locationplatform.centraladdressservice.v1;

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
public final class e0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GetAddressesResponse(strDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(EnrichedAddress.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GetAddressesResponse getAddressesResponse = (GetAddressesResponse) obj;
        if (!Intrinsics.e(getAddressesResponse.getPagination_key(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, getAddressesResponse.getPagination_key());
        }
        EnrichedAddress.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, getAddressesResponse.getAddresses());
        protoWriter.writeBytes(getAddressesResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GetAddressesResponse getAddressesResponse = (GetAddressesResponse) obj;
        int iE = getAddressesResponse.unknownFields().e();
        if (!Intrinsics.e(getAddressesResponse.getPagination_key(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, getAddressesResponse.getPagination_key());
        }
        return EnrichedAddress.ADAPTER.asRepeated().encodedSizeWithTag(2, getAddressesResponse.getAddresses()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GetAddressesResponse getAddressesResponse = (GetAddressesResponse) obj;
        return GetAddressesResponse.a(getAddressesResponse, Internal.m256redactElements(getAddressesResponse.getAddresses(), EnrichedAddress.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GetAddressesResponse getAddressesResponse = (GetAddressesResponse) obj;
        reverseProtoWriter.writeBytes(getAddressesResponse.unknownFields());
        EnrichedAddress.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, getAddressesResponse.getAddresses());
        if (Intrinsics.e(getAddressesResponse.getPagination_key(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, getAddressesResponse.getPagination_key());
    }
}
