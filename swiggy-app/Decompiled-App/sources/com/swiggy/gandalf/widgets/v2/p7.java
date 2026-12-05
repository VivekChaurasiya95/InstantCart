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
public final class p7 extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0027. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FloatingActionWidget.FABWidgetAlignment fABWidgetAlignment;
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        FloatingActionWidget.FABWidgetMode fABWidgetModeDecode = FloatingActionWidget.FABWidgetMode.FAB_WIDGET_MODE_INVALID.INSTANCE;
        FloatingActionWidget.FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_INVALID fab_widget_alignment_invalid = FloatingActionWidget.FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        FloatingActionWidget.Icon iconDecode = null;
        FloatingActionWidget.Icon iconDecode2 = null;
        ContainerStyle containerStyleDecode = null;
        ContainerStyle containerStyleDecode2 = null;
        ContainerStyle containerStyleDecode3 = null;
        ImageInfoLayoutCard.Accessibility accessibilityDecode = null;
        Analytics analyticsDecode = null;
        FloatingProgressButton.StrokeConfig strokeConfigDecode = null;
        FloatingActionWidget.FABWidgetAlignment fABWidgetAlignmentDecode = fab_widget_alignment_invalid;
        String strDecode2 = strDecode;
        while (true) {
            FloatingActionWidget.FABWidgetMode fABWidgetMode = fABWidgetModeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FloatingActionWidget(arrayList, strDecode2, iconDecode, iconDecode2, containerStyleDecode, containerStyleDecode2, containerStyleDecode3, strDecode, fABWidgetMode, accessibilityDecode, analyticsDecode, strokeConfigDecode, fABWidgetAlignmentDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    fABWidgetAlignment = fABWidgetAlignmentDecode;
                    str = strDecode2;
                    str2 = strDecode;
                    arrayList.add(FloatingActionWidget.Item.ADAPTER.decode(protoReader));
                    fABWidgetModeDecode = fABWidgetMode;
                    fABWidgetAlignmentDecode = fABWidgetAlignment;
                    strDecode2 = str;
                    strDecode = str2;
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    fABWidgetModeDecode = fABWidgetMode;
                    break;
                case 3:
                    iconDecode = FloatingActionWidget.Icon.ADAPTER.decode(protoReader);
                    fABWidgetModeDecode = fABWidgetMode;
                    break;
                case 4:
                    iconDecode2 = FloatingActionWidget.Icon.ADAPTER.decode(protoReader);
                    fABWidgetModeDecode = fABWidgetMode;
                    break;
                case 5:
                    containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
                    fABWidgetModeDecode = fABWidgetMode;
                    break;
                case 6:
                    containerStyleDecode2 = ContainerStyle.ADAPTER.decode(protoReader);
                    fABWidgetModeDecode = fABWidgetMode;
                    break;
                case 7:
                    containerStyleDecode3 = ContainerStyle.ADAPTER.decode(protoReader);
                    fABWidgetModeDecode = fABWidgetMode;
                    break;
                case 8:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    fABWidgetModeDecode = fABWidgetMode;
                    break;
                case 9:
                    fABWidgetAlignment = fABWidgetAlignmentDecode;
                    str = strDecode2;
                    str2 = strDecode;
                    try {
                        fABWidgetModeDecode = FloatingActionWidget.FABWidgetMode.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        fABWidgetModeDecode = fABWidgetMode;
                    }
                    fABWidgetAlignmentDecode = fABWidgetAlignment;
                    strDecode2 = str;
                    strDecode = str2;
                    break;
                case 10:
                    accessibilityDecode = ImageInfoLayoutCard.Accessibility.ADAPTER.decode(protoReader);
                    fABWidgetModeDecode = fABWidgetMode;
                    break;
                case 11:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    fABWidgetModeDecode = fABWidgetMode;
                    break;
                case 12:
                    strokeConfigDecode = FloatingProgressButton.StrokeConfig.ADAPTER.decode(protoReader);
                    fABWidgetModeDecode = fABWidgetMode;
                    break;
                case 13:
                    try {
                        fABWidgetAlignmentDecode = FloatingActionWidget.FABWidgetAlignment.ADAPTER.decode(protoReader);
                        fABWidgetModeDecode = fABWidgetMode;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        fABWidgetAlignment = fABWidgetAlignmentDecode;
                        str = strDecode2;
                        str2 = strDecode;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        fABWidgetModeDecode = fABWidgetMode;
                        fABWidgetAlignmentDecode = fABWidgetAlignment;
                        strDecode2 = str;
                        strDecode = str2;
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    fABWidgetAlignment = fABWidgetAlignmentDecode;
                    str = strDecode2;
                    str2 = strDecode;
                    fABWidgetModeDecode = fABWidgetMode;
                    fABWidgetAlignmentDecode = fABWidgetAlignment;
                    strDecode2 = str;
                    strDecode = str2;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FloatingActionWidget floatingActionWidget = (FloatingActionWidget) obj;
        FloatingActionWidget.Item.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, floatingActionWidget.getItems());
        if (!Intrinsics.e(floatingActionWidget.getCta_label(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, floatingActionWidget.getCta_label());
        }
        if (floatingActionWidget.getCta_icon() != null) {
            FloatingActionWidget.Icon.ADAPTER.encodeWithTag(protoWriter, 3, floatingActionWidget.getCta_icon());
        }
        if (floatingActionWidget.getClose_icon() != null) {
            FloatingActionWidget.Icon.ADAPTER.encodeWithTag(protoWriter, 4, floatingActionWidget.getClose_icon());
        }
        if (floatingActionWidget.getList_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 5, floatingActionWidget.getList_style());
        }
        if (floatingActionWidget.getList_item_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 6, floatingActionWidget.getList_item_style());
        }
        if (floatingActionWidget.getItem_cta_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 7, floatingActionWidget.getItem_cta_style());
        }
        if (!Intrinsics.e(floatingActionWidget.getPlacement(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, floatingActionWidget.getPlacement());
        }
        if (!Intrinsics.e(floatingActionWidget.getMode(), FloatingActionWidget.FABWidgetMode.FAB_WIDGET_MODE_INVALID.INSTANCE)) {
            FloatingActionWidget.FABWidgetMode.ADAPTER.encodeWithTag(protoWriter, 9, floatingActionWidget.getMode());
        }
        if (floatingActionWidget.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 10, floatingActionWidget.getAccessibility());
        }
        if (floatingActionWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 11, floatingActionWidget.getAnalytics());
        }
        if (floatingActionWidget.getStroke_config() != null) {
            FloatingProgressButton.StrokeConfig.ADAPTER.encodeWithTag(protoWriter, 12, floatingActionWidget.getStroke_config());
        }
        if (!Intrinsics.e(floatingActionWidget.getAlignment(), FloatingActionWidget.FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_INVALID.INSTANCE)) {
            FloatingActionWidget.FABWidgetAlignment.ADAPTER.encodeWithTag(protoWriter, 13, floatingActionWidget.getAlignment());
        }
        protoWriter.writeBytes(floatingActionWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FloatingActionWidget floatingActionWidget = (FloatingActionWidget) obj;
        int iEncodedSizeWithTag = FloatingActionWidget.Item.ADAPTER.asRepeated().encodedSizeWithTag(1, floatingActionWidget.getItems()) + floatingActionWidget.unknownFields().e();
        if (!Intrinsics.e(floatingActionWidget.getCta_label(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(2, floatingActionWidget.getCta_label());
        }
        if (floatingActionWidget.getCta_icon() != null) {
            iEncodedSizeWithTag += FloatingActionWidget.Icon.ADAPTER.encodedSizeWithTag(3, floatingActionWidget.getCta_icon());
        }
        if (floatingActionWidget.getClose_icon() != null) {
            iEncodedSizeWithTag += FloatingActionWidget.Icon.ADAPTER.encodedSizeWithTag(4, floatingActionWidget.getClose_icon());
        }
        if (floatingActionWidget.getList_style() != null) {
            iEncodedSizeWithTag += ContainerStyle.ADAPTER.encodedSizeWithTag(5, floatingActionWidget.getList_style());
        }
        if (floatingActionWidget.getList_item_style() != null) {
            iEncodedSizeWithTag += ContainerStyle.ADAPTER.encodedSizeWithTag(6, floatingActionWidget.getList_item_style());
        }
        if (floatingActionWidget.getItem_cta_style() != null) {
            iEncodedSizeWithTag += ContainerStyle.ADAPTER.encodedSizeWithTag(7, floatingActionWidget.getItem_cta_style());
        }
        if (!Intrinsics.e(floatingActionWidget.getPlacement(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(8, floatingActionWidget.getPlacement());
        }
        if (!Intrinsics.e(floatingActionWidget.getMode(), FloatingActionWidget.FABWidgetMode.FAB_WIDGET_MODE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += FloatingActionWidget.FABWidgetMode.ADAPTER.encodedSizeWithTag(9, floatingActionWidget.getMode());
        }
        if (floatingActionWidget.getAccessibility() != null) {
            iEncodedSizeWithTag += ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(10, floatingActionWidget.getAccessibility());
        }
        if (floatingActionWidget.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(11, floatingActionWidget.getAnalytics());
        }
        if (floatingActionWidget.getStroke_config() != null) {
            iEncodedSizeWithTag += FloatingProgressButton.StrokeConfig.ADAPTER.encodedSizeWithTag(12, floatingActionWidget.getStroke_config());
        }
        return !Intrinsics.e(floatingActionWidget.getAlignment(), FloatingActionWidget.FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_INVALID.INSTANCE) ? FloatingActionWidget.FABWidgetAlignment.ADAPTER.encodedSizeWithTag(13, floatingActionWidget.getAlignment()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FloatingActionWidget floatingActionWidget = (FloatingActionWidget) obj;
        List listM256redactElements = Internal.m256redactElements(floatingActionWidget.getItems(), FloatingActionWidget.Item.ADAPTER);
        FloatingActionWidget.Icon cta_icon = floatingActionWidget.getCta_icon();
        FloatingActionWidget.Icon iconRedact = cta_icon != null ? FloatingActionWidget.Icon.ADAPTER.redact(cta_icon) : null;
        FloatingActionWidget.Icon close_icon = floatingActionWidget.getClose_icon();
        FloatingActionWidget.Icon iconRedact2 = close_icon != null ? FloatingActionWidget.Icon.ADAPTER.redact(close_icon) : null;
        ContainerStyle list_style = floatingActionWidget.getList_style();
        ContainerStyle containerStyleRedact = list_style != null ? ContainerStyle.ADAPTER.redact(list_style) : null;
        ContainerStyle list_item_style = floatingActionWidget.getList_item_style();
        ContainerStyle containerStyleRedact2 = list_item_style != null ? ContainerStyle.ADAPTER.redact(list_item_style) : null;
        ContainerStyle item_cta_style = floatingActionWidget.getItem_cta_style();
        ContainerStyle containerStyleRedact3 = item_cta_style != null ? ContainerStyle.ADAPTER.redact(item_cta_style) : null;
        ImageInfoLayoutCard.Accessibility accessibility = floatingActionWidget.getAccessibility();
        ImageInfoLayoutCard.Accessibility accessibilityRedact = accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null;
        Analytics analytics = floatingActionWidget.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        FloatingProgressButton.StrokeConfig stroke_config = floatingActionWidget.getStroke_config();
        return FloatingActionWidget.a(floatingActionWidget, listM256redactElements, iconRedact, iconRedact2, containerStyleRedact, containerStyleRedact2, containerStyleRedact3, accessibilityRedact, analyticsRedact, stroke_config != null ? FloatingProgressButton.StrokeConfig.ADAPTER.redact(stroke_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FloatingActionWidget floatingActionWidget = (FloatingActionWidget) obj;
        reverseProtoWriter.writeBytes(floatingActionWidget.unknownFields());
        if (!Intrinsics.e(floatingActionWidget.getAlignment(), FloatingActionWidget.FABWidgetAlignment.FAB_WIDGET_ALIGNMENT_INVALID.INSTANCE)) {
            FloatingActionWidget.FABWidgetAlignment.ADAPTER.encodeWithTag(reverseProtoWriter, 13, floatingActionWidget.getAlignment());
        }
        if (floatingActionWidget.getStroke_config() != null) {
            FloatingProgressButton.StrokeConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 12, floatingActionWidget.getStroke_config());
        }
        if (floatingActionWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 11, floatingActionWidget.getAnalytics());
        }
        if (floatingActionWidget.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 10, floatingActionWidget.getAccessibility());
        }
        if (!Intrinsics.e(floatingActionWidget.getMode(), FloatingActionWidget.FABWidgetMode.FAB_WIDGET_MODE_INVALID.INSTANCE)) {
            FloatingActionWidget.FABWidgetMode.ADAPTER.encodeWithTag(reverseProtoWriter, 9, floatingActionWidget.getMode());
        }
        if (!Intrinsics.e(floatingActionWidget.getPlacement(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, floatingActionWidget.getPlacement());
        }
        if (floatingActionWidget.getItem_cta_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 7, floatingActionWidget.getItem_cta_style());
        }
        if (floatingActionWidget.getList_item_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 6, floatingActionWidget.getList_item_style());
        }
        if (floatingActionWidget.getList_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 5, floatingActionWidget.getList_style());
        }
        if (floatingActionWidget.getClose_icon() != null) {
            FloatingActionWidget.Icon.ADAPTER.encodeWithTag(reverseProtoWriter, 4, floatingActionWidget.getClose_icon());
        }
        if (floatingActionWidget.getCta_icon() != null) {
            FloatingActionWidget.Icon.ADAPTER.encodeWithTag(reverseProtoWriter, 3, floatingActionWidget.getCta_icon());
        }
        if (!Intrinsics.e(floatingActionWidget.getCta_label(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, floatingActionWidget.getCta_label());
        }
        FloatingActionWidget.Item.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, floatingActionWidget.getItems());
    }
}
