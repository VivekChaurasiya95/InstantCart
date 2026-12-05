package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.locationplatform.placesmanager.v1.PlaceType;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        PlaceType placeTypeDecode = PlaceType.PLACE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        VendorMeta vendorMetaDecode = null;
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new POIInfo(strDecode2, strDecode, placeTypeDecode, vendorMetaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                try {
                    placeTypeDecode = PlaceType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                vendorMetaDecode = VendorMeta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        POIInfo pOIInfo = (POIInfo) obj;
        if (!Intrinsics.e(pOIInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, pOIInfo.getId());
        }
        if (!Intrinsics.e(pOIInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, pOIInfo.getName());
        }
        if (!Intrinsics.e(pOIInfo.getPlace_type(), PlaceType.PLACE_TYPE_INVALID.INSTANCE)) {
            PlaceType.ADAPTER.encodeWithTag(protoWriter, 3, pOIInfo.getPlace_type());
        }
        if (pOIInfo.getVendor_meta() != null) {
            VendorMeta.ADAPTER.encodeWithTag(protoWriter, 4, pOIInfo.getVendor_meta());
        }
        protoWriter.writeBytes(pOIInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        POIInfo pOIInfo = (POIInfo) obj;
        int iE = pOIInfo.unknownFields().e();
        if (!Intrinsics.e(pOIInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, pOIInfo.getId());
        }
        if (!Intrinsics.e(pOIInfo.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, pOIInfo.getName());
        }
        if (!Intrinsics.e(pOIInfo.getPlace_type(), PlaceType.PLACE_TYPE_INVALID.INSTANCE)) {
            iE += PlaceType.ADAPTER.encodedSizeWithTag(3, pOIInfo.getPlace_type());
        }
        return pOIInfo.getVendor_meta() != null ? VendorMeta.ADAPTER.encodedSizeWithTag(4, pOIInfo.getVendor_meta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        POIInfo pOIInfo = (POIInfo) obj;
        VendorMeta vendor_meta = pOIInfo.getVendor_meta();
        return POIInfo.a(pOIInfo, vendor_meta != null ? VendorMeta.ADAPTER.redact(vendor_meta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        POIInfo pOIInfo = (POIInfo) obj;
        reverseProtoWriter.writeBytes(pOIInfo.unknownFields());
        if (pOIInfo.getVendor_meta() != null) {
            VendorMeta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, pOIInfo.getVendor_meta());
        }
        if (!Intrinsics.e(pOIInfo.getPlace_type(), PlaceType.PLACE_TYPE_INVALID.INSTANCE)) {
            PlaceType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, pOIInfo.getPlace_type());
        }
        if (!Intrinsics.e(pOIInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, pOIInfo.getName());
        }
        if (Intrinsics.e(pOIInfo.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, pOIInfo.getId());
    }
}
