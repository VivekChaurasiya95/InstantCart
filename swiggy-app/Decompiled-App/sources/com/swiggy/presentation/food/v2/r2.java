package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DiscountInfo(strDecode, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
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
        if (!Intrinsics.e(discountInfo.getDiscount_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, discountInfo.getDiscount_type());
        }
        if (discountInfo.getValue_() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(discountInfo.getValue_()));
        }
        protoWriter.writeBytes(discountInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DiscountInfo discountInfo = (DiscountInfo) obj;
        int iE = discountInfo.unknownFields().e();
        if (!Intrinsics.e(discountInfo.getDiscount_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, discountInfo.getDiscount_type());
        }
        return discountInfo.getValue_() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(discountInfo.getValue_())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return DiscountInfo.a((DiscountInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DiscountInfo discountInfo = (DiscountInfo) obj;
        reverseProtoWriter.writeBytes(discountInfo.unknownFields());
        if (discountInfo.getValue_() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(discountInfo.getValue_()));
        }
        if (Intrinsics.e(discountInfo.getDiscount_type(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, discountInfo.getDiscount_type());
    }
}
