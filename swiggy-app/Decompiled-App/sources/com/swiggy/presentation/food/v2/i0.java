package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.Rating;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i0 extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0036. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        BusinessLine businessLine;
        Bytes.LogoCtx logoCtx;
        TextInfo textInfo;
        Bytes.BytesDisplayType bytesDisplayTypeDecode = Bytes.BytesDisplayType.BYTES_DISPLAY_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        BusinessLine.BUSINESS_LINE_INVALID business_line_invalid = BusinessLine.BUSINESS_LINE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        TextInfo textInfoDecode3 = null;
        Rating ratingDecode = null;
        Bytes.FavouriteEntity favouriteEntityDecode = null;
        Bytes.ShareEntity shareEntityDecode = null;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        Bytes.MetaInfo metaInfoDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        BusinessLine businessLineDecode = business_line_invalid;
        Bytes.LogoCtx logoCtxDecode = null;
        while (true) {
            Bytes.BytesDisplayType bytesDisplayType = bytesDisplayTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Bytes(bytesDisplayType, logoCtxDecode, textInfoDecode, textInfoDecode2, textInfoDecode3, ratingDecode, arrayList, arrayList2, favouriteEntityDecode, businessLineDecode, strDecode, shareEntityDecode, ctaDecode, analyticsDecode, strDecode2, strDecode3, metaInfoDecode, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    businessLine = businessLineDecode;
                    logoCtx = logoCtxDecode;
                    textInfo = textInfoDecode;
                    try {
                        bytesDisplayTypeDecode = Bytes.BytesDisplayType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        bytesDisplayTypeDecode = bytesDisplayType;
                    }
                    businessLineDecode = businessLine;
                    logoCtxDecode = logoCtx;
                    textInfoDecode = textInfo;
                    break;
                case 2:
                    logoCtxDecode = Bytes.LogoCtx.ADAPTER.decode(protoReader);
                    bytesDisplayTypeDecode = bytesDisplayType;
                    break;
                case 3:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    bytesDisplayTypeDecode = bytesDisplayType;
                    break;
                case 4:
                    textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                    bytesDisplayTypeDecode = bytesDisplayType;
                    break;
                case 5:
                    textInfoDecode3 = TextInfo.ADAPTER.decode(protoReader);
                    bytesDisplayTypeDecode = bytesDisplayType;
                    break;
                case 6:
                    ratingDecode = Rating.ADAPTER.decode(protoReader);
                    bytesDisplayTypeDecode = bytesDisplayType;
                    break;
                case 7:
                    businessLine = businessLineDecode;
                    logoCtx = logoCtxDecode;
                    textInfo = textInfoDecode;
                    arrayList.add(Media.ADAPTER.decode(protoReader));
                    bytesDisplayTypeDecode = bytesDisplayType;
                    businessLineDecode = businessLine;
                    logoCtxDecode = logoCtx;
                    textInfoDecode = textInfo;
                    break;
                case 8:
                    businessLine = businessLineDecode;
                    logoCtx = logoCtxDecode;
                    textInfo = textInfoDecode;
                    arrayList2.add(Bytes.Offer.ADAPTER.decode(protoReader));
                    bytesDisplayTypeDecode = bytesDisplayType;
                    businessLineDecode = businessLine;
                    logoCtxDecode = logoCtx;
                    textInfoDecode = textInfo;
                    break;
                case 9:
                    favouriteEntityDecode = Bytes.FavouriteEntity.ADAPTER.decode(protoReader);
                    bytesDisplayTypeDecode = bytesDisplayType;
                    break;
                case 10:
                    try {
                        businessLineDecode = BusinessLine.ADAPTER.decode(protoReader);
                        bytesDisplayTypeDecode = bytesDisplayType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        businessLine = businessLineDecode;
                        logoCtx = logoCtxDecode;
                        textInfo = textInfoDecode;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        bytesDisplayTypeDecode = bytesDisplayType;
                        businessLineDecode = businessLine;
                        logoCtxDecode = logoCtx;
                        textInfoDecode = textInfo;
                    }
                    break;
                case 11:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    bytesDisplayTypeDecode = bytesDisplayType;
                    break;
                case 12:
                    shareEntityDecode = Bytes.ShareEntity.ADAPTER.decode(protoReader);
                    bytesDisplayTypeDecode = bytesDisplayType;
                    break;
                case 13:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    bytesDisplayTypeDecode = bytesDisplayType;
                    break;
                case 14:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    bytesDisplayTypeDecode = bytesDisplayType;
                    break;
                case 15:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    bytesDisplayTypeDecode = bytesDisplayType;
                    break;
                case 16:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    bytesDisplayTypeDecode = bytesDisplayType;
                    break;
                case 17:
                    metaInfoDecode = Bytes.MetaInfo.ADAPTER.decode(protoReader);
                    bytesDisplayTypeDecode = bytesDisplayType;
                    break;
                case 18:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    bytesDisplayTypeDecode = bytesDisplayType;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    businessLine = businessLineDecode;
                    logoCtx = logoCtxDecode;
                    textInfo = textInfoDecode;
                    bytesDisplayTypeDecode = bytesDisplayType;
                    businessLineDecode = businessLine;
                    logoCtxDecode = logoCtx;
                    textInfoDecode = textInfo;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Bytes bytes = (Bytes) obj;
        if (!Intrinsics.e(bytes.getDisplay_type(), Bytes.BytesDisplayType.BYTES_DISPLAY_TYPE_INVALID.INSTANCE)) {
            Bytes.BytesDisplayType.ADAPTER.encodeWithTag(protoWriter, 1, bytes.getDisplay_type());
        }
        if (bytes.getLogo() != null) {
            Bytes.LogoCtx.ADAPTER.encodeWithTag(protoWriter, 2, bytes.getLogo());
        }
        if (bytes.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 3, bytes.getTitle());
        }
        if (bytes.getSubtitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 4, bytes.getSubtitle());
        }
        if (bytes.getSubheading() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 5, bytes.getSubheading());
        }
        if (bytes.getRatings_info() != null) {
            Rating.ADAPTER.encodeWithTag(protoWriter, 6, bytes.getRatings_info());
        }
        Media.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, bytes.getMedia_files());
        Bytes.Offer.ADAPTER.asRepeated().encodeWithTag(protoWriter, 8, bytes.getOffers());
        if (bytes.getFavourite() != null) {
            Bytes.FavouriteEntity.ADAPTER.encodeWithTag(protoWriter, 9, bytes.getFavourite());
        }
        if (!Intrinsics.e(bytes.getBusiness_line(), BusinessLine.BUSINESS_LINE_INVALID.INSTANCE)) {
            BusinessLine.ADAPTER.encodeWithTag(protoWriter, 10, bytes.getBusiness_line());
        }
        if (!Intrinsics.e(bytes.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, bytes.getEntity_id());
        }
        if (bytes.getShare() != null) {
            Bytes.ShareEntity.ADAPTER.encodeWithTag(protoWriter, 12, bytes.getShare());
        }
        if (bytes.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 13, bytes.getCta());
        }
        if (bytes.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 14, bytes.getAnalytics());
        }
        if (!Intrinsics.e(bytes.getThumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 15, bytes.getThumbnail());
        }
        if (!Intrinsics.e(bytes.getDelivery_time(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 16, bytes.getDelivery_time());
        }
        if (bytes.getMeta_info() != null) {
            Bytes.MetaInfo.ADAPTER.encodeWithTag(protoWriter, 17, bytes.getMeta_info());
        }
        if (!Intrinsics.e(bytes.getContent_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 18, bytes.getContent_id());
        }
        protoWriter.writeBytes(bytes.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Bytes bytes = (Bytes) obj;
        int iE = bytes.unknownFields().e();
        if (!Intrinsics.e(bytes.getDisplay_type(), Bytes.BytesDisplayType.BYTES_DISPLAY_TYPE_INVALID.INSTANCE)) {
            iE += Bytes.BytesDisplayType.ADAPTER.encodedSizeWithTag(1, bytes.getDisplay_type());
        }
        if (bytes.getLogo() != null) {
            iE += Bytes.LogoCtx.ADAPTER.encodedSizeWithTag(2, bytes.getLogo());
        }
        if (bytes.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(3, bytes.getTitle());
        }
        if (bytes.getSubtitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(4, bytes.getSubtitle());
        }
        if (bytes.getSubheading() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(5, bytes.getSubheading());
        }
        if (bytes.getRatings_info() != null) {
            iE += Rating.ADAPTER.encodedSizeWithTag(6, bytes.getRatings_info());
        }
        int iEncodedSizeWithTag = Bytes.Offer.ADAPTER.asRepeated().encodedSizeWithTag(8, bytes.getOffers()) + Media.ADAPTER.asRepeated().encodedSizeWithTag(7, bytes.getMedia_files()) + iE;
        if (bytes.getFavourite() != null) {
            iEncodedSizeWithTag += Bytes.FavouriteEntity.ADAPTER.encodedSizeWithTag(9, bytes.getFavourite());
        }
        if (!Intrinsics.e(bytes.getBusiness_line(), BusinessLine.BUSINESS_LINE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += BusinessLine.ADAPTER.encodedSizeWithTag(10, bytes.getBusiness_line());
        }
        if (!Intrinsics.e(bytes.getEntity_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(11, bytes.getEntity_id());
        }
        if (bytes.getShare() != null) {
            iEncodedSizeWithTag += Bytes.ShareEntity.ADAPTER.encodedSizeWithTag(12, bytes.getShare());
        }
        if (bytes.getCta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(13, bytes.getCta());
        }
        if (bytes.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(14, bytes.getAnalytics());
        }
        if (!Intrinsics.e(bytes.getThumbnail(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(15, bytes.getThumbnail());
        }
        if (!Intrinsics.e(bytes.getDelivery_time(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(16, bytes.getDelivery_time());
        }
        if (bytes.getMeta_info() != null) {
            iEncodedSizeWithTag += Bytes.MetaInfo.ADAPTER.encodedSizeWithTag(17, bytes.getMeta_info());
        }
        return !Intrinsics.e(bytes.getContent_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(18, bytes.getContent_id()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Bytes bytes = (Bytes) obj;
        Bytes.LogoCtx logo = bytes.getLogo();
        Bytes.LogoCtx logoCtxRedact = logo != null ? Bytes.LogoCtx.ADAPTER.redact(logo) : null;
        TextInfo title = bytes.getTitle();
        TextInfo textInfoRedact = title != null ? TextInfo.ADAPTER.redact(title) : null;
        TextInfo subtitle = bytes.getSubtitle();
        TextInfo textInfoRedact2 = subtitle != null ? TextInfo.ADAPTER.redact(subtitle) : null;
        TextInfo subheading = bytes.getSubheading();
        TextInfo textInfoRedact3 = subheading != null ? TextInfo.ADAPTER.redact(subheading) : null;
        Rating ratings_info = bytes.getRatings_info();
        Rating ratingRedact = ratings_info != null ? Rating.ADAPTER.redact(ratings_info) : null;
        List listM256redactElements = Internal.m256redactElements(bytes.getMedia_files(), Media.ADAPTER);
        List listM256redactElements2 = Internal.m256redactElements(bytes.getOffers(), Bytes.Offer.ADAPTER);
        Bytes.FavouriteEntity favourite = bytes.getFavourite();
        Bytes.FavouriteEntity favouriteEntityRedact = favourite != null ? Bytes.FavouriteEntity.ADAPTER.redact(favourite) : null;
        Bytes.ShareEntity share = bytes.getShare();
        Bytes.ShareEntity shareEntityRedact = share != null ? Bytes.ShareEntity.ADAPTER.redact(share) : null;
        Cta cta = bytes.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = bytes.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        Bytes.MetaInfo meta_info = bytes.getMeta_info();
        return Bytes.a(bytes, logoCtxRedact, textInfoRedact, textInfoRedact2, textInfoRedact3, ratingRedact, listM256redactElements, listM256redactElements2, favouriteEntityRedact, shareEntityRedact, ctaRedact, analyticsRedact, meta_info != null ? Bytes.MetaInfo.ADAPTER.redact(meta_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Bytes bytes = (Bytes) obj;
        reverseProtoWriter.writeBytes(bytes.unknownFields());
        if (!Intrinsics.e(bytes.getContent_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 18, bytes.getContent_id());
        }
        if (bytes.getMeta_info() != null) {
            Bytes.MetaInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 17, bytes.getMeta_info());
        }
        if (!Intrinsics.e(bytes.getDelivery_time(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 16, bytes.getDelivery_time());
        }
        if (!Intrinsics.e(bytes.getThumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 15, bytes.getThumbnail());
        }
        if (bytes.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 14, bytes.getAnalytics());
        }
        if (bytes.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 13, bytes.getCta());
        }
        if (bytes.getShare() != null) {
            Bytes.ShareEntity.ADAPTER.encodeWithTag(reverseProtoWriter, 12, bytes.getShare());
        }
        if (!Intrinsics.e(bytes.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, bytes.getEntity_id());
        }
        if (!Intrinsics.e(bytes.getBusiness_line(), BusinessLine.BUSINESS_LINE_INVALID.INSTANCE)) {
            BusinessLine.ADAPTER.encodeWithTag(reverseProtoWriter, 10, bytes.getBusiness_line());
        }
        if (bytes.getFavourite() != null) {
            Bytes.FavouriteEntity.ADAPTER.encodeWithTag(reverseProtoWriter, 9, bytes.getFavourite());
        }
        Bytes.Offer.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 8, bytes.getOffers());
        Media.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 7, bytes.getMedia_files());
        if (bytes.getRatings_info() != null) {
            Rating.ADAPTER.encodeWithTag(reverseProtoWriter, 6, bytes.getRatings_info());
        }
        if (bytes.getSubheading() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 5, bytes.getSubheading());
        }
        if (bytes.getSubtitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, bytes.getSubtitle());
        }
        if (bytes.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, bytes.getTitle());
        }
        if (bytes.getLogo() != null) {
            Bytes.LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 2, bytes.getLogo());
        }
        if (Intrinsics.e(bytes.getDisplay_type(), Bytes.BytesDisplayType.BYTES_DISPLAY_TYPE_INVALID.INSTANCE)) {
            return;
        }
        Bytes.BytesDisplayType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, bytes.getDisplay_type());
    }
}
