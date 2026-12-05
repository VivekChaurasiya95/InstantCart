package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.ScrollAnchor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class n7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        WidgetType widgetTypeDecode = WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        Header.HeaderStyle headerStyleDecode = null;
        Layout.SeparatorConfig.SeparatorStyle separatorStyleDecode = null;
        CategoryGridStyle categoryGridStyleDecode = null;
        Masthead mastheadDecode = null;
        ScrollAnchor scrollAnchorDecode = null;
        ItemCategory.TitleFont titleFontDecode = null;
        Analytics analyticsDecode = null;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        while (true) {
            WidgetType widgetType = widgetTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NestedItemCategory(strDecode6, strDecode7, arrayList, zBooleanValue, zBooleanValue2, strDecode, strDecode2, strDecode3, headerStyleDecode, separatorStyleDecode, strDecode4, categoryGridStyleDecode, mastheadDecode, widgetType, strDecode5, scrollAnchorDecode, titleFontDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    widgetTypeDecode = widgetType;
                    break;
                case 2:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    widgetTypeDecode = widgetType;
                    break;
                case 3:
                    arrayList.add(ItemCategory.ADAPTER.decode(protoReader));
                    widgetTypeDecode = widgetType;
                    strDecode6 = strDecode6;
                    strDecode7 = strDecode7;
                    strDecode = strDecode;
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    widgetTypeDecode = widgetType;
                    break;
                case 5:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    widgetTypeDecode = widgetType;
                    break;
                case 6:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    widgetTypeDecode = widgetType;
                    break;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    widgetTypeDecode = widgetType;
                    break;
                case 8:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    widgetTypeDecode = widgetType;
                    break;
                case 9:
                    headerStyleDecode = Header.HeaderStyle.ADAPTER.decode(protoReader);
                    widgetTypeDecode = widgetType;
                    break;
                case 10:
                    separatorStyleDecode = Layout.SeparatorConfig.SeparatorStyle.ADAPTER.decode(protoReader);
                    widgetTypeDecode = widgetType;
                    break;
                case 11:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    widgetTypeDecode = widgetType;
                    break;
                case 12:
                    categoryGridStyleDecode = CategoryGridStyle.ADAPTER.decode(protoReader);
                    widgetTypeDecode = widgetType;
                    break;
                case 13:
                    mastheadDecode = Masthead.ADAPTER.decode(protoReader);
                    widgetTypeDecode = widgetType;
                    break;
                case 14:
                    try {
                        widgetTypeDecode = WidgetType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        widgetTypeDecode = widgetType;
                        strDecode6 = strDecode6;
                        strDecode7 = strDecode7;
                        strDecode = strDecode;
                    }
                    break;
                case 15:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    widgetTypeDecode = widgetType;
                    break;
                case 16:
                    scrollAnchorDecode = ScrollAnchor.ADAPTER.decode(protoReader);
                    widgetTypeDecode = widgetType;
                    break;
                case 17:
                    titleFontDecode = ItemCategory.TitleFont.ADAPTER.decode(protoReader);
                    widgetTypeDecode = widgetType;
                    break;
                case 18:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    widgetTypeDecode = widgetType;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    widgetTypeDecode = widgetType;
                    strDecode6 = strDecode6;
                    strDecode7 = strDecode7;
                    strDecode = strDecode;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NestedItemCategory nestedItemCategory = (NestedItemCategory) obj;
        if (!Intrinsics.e(nestedItemCategory.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, nestedItemCategory.getTitle());
        }
        if (!Intrinsics.e(nestedItemCategory.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, nestedItemCategory.getSubtitle());
        }
        ItemCategory.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, nestedItemCategory.getCategories());
        if (nestedItemCategory.getCollapse()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(nestedItemCategory.getCollapse()));
        }
        if (nestedItemCategory.getShow_outside_panel()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(nestedItemCategory.getShow_outside_panel()));
        }
        if (!Intrinsics.e(nestedItemCategory.getParent_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, nestedItemCategory.getParent_type());
        }
        if (!Intrinsics.e(nestedItemCategory.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, nestedItemCategory.getImage());
        }
        if (!Intrinsics.e(nestedItemCategory.getCategory_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, nestedItemCategory.getCategory_id());
        }
        if (nestedItemCategory.getHeader_style() != null) {
            Header.HeaderStyle.ADAPTER.encodeWithTag(protoWriter, 9, nestedItemCategory.getHeader_style());
        }
        if (nestedItemCategory.getDivider_style() != null) {
            Layout.SeparatorConfig.SeparatorStyle.ADAPTER.encodeWithTag(protoWriter, 10, nestedItemCategory.getDivider_style());
        }
        if (!Intrinsics.e(nestedItemCategory.getScroll_identifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, nestedItemCategory.getScroll_identifier());
        }
        if (nestedItemCategory.getCategory_style() != null) {
            CategoryGridStyle.ADAPTER.encodeWithTag(protoWriter, 12, nestedItemCategory.getCategory_style());
        }
        if (nestedItemCategory.getMasthead() != null) {
            Masthead.ADAPTER.encodeWithTag(protoWriter, 13, nestedItemCategory.getMasthead());
        }
        if (!Intrinsics.e(nestedItemCategory.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(protoWriter, 14, nestedItemCategory.getWidget_type());
        }
        if (!Intrinsics.e(nestedItemCategory.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 15, nestedItemCategory.getDescription());
        }
        if (nestedItemCategory.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(protoWriter, 16, nestedItemCategory.getScroll_anchor());
        }
        if (nestedItemCategory.getTitle_font() != null) {
            ItemCategory.TitleFont.ADAPTER.encodeWithTag(protoWriter, 17, nestedItemCategory.getTitle_font());
        }
        if (nestedItemCategory.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 18, nestedItemCategory.getAnalytics());
        }
        protoWriter.writeBytes(nestedItemCategory.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NestedItemCategory nestedItemCategory = (NestedItemCategory) obj;
        int iE = nestedItemCategory.unknownFields().e();
        if (!Intrinsics.e(nestedItemCategory.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, nestedItemCategory.getTitle());
        }
        if (!Intrinsics.e(nestedItemCategory.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, nestedItemCategory.getSubtitle());
        }
        int iEncodedSizeWithTag = ItemCategory.ADAPTER.asRepeated().encodedSizeWithTag(3, nestedItemCategory.getCategories()) + iE;
        if (nestedItemCategory.getCollapse()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(nestedItemCategory.getCollapse()));
        }
        if (nestedItemCategory.getShow_outside_panel()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(nestedItemCategory.getShow_outside_panel()));
        }
        if (!Intrinsics.e(nestedItemCategory.getParent_type(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(6, nestedItemCategory.getParent_type());
        }
        if (!Intrinsics.e(nestedItemCategory.getImage(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, nestedItemCategory.getImage());
        }
        if (!Intrinsics.e(nestedItemCategory.getCategory_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(8, nestedItemCategory.getCategory_id());
        }
        if (nestedItemCategory.getHeader_style() != null) {
            iEncodedSizeWithTag += Header.HeaderStyle.ADAPTER.encodedSizeWithTag(9, nestedItemCategory.getHeader_style());
        }
        if (nestedItemCategory.getDivider_style() != null) {
            iEncodedSizeWithTag += Layout.SeparatorConfig.SeparatorStyle.ADAPTER.encodedSizeWithTag(10, nestedItemCategory.getDivider_style());
        }
        if (!Intrinsics.e(nestedItemCategory.getScroll_identifier(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(11, nestedItemCategory.getScroll_identifier());
        }
        if (nestedItemCategory.getCategory_style() != null) {
            iEncodedSizeWithTag += CategoryGridStyle.ADAPTER.encodedSizeWithTag(12, nestedItemCategory.getCategory_style());
        }
        if (nestedItemCategory.getMasthead() != null) {
            iEncodedSizeWithTag += Masthead.ADAPTER.encodedSizeWithTag(13, nestedItemCategory.getMasthead());
        }
        if (!Intrinsics.e(nestedItemCategory.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += WidgetType.ADAPTER.encodedSizeWithTag(14, nestedItemCategory.getWidget_type());
        }
        if (!Intrinsics.e(nestedItemCategory.getDescription(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(15, nestedItemCategory.getDescription());
        }
        if (nestedItemCategory.getScroll_anchor() != null) {
            iEncodedSizeWithTag += ScrollAnchor.ADAPTER.encodedSizeWithTag(16, nestedItemCategory.getScroll_anchor());
        }
        if (nestedItemCategory.getTitle_font() != null) {
            iEncodedSizeWithTag += ItemCategory.TitleFont.ADAPTER.encodedSizeWithTag(17, nestedItemCategory.getTitle_font());
        }
        return nestedItemCategory.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(18, nestedItemCategory.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        NestedItemCategory nestedItemCategory = (NestedItemCategory) obj;
        List listM256redactElements = Internal.m256redactElements(nestedItemCategory.getCategories(), ItemCategory.ADAPTER);
        Header.HeaderStyle header_style = nestedItemCategory.getHeader_style();
        Header.HeaderStyle headerStyleRedact = header_style != null ? Header.HeaderStyle.ADAPTER.redact(header_style) : null;
        Layout.SeparatorConfig.SeparatorStyle divider_style = nestedItemCategory.getDivider_style();
        Layout.SeparatorConfig.SeparatorStyle separatorStyleRedact = divider_style != null ? Layout.SeparatorConfig.SeparatorStyle.ADAPTER.redact(divider_style) : null;
        CategoryGridStyle category_style = nestedItemCategory.getCategory_style();
        CategoryGridStyle categoryGridStyleRedact = category_style != null ? CategoryGridStyle.ADAPTER.redact(category_style) : null;
        Masthead masthead = nestedItemCategory.getMasthead();
        Masthead mastheadRedact = masthead != null ? Masthead.ADAPTER.redact(masthead) : null;
        ScrollAnchor scroll_anchor = nestedItemCategory.getScroll_anchor();
        ScrollAnchor scrollAnchorRedact = scroll_anchor != null ? ScrollAnchor.ADAPTER.redact(scroll_anchor) : null;
        ItemCategory.TitleFont title_font = nestedItemCategory.getTitle_font();
        ItemCategory.TitleFont titleFontRedact = title_font != null ? ItemCategory.TitleFont.ADAPTER.redact(title_font) : null;
        Analytics analytics = nestedItemCategory.getAnalytics();
        return NestedItemCategory.a(nestedItemCategory, listM256redactElements, headerStyleRedact, separatorStyleRedact, categoryGridStyleRedact, mastheadRedact, scrollAnchorRedact, titleFontRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NestedItemCategory nestedItemCategory = (NestedItemCategory) obj;
        reverseProtoWriter.writeBytes(nestedItemCategory.unknownFields());
        if (nestedItemCategory.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 18, nestedItemCategory.getAnalytics());
        }
        if (nestedItemCategory.getTitle_font() != null) {
            ItemCategory.TitleFont.ADAPTER.encodeWithTag(reverseProtoWriter, 17, nestedItemCategory.getTitle_font());
        }
        if (nestedItemCategory.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(reverseProtoWriter, 16, nestedItemCategory.getScroll_anchor());
        }
        if (!Intrinsics.e(nestedItemCategory.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 15, nestedItemCategory.getDescription());
        }
        if (!Intrinsics.e(nestedItemCategory.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 14, nestedItemCategory.getWidget_type());
        }
        if (nestedItemCategory.getMasthead() != null) {
            Masthead.ADAPTER.encodeWithTag(reverseProtoWriter, 13, nestedItemCategory.getMasthead());
        }
        if (nestedItemCategory.getCategory_style() != null) {
            CategoryGridStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 12, nestedItemCategory.getCategory_style());
        }
        if (!Intrinsics.e(nestedItemCategory.getScroll_identifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, nestedItemCategory.getScroll_identifier());
        }
        if (nestedItemCategory.getDivider_style() != null) {
            Layout.SeparatorConfig.SeparatorStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 10, nestedItemCategory.getDivider_style());
        }
        if (nestedItemCategory.getHeader_style() != null) {
            Header.HeaderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 9, nestedItemCategory.getHeader_style());
        }
        if (!Intrinsics.e(nestedItemCategory.getCategory_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, nestedItemCategory.getCategory_id());
        }
        if (!Intrinsics.e(nestedItemCategory.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, nestedItemCategory.getImage());
        }
        if (!Intrinsics.e(nestedItemCategory.getParent_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, nestedItemCategory.getParent_type());
        }
        if (nestedItemCategory.getShow_outside_panel()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(nestedItemCategory.getShow_outside_panel()));
        }
        if (nestedItemCategory.getCollapse()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(nestedItemCategory.getCollapse()));
        }
        ItemCategory.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, nestedItemCategory.getCategories());
        if (!Intrinsics.e(nestedItemCategory.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, nestedItemCategory.getSubtitle());
        }
        if (Intrinsics.e(nestedItemCategory.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, nestedItemCategory.getTitle());
    }
}
