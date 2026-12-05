package com.swiggy.rng.growth.offersfoodbusiness.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        BadgeType badgeTypeDecode = BadgeType.BADGE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        LogoCtx logoCtxDecode = null;
        while (true) {
            BadgeType badgeType = badgeTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new LoyaltyDiscoverPresentationInfo(logoCtxDecode, strDecode, strDecode2, badgeType, strDecode3, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        logoCtxDecode = LogoCtx.ADAPTER.decode(protoReader);
                        break;
                    case 2:
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        try {
                            badgeTypeDecode = BadgeType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    case 5:
                        strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 7:
                        strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.readUnknownField(iNextTag);
                        break;
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo = (LoyaltyDiscoverPresentationInfo) obj;
        if (loyaltyDiscoverPresentationInfo.getLogo_ctx() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 1, loyaltyDiscoverPresentationInfo.getLogo_ctx());
        }
        if (!Intrinsics.e(loyaltyDiscoverPresentationInfo.getFreedel_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, loyaltyDiscoverPresentationInfo.getFreedel_message());
        }
        if (!Intrinsics.e(loyaltyDiscoverPresentationInfo.getExclusive_offer_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, loyaltyDiscoverPresentationInfo.getExclusive_offer_message());
        }
        if (!Intrinsics.e(loyaltyDiscoverPresentationInfo.getBadge_type(), BadgeType.BADGE_TYPE_INVALID.INSTANCE)) {
            BadgeType.ADAPTER.encodeWithTag(protoWriter, 4, loyaltyDiscoverPresentationInfo.getBadge_type());
        }
        if (!Intrinsics.e(loyaltyDiscoverPresentationInfo.getOffer_sub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, loyaltyDiscoverPresentationInfo.getOffer_sub_text());
        }
        if (!Intrinsics.e(loyaltyDiscoverPresentationInfo.getNon_swiggy_one_freedel_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, loyaltyDiscoverPresentationInfo.getNon_swiggy_one_freedel_message());
        }
        if (!Intrinsics.e(loyaltyDiscoverPresentationInfo.getSecondary_exclusive_offer_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, loyaltyDiscoverPresentationInfo.getSecondary_exclusive_offer_message());
        }
        protoWriter.writeBytes(loyaltyDiscoverPresentationInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo = (LoyaltyDiscoverPresentationInfo) obj;
        int iE = loyaltyDiscoverPresentationInfo.unknownFields().e();
        if (loyaltyDiscoverPresentationInfo.getLogo_ctx() != null) {
            iE += LogoCtx.ADAPTER.encodedSizeWithTag(1, loyaltyDiscoverPresentationInfo.getLogo_ctx());
        }
        if (!Intrinsics.e(loyaltyDiscoverPresentationInfo.getFreedel_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, loyaltyDiscoverPresentationInfo.getFreedel_message());
        }
        if (!Intrinsics.e(loyaltyDiscoverPresentationInfo.getExclusive_offer_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, loyaltyDiscoverPresentationInfo.getExclusive_offer_message());
        }
        if (!Intrinsics.e(loyaltyDiscoverPresentationInfo.getBadge_type(), BadgeType.BADGE_TYPE_INVALID.INSTANCE)) {
            iE += BadgeType.ADAPTER.encodedSizeWithTag(4, loyaltyDiscoverPresentationInfo.getBadge_type());
        }
        if (!Intrinsics.e(loyaltyDiscoverPresentationInfo.getOffer_sub_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, loyaltyDiscoverPresentationInfo.getOffer_sub_text());
        }
        if (!Intrinsics.e(loyaltyDiscoverPresentationInfo.getNon_swiggy_one_freedel_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, loyaltyDiscoverPresentationInfo.getNon_swiggy_one_freedel_message());
        }
        return !Intrinsics.e(loyaltyDiscoverPresentationInfo.getSecondary_exclusive_offer_message(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(7, loyaltyDiscoverPresentationInfo.getSecondary_exclusive_offer_message()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo = (LoyaltyDiscoverPresentationInfo) obj;
        LogoCtx logo_ctx = loyaltyDiscoverPresentationInfo.getLogo_ctx();
        return LoyaltyDiscoverPresentationInfo.a(loyaltyDiscoverPresentationInfo, logo_ctx != null ? LogoCtx.ADAPTER.redact(logo_ctx) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo = (LoyaltyDiscoverPresentationInfo) obj;
        reverseProtoWriter.writeBytes(loyaltyDiscoverPresentationInfo.unknownFields());
        if (!Intrinsics.e(loyaltyDiscoverPresentationInfo.getSecondary_exclusive_offer_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, loyaltyDiscoverPresentationInfo.getSecondary_exclusive_offer_message());
        }
        if (!Intrinsics.e(loyaltyDiscoverPresentationInfo.getNon_swiggy_one_freedel_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, loyaltyDiscoverPresentationInfo.getNon_swiggy_one_freedel_message());
        }
        if (!Intrinsics.e(loyaltyDiscoverPresentationInfo.getOffer_sub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, loyaltyDiscoverPresentationInfo.getOffer_sub_text());
        }
        if (!Intrinsics.e(loyaltyDiscoverPresentationInfo.getBadge_type(), BadgeType.BADGE_TYPE_INVALID.INSTANCE)) {
            BadgeType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, loyaltyDiscoverPresentationInfo.getBadge_type());
        }
        if (!Intrinsics.e(loyaltyDiscoverPresentationInfo.getExclusive_offer_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, loyaltyDiscoverPresentationInfo.getExclusive_offer_message());
        }
        if (!Intrinsics.e(loyaltyDiscoverPresentationInfo.getFreedel_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, loyaltyDiscoverPresentationInfo.getFreedel_message());
        }
        if (loyaltyDiscoverPresentationInfo.getLogo_ctx() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 1, loyaltyDiscoverPresentationInfo.getLogo_ctx());
        }
    }
}
