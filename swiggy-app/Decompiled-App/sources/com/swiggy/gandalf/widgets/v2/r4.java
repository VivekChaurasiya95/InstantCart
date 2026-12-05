package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        String strDecode = "";
        FooterImage footerImageDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CouponMetaInfo(iIntValue, strDecode, footerImageDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                footerImageDecode = FooterImage.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CouponMetaInfo couponMetaInfo = (CouponMetaInfo) obj;
        if (couponMetaInfo.getMax_coupon_selection_allowed_per_section() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(couponMetaInfo.getMax_coupon_selection_allowed_per_section()));
        }
        if (!Intrinsics.e(couponMetaInfo.getCoupon_selection_style(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, couponMetaInfo.getCoupon_selection_style());
        }
        if (couponMetaInfo.getFooter_image() != null) {
            FooterImage.ADAPTER.encodeWithTag(protoWriter, 3, couponMetaInfo.getFooter_image());
        }
        protoWriter.writeBytes(couponMetaInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CouponMetaInfo couponMetaInfo = (CouponMetaInfo) obj;
        int iE = couponMetaInfo.unknownFields().e();
        if (couponMetaInfo.getMax_coupon_selection_allowed_per_section() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(couponMetaInfo.getMax_coupon_selection_allowed_per_section()));
        }
        if (!Intrinsics.e(couponMetaInfo.getCoupon_selection_style(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, couponMetaInfo.getCoupon_selection_style());
        }
        return couponMetaInfo.getFooter_image() != null ? FooterImage.ADAPTER.encodedSizeWithTag(3, couponMetaInfo.getFooter_image()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CouponMetaInfo couponMetaInfo = (CouponMetaInfo) obj;
        FooterImage footer_image = couponMetaInfo.getFooter_image();
        return CouponMetaInfo.a(couponMetaInfo, footer_image != null ? FooterImage.ADAPTER.redact(footer_image) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CouponMetaInfo couponMetaInfo = (CouponMetaInfo) obj;
        reverseProtoWriter.writeBytes(couponMetaInfo.unknownFields());
        if (couponMetaInfo.getFooter_image() != null) {
            FooterImage.ADAPTER.encodeWithTag(reverseProtoWriter, 3, couponMetaInfo.getFooter_image());
        }
        if (!Intrinsics.e(couponMetaInfo.getCoupon_selection_style(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, couponMetaInfo.getCoupon_selection_style());
        }
        if (couponMetaInfo.getMax_coupon_selection_allowed_per_section() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(couponMetaInfo.getMax_coupon_selection_allowed_per_section()));
        }
    }
}
