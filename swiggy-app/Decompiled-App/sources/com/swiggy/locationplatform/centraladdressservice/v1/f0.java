package com.swiggy.locationplatform.centraladdressservice.v1;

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
public final class f0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        DefaultingType defaultingTypeDecode = DefaultingType.DEFAULTING_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        DefaultingInfo defaultingInfoDecode = null;
        while (true) {
            String str = strDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new GetDefaultedAddressesResponse(str, defaultingTypeDecode, defaultingInfoDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag != 1) {
                    if (iNextTag == 2) {
                        try {
                            defaultingTypeDecode = DefaultingType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                    } else if (iNextTag == 3) {
                        defaultingInfoDecode = DefaultingInfo.ADAPTER.decode(protoReader);
                    } else if (iNextTag != 4) {
                        protoReader.readUnknownField(iNextTag);
                    } else {
                        arrayList.add(EnrichedAddress.ADAPTER.decode(protoReader));
                    }
                }
            }
            strDecode = ProtoAdapter.STRING.decode(protoReader);
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GetDefaultedAddressesResponse getDefaultedAddressesResponse = (GetDefaultedAddressesResponse) obj;
        if (!Intrinsics.e(getDefaultedAddressesResponse.getPagination_key(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, getDefaultedAddressesResponse.getPagination_key());
        }
        if (!Intrinsics.e(getDefaultedAddressesResponse.getDefaulting_type(), DefaultingType.DEFAULTING_TYPE_INVALID.INSTANCE)) {
            DefaultingType.ADAPTER.encodeWithTag(protoWriter, 2, getDefaultedAddressesResponse.getDefaulting_type());
        }
        if (getDefaultedAddressesResponse.getDefaulting_info() != null) {
            DefaultingInfo.ADAPTER.encodeWithTag(protoWriter, 3, getDefaultedAddressesResponse.getDefaulting_info());
        }
        EnrichedAddress.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, getDefaultedAddressesResponse.getAddresses());
        protoWriter.writeBytes(getDefaultedAddressesResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GetDefaultedAddressesResponse getDefaultedAddressesResponse = (GetDefaultedAddressesResponse) obj;
        int iE = getDefaultedAddressesResponse.unknownFields().e();
        if (!Intrinsics.e(getDefaultedAddressesResponse.getPagination_key(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, getDefaultedAddressesResponse.getPagination_key());
        }
        if (!Intrinsics.e(getDefaultedAddressesResponse.getDefaulting_type(), DefaultingType.DEFAULTING_TYPE_INVALID.INSTANCE)) {
            iE += DefaultingType.ADAPTER.encodedSizeWithTag(2, getDefaultedAddressesResponse.getDefaulting_type());
        }
        if (getDefaultedAddressesResponse.getDefaulting_info() != null) {
            iE += DefaultingInfo.ADAPTER.encodedSizeWithTag(3, getDefaultedAddressesResponse.getDefaulting_info());
        }
        return EnrichedAddress.ADAPTER.asRepeated().encodedSizeWithTag(4, getDefaultedAddressesResponse.getAddresses()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GetDefaultedAddressesResponse getDefaultedAddressesResponse = (GetDefaultedAddressesResponse) obj;
        DefaultingInfo defaulting_info = getDefaultedAddressesResponse.getDefaulting_info();
        return GetDefaultedAddressesResponse.a(getDefaultedAddressesResponse, defaulting_info != null ? DefaultingInfo.ADAPTER.redact(defaulting_info) : null, Internal.m256redactElements(getDefaultedAddressesResponse.getAddresses(), EnrichedAddress.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GetDefaultedAddressesResponse getDefaultedAddressesResponse = (GetDefaultedAddressesResponse) obj;
        reverseProtoWriter.writeBytes(getDefaultedAddressesResponse.unknownFields());
        EnrichedAddress.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, getDefaultedAddressesResponse.getAddresses());
        if (getDefaultedAddressesResponse.getDefaulting_info() != null) {
            DefaultingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, getDefaultedAddressesResponse.getDefaulting_info());
        }
        if (!Intrinsics.e(getDefaultedAddressesResponse.getDefaulting_type(), DefaultingType.DEFAULTING_TYPE_INVALID.INSTANCE)) {
            DefaultingType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, getDefaultedAddressesResponse.getDefaulting_type());
        }
        if (Intrinsics.e(getDefaultedAddressesResponse.getPagination_key(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, getDefaultedAddressesResponse.getPagination_key());
    }
}
