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
public final class hl extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x002a. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Alignment alignment;
        String str;
        String str2;
        WidgetType widgetTypeDecode = WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        Alignment.ALIGNMENT_INVALID alignment_invalid = Alignment.ALIGNMENT_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        Analytics analyticsDecode = null;
        Alignment alignmentDecode = alignment_invalid;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        while (true) {
            WidgetType widgetType = widgetTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SearchQueryList(strDecode6, strDecode7, widgetType, iIntValue, iIntValue2, arrayList, strDecode, strDecode2, strDecode3, analyticsDecode, strDecode4, strDecode5, alignmentDecode, iIntValue3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                    alignment = alignmentDecode;
                    str = strDecode7;
                    str2 = strDecode;
                    try {
                        widgetTypeDecode = WidgetType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        widgetTypeDecode = widgetType;
                    }
                    alignmentDecode = alignment;
                    strDecode7 = str;
                    strDecode = str2;
                    break;
                case 4:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    widgetTypeDecode = widgetType;
                    break;
                case 5:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    widgetTypeDecode = widgetType;
                    break;
                case 6:
                    alignment = alignmentDecode;
                    str = strDecode7;
                    str2 = strDecode;
                    arrayList.add(SearchItem.ADAPTER.decode(protoReader));
                    widgetTypeDecode = widgetType;
                    alignmentDecode = alignment;
                    strDecode7 = str;
                    strDecode = str2;
                    break;
                case 7:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    widgetTypeDecode = widgetType;
                    break;
                case 8:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    widgetTypeDecode = widgetType;
                    break;
                case 9:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    widgetTypeDecode = widgetType;
                    break;
                case 10:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    widgetTypeDecode = widgetType;
                    break;
                case 11:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    widgetTypeDecode = widgetType;
                    break;
                case 12:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    widgetTypeDecode = widgetType;
                    break;
                case 13:
                    try {
                        alignmentDecode = Alignment.ADAPTER.decode(protoReader);
                        widgetTypeDecode = widgetType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        alignment = alignmentDecode;
                        str = strDecode7;
                        str2 = strDecode;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        widgetTypeDecode = widgetType;
                        alignmentDecode = alignment;
                        strDecode7 = str;
                        strDecode = str2;
                    }
                    break;
                case 14:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    widgetTypeDecode = widgetType;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    alignment = alignmentDecode;
                    str = strDecode7;
                    str2 = strDecode;
                    widgetTypeDecode = widgetType;
                    alignmentDecode = alignment;
                    strDecode7 = str;
                    strDecode = str2;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SearchQueryList searchQueryList = (SearchQueryList) obj;
        if (!Intrinsics.e(searchQueryList.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, searchQueryList.getId());
        }
        if (!Intrinsics.e(searchQueryList.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, searchQueryList.getTitle());
        }
        if (!Intrinsics.e(searchQueryList.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(protoWriter, 3, searchQueryList.getWidget_type());
        }
        if (searchQueryList.getMin_items_to_display() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(searchQueryList.getMin_items_to_display()));
        }
        if (searchQueryList.getMax_items_to_display() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(searchQueryList.getMax_items_to_display()));
        }
        SearchItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, searchQueryList.getSearch_items());
        if (!Intrinsics.e(searchQueryList.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, searchQueryList.getSubtitle());
        }
        if (!Intrinsics.e(searchQueryList.getHighlight_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, searchQueryList.getHighlight_pre_string());
        }
        if (!Intrinsics.e(searchQueryList.getHighlight_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, searchQueryList.getHighlight_post_string());
        }
        if (searchQueryList.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 10, searchQueryList.getAnalytics());
        }
        if (!Intrinsics.e(searchQueryList.getLeading_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, searchQueryList.getLeading_icon());
        }
        if (!Intrinsics.e(searchQueryList.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, searchQueryList.getBackground_image());
        }
        if (!Intrinsics.e(searchQueryList.getAlignment(), Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            Alignment.ADAPTER.encodeWithTag(protoWriter, 13, searchQueryList.getAlignment());
        }
        if (searchQueryList.getRow_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 14, Integer.valueOf(searchQueryList.getRow_count()));
        }
        protoWriter.writeBytes(searchQueryList.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SearchQueryList searchQueryList = (SearchQueryList) obj;
        int iE = searchQueryList.unknownFields().e();
        if (!Intrinsics.e(searchQueryList.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, searchQueryList.getId());
        }
        if (!Intrinsics.e(searchQueryList.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, searchQueryList.getTitle());
        }
        if (!Intrinsics.e(searchQueryList.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            iE += WidgetType.ADAPTER.encodedSizeWithTag(3, searchQueryList.getWidget_type());
        }
        if (searchQueryList.getMin_items_to_display() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(searchQueryList.getMin_items_to_display()));
        }
        if (searchQueryList.getMax_items_to_display() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(searchQueryList.getMax_items_to_display()));
        }
        int iEncodedSizeWithTag = SearchItem.ADAPTER.asRepeated().encodedSizeWithTag(6, searchQueryList.getSearch_items()) + iE;
        if (!Intrinsics.e(searchQueryList.getSubtitle(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, searchQueryList.getSubtitle());
        }
        if (!Intrinsics.e(searchQueryList.getHighlight_pre_string(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(8, searchQueryList.getHighlight_pre_string());
        }
        if (!Intrinsics.e(searchQueryList.getHighlight_post_string(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(9, searchQueryList.getHighlight_post_string());
        }
        if (searchQueryList.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(10, searchQueryList.getAnalytics());
        }
        if (!Intrinsics.e(searchQueryList.getLeading_icon(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(11, searchQueryList.getLeading_icon());
        }
        if (!Intrinsics.e(searchQueryList.getBackground_image(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(12, searchQueryList.getBackground_image());
        }
        if (!Intrinsics.e(searchQueryList.getAlignment(), Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += Alignment.ADAPTER.encodedSizeWithTag(13, searchQueryList.getAlignment());
        }
        return searchQueryList.getRow_count() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(14, Integer.valueOf(searchQueryList.getRow_count())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SearchQueryList searchQueryList = (SearchQueryList) obj;
        List listM256redactElements = Internal.m256redactElements(searchQueryList.getSearch_items(), SearchItem.ADAPTER);
        Analytics analytics = searchQueryList.getAnalytics();
        return SearchQueryList.a(searchQueryList, listM256redactElements, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SearchQueryList searchQueryList = (SearchQueryList) obj;
        reverseProtoWriter.writeBytes(searchQueryList.unknownFields());
        if (searchQueryList.getRow_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 14, Integer.valueOf(searchQueryList.getRow_count()));
        }
        if (!Intrinsics.e(searchQueryList.getAlignment(), Alignment.ALIGNMENT_INVALID.INSTANCE)) {
            Alignment.ADAPTER.encodeWithTag(reverseProtoWriter, 13, searchQueryList.getAlignment());
        }
        if (!Intrinsics.e(searchQueryList.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, searchQueryList.getBackground_image());
        }
        if (!Intrinsics.e(searchQueryList.getLeading_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, searchQueryList.getLeading_icon());
        }
        if (searchQueryList.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 10, searchQueryList.getAnalytics());
        }
        if (!Intrinsics.e(searchQueryList.getHighlight_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, searchQueryList.getHighlight_post_string());
        }
        if (!Intrinsics.e(searchQueryList.getHighlight_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, searchQueryList.getHighlight_pre_string());
        }
        if (!Intrinsics.e(searchQueryList.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, searchQueryList.getSubtitle());
        }
        SearchItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, searchQueryList.getSearch_items());
        if (searchQueryList.getMax_items_to_display() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(searchQueryList.getMax_items_to_display()));
        }
        if (searchQueryList.getMin_items_to_display() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(searchQueryList.getMin_items_to_display()));
        }
        if (!Intrinsics.e(searchQueryList.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, searchQueryList.getWidget_type());
        }
        if (!Intrinsics.e(searchQueryList.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, searchQueryList.getTitle());
        }
        if (Intrinsics.e(searchQueryList.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, searchQueryList.getId());
    }
}
