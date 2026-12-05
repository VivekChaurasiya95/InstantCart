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
public final class b extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Coupon.CouponType couponTypeDecode = Coupon.CouponType.COUPON_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Coupon(strDecode2, strDecode, iIntValue, couponTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    couponTypeDecode = Coupon.CouponType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Coupon coupon = (Coupon) obj;
        if (!Intrinsics.e(coupon.getCode(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, coupon.getCode());
        }
        if (!Intrinsics.e(coupon.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, coupon.getDescription());
        }
        if (coupon.getAvailable_coupon_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(coupon.getAvailable_coupon_count()));
        }
        if (!Intrinsics.e(coupon.getType(), Coupon.CouponType.COUPON_TYPE_INVALID.INSTANCE)) {
            Coupon.CouponType.ADAPTER.encodeWithTag(protoWriter, 4, coupon.getType());
        }
        protoWriter.writeBytes(coupon.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Coupon coupon = (Coupon) obj;
        int iE = coupon.unknownFields().e();
        if (!Intrinsics.e(coupon.getCode(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, coupon.getCode());
        }
        if (!Intrinsics.e(coupon.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, coupon.getDescription());
        }
        if (coupon.getAvailable_coupon_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(coupon.getAvailable_coupon_count()));
        }
        return !Intrinsics.e(coupon.getType(), Coupon.CouponType.COUPON_TYPE_INVALID.INSTANCE) ? Coupon.CouponType.ADAPTER.encodedSizeWithTag(4, coupon.getType()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Coupon.a((Coupon) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Coupon coupon = (Coupon) obj;
        reverseProtoWriter.writeBytes(coupon.unknownFields());
        if (!Intrinsics.e(coupon.getType(), Coupon.CouponType.COUPON_TYPE_INVALID.INSTANCE)) {
            Coupon.CouponType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, coupon.getType());
        }
        if (coupon.getAvailable_coupon_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(coupon.getAvailable_coupon_count()));
        }
        if (!Intrinsics.e(coupon.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, coupon.getDescription());
        }
        if (Intrinsics.e(coupon.getCode(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, coupon.getCode());
    }
}
