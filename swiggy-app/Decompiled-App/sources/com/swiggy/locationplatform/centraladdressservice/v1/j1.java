package com.swiggy.locationplatform.centraladdressservice.v1;

import com.google.type.LatLng;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        LatLng latLngDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new VendorMeta(strDecode, latLngDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                latLngDecode = LatLng.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        VendorMeta vendorMeta = (VendorMeta) obj;
        if (!Intrinsics.e(vendorMeta.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, vendorMeta.getType());
        }
        if (vendorMeta.getGate_location() != null) {
            LatLng.ADAPTER.encodeWithTag(protoWriter, 2, vendorMeta.getGate_location());
        }
        protoWriter.writeBytes(vendorMeta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VendorMeta vendorMeta = (VendorMeta) obj;
        int iE = vendorMeta.unknownFields().e();
        if (!Intrinsics.e(vendorMeta.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, vendorMeta.getType());
        }
        return vendorMeta.getGate_location() != null ? LatLng.ADAPTER.encodedSizeWithTag(2, vendorMeta.getGate_location()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        VendorMeta vendorMeta = (VendorMeta) obj;
        LatLng gate_location = vendorMeta.getGate_location();
        return VendorMeta.a(vendorMeta, gate_location != null ? LatLng.ADAPTER.redact(gate_location) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VendorMeta vendorMeta = (VendorMeta) obj;
        reverseProtoWriter.writeBytes(vendorMeta.unknownFields());
        if (vendorMeta.getGate_location() != null) {
            LatLng.ADAPTER.encodeWithTag(reverseProtoWriter, 2, vendorMeta.getGate_location());
        }
        if (Intrinsics.e(vendorMeta.getType(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, vendorMeta.getType());
    }
}
