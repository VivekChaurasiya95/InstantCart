package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DiscountInfo(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(Discount.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DiscountInfo discountInfo = (DiscountInfo) obj;
        Discount.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, discountInfo.getCoupon_less_discount());
        protoWriter.writeBytes(discountInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DiscountInfo discountInfo = (DiscountInfo) obj;
        return Discount.ADAPTER.asRepeated().encodedSizeWithTag(1, discountInfo.getCoupon_less_discount()) + discountInfo.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new DiscountInfo(Internal.m256redactElements(((DiscountInfo) obj).getCoupon_less_discount(), Discount.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DiscountInfo discountInfo = (DiscountInfo) obj;
        reverseProtoWriter.writeBytes(discountInfo.unknownFields());
        Discount.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, discountInfo.getCoupon_less_discount());
    }
}
