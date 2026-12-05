package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FeaturedProductsWidgetViewType featuredProductsWidgetViewTypeDecode = FeaturedProductsWidgetViewType.FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        Header headerDecode = null;
        FeaturedProductsCardStyling featuredProductsCardStylingDecode = null;
        Cta ctaDecode = null;
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        Analytics analyticsDecode = null;
        MediaInfoLayoutCard mediaInfoLayoutCardDecode = null;
        String strDecode4 = strDecode3;
        while (true) {
            FeaturedProductsWidgetViewType featuredProductsWidgetViewType = featuredProductsWidgetViewTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FeaturedProductsCard(featuredProductsWidgetViewType, strDecode4, headerDecode, strDecode, strDecode2, strDecode3, featuredProductsCardStylingDecode, ctaDecode, arrayList, itemStyleDecode, arrayList2, analyticsDecode, mediaInfoLayoutCardDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    try {
                        featuredProductsWidgetViewTypeDecode = FeaturedProductsWidgetViewType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        featuredProductsWidgetViewTypeDecode = featuredProductsWidgetViewType;
                        strDecode4 = strDecode4;
                        strDecode2 = strDecode2;
                        strDecode = strDecode;
                    }
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    featuredProductsWidgetViewTypeDecode = featuredProductsWidgetViewType;
                    break;
                case 3:
                    headerDecode = Header.ADAPTER.decode(protoReader);
                    featuredProductsWidgetViewTypeDecode = featuredProductsWidgetViewType;
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    featuredProductsWidgetViewTypeDecode = featuredProductsWidgetViewType;
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    featuredProductsWidgetViewTypeDecode = featuredProductsWidgetViewType;
                    break;
                case 6:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    featuredProductsWidgetViewTypeDecode = featuredProductsWidgetViewType;
                    break;
                case 7:
                    featuredProductsCardStylingDecode = FeaturedProductsCardStyling.ADAPTER.decode(protoReader);
                    featuredProductsWidgetViewTypeDecode = featuredProductsWidgetViewType;
                    break;
                case 8:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    featuredProductsWidgetViewTypeDecode = featuredProductsWidgetViewType;
                    break;
                case 9:
                    arrayList.add(Feature.ADAPTER.decode(protoReader));
                    featuredProductsWidgetViewTypeDecode = featuredProductsWidgetViewType;
                    strDecode4 = strDecode4;
                    strDecode2 = strDecode2;
                    strDecode = strDecode;
                    break;
                case 10:
                    itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
                    featuredProductsWidgetViewTypeDecode = featuredProductsWidgetViewType;
                    break;
                case 11:
                    arrayList2.add(Item.ADAPTER.decode(protoReader));
                    featuredProductsWidgetViewTypeDecode = featuredProductsWidgetViewType;
                    strDecode4 = strDecode4;
                    strDecode2 = strDecode2;
                    strDecode = strDecode;
                    break;
                case 12:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    featuredProductsWidgetViewTypeDecode = featuredProductsWidgetViewType;
                    break;
                case 13:
                    mediaInfoLayoutCardDecode = MediaInfoLayoutCard.ADAPTER.decode(protoReader);
                    featuredProductsWidgetViewTypeDecode = featuredProductsWidgetViewType;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    featuredProductsWidgetViewTypeDecode = featuredProductsWidgetViewType;
                    strDecode4 = strDecode4;
                    strDecode2 = strDecode2;
                    strDecode = strDecode;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FeaturedProductsCard featuredProductsCard = (FeaturedProductsCard) obj;
        if (!Intrinsics.e(featuredProductsCard.getView_type(), FeaturedProductsWidgetViewType.FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INVALID.INSTANCE)) {
            FeaturedProductsWidgetViewType.ADAPTER.encodeWithTag(protoWriter, 1, featuredProductsCard.getView_type());
        }
        if (!Intrinsics.e(featuredProductsCard.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, featuredProductsCard.getWidget_id());
        }
        if (featuredProductsCard.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(protoWriter, 3, featuredProductsCard.getHeader_());
        }
        if (!Intrinsics.e(featuredProductsCard.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, featuredProductsCard.getText());
        }
        if (!Intrinsics.e(featuredProductsCard.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, featuredProductsCard.getSub_text());
        }
        if (!Intrinsics.e(featuredProductsCard.getLoader_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, featuredProductsCard.getLoader_text());
        }
        if (featuredProductsCard.getStyling() != null) {
            FeaturedProductsCardStyling.ADAPTER.encodeWithTag(protoWriter, 7, featuredProductsCard.getStyling());
        }
        if (featuredProductsCard.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 8, featuredProductsCard.getCta());
        }
        Feature.ADAPTER.asRepeated().encodeWithTag(protoWriter, 9, featuredProductsCard.getFeatures());
        if (featuredProductsCard.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 10, featuredProductsCard.getItem_style());
        }
        Item.ADAPTER.asRepeated().encodeWithTag(protoWriter, 11, featuredProductsCard.getItems());
        if (featuredProductsCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 12, featuredProductsCard.getAnalytics());
        }
        if (featuredProductsCard.getMedia_info_layout_card() != null) {
            MediaInfoLayoutCard.ADAPTER.encodeWithTag(protoWriter, 13, featuredProductsCard.getMedia_info_layout_card());
        }
        protoWriter.writeBytes(featuredProductsCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FeaturedProductsCard featuredProductsCard = (FeaturedProductsCard) obj;
        int iE = featuredProductsCard.unknownFields().e();
        if (!Intrinsics.e(featuredProductsCard.getView_type(), FeaturedProductsWidgetViewType.FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INVALID.INSTANCE)) {
            iE += FeaturedProductsWidgetViewType.ADAPTER.encodedSizeWithTag(1, featuredProductsCard.getView_type());
        }
        if (!Intrinsics.e(featuredProductsCard.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, featuredProductsCard.getWidget_id());
        }
        if (featuredProductsCard.getHeader_() != null) {
            iE += Header.ADAPTER.encodedSizeWithTag(3, featuredProductsCard.getHeader_());
        }
        if (!Intrinsics.e(featuredProductsCard.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, featuredProductsCard.getText());
        }
        if (!Intrinsics.e(featuredProductsCard.getSub_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, featuredProductsCard.getSub_text());
        }
        if (!Intrinsics.e(featuredProductsCard.getLoader_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, featuredProductsCard.getLoader_text());
        }
        if (featuredProductsCard.getStyling() != null) {
            iE += FeaturedProductsCardStyling.ADAPTER.encodedSizeWithTag(7, featuredProductsCard.getStyling());
        }
        if (featuredProductsCard.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(8, featuredProductsCard.getCta());
        }
        int iEncodedSizeWithTag = Feature.ADAPTER.asRepeated().encodedSizeWithTag(9, featuredProductsCard.getFeatures()) + iE;
        if (featuredProductsCard.getItem_style() != null) {
            iEncodedSizeWithTag += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(10, featuredProductsCard.getItem_style());
        }
        int iEncodedSizeWithTag2 = Item.ADAPTER.asRepeated().encodedSizeWithTag(11, featuredProductsCard.getItems()) + iEncodedSizeWithTag;
        if (featuredProductsCard.getAnalytics() != null) {
            iEncodedSizeWithTag2 += Analytics.ADAPTER.encodedSizeWithTag(12, featuredProductsCard.getAnalytics());
        }
        return featuredProductsCard.getMedia_info_layout_card() != null ? MediaInfoLayoutCard.ADAPTER.encodedSizeWithTag(13, featuredProductsCard.getMedia_info_layout_card()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FeaturedProductsCard featuredProductsCard = (FeaturedProductsCard) obj;
        Header header_ = featuredProductsCard.getHeader_();
        Header headerRedact = header_ != null ? Header.ADAPTER.redact(header_) : null;
        FeaturedProductsCardStyling styling = featuredProductsCard.getStyling();
        FeaturedProductsCardStyling featuredProductsCardStylingRedact = styling != null ? FeaturedProductsCardStyling.ADAPTER.redact(styling) : null;
        Cta cta = featuredProductsCard.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        List listM256redactElements = Internal.m256redactElements(featuredProductsCard.getFeatures(), Feature.ADAPTER);
        ImageInfoLayoutCard.ItemStyle item_style = featuredProductsCard.getItem_style();
        ImageInfoLayoutCard.ItemStyle itemStyleRedact = item_style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(item_style) : null;
        List listM256redactElements2 = Internal.m256redactElements(featuredProductsCard.getItems(), Item.ADAPTER);
        Analytics analytics = featuredProductsCard.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        MediaInfoLayoutCard media_info_layout_card = featuredProductsCard.getMedia_info_layout_card();
        return FeaturedProductsCard.a(featuredProductsCard, headerRedact, featuredProductsCardStylingRedact, ctaRedact, listM256redactElements, itemStyleRedact, listM256redactElements2, analyticsRedact, media_info_layout_card != null ? MediaInfoLayoutCard.ADAPTER.redact(media_info_layout_card) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FeaturedProductsCard featuredProductsCard = (FeaturedProductsCard) obj;
        reverseProtoWriter.writeBytes(featuredProductsCard.unknownFields());
        if (featuredProductsCard.getMedia_info_layout_card() != null) {
            MediaInfoLayoutCard.ADAPTER.encodeWithTag(reverseProtoWriter, 13, featuredProductsCard.getMedia_info_layout_card());
        }
        if (featuredProductsCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 12, featuredProductsCard.getAnalytics());
        }
        Item.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 11, featuredProductsCard.getItems());
        if (featuredProductsCard.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 10, featuredProductsCard.getItem_style());
        }
        Feature.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 9, featuredProductsCard.getFeatures());
        if (featuredProductsCard.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 8, featuredProductsCard.getCta());
        }
        if (featuredProductsCard.getStyling() != null) {
            FeaturedProductsCardStyling.ADAPTER.encodeWithTag(reverseProtoWriter, 7, featuredProductsCard.getStyling());
        }
        if (!Intrinsics.e(featuredProductsCard.getLoader_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, featuredProductsCard.getLoader_text());
        }
        if (!Intrinsics.e(featuredProductsCard.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, featuredProductsCard.getSub_text());
        }
        if (!Intrinsics.e(featuredProductsCard.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, featuredProductsCard.getText());
        }
        if (featuredProductsCard.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(reverseProtoWriter, 3, featuredProductsCard.getHeader_());
        }
        if (!Intrinsics.e(featuredProductsCard.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, featuredProductsCard.getWidget_id());
        }
        if (Intrinsics.e(featuredProductsCard.getView_type(), FeaturedProductsWidgetViewType.FEATURED_PRODUCTS_WIDGET_VIEW_TYPE_INVALID.INSTANCE)) {
            return;
        }
        FeaturedProductsWidgetViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, featuredProductsCard.getView_type());
    }
}
