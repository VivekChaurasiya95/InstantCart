package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Rating;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class yd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        VendorInfo.VendorType.VENDOR_TYPE_INVALID vendor_type_invalid = VendorInfo.VendorType.VENDOR_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        TextInfo textInfoDecode = null;
        Rating ratingDecode = null;
        TextInfo textInfoDecode2 = null;
        Cta ctaDecode = null;
        VendorInfo.VendorType vendorTypeDecode = vendor_type_invalid;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new VendorInfo(strDecode3, textInfoDecode, vendorTypeDecode, ratingDecode, strDecode, textInfoDecode2, strDecode2, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    try {
                        vendorTypeDecode = VendorInfo.VendorType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 4:
                    ratingDecode = Rating.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        VendorInfo vendorInfo = (VendorInfo) obj;
        if (!Intrinsics.e(vendorInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, vendorInfo.getId());
        }
        if (vendorInfo.getName() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, vendorInfo.getName());
        }
        if (!Intrinsics.e(vendorInfo.getType(), VendorInfo.VendorType.VENDOR_TYPE_INVALID.INSTANCE)) {
            VendorInfo.VendorType.ADAPTER.encodeWithTag(protoWriter, 3, vendorInfo.getType());
        }
        if (vendorInfo.getRating() != null) {
            Rating.ADAPTER.encodeWithTag(protoWriter, 4, vendorInfo.getRating());
        }
        if (!Intrinsics.e(vendorInfo.getLogo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, vendorInfo.getLogo());
        }
        if (vendorInfo.getDisplay_address() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 6, vendorInfo.getDisplay_address());
        }
        if (!Intrinsics.e(vendorInfo.getSelected_outlet_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, vendorInfo.getSelected_outlet_id());
        }
        if (vendorInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 8, vendorInfo.getCta());
        }
        protoWriter.writeBytes(vendorInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VendorInfo vendorInfo = (VendorInfo) obj;
        int iE = vendorInfo.unknownFields().e();
        if (!Intrinsics.e(vendorInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, vendorInfo.getId());
        }
        if (vendorInfo.getName() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, vendorInfo.getName());
        }
        if (!Intrinsics.e(vendorInfo.getType(), VendorInfo.VendorType.VENDOR_TYPE_INVALID.INSTANCE)) {
            iE += VendorInfo.VendorType.ADAPTER.encodedSizeWithTag(3, vendorInfo.getType());
        }
        if (vendorInfo.getRating() != null) {
            iE += Rating.ADAPTER.encodedSizeWithTag(4, vendorInfo.getRating());
        }
        if (!Intrinsics.e(vendorInfo.getLogo(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, vendorInfo.getLogo());
        }
        if (vendorInfo.getDisplay_address() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(6, vendorInfo.getDisplay_address());
        }
        if (!Intrinsics.e(vendorInfo.getSelected_outlet_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, vendorInfo.getSelected_outlet_id());
        }
        return vendorInfo.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(8, vendorInfo.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        VendorInfo vendorInfo = (VendorInfo) obj;
        TextInfo name = vendorInfo.getName();
        TextInfo textInfoRedact = name != null ? TextInfo.ADAPTER.redact(name) : null;
        Rating rating = vendorInfo.getRating();
        Rating ratingRedact = rating != null ? Rating.ADAPTER.redact(rating) : null;
        TextInfo display_address = vendorInfo.getDisplay_address();
        TextInfo textInfoRedact2 = display_address != null ? TextInfo.ADAPTER.redact(display_address) : null;
        Cta cta = vendorInfo.getCta();
        return VendorInfo.a(vendorInfo, textInfoRedact, ratingRedact, textInfoRedact2, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VendorInfo vendorInfo = (VendorInfo) obj;
        reverseProtoWriter.writeBytes(vendorInfo.unknownFields());
        if (vendorInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 8, vendorInfo.getCta());
        }
        if (!Intrinsics.e(vendorInfo.getSelected_outlet_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, vendorInfo.getSelected_outlet_id());
        }
        if (vendorInfo.getDisplay_address() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 6, vendorInfo.getDisplay_address());
        }
        if (!Intrinsics.e(vendorInfo.getLogo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, vendorInfo.getLogo());
        }
        if (vendorInfo.getRating() != null) {
            Rating.ADAPTER.encodeWithTag(reverseProtoWriter, 4, vendorInfo.getRating());
        }
        if (!Intrinsics.e(vendorInfo.getType(), VendorInfo.VendorType.VENDOR_TYPE_INVALID.INSTANCE)) {
            VendorInfo.VendorType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, vendorInfo.getType());
        }
        if (vendorInfo.getName() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, vendorInfo.getName());
        }
        if (Intrinsics.e(vendorInfo.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, vendorInfo.getId());
    }
}
