package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        OfferBannerType offerBannerTypeDecode = OfferBannerType.OFFER_BANNER_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        OfferInfo offerInfoDecode = null;
        Style styleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferWidgetBanner(offerInfoDecode, offerBannerTypeDecode, styleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                offerInfoDecode = OfferInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                try {
                    offerBannerTypeDecode = OfferBannerType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                styleDecode = Style.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferWidgetBanner offerWidgetBanner = (OfferWidgetBanner) obj;
        if (offerWidgetBanner.getOffer_info() != null) {
            OfferInfo.ADAPTER.encodeWithTag(protoWriter, 1, offerWidgetBanner.getOffer_info());
        }
        if (!Intrinsics.e(offerWidgetBanner.getWidget_type(), OfferBannerType.OFFER_BANNER_TYPE_INVALID.INSTANCE)) {
            OfferBannerType.ADAPTER.encodeWithTag(protoWriter, 2, offerWidgetBanner.getWidget_type());
        }
        if (offerWidgetBanner.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 3, offerWidgetBanner.getStyle());
        }
        protoWriter.writeBytes(offerWidgetBanner.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferWidgetBanner offerWidgetBanner = (OfferWidgetBanner) obj;
        int iE = offerWidgetBanner.unknownFields().e();
        if (offerWidgetBanner.getOffer_info() != null) {
            iE += OfferInfo.ADAPTER.encodedSizeWithTag(1, offerWidgetBanner.getOffer_info());
        }
        if (!Intrinsics.e(offerWidgetBanner.getWidget_type(), OfferBannerType.OFFER_BANNER_TYPE_INVALID.INSTANCE)) {
            iE += OfferBannerType.ADAPTER.encodedSizeWithTag(2, offerWidgetBanner.getWidget_type());
        }
        return offerWidgetBanner.getStyle() != null ? Style.ADAPTER.encodedSizeWithTag(3, offerWidgetBanner.getStyle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OfferWidgetBanner offerWidgetBanner = (OfferWidgetBanner) obj;
        OfferInfo offer_info = offerWidgetBanner.getOffer_info();
        OfferInfo offerInfoRedact = offer_info != null ? OfferInfo.ADAPTER.redact(offer_info) : null;
        Style style = offerWidgetBanner.getStyle();
        return OfferWidgetBanner.a(offerWidgetBanner, offerInfoRedact, style != null ? Style.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferWidgetBanner offerWidgetBanner = (OfferWidgetBanner) obj;
        reverseProtoWriter.writeBytes(offerWidgetBanner.unknownFields());
        if (offerWidgetBanner.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 3, offerWidgetBanner.getStyle());
        }
        if (!Intrinsics.e(offerWidgetBanner.getWidget_type(), OfferBannerType.OFFER_BANNER_TYPE_INVALID.INSTANCE)) {
            OfferBannerType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, offerWidgetBanner.getWidget_type());
        }
        if (offerWidgetBanner.getOffer_info() != null) {
            OfferInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, offerWidgetBanner.getOffer_info());
        }
    }
}
