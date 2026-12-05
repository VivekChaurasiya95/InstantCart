package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.rng.growth.offersfoodbusiness.v1.MovComputationType;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        MovComputationType movComputationTypeDecode = MovComputationType.MOV_COMPUTATION_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        int iIntValue4 = 0;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        Cta ctaDecode = null;
        DiscountInfo discountInfoDecode = null;
        int iIntValue5 = 0;
        while (true) {
            MovComputationType movComputationType = movComputationTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemNudge(iIntValue5, iIntValue, iIntValue2, strDecode, strDecode2, strDecode3, iIntValue3, iIntValue4, strDecode4, ctaDecode, discountInfoDecode, movComputationType, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    iIntValue5 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    movComputationTypeDecode = movComputationType;
                    break;
                case 2:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    movComputationTypeDecode = movComputationType;
                    break;
                case 3:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    movComputationTypeDecode = movComputationType;
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    movComputationTypeDecode = movComputationType;
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    movComputationTypeDecode = movComputationType;
                    break;
                case 6:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    movComputationTypeDecode = movComputationType;
                    break;
                case 7:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    movComputationTypeDecode = movComputationType;
                    break;
                case 8:
                    iIntValue4 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    movComputationTypeDecode = movComputationType;
                    break;
                case 9:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    movComputationTypeDecode = movComputationType;
                    break;
                case 10:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    movComputationTypeDecode = movComputationType;
                    break;
                case 11:
                    discountInfoDecode = DiscountInfo.ADAPTER.decode(protoReader);
                    movComputationTypeDecode = movComputationType;
                    break;
                case 12:
                    try {
                        movComputationTypeDecode = MovComputationType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        movComputationTypeDecode = movComputationType;
                        strDecode = strDecode;
                        iIntValue5 = iIntValue5;
                        iIntValue = iIntValue;
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    movComputationTypeDecode = movComputationType;
                    strDecode = strDecode;
                    iIntValue5 = iIntValue5;
                    iIntValue = iIntValue;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemNudge itemNudge = (ItemNudge) obj;
        if (itemNudge.getMin_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(itemNudge.getMin_value()));
        }
        if (itemNudge.getMax_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(itemNudge.getMax_value()));
        }
        if (itemNudge.getPriority() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(itemNudge.getPriority()));
        }
        if (!Intrinsics.e(itemNudge.getCoupon_code(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, itemNudge.getCoupon_code());
        }
        if (!Intrinsics.e(itemNudge.getLocked_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, itemNudge.getLocked_message());
        }
        if (!Intrinsics.e(itemNudge.getUnlocked_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, itemNudge.getUnlocked_message());
        }
        if (itemNudge.getMin_item_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(itemNudge.getMin_item_count()));
        }
        if (itemNudge.getMax_item_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 8, Integer.valueOf(itemNudge.getMax_item_count()));
        }
        if (!Intrinsics.e(itemNudge.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, itemNudge.getType());
        }
        if (itemNudge.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 10, itemNudge.getCta());
        }
        if (itemNudge.getDiscount_info() != null) {
            DiscountInfo.ADAPTER.encodeWithTag(protoWriter, 11, itemNudge.getDiscount_info());
        }
        if (!Intrinsics.e(itemNudge.getMov_computation_type(), MovComputationType.MOV_COMPUTATION_TYPE_INVALID.INSTANCE)) {
            MovComputationType.ADAPTER.encodeWithTag(protoWriter, 12, itemNudge.getMov_computation_type());
        }
        protoWriter.writeBytes(itemNudge.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemNudge itemNudge = (ItemNudge) obj;
        int iE = itemNudge.unknownFields().e();
        if (itemNudge.getMin_value() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(itemNudge.getMin_value()));
        }
        if (itemNudge.getMax_value() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(itemNudge.getMax_value()));
        }
        if (itemNudge.getPriority() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(itemNudge.getPriority()));
        }
        if (!Intrinsics.e(itemNudge.getCoupon_code(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, itemNudge.getCoupon_code());
        }
        if (!Intrinsics.e(itemNudge.getLocked_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, itemNudge.getLocked_message());
        }
        if (!Intrinsics.e(itemNudge.getUnlocked_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, itemNudge.getUnlocked_message());
        }
        if (itemNudge.getMin_item_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(itemNudge.getMin_item_count()));
        }
        if (itemNudge.getMax_item_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(8, Integer.valueOf(itemNudge.getMax_item_count()));
        }
        if (!Intrinsics.e(itemNudge.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, itemNudge.getType());
        }
        if (itemNudge.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(10, itemNudge.getCta());
        }
        if (itemNudge.getDiscount_info() != null) {
            iE += DiscountInfo.ADAPTER.encodedSizeWithTag(11, itemNudge.getDiscount_info());
        }
        return !Intrinsics.e(itemNudge.getMov_computation_type(), MovComputationType.MOV_COMPUTATION_TYPE_INVALID.INSTANCE) ? MovComputationType.ADAPTER.encodedSizeWithTag(12, itemNudge.getMov_computation_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemNudge itemNudge = (ItemNudge) obj;
        Cta cta = itemNudge.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        DiscountInfo discount_info = itemNudge.getDiscount_info();
        return ItemNudge.a(itemNudge, ctaRedact, discount_info != null ? DiscountInfo.ADAPTER.redact(discount_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemNudge itemNudge = (ItemNudge) obj;
        reverseProtoWriter.writeBytes(itemNudge.unknownFields());
        if (!Intrinsics.e(itemNudge.getMov_computation_type(), MovComputationType.MOV_COMPUTATION_TYPE_INVALID.INSTANCE)) {
            MovComputationType.ADAPTER.encodeWithTag(reverseProtoWriter, 12, itemNudge.getMov_computation_type());
        }
        if (itemNudge.getDiscount_info() != null) {
            DiscountInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 11, itemNudge.getDiscount_info());
        }
        if (itemNudge.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 10, itemNudge.getCta());
        }
        if (!Intrinsics.e(itemNudge.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, itemNudge.getType());
        }
        if (itemNudge.getMax_item_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 8, Integer.valueOf(itemNudge.getMax_item_count()));
        }
        if (itemNudge.getMin_item_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 7, Integer.valueOf(itemNudge.getMin_item_count()));
        }
        if (!Intrinsics.e(itemNudge.getUnlocked_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, itemNudge.getUnlocked_message());
        }
        if (!Intrinsics.e(itemNudge.getLocked_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, itemNudge.getLocked_message());
        }
        if (!Intrinsics.e(itemNudge.getCoupon_code(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, itemNudge.getCoupon_code());
        }
        if (itemNudge.getPriority() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(itemNudge.getPriority()));
        }
        if (itemNudge.getMax_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(itemNudge.getMax_value()));
        }
        if (itemNudge.getMin_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(itemNudge.getMin_value()));
        }
    }
}
