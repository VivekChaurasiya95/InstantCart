package com.swiggy.presentation.stores.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DiscountInfo(strDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(Discount.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DiscountInfo discountInfo = (DiscountInfo) obj;
        if (!Intrinsics.e(discountInfo.getHeader_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, discountInfo.getHeader_());
        }
        Discount.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, discountInfo.getDiscounts());
        protoWriter.writeBytes(discountInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DiscountInfo discountInfo = (DiscountInfo) obj;
        int iE = discountInfo.unknownFields().e();
        if (!Intrinsics.e(discountInfo.getHeader_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, discountInfo.getHeader_());
        }
        return Discount.ADAPTER.asRepeated().encodedSizeWithTag(2, discountInfo.getDiscounts()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DiscountInfo discountInfo = (DiscountInfo) obj;
        return DiscountInfo.a(discountInfo, Internal.m256redactElements(discountInfo.getDiscounts(), Discount.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DiscountInfo discountInfo = (DiscountInfo) obj;
        reverseProtoWriter.writeBytes(discountInfo.unknownFields());
        Discount.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, discountInfo.getDiscounts());
        if (Intrinsics.e(discountInfo.getHeader_(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, discountInfo.getHeader_());
    }
}
