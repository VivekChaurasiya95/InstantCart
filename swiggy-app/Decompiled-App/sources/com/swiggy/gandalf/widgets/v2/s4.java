package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CouponSection.CouponSectionType couponSectionTypeDecode = CouponSection.CouponSectionType.COUPON_SECTION_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        CouponSectionTitleFlashMessage couponSectionTitleFlashMessageDecode = null;
        CouponMetaInfo couponMetaInfoDecode = null;
        boolean zBooleanValue = false;
        String strDecode = "";
        String strDecode2 = strDecode;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CouponSection(strDecode, couponSectionTypeDecode, arrayList, strDecode2, couponSectionTitleFlashMessageDecode, zBooleanValue, couponMetaInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    try {
                        couponSectionTypeDecode = CouponSection.CouponSectionType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 3:
                    arrayList.add(Coupon.ADAPTER.decode(protoReader));
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    couponSectionTitleFlashMessageDecode = CouponSectionTitleFlashMessage.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 7:
                    couponMetaInfoDecode = CouponMetaInfo.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CouponSection couponSection = (CouponSection) obj;
        if (!Intrinsics.e(couponSection.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, couponSection.getTitle());
        }
        if (!Intrinsics.e(couponSection.getType(), CouponSection.CouponSectionType.COUPON_SECTION_TYPE_INVALID.INSTANCE)) {
            CouponSection.CouponSectionType.ADAPTER.encodeWithTag(protoWriter, 2, couponSection.getType());
        }
        Coupon.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, couponSection.getCoupons());
        if (!Intrinsics.e(couponSection.getTitle_icon_lottie_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, couponSection.getTitle_icon_lottie_id());
        }
        if (couponSection.getMessage() != null) {
            CouponSectionTitleFlashMessage.ADAPTER.encodeWithTag(protoWriter, 5, couponSection.getMessage());
        }
        if (couponSection.getNew_section_indicator()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(couponSection.getNew_section_indicator()));
        }
        if (couponSection.getMeta_info() != null) {
            CouponMetaInfo.ADAPTER.encodeWithTag(protoWriter, 7, couponSection.getMeta_info());
        }
        protoWriter.writeBytes(couponSection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CouponSection couponSection = (CouponSection) obj;
        int iE = couponSection.unknownFields().e();
        if (!Intrinsics.e(couponSection.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, couponSection.getTitle());
        }
        if (!Intrinsics.e(couponSection.getType(), CouponSection.CouponSectionType.COUPON_SECTION_TYPE_INVALID.INSTANCE)) {
            iE += CouponSection.CouponSectionType.ADAPTER.encodedSizeWithTag(2, couponSection.getType());
        }
        int iEncodedSizeWithTag = Coupon.ADAPTER.asRepeated().encodedSizeWithTag(3, couponSection.getCoupons()) + iE;
        if (!Intrinsics.e(couponSection.getTitle_icon_lottie_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(4, couponSection.getTitle_icon_lottie_id());
        }
        if (couponSection.getMessage() != null) {
            iEncodedSizeWithTag += CouponSectionTitleFlashMessage.ADAPTER.encodedSizeWithTag(5, couponSection.getMessage());
        }
        if (couponSection.getNew_section_indicator()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(couponSection.getNew_section_indicator()));
        }
        return couponSection.getMeta_info() != null ? CouponMetaInfo.ADAPTER.encodedSizeWithTag(7, couponSection.getMeta_info()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CouponSection couponSection = (CouponSection) obj;
        List listM256redactElements = Internal.m256redactElements(couponSection.getCoupons(), Coupon.ADAPTER);
        CouponSectionTitleFlashMessage message = couponSection.getMessage();
        CouponSectionTitleFlashMessage couponSectionTitleFlashMessageRedact = message != null ? CouponSectionTitleFlashMessage.ADAPTER.redact(message) : null;
        CouponMetaInfo meta_info = couponSection.getMeta_info();
        return CouponSection.a(couponSection, listM256redactElements, couponSectionTitleFlashMessageRedact, meta_info != null ? CouponMetaInfo.ADAPTER.redact(meta_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CouponSection couponSection = (CouponSection) obj;
        reverseProtoWriter.writeBytes(couponSection.unknownFields());
        if (couponSection.getMeta_info() != null) {
            CouponMetaInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 7, couponSection.getMeta_info());
        }
        if (couponSection.getNew_section_indicator()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(couponSection.getNew_section_indicator()));
        }
        if (couponSection.getMessage() != null) {
            CouponSectionTitleFlashMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 5, couponSection.getMessage());
        }
        if (!Intrinsics.e(couponSection.getTitle_icon_lottie_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, couponSection.getTitle_icon_lottie_id());
        }
        Coupon.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, couponSection.getCoupons());
        if (!Intrinsics.e(couponSection.getType(), CouponSection.CouponSectionType.COUPON_SECTION_TYPE_INVALID.INSTANCE)) {
            CouponSection.CouponSectionType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, couponSection.getType());
        }
        if (Intrinsics.e(couponSection.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, couponSection.getTitle());
    }
}
