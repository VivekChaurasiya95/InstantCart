package com.swiggy.presentation.stores.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0029. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        String strDecode;
        long jBeginMessage = protoReader.beginMessage();
        String str = "";
        String strDecode2 = str;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        long jLongValue = 0;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        StoreDocument storeDocumentDecode = null;
        StoreOrderability storeOrderabilityDecode = null;
        DiscountInfo discountInfoDecode = null;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str2 = strDecode5;
            if (iNextTag == -1) {
                return new StoreInfo(str, jLongValue, str2, strDecode6, strDecode7, strDecode8, strDecode2, strDecode3, strDecode4, zBooleanValue, zBooleanValue2, zBooleanValue3, storeDocumentDecode, storeOrderabilityDecode, discountInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode5 = str2;
                    break;
                case 2:
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 3:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    break;
                case 4:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 5:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 6:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 8:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 9:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 10:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 11:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 12:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 13:
                    storeDocumentDecode = StoreDocument.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 14:
                    storeOrderabilityDecode = StoreOrderability.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 15:
                    discountInfoDecode = DiscountInfo.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode = str;
                    strDecode5 = str2;
                    break;
            }
            str = strDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StoreInfo storeInfo = (StoreInfo) obj;
        if (!Intrinsics.e(storeInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, storeInfo.getId());
        }
        if (storeInfo.getStore_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(storeInfo.getStore_id()));
        }
        if (!Intrinsics.e(storeInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, storeInfo.getName());
        }
        if (!Intrinsics.e(storeInfo.getAddress(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, storeInfo.getAddress());
        }
        if (!Intrinsics.e(storeInfo.getPhone_numbers(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, storeInfo.getPhone_numbers());
        }
        if (!Intrinsics.e(storeInfo.getLocality(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, storeInfo.getLocality());
        }
        if (!Intrinsics.e(storeInfo.getLat_long(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, storeInfo.getLat_long());
        }
        if (!Intrinsics.e(storeInfo.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, storeInfo.getDescription());
        }
        if (!Intrinsics.e(storeInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, storeInfo.getImage_id());
        }
        if (storeInfo.getIs_partner()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 10, Boolean.valueOf(storeInfo.getIs_partner()));
        }
        if (storeInfo.getActive()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 11, Boolean.valueOf(storeInfo.getActive()));
        }
        if (storeInfo.getIs_verified()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 12, Boolean.valueOf(storeInfo.getIs_verified()));
        }
        if (storeInfo.getStore_document() != null) {
            StoreDocument.ADAPTER.encodeWithTag(protoWriter, 13, storeInfo.getStore_document());
        }
        if (storeInfo.getOrderability() != null) {
            StoreOrderability.ADAPTER.encodeWithTag(protoWriter, 14, storeInfo.getOrderability());
        }
        if (storeInfo.getDiscount_info() != null) {
            DiscountInfo.ADAPTER.encodeWithTag(protoWriter, 15, storeInfo.getDiscount_info());
        }
        protoWriter.writeBytes(storeInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StoreInfo storeInfo = (StoreInfo) obj;
        int iE = storeInfo.unknownFields().e();
        if (!Intrinsics.e(storeInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, storeInfo.getId());
        }
        if (storeInfo.getStore_id() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(storeInfo.getStore_id()));
        }
        if (!Intrinsics.e(storeInfo.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, storeInfo.getName());
        }
        if (!Intrinsics.e(storeInfo.getAddress(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, storeInfo.getAddress());
        }
        if (!Intrinsics.e(storeInfo.getPhone_numbers(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, storeInfo.getPhone_numbers());
        }
        if (!Intrinsics.e(storeInfo.getLocality(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, storeInfo.getLocality());
        }
        if (!Intrinsics.e(storeInfo.getLat_long(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, storeInfo.getLat_long());
        }
        if (!Intrinsics.e(storeInfo.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, storeInfo.getDescription());
        }
        if (!Intrinsics.e(storeInfo.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, storeInfo.getImage_id());
        }
        if (storeInfo.getIs_partner()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(10, Boolean.valueOf(storeInfo.getIs_partner()));
        }
        if (storeInfo.getActive()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(11, Boolean.valueOf(storeInfo.getActive()));
        }
        if (storeInfo.getIs_verified()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(12, Boolean.valueOf(storeInfo.getIs_verified()));
        }
        if (storeInfo.getStore_document() != null) {
            iE += StoreDocument.ADAPTER.encodedSizeWithTag(13, storeInfo.getStore_document());
        }
        if (storeInfo.getOrderability() != null) {
            iE += StoreOrderability.ADAPTER.encodedSizeWithTag(14, storeInfo.getOrderability());
        }
        return storeInfo.getDiscount_info() != null ? DiscountInfo.ADAPTER.encodedSizeWithTag(15, storeInfo.getDiscount_info()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StoreInfo storeInfo = (StoreInfo) obj;
        StoreDocument store_document = storeInfo.getStore_document();
        StoreDocument storeDocumentRedact = store_document != null ? StoreDocument.ADAPTER.redact(store_document) : null;
        StoreOrderability orderability = storeInfo.getOrderability();
        StoreOrderability storeOrderabilityRedact = orderability != null ? StoreOrderability.ADAPTER.redact(orderability) : null;
        DiscountInfo discount_info = storeInfo.getDiscount_info();
        return StoreInfo.a(storeInfo, storeDocumentRedact, storeOrderabilityRedact, discount_info != null ? DiscountInfo.ADAPTER.redact(discount_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StoreInfo storeInfo = (StoreInfo) obj;
        reverseProtoWriter.writeBytes(storeInfo.unknownFields());
        if (storeInfo.getDiscount_info() != null) {
            DiscountInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 15, storeInfo.getDiscount_info());
        }
        if (storeInfo.getOrderability() != null) {
            StoreOrderability.ADAPTER.encodeWithTag(reverseProtoWriter, 14, storeInfo.getOrderability());
        }
        if (storeInfo.getStore_document() != null) {
            StoreDocument.ADAPTER.encodeWithTag(reverseProtoWriter, 13, storeInfo.getStore_document());
        }
        if (storeInfo.getIs_verified()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 12, Boolean.valueOf(storeInfo.getIs_verified()));
        }
        if (storeInfo.getActive()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 11, Boolean.valueOf(storeInfo.getActive()));
        }
        if (storeInfo.getIs_partner()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 10, Boolean.valueOf(storeInfo.getIs_partner()));
        }
        if (!Intrinsics.e(storeInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, storeInfo.getImage_id());
        }
        if (!Intrinsics.e(storeInfo.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, storeInfo.getDescription());
        }
        if (!Intrinsics.e(storeInfo.getLat_long(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, storeInfo.getLat_long());
        }
        if (!Intrinsics.e(storeInfo.getLocality(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, storeInfo.getLocality());
        }
        if (!Intrinsics.e(storeInfo.getPhone_numbers(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, storeInfo.getPhone_numbers());
        }
        if (!Intrinsics.e(storeInfo.getAddress(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, storeInfo.getAddress());
        }
        if (!Intrinsics.e(storeInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, storeInfo.getName());
        }
        if (storeInfo.getStore_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(storeInfo.getStore_id()));
        }
        if (Intrinsics.e(storeInfo.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, storeInfo.getId());
    }
}
