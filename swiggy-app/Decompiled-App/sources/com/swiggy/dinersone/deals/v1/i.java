package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        DiscountType discountTypeDecode = DiscountType.DISCOUNT_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DiscountInfo(discountTypeDecode, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    discountTypeDecode = DiscountType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DiscountInfo discountInfo = (DiscountInfo) obj;
        if (!Intrinsics.e(discountInfo.getDiscount_type(), DiscountType.DISCOUNT_TYPE_INVALID.INSTANCE)) {
            DiscountType.ADAPTER.encodeWithTag(protoWriter, 1, discountInfo.getDiscount_type());
        }
        if (discountInfo.getDiscount_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(discountInfo.getDiscount_value()));
        }
        protoWriter.writeBytes(discountInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DiscountInfo discountInfo = (DiscountInfo) obj;
        int iE = discountInfo.unknownFields().e();
        if (!Intrinsics.e(discountInfo.getDiscount_type(), DiscountType.DISCOUNT_TYPE_INVALID.INSTANCE)) {
            iE += DiscountType.ADAPTER.encodedSizeWithTag(1, discountInfo.getDiscount_type());
        }
        return discountInfo.getDiscount_value() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(discountInfo.getDiscount_value())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return DiscountInfo.a((DiscountInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DiscountInfo discountInfo = (DiscountInfo) obj;
        reverseProtoWriter.writeBytes(discountInfo.unknownFields());
        if (discountInfo.getDiscount_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(discountInfo.getDiscount_value()));
        }
        if (Intrinsics.e(discountInfo.getDiscount_type(), DiscountType.DISCOUNT_TYPE_INVALID.INSTANCE)) {
            return;
        }
        DiscountType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, discountInfo.getDiscount_type());
    }
}
