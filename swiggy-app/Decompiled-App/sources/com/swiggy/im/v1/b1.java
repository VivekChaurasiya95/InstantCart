package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Layout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b1 extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0031. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ItemCollectionCard.ViewType viewType;
        InlineBanner.WidgetType widgetType;
        String str;
        InlineBanner.CreativeAssetType creativeAssetTypeDecode = InlineBanner.CreativeAssetType.CREATIVE_ASSET_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        ItemCollectionCard.ViewType.VIEW_TYPE_INVALID view_type_invalid = ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        InlineBanner.WidgetType.WIDGET_TYPE_INVALID widget_type_invalid = InlineBanner.WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        Analytics analyticsDecode = null;
        Layout layoutDecode = null;
        com.swiggy.gandalf.widgets.v2.Header headerDecode = null;
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        InlineBanner.WidgetType widgetTypeDecode = widget_type_invalid;
        String strDecode6 = strDecode5;
        ItemCollectionCard.ViewType viewTypeDecode = view_type_invalid;
        while (true) {
            InlineBanner.CreativeAssetType creativeAssetType = creativeAssetTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new InlineBanner(strDecode6, strDecode, strDecode2, creativeAssetType, analyticsDecode, arrayList, strDecode3, strDecode4, strDecode5, viewTypeDecode, layoutDecode, headerDecode, itemStyleDecode, widgetTypeDecode, arrayList2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    creativeAssetTypeDecode = creativeAssetType;
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    creativeAssetTypeDecode = creativeAssetType;
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    creativeAssetTypeDecode = creativeAssetType;
                    break;
                case 4:
                    viewType = viewTypeDecode;
                    widgetType = widgetTypeDecode;
                    str = strDecode6;
                    try {
                        creativeAssetTypeDecode = InlineBanner.CreativeAssetType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        creativeAssetTypeDecode = creativeAssetType;
                    }
                    viewTypeDecode = viewType;
                    strDecode6 = str;
                    widgetTypeDecode = widgetType;
                    break;
                case 5:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    creativeAssetTypeDecode = creativeAssetType;
                    break;
                case 6:
                    viewType = viewTypeDecode;
                    widgetType = widgetTypeDecode;
                    str = strDecode6;
                    arrayList.add(Item.ADAPTER.decode(protoReader));
                    creativeAssetTypeDecode = creativeAssetType;
                    viewTypeDecode = viewType;
                    strDecode6 = str;
                    widgetTypeDecode = widgetType;
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    creativeAssetTypeDecode = creativeAssetType;
                    break;
                case 8:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    creativeAssetTypeDecode = creativeAssetType;
                    break;
                case 9:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    creativeAssetTypeDecode = creativeAssetType;
                    break;
                case 10:
                    viewType = viewTypeDecode;
                    widgetType = widgetTypeDecode;
                    str = strDecode6;
                    try {
                        viewTypeDecode = ItemCollectionCard.ViewType.ADAPTER.decode(protoReader);
                        strDecode6 = str;
                        widgetTypeDecode = widgetType;
                        creativeAssetTypeDecode = creativeAssetType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        creativeAssetTypeDecode = creativeAssetType;
                        viewTypeDecode = viewType;
                        strDecode6 = str;
                        widgetTypeDecode = widgetType;
                    }
                    break;
                case 11:
                    layoutDecode = Layout.ADAPTER.decode(protoReader);
                    creativeAssetTypeDecode = creativeAssetType;
                    break;
                case 12:
                    headerDecode = com.swiggy.gandalf.widgets.v2.Header.ADAPTER.decode(protoReader);
                    creativeAssetTypeDecode = creativeAssetType;
                    break;
                case 13:
                    itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
                    creativeAssetTypeDecode = creativeAssetType;
                    break;
                case 14:
                    try {
                        widgetTypeDecode = InlineBanner.WidgetType.ADAPTER.decode(protoReader);
                        creativeAssetTypeDecode = creativeAssetType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        viewType = viewTypeDecode;
                        widgetType = widgetTypeDecode;
                        str = strDecode6;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                        creativeAssetTypeDecode = creativeAssetType;
                        viewTypeDecode = viewType;
                        strDecode6 = str;
                        widgetTypeDecode = widgetType;
                    }
                    break;
                case 15:
                    arrayList2.add(Item.ADAPTER.decode(protoReader));
                    viewType = viewTypeDecode;
                    widgetType = widgetTypeDecode;
                    str = strDecode6;
                    creativeAssetTypeDecode = creativeAssetType;
                    viewTypeDecode = viewType;
                    strDecode6 = str;
                    widgetTypeDecode = widgetType;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    viewType = viewTypeDecode;
                    widgetType = widgetTypeDecode;
                    str = strDecode6;
                    creativeAssetTypeDecode = creativeAssetType;
                    viewTypeDecode = viewType;
                    strDecode6 = str;
                    widgetTypeDecode = widgetType;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InlineBanner inlineBanner = (InlineBanner) obj;
        if (!Intrinsics.e(inlineBanner.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, inlineBanner.getTitle());
        }
        if (!Intrinsics.e(inlineBanner.getLogo_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, inlineBanner.getLogo_id());
        }
        if (!Intrinsics.e(inlineBanner.getCreative_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, inlineBanner.getCreative_asset_id());
        }
        if (!Intrinsics.e(inlineBanner.getCreative_asset_type(), InlineBanner.CreativeAssetType.CREATIVE_ASSET_TYPE_INVALID.INSTANCE)) {
            InlineBanner.CreativeAssetType.ADAPTER.encodeWithTag(protoWriter, 4, inlineBanner.getCreative_asset_type());
        }
        if (inlineBanner.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, inlineBanner.getAnalytics());
        }
        ProtoAdapter<Item> protoAdapter = Item.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 6, inlineBanner.getItems());
        if (!Intrinsics.e(inlineBanner.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, inlineBanner.getWidget_id());
        }
        if (!Intrinsics.e(inlineBanner.getAd_tag(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, inlineBanner.getAd_tag());
        }
        if (!Intrinsics.e(inlineBanner.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, inlineBanner.getCollection_id());
        }
        if (!Intrinsics.e(inlineBanner.getView_type(), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ItemCollectionCard.ViewType.ADAPTER.encodeWithTag(protoWriter, 10, inlineBanner.getView_type());
        }
        if (inlineBanner.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(protoWriter, 11, inlineBanner.getLayout());
        }
        if (inlineBanner.getHeader_() != null) {
            com.swiggy.gandalf.widgets.v2.Header.ADAPTER.encodeWithTag(protoWriter, 12, inlineBanner.getHeader_());
        }
        if (inlineBanner.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 13, inlineBanner.getItem_style());
        }
        if (!Intrinsics.e(inlineBanner.getWidget_type(), InlineBanner.WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            InlineBanner.WidgetType.ADAPTER.encodeWithTag(protoWriter, 14, inlineBanner.getWidget_type());
        }
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 15, inlineBanner.getHeader_items());
        protoWriter.writeBytes(inlineBanner.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InlineBanner inlineBanner = (InlineBanner) obj;
        int iE = inlineBanner.unknownFields().e();
        if (!Intrinsics.e(inlineBanner.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, inlineBanner.getTitle());
        }
        if (!Intrinsics.e(inlineBanner.getLogo_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, inlineBanner.getLogo_id());
        }
        if (!Intrinsics.e(inlineBanner.getCreative_asset_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, inlineBanner.getCreative_asset_id());
        }
        if (!Intrinsics.e(inlineBanner.getCreative_asset_type(), InlineBanner.CreativeAssetType.CREATIVE_ASSET_TYPE_INVALID.INSTANCE)) {
            iE += InlineBanner.CreativeAssetType.ADAPTER.encodedSizeWithTag(4, inlineBanner.getCreative_asset_type());
        }
        if (inlineBanner.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(5, inlineBanner.getAnalytics());
        }
        ProtoAdapter<Item> protoAdapter = Item.ADAPTER;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(6, inlineBanner.getItems()) + iE;
        if (!Intrinsics.e(inlineBanner.getWidget_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, inlineBanner.getWidget_id());
        }
        if (!Intrinsics.e(inlineBanner.getAd_tag(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(8, inlineBanner.getAd_tag());
        }
        if (!Intrinsics.e(inlineBanner.getCollection_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(9, inlineBanner.getCollection_id());
        }
        if (!Intrinsics.e(inlineBanner.getView_type(), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += ItemCollectionCard.ViewType.ADAPTER.encodedSizeWithTag(10, inlineBanner.getView_type());
        }
        if (inlineBanner.getLayout() != null) {
            iEncodedSizeWithTag += Layout.ADAPTER.encodedSizeWithTag(11, inlineBanner.getLayout());
        }
        if (inlineBanner.getHeader_() != null) {
            iEncodedSizeWithTag += com.swiggy.gandalf.widgets.v2.Header.ADAPTER.encodedSizeWithTag(12, inlineBanner.getHeader_());
        }
        if (inlineBanner.getItem_style() != null) {
            iEncodedSizeWithTag += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(13, inlineBanner.getItem_style());
        }
        if (!Intrinsics.e(inlineBanner.getWidget_type(), InlineBanner.WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += InlineBanner.WidgetType.ADAPTER.encodedSizeWithTag(14, inlineBanner.getWidget_type());
        }
        return protoAdapter.asRepeated().encodedSizeWithTag(15, inlineBanner.getHeader_items()) + iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        InlineBanner inlineBanner = (InlineBanner) obj;
        Analytics analytics = inlineBanner.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        List<Item> items = inlineBanner.getItems();
        ProtoAdapter<Item> protoAdapter = Item.ADAPTER;
        List listM256redactElements = Internal.m256redactElements(items, protoAdapter);
        Layout layout = inlineBanner.getLayout();
        Layout layoutRedact = layout != null ? Layout.ADAPTER.redact(layout) : null;
        com.swiggy.gandalf.widgets.v2.Header header_ = inlineBanner.getHeader_();
        com.swiggy.gandalf.widgets.v2.Header headerRedact = header_ != null ? com.swiggy.gandalf.widgets.v2.Header.ADAPTER.redact(header_) : null;
        ImageInfoLayoutCard.ItemStyle item_style = inlineBanner.getItem_style();
        return InlineBanner.a(inlineBanner, analyticsRedact, listM256redactElements, layoutRedact, headerRedact, item_style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(item_style) : null, Internal.m256redactElements(inlineBanner.getHeader_items(), protoAdapter), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InlineBanner inlineBanner = (InlineBanner) obj;
        reverseProtoWriter.writeBytes(inlineBanner.unknownFields());
        ProtoAdapter<Item> protoAdapter = Item.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 15, inlineBanner.getHeader_items());
        if (!Intrinsics.e(inlineBanner.getWidget_type(), InlineBanner.WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            InlineBanner.WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 14, inlineBanner.getWidget_type());
        }
        if (inlineBanner.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 13, inlineBanner.getItem_style());
        }
        if (inlineBanner.getHeader_() != null) {
            com.swiggy.gandalf.widgets.v2.Header.ADAPTER.encodeWithTag(reverseProtoWriter, 12, inlineBanner.getHeader_());
        }
        if (inlineBanner.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(reverseProtoWriter, 11, inlineBanner.getLayout());
        }
        if (!Intrinsics.e(inlineBanner.getView_type(), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ItemCollectionCard.ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 10, inlineBanner.getView_type());
        }
        if (!Intrinsics.e(inlineBanner.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, inlineBanner.getCollection_id());
        }
        if (!Intrinsics.e(inlineBanner.getAd_tag(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, inlineBanner.getAd_tag());
        }
        if (!Intrinsics.e(inlineBanner.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, inlineBanner.getWidget_id());
        }
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 6, inlineBanner.getItems());
        if (inlineBanner.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, inlineBanner.getAnalytics());
        }
        if (!Intrinsics.e(inlineBanner.getCreative_asset_type(), InlineBanner.CreativeAssetType.CREATIVE_ASSET_TYPE_INVALID.INSTANCE)) {
            InlineBanner.CreativeAssetType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, inlineBanner.getCreative_asset_type());
        }
        if (!Intrinsics.e(inlineBanner.getCreative_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, inlineBanner.getCreative_asset_id());
        }
        if (!Intrinsics.e(inlineBanner.getLogo_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, inlineBanner.getLogo_id());
        }
        if (Intrinsics.e(inlineBanner.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, inlineBanner.getTitle());
    }
}
