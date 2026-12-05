package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CouponBenefit(strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CouponBenefit couponBenefit = (CouponBenefit) obj;
        if (!Intrinsics.e(couponBenefit.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, couponBenefit.getTitle());
        }
        if (!Intrinsics.e(couponBenefit.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, couponBenefit.getDescription());
        }
        protoWriter.writeBytes(couponBenefit.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CouponBenefit couponBenefit = (CouponBenefit) obj;
        int iE = couponBenefit.unknownFields().e();
        if (!Intrinsics.e(couponBenefit.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, couponBenefit.getTitle());
        }
        return !Intrinsics.e(couponBenefit.getDescription(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, couponBenefit.getDescription()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return CouponBenefit.a((CouponBenefit) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CouponBenefit couponBenefit = (CouponBenefit) obj;
        reverseProtoWriter.writeBytes(couponBenefit.unknownFields());
        if (!Intrinsics.e(couponBenefit.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, couponBenefit.getDescription());
        }
        if (Intrinsics.e(couponBenefit.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, couponBenefit.getTitle());
    }
}
