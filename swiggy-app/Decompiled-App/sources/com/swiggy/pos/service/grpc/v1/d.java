package com.swiggy.pos.service.grpc.v1;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        AddressEditState addressEditStateDecode = AddressEditState.ADDRESS_EDIT_STATE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        double dDoubleValue = 0.0d;
        while (true) {
            String str = strDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new AddressEditStateDetails(addressEditStateDecode, str, dDoubleValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    try {
                        addressEditStateDecode = AddressEditState.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                } else if (iNextTag != 2) {
                    if (iNextTag != 3) {
                        protoReader.readUnknownField(iNextTag);
                    } else {
                        dDoubleValue = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
                    }
                }
            }
            strDecode = ProtoAdapter.STRING.decode(protoReader);
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AddressEditStateDetails addressEditStateDetails = (AddressEditStateDetails) obj;
        if (!Intrinsics.e(addressEditStateDetails.getAddress_edit_state(), AddressEditState.ADDRESS_EDIT_STATE_INVALID.INSTANCE)) {
            AddressEditState.ADAPTER.encodeWithTag(protoWriter, 1, addressEditStateDetails.getAddress_edit_state());
        }
        if (!Intrinsics.e(addressEditStateDetails.getEdit_state_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, addressEditStateDetails.getEdit_state_message());
        }
        if (!Double.valueOf(addressEditStateDetails.getPermitted_distance_in_km()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 3, Double.valueOf(addressEditStateDetails.getPermitted_distance_in_km()));
        }
        protoWriter.writeBytes(addressEditStateDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AddressEditStateDetails addressEditStateDetails = (AddressEditStateDetails) obj;
        int iE = addressEditStateDetails.unknownFields().e();
        if (!Intrinsics.e(addressEditStateDetails.getAddress_edit_state(), AddressEditState.ADDRESS_EDIT_STATE_INVALID.INSTANCE)) {
            iE += AddressEditState.ADAPTER.encodedSizeWithTag(1, addressEditStateDetails.getAddress_edit_state());
        }
        if (!Intrinsics.e(addressEditStateDetails.getEdit_state_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, addressEditStateDetails.getEdit_state_message());
        }
        return !Double.valueOf(addressEditStateDetails.getPermitted_distance_in_km()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) ? ProtoAdapter.DOUBLE.encodedSizeWithTag(3, Double.valueOf(addressEditStateDetails.getPermitted_distance_in_km())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return AddressEditStateDetails.a((AddressEditStateDetails) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AddressEditStateDetails addressEditStateDetails = (AddressEditStateDetails) obj;
        reverseProtoWriter.writeBytes(addressEditStateDetails.unknownFields());
        if (!Double.valueOf(addressEditStateDetails.getPermitted_distance_in_km()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 3, Double.valueOf(addressEditStateDetails.getPermitted_distance_in_km()));
        }
        if (!Intrinsics.e(addressEditStateDetails.getEdit_state_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, addressEditStateDetails.getEdit_state_message());
        }
        if (Intrinsics.e(addressEditStateDetails.getAddress_edit_state(), AddressEditState.ADDRESS_EDIT_STATE_INVALID.INSTANCE)) {
            return;
        }
        AddressEditState.ADAPTER.encodeWithTag(reverseProtoWriter, 1, addressEditStateDetails.getAddress_edit_state());
    }
}
