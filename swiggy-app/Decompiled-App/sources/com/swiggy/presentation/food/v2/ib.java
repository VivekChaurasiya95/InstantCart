package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ib extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Style styleDecode = null;
        VendorInfo vendorInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SkuCollections(arrayList, styleDecode, vendorInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(Sku.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                styleDecode = Style.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                vendorInfoDecode = VendorInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SkuCollections skuCollections = (SkuCollections) obj;
        Sku.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, skuCollections.getSkus());
        if (skuCollections.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 2, skuCollections.getStyle());
        }
        if (skuCollections.getVendor_info() != null) {
            VendorInfo.ADAPTER.encodeWithTag(protoWriter, 3, skuCollections.getVendor_info());
        }
        protoWriter.writeBytes(skuCollections.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SkuCollections skuCollections = (SkuCollections) obj;
        int iEncodedSizeWithTag = Sku.ADAPTER.asRepeated().encodedSizeWithTag(1, skuCollections.getSkus()) + skuCollections.unknownFields().e();
        if (skuCollections.getStyle() != null) {
            iEncodedSizeWithTag += Style.ADAPTER.encodedSizeWithTag(2, skuCollections.getStyle());
        }
        return skuCollections.getVendor_info() != null ? VendorInfo.ADAPTER.encodedSizeWithTag(3, skuCollections.getVendor_info()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SkuCollections skuCollections = (SkuCollections) obj;
        List listM256redactElements = Internal.m256redactElements(skuCollections.getSkus(), Sku.ADAPTER);
        Style style = skuCollections.getStyle();
        Style styleRedact = style != null ? Style.ADAPTER.redact(style) : null;
        VendorInfo vendor_info = skuCollections.getVendor_info();
        return new SkuCollections(listM256redactElements, styleRedact, vendor_info != null ? VendorInfo.ADAPTER.redact(vendor_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SkuCollections skuCollections = (SkuCollections) obj;
        reverseProtoWriter.writeBytes(skuCollections.unknownFields());
        if (skuCollections.getVendor_info() != null) {
            VendorInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, skuCollections.getVendor_info());
        }
        if (skuCollections.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 2, skuCollections.getStyle());
        }
        Sku.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, skuCollections.getSkus());
    }
}
