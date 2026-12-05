package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class p4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CouponType couponTypeDecode = CouponType.COUPON_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        boolean zBooleanValue4 = false;
        OfferTagInfo offerTagInfoDecode = null;
        TermsAndConditions termsAndConditionsDecode = null;
        BenefitsInfo benefitsInfoDecode = null;
        CouponTimer couponTimerDecode = null;
        RibbonUiMeta ribbonUiMetaDecode = null;
        float fFloatValue = 0.0f;
        String strDecode10 = strDecode9;
        String strDecode11 = strDecode10;
        String strDecode12 = strDecode11;
        while (true) {
            CouponType couponType = couponTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Coupon(strDecode10, zBooleanValue, strDecode11, strDecode12, strDecode, strDecode2, strDecode3, strDecode4, offerTagInfoDecode, termsAndConditionsDecode, strDecode5, strDecode6, benefitsInfoDecode, zBooleanValue2, couponType, strDecode7, arrayList, couponTimerDecode, ribbonUiMetaDecode, strDecode8, fFloatValue, zBooleanValue3, zBooleanValue4, strDecode9, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    couponTypeDecode = couponType;
                    break;
                case 2:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    couponTypeDecode = couponType;
                    break;
                case 3:
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    couponTypeDecode = couponType;
                    break;
                case 4:
                    strDecode12 = ProtoAdapter.STRING.decode(protoReader);
                    couponTypeDecode = couponType;
                    break;
                case 5:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    couponTypeDecode = couponType;
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    couponTypeDecode = couponType;
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    couponTypeDecode = couponType;
                    break;
                case 8:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    couponTypeDecode = couponType;
                    break;
                case 9:
                    offerTagInfoDecode = OfferTagInfo.ADAPTER.decode(protoReader);
                    couponTypeDecode = couponType;
                    break;
                case 10:
                    termsAndConditionsDecode = TermsAndConditions.ADAPTER.decode(protoReader);
                    couponTypeDecode = couponType;
                    break;
                case 11:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    couponTypeDecode = couponType;
                    break;
                case 12:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    couponTypeDecode = couponType;
                    break;
                case 13:
                    benefitsInfoDecode = BenefitsInfo.ADAPTER.decode(protoReader);
                    couponTypeDecode = couponType;
                    break;
                case 14:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    couponTypeDecode = couponType;
                    break;
                case 15:
                    try {
                        couponTypeDecode = CouponType.ADAPTER.decode(protoReader);
                        arrayList = arrayList;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        couponTypeDecode = couponType;
                        strDecode10 = strDecode10;
                        strDecode11 = strDecode11;
                    }
                    break;
                case 16:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    couponTypeDecode = couponType;
                    break;
                case 17:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    couponTypeDecode = couponType;
                    strDecode10 = strDecode10;
                    strDecode11 = strDecode11;
                    break;
                case 18:
                    couponTimerDecode = CouponTimer.ADAPTER.decode(protoReader);
                    couponTypeDecode = couponType;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    ribbonUiMetaDecode = RibbonUiMeta.ADAPTER.decode(protoReader);
                    couponTypeDecode = couponType;
                    break;
                case 20:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    couponTypeDecode = couponType;
                    break;
                case 21:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    couponTypeDecode = couponType;
                    break;
                case 22:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    couponTypeDecode = couponType;
                    break;
                case 23:
                    zBooleanValue4 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    couponTypeDecode = couponType;
                    break;
                case 24:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    couponTypeDecode = couponType;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    couponTypeDecode = couponType;
                    strDecode10 = strDecode10;
                    strDecode11 = strDecode11;
                    break;
            }
            arrayList = arrayList;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Coupon coupon = (Coupon) obj;
        if (!Intrinsics.e(coupon.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, coupon.getId());
        }
        if (coupon.getApplicable()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(coupon.getApplicable()));
        }
        if (!Intrinsics.e(coupon.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, coupon.getTitle());
        }
        if (!Intrinsics.e(coupon.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, coupon.getSubtitle());
        }
        if (!Intrinsics.e(coupon.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, coupon.getDescription());
        }
        if (!Intrinsics.e(coupon.getLogo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, coupon.getLogo());
        }
        if (!Intrinsics.e(coupon.getRibbon_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, coupon.getRibbon_text());
        }
        if (!Intrinsics.e(coupon.getValidity_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, coupon.getValidity_text());
        }
        if (coupon.getOffer_tag() != null) {
            OfferTagInfo.ADAPTER.encodeWithTag(protoWriter, 9, coupon.getOffer_tag());
        }
        if (coupon.getTnc() != null) {
            TermsAndConditions.ADAPTER.encodeWithTag(protoWriter, 10, coupon.getTnc());
        }
        if (!Intrinsics.e(coupon.getCta_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, coupon.getCta_text());
        }
        if (!Intrinsics.e(coupon.getEmphasised_subtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, coupon.getEmphasised_subtitle());
        }
        if (coupon.getBenefits_info() != null) {
            BenefitsInfo.ADAPTER.encodeWithTag(protoWriter, 13, coupon.getBenefits_info());
        }
        if (coupon.getIs_double_offer()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 14, Boolean.valueOf(coupon.getIs_double_offer()));
        }
        if (!Intrinsics.e(coupon.getCoupon_type(), CouponType.COUPON_TYPE_INVALID.INSTANCE)) {
            CouponType.ADAPTER.encodeWithTag(protoWriter, 15, coupon.getCoupon_type());
        }
        if (!Intrinsics.e(coupon.getCta_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 16, coupon.getCta_type());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 17, coupon.getTag_identifiers());
        if (coupon.getTitle_timer() != null) {
            CouponTimer.ADAPTER.encodeWithTag(protoWriter, 18, coupon.getTitle_timer());
        }
        if (coupon.getRibbon_ui_meta() != null) {
            RibbonUiMeta.ADAPTER.encodeWithTag(protoWriter, 19, coupon.getRibbon_ui_meta());
        }
        if (!Intrinsics.e(coupon.getPayment_method(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 20, coupon.getPayment_method());
        }
        if (!Float.valueOf(coupon.getAbsolute_savings()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 21, Float.valueOf(coupon.getAbsolute_savings()));
        }
        if (coupon.getIs_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 22, Boolean.valueOf(coupon.getIs_selected()));
        }
        if (coupon.getIs_best_coupon()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 23, Boolean.valueOf(coupon.getIs_best_coupon()));
        }
        if (!Intrinsics.e(coupon.getBusiness_line(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 24, coupon.getBusiness_line());
        }
        protoWriter.writeBytes(coupon.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Coupon coupon = (Coupon) obj;
        int iE = coupon.unknownFields().e();
        if (!Intrinsics.e(coupon.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, coupon.getId());
        }
        if (coupon.getApplicable()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(coupon.getApplicable()));
        }
        if (!Intrinsics.e(coupon.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, coupon.getTitle());
        }
        if (!Intrinsics.e(coupon.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, coupon.getSubtitle());
        }
        if (!Intrinsics.e(coupon.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, coupon.getDescription());
        }
        if (!Intrinsics.e(coupon.getLogo(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, coupon.getLogo());
        }
        if (!Intrinsics.e(coupon.getRibbon_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, coupon.getRibbon_text());
        }
        if (!Intrinsics.e(coupon.getValidity_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, coupon.getValidity_text());
        }
        if (coupon.getOffer_tag() != null) {
            iE += OfferTagInfo.ADAPTER.encodedSizeWithTag(9, coupon.getOffer_tag());
        }
        if (coupon.getTnc() != null) {
            iE += TermsAndConditions.ADAPTER.encodedSizeWithTag(10, coupon.getTnc());
        }
        if (!Intrinsics.e(coupon.getCta_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, coupon.getCta_text());
        }
        if (!Intrinsics.e(coupon.getEmphasised_subtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(12, coupon.getEmphasised_subtitle());
        }
        if (coupon.getBenefits_info() != null) {
            iE += BenefitsInfo.ADAPTER.encodedSizeWithTag(13, coupon.getBenefits_info());
        }
        if (coupon.getIs_double_offer()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(14, Boolean.valueOf(coupon.getIs_double_offer()));
        }
        if (!Intrinsics.e(coupon.getCoupon_type(), CouponType.COUPON_TYPE_INVALID.INSTANCE)) {
            iE += CouponType.ADAPTER.encodedSizeWithTag(15, coupon.getCoupon_type());
        }
        if (!Intrinsics.e(coupon.getCta_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(16, coupon.getCta_type());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(17, coupon.getTag_identifiers()) + iE;
        if (coupon.getTitle_timer() != null) {
            iEncodedSizeWithTag += CouponTimer.ADAPTER.encodedSizeWithTag(18, coupon.getTitle_timer());
        }
        if (coupon.getRibbon_ui_meta() != null) {
            iEncodedSizeWithTag += RibbonUiMeta.ADAPTER.encodedSizeWithTag(19, coupon.getRibbon_ui_meta());
        }
        if (!Intrinsics.e(coupon.getPayment_method(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(20, coupon.getPayment_method());
        }
        if (!Float.valueOf(coupon.getAbsolute_savings()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iEncodedSizeWithTag += ProtoAdapter.FLOAT.encodedSizeWithTag(21, Float.valueOf(coupon.getAbsolute_savings()));
        }
        if (coupon.getIs_selected()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(22, Boolean.valueOf(coupon.getIs_selected()));
        }
        if (coupon.getIs_best_coupon()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(23, Boolean.valueOf(coupon.getIs_best_coupon()));
        }
        return !Intrinsics.e(coupon.getBusiness_line(), "") ? protoAdapter.encodedSizeWithTag(24, coupon.getBusiness_line()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Coupon coupon = (Coupon) obj;
        OfferTagInfo offer_tag = coupon.getOffer_tag();
        OfferTagInfo offerTagInfoRedact = offer_tag != null ? OfferTagInfo.ADAPTER.redact(offer_tag) : null;
        TermsAndConditions tnc = coupon.getTnc();
        TermsAndConditions termsAndConditionsRedact = tnc != null ? TermsAndConditions.ADAPTER.redact(tnc) : null;
        BenefitsInfo benefits_info = coupon.getBenefits_info();
        BenefitsInfo benefitsInfoRedact = benefits_info != null ? BenefitsInfo.ADAPTER.redact(benefits_info) : null;
        CouponTimer title_timer = coupon.getTitle_timer();
        CouponTimer couponTimerRedact = title_timer != null ? CouponTimer.ADAPTER.redact(title_timer) : null;
        RibbonUiMeta ribbon_ui_meta = coupon.getRibbon_ui_meta();
        return Coupon.a(coupon, offerTagInfoRedact, termsAndConditionsRedact, benefitsInfoRedact, couponTimerRedact, ribbon_ui_meta != null ? RibbonUiMeta.ADAPTER.redact(ribbon_ui_meta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Coupon coupon = (Coupon) obj;
        reverseProtoWriter.writeBytes(coupon.unknownFields());
        if (!Intrinsics.e(coupon.getBusiness_line(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 24, coupon.getBusiness_line());
        }
        if (coupon.getIs_best_coupon()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 23, Boolean.valueOf(coupon.getIs_best_coupon()));
        }
        if (coupon.getIs_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 22, Boolean.valueOf(coupon.getIs_selected()));
        }
        if (!Float.valueOf(coupon.getAbsolute_savings()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 21, Float.valueOf(coupon.getAbsolute_savings()));
        }
        if (!Intrinsics.e(coupon.getPayment_method(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 20, coupon.getPayment_method());
        }
        if (coupon.getRibbon_ui_meta() != null) {
            RibbonUiMeta.ADAPTER.encodeWithTag(reverseProtoWriter, 19, coupon.getRibbon_ui_meta());
        }
        if (coupon.getTitle_timer() != null) {
            CouponTimer.ADAPTER.encodeWithTag(reverseProtoWriter, 18, coupon.getTitle_timer());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 17, coupon.getTag_identifiers());
        if (!Intrinsics.e(coupon.getCta_type(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 16, coupon.getCta_type());
        }
        if (!Intrinsics.e(coupon.getCoupon_type(), CouponType.COUPON_TYPE_INVALID.INSTANCE)) {
            CouponType.ADAPTER.encodeWithTag(reverseProtoWriter, 15, coupon.getCoupon_type());
        }
        if (coupon.getIs_double_offer()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 14, Boolean.valueOf(coupon.getIs_double_offer()));
        }
        if (coupon.getBenefits_info() != null) {
            BenefitsInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 13, coupon.getBenefits_info());
        }
        if (!Intrinsics.e(coupon.getEmphasised_subtitle(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 12, coupon.getEmphasised_subtitle());
        }
        if (!Intrinsics.e(coupon.getCta_text(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 11, coupon.getCta_text());
        }
        if (coupon.getTnc() != null) {
            TermsAndConditions.ADAPTER.encodeWithTag(reverseProtoWriter, 10, coupon.getTnc());
        }
        if (coupon.getOffer_tag() != null) {
            OfferTagInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 9, coupon.getOffer_tag());
        }
        if (!Intrinsics.e(coupon.getValidity_text(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 8, coupon.getValidity_text());
        }
        if (!Intrinsics.e(coupon.getRibbon_text(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 7, coupon.getRibbon_text());
        }
        if (!Intrinsics.e(coupon.getLogo(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 6, coupon.getLogo());
        }
        if (!Intrinsics.e(coupon.getDescription(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 5, coupon.getDescription());
        }
        if (!Intrinsics.e(coupon.getSubtitle(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, coupon.getSubtitle());
        }
        if (!Intrinsics.e(coupon.getTitle(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, coupon.getTitle());
        }
        if (coupon.getApplicable()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(coupon.getApplicable()));
        }
        if (Intrinsics.e(coupon.getId(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, coupon.getId());
    }
}
