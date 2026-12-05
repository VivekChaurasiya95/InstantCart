package com.swiggy.presentation.stores.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Discount(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Discount discount = (Discount) obj;
        if (!Intrinsics.e(discount.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, discount.getDescription());
        }
        if (!Intrinsics.e(discount.getShort_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, discount.getShort_description());
        }
        if (!Intrinsics.e(discount.getDiscount_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, discount.getDiscount_type());
        }
        protoWriter.writeBytes(discount.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Discount discount = (Discount) obj;
        int iE = discount.unknownFields().e();
        if (!Intrinsics.e(discount.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, discount.getDescription());
        }
        if (!Intrinsics.e(discount.getShort_description(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, discount.getShort_description());
        }
        return !Intrinsics.e(discount.getDiscount_type(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, discount.getDiscount_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Discount.a((Discount) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Discount discount = (Discount) obj;
        reverseProtoWriter.writeBytes(discount.unknownFields());
        if (!Intrinsics.e(discount.getDiscount_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, discount.getDiscount_type());
        }
        if (!Intrinsics.e(discount.getShort_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, discount.getShort_description());
        }
        if (Intrinsics.e(discount.getDescription(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, discount.getDescription());
    }
}
