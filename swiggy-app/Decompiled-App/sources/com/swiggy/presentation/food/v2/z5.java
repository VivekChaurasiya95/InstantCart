package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.InlineViewFilterSortWidget;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        WidgetType.WIDGET_TYPE_INVALID widget_type_invalid = WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        InlineViewFilterSortWidget inlineViewFilterSortWidgetDecode = null;
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        boolean zBooleanValue = false;
        WidgetType widgetTypeDecode = widget_type_invalid;
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemCollectionWidget(strDecode2, arrayList, inlineViewFilterSortWidgetDecode, strDecode3, strDecode, iIntValue, widgetTypeDecode, iIntValue2, iIntValue3, zBooleanValue, itemStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 2:
                    arrayList.add(ItemCollection.ADAPTER.decode(protoReader));
                    break;
                case 3:
                    inlineViewFilterSortWidgetDecode = InlineViewFilterSortWidget.ADAPTER.decode(protoReader);
                    continue;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 5:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 6:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    continue;
                case 7:
                    try {
                        widgetTypeDecode = WidgetType.ADAPTER.decode(protoReader);
                        continue;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        widgetTypeDecode = widgetTypeDecode;
                        strDecode2 = strDecode2;
                        strDecode3 = strDecode3;
                    }
                    break;
                case 8:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    continue;
                case 9:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    continue;
                case 10:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    continue;
                case 11:
                    itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
                    continue;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            widgetTypeDecode = widgetTypeDecode;
            strDecode2 = strDecode2;
            strDecode3 = strDecode3;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemCollectionWidget itemCollectionWidget = (ItemCollectionWidget) obj;
        if (!Intrinsics.e(itemCollectionWidget.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, itemCollectionWidget.getTitle());
        }
        ItemCollection.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, itemCollectionWidget.getItem_collection());
        if (itemCollectionWidget.getFacet_widget() != null) {
            InlineViewFilterSortWidget.ADAPTER.encodeWithTag(protoWriter, 3, itemCollectionWidget.getFacet_widget());
        }
        if (!Intrinsics.e(itemCollectionWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, itemCollectionWidget.getWidget_id());
        }
        if (!Intrinsics.e(itemCollectionWidget.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, itemCollectionWidget.getCollection_id());
        }
        if (itemCollectionWidget.getCollapse_threshold() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(itemCollectionWidget.getCollapse_threshold()));
        }
        if (!Intrinsics.e(itemCollectionWidget.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(protoWriter, 7, itemCollectionWidget.getWidget_type());
        }
        if (itemCollectionWidget.getTotal_restaurant_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 8, Integer.valueOf(itemCollectionWidget.getTotal_restaurant_count()));
        }
        if (itemCollectionWidget.getTotal_dish_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 9, Integer.valueOf(itemCollectionWidget.getTotal_dish_count()));
        }
        if (itemCollectionWidget.getCross_sell_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 10, Boolean.valueOf(itemCollectionWidget.getCross_sell_enabled()));
        }
        if (itemCollectionWidget.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 11, itemCollectionWidget.getStyle());
        }
        protoWriter.writeBytes(itemCollectionWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemCollectionWidget itemCollectionWidget = (ItemCollectionWidget) obj;
        int iE = itemCollectionWidget.unknownFields().e();
        if (!Intrinsics.e(itemCollectionWidget.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, itemCollectionWidget.getTitle());
        }
        int iEncodedSizeWithTag = ItemCollection.ADAPTER.asRepeated().encodedSizeWithTag(2, itemCollectionWidget.getItem_collection()) + iE;
        if (itemCollectionWidget.getFacet_widget() != null) {
            iEncodedSizeWithTag += InlineViewFilterSortWidget.ADAPTER.encodedSizeWithTag(3, itemCollectionWidget.getFacet_widget());
        }
        if (!Intrinsics.e(itemCollectionWidget.getWidget_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(4, itemCollectionWidget.getWidget_id());
        }
        if (!Intrinsics.e(itemCollectionWidget.getCollection_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(5, itemCollectionWidget.getCollection_id());
        }
        if (itemCollectionWidget.getCollapse_threshold() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(itemCollectionWidget.getCollapse_threshold()));
        }
        if (!Intrinsics.e(itemCollectionWidget.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += WidgetType.ADAPTER.encodedSizeWithTag(7, itemCollectionWidget.getWidget_type());
        }
        if (itemCollectionWidget.getTotal_restaurant_count() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(8, Integer.valueOf(itemCollectionWidget.getTotal_restaurant_count()));
        }
        if (itemCollectionWidget.getTotal_dish_count() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(9, Integer.valueOf(itemCollectionWidget.getTotal_dish_count()));
        }
        if (itemCollectionWidget.getCross_sell_enabled()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(10, Boolean.valueOf(itemCollectionWidget.getCross_sell_enabled()));
        }
        return itemCollectionWidget.getStyle() != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(11, itemCollectionWidget.getStyle()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemCollectionWidget itemCollectionWidget = (ItemCollectionWidget) obj;
        List listM256redactElements = Internal.m256redactElements(itemCollectionWidget.getItem_collection(), ItemCollection.ADAPTER);
        InlineViewFilterSortWidget facet_widget = itemCollectionWidget.getFacet_widget();
        InlineViewFilterSortWidget inlineViewFilterSortWidgetRedact = facet_widget != null ? InlineViewFilterSortWidget.ADAPTER.redact(facet_widget) : null;
        ImageInfoLayoutCard.ItemStyle style = itemCollectionWidget.getStyle();
        return ItemCollectionWidget.a(itemCollectionWidget, listM256redactElements, inlineViewFilterSortWidgetRedact, style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemCollectionWidget itemCollectionWidget = (ItemCollectionWidget) obj;
        reverseProtoWriter.writeBytes(itemCollectionWidget.unknownFields());
        if (itemCollectionWidget.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 11, itemCollectionWidget.getStyle());
        }
        if (itemCollectionWidget.getCross_sell_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 10, Boolean.valueOf(itemCollectionWidget.getCross_sell_enabled()));
        }
        if (itemCollectionWidget.getTotal_dish_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 9, Integer.valueOf(itemCollectionWidget.getTotal_dish_count()));
        }
        if (itemCollectionWidget.getTotal_restaurant_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 8, Integer.valueOf(itemCollectionWidget.getTotal_restaurant_count()));
        }
        if (!Intrinsics.e(itemCollectionWidget.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 7, itemCollectionWidget.getWidget_type());
        }
        if (itemCollectionWidget.getCollapse_threshold() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(itemCollectionWidget.getCollapse_threshold()));
        }
        if (!Intrinsics.e(itemCollectionWidget.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, itemCollectionWidget.getCollection_id());
        }
        if (!Intrinsics.e(itemCollectionWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, itemCollectionWidget.getWidget_id());
        }
        if (itemCollectionWidget.getFacet_widget() != null) {
            InlineViewFilterSortWidget.ADAPTER.encodeWithTag(reverseProtoWriter, 3, itemCollectionWidget.getFacet_widget());
        }
        ItemCollection.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, itemCollectionWidget.getItem_collection());
        if (Intrinsics.e(itemCollectionWidget.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, itemCollectionWidget.getTitle());
    }
}
