package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.genai.common.GenAiException;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class qc extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0042. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ScrollAnimationType scrollAnimationType;
        Padding padding;
        int i2;
        Layout.Ordering orderingDecode = Layout.Ordering.ORDERING_INVALID.INSTANCE;
        ScrollAnimationType.SCROLL_ANIMATION_TYPE_INVALID scroll_animation_type_invalid = ScrollAnimationType.SCROLL_ANIMATION_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        boolean zBooleanValue4 = false;
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        float fFloatValue3 = 0.0f;
        Padding paddingDecode = null;
        Layout.ContainerStyle containerStyleDecode = null;
        ScrollBar scrollBarDecode = null;
        Layout.AutoScrollConfig autoScrollConfigDecode = null;
        Layout.SeparatorConfig separatorConfigDecode = null;
        Layout.WidgetBorderStyle widgetBorderStyleDecode = null;
        Layout.Theme themeDecode = null;
        DotScrollBar dotScrollBarDecode = null;
        PageScrollBar pageScrollBarDecode = null;
        Asset assetDecode = null;
        Layout.BackgroundInfo backgroundInfoDecode = null;
        Layout.GyroConfig gyroConfigDecode = null;
        Layout.CustomStyle customStyleDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        ScrollAnimationType scrollAnimationTypeDecode = scroll_animation_type_invalid;
        int iIntValue = 0;
        int iIntValue2 = 0;
        while (true) {
            Layout.Ordering ordering = orderingDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Layout(iIntValue, iIntValue2, zBooleanValue, zBooleanValue2, fFloatValue, fFloatValue2, paddingDecode, containerStyleDecode, fFloatValue3, scrollBarDecode, autoScrollConfigDecode, separatorConfigDecode, strDecode, widgetBorderStyleDecode, themeDecode, ordering, dotScrollBarDecode, strDecode2, strDecode3, pageScrollBarDecode, scrollAnimationTypeDecode, assetDecode, zBooleanValue3, backgroundInfoDecode, gyroConfigDecode, customStyleDecode, zBooleanValue4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    orderingDecode = ordering;
                    break;
                case 2:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    orderingDecode = ordering;
                    break;
                case 3:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    orderingDecode = ordering;
                    break;
                case 4:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    orderingDecode = ordering;
                    break;
                case 5:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    orderingDecode = ordering;
                    break;
                case 6:
                    fFloatValue2 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    orderingDecode = ordering;
                    break;
                case 7:
                    paddingDecode = Padding.ADAPTER.decode(protoReader);
                    orderingDecode = ordering;
                    break;
                case 8:
                    containerStyleDecode = Layout.ContainerStyle.ADAPTER.decode(protoReader);
                    orderingDecode = ordering;
                    break;
                case 9:
                    fFloatValue3 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    orderingDecode = ordering;
                    break;
                case 10:
                    scrollBarDecode = ScrollBar.ADAPTER.decode(protoReader);
                    orderingDecode = ordering;
                    break;
                case 11:
                    autoScrollConfigDecode = Layout.AutoScrollConfig.ADAPTER.decode(protoReader);
                    orderingDecode = ordering;
                    break;
                case 12:
                    separatorConfigDecode = Layout.SeparatorConfig.ADAPTER.decode(protoReader);
                    orderingDecode = ordering;
                    break;
                case 13:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    orderingDecode = ordering;
                    break;
                case 14:
                    widgetBorderStyleDecode = Layout.WidgetBorderStyle.ADAPTER.decode(protoReader);
                    orderingDecode = ordering;
                    break;
                case 15:
                    themeDecode = Layout.Theme.ADAPTER.decode(protoReader);
                    orderingDecode = ordering;
                    break;
                case 16:
                    scrollAnimationType = scrollAnimationTypeDecode;
                    padding = paddingDecode;
                    i2 = iIntValue;
                    try {
                        orderingDecode = Layout.Ordering.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        orderingDecode = ordering;
                    }
                    scrollAnimationTypeDecode = scrollAnimationType;
                    iIntValue = i2;
                    paddingDecode = padding;
                    break;
                case 17:
                    dotScrollBarDecode = DotScrollBar.ADAPTER.decode(protoReader);
                    orderingDecode = ordering;
                    break;
                case 18:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    orderingDecode = ordering;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    orderingDecode = ordering;
                    break;
                case 20:
                    pageScrollBarDecode = PageScrollBar.ADAPTER.decode(protoReader);
                    orderingDecode = ordering;
                    break;
                case 21:
                    try {
                        scrollAnimationTypeDecode = ScrollAnimationType.ADAPTER.decode(protoReader);
                        orderingDecode = ordering;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        scrollAnimationType = scrollAnimationTypeDecode;
                        padding = paddingDecode;
                        i2 = iIntValue;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        orderingDecode = ordering;
                        scrollAnimationTypeDecode = scrollAnimationType;
                        iIntValue = i2;
                        paddingDecode = padding;
                    }
                    break;
                case 22:
                    assetDecode = Asset.ADAPTER.decode(protoReader);
                    orderingDecode = ordering;
                    break;
                case 23:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    orderingDecode = ordering;
                    break;
                case 24:
                    backgroundInfoDecode = Layout.BackgroundInfo.ADAPTER.decode(protoReader);
                    orderingDecode = ordering;
                    break;
                case 25:
                    gyroConfigDecode = Layout.GyroConfig.ADAPTER.decode(protoReader);
                    orderingDecode = ordering;
                    break;
                case 26:
                    customStyleDecode = Layout.CustomStyle.ADAPTER.decode(protoReader);
                    orderingDecode = ordering;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    zBooleanValue4 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    orderingDecode = ordering;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    scrollAnimationType = scrollAnimationTypeDecode;
                    padding = paddingDecode;
                    i2 = iIntValue;
                    orderingDecode = ordering;
                    scrollAnimationTypeDecode = scrollAnimationType;
                    iIntValue = i2;
                    paddingDecode = padding;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Layout layout = (Layout) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (layout.getRows() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(layout.getRows()));
        }
        if (layout.getColumns() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(layout.getColumns()));
        }
        if (layout.getHorizontal_scroll_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(layout.getHorizontal_scroll_enabled()));
        }
        if (layout.getShould_snap()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(layout.getShould_snap()));
        }
        if (!Float.valueOf(layout.getItem_spacing()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 5, Float.valueOf(layout.getItem_spacing()));
        }
        if (!Float.valueOf(layout.getLine_spacing()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 6, Float.valueOf(layout.getLine_spacing()));
        }
        if (layout.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 7, layout.getWidget_padding());
        }
        if (layout.getContainer_style() != null) {
            Layout.ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 8, layout.getContainer_style());
        }
        if (!Float.valueOf(layout.getView_port()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 9, Float.valueOf(layout.getView_port()));
        }
        if (layout.getScroll_bar() != null) {
            ScrollBar.ADAPTER.encodeWithTag(protoWriter, 10, layout.getScroll_bar());
        }
        if (layout.getAuto_scroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(protoWriter, 11, layout.getAuto_scroll_config());
        }
        if (layout.getSeparator_config() != null) {
            Layout.SeparatorConfig.ADAPTER.encodeWithTag(protoWriter, 12, layout.getSeparator_config());
        }
        if (!Intrinsics.e(layout.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, layout.getBackground_color());
        }
        if (layout.getWidget_border_style() != null) {
            Layout.WidgetBorderStyle.ADAPTER.encodeWithTag(protoWriter, 14, layout.getWidget_border_style());
        }
        if (layout.getWidget_theme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(protoWriter, 15, layout.getWidget_theme());
        }
        if (!Intrinsics.e(layout.getOrdering(), Layout.Ordering.ORDERING_INVALID.INSTANCE)) {
            Layout.Ordering.ADAPTER.encodeWithTag(protoWriter, 16, layout.getOrdering());
        }
        if (layout.getDot_scroll_bar() != null) {
            DotScrollBar.ADAPTER.encodeWithTag(protoWriter, 17, layout.getDot_scroll_bar());
        }
        if (!Intrinsics.e(layout.getDisplay_style(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 18, layout.getDisplay_style());
        }
        if (!Intrinsics.e(layout.getBackground_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 19, layout.getBackground_asset_id());
        }
        if (layout.getPage_scroll_bar() != null) {
            PageScrollBar.ADAPTER.encodeWithTag(protoWriter, 20, layout.getPage_scroll_bar());
        }
        if (!Intrinsics.e(layout.getScroll_animation_type(), ScrollAnimationType.SCROLL_ANIMATION_TYPE_INVALID.INSTANCE)) {
            ScrollAnimationType.ADAPTER.encodeWithTag(protoWriter, 21, layout.getScroll_animation_type());
        }
        if (layout.getForeground_asset() != null) {
            Asset.ADAPTER.encodeWithTag(protoWriter, 22, layout.getForeground_asset());
        }
        if (layout.getIs_infinite_scroll()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 23, Boolean.valueOf(layout.getIs_infinite_scroll()));
        }
        if (layout.getBackground_info() != null) {
            Layout.BackgroundInfo.ADAPTER.encodeWithTag(protoWriter, 24, layout.getBackground_info());
        }
        if (layout.getGyro_config() != null) {
            Layout.GyroConfig.ADAPTER.encodeWithTag(protoWriter, 25, layout.getGyro_config());
        }
        if (layout.getCustom_style() != null) {
            Layout.CustomStyle.ADAPTER.encodeWithTag(protoWriter, 26, layout.getCustom_style());
        }
        if (layout.getArrow_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 27, Boolean.valueOf(layout.getArrow_enabled()));
        }
        protoWriter.writeBytes(layout.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Layout layout = (Layout) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int iE = layout.unknownFields().e();
        if (layout.getRows() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(layout.getRows()));
        }
        if (layout.getColumns() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(layout.getColumns()));
        }
        if (layout.getHorizontal_scroll_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(layout.getHorizontal_scroll_enabled()));
        }
        if (layout.getShould_snap()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(layout.getShould_snap()));
        }
        if (!Float.valueOf(layout.getItem_spacing()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(5, Float.valueOf(layout.getItem_spacing()));
        }
        if (!Float.valueOf(layout.getLine_spacing()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(6, Float.valueOf(layout.getLine_spacing()));
        }
        if (layout.getWidget_padding() != null) {
            iE += Padding.ADAPTER.encodedSizeWithTag(7, layout.getWidget_padding());
        }
        if (layout.getContainer_style() != null) {
            iE += Layout.ContainerStyle.ADAPTER.encodedSizeWithTag(8, layout.getContainer_style());
        }
        if (!Float.valueOf(layout.getView_port()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(9, Float.valueOf(layout.getView_port()));
        }
        if (layout.getScroll_bar() != null) {
            iE += ScrollBar.ADAPTER.encodedSizeWithTag(10, layout.getScroll_bar());
        }
        if (layout.getAuto_scroll_config() != null) {
            iE += Layout.AutoScrollConfig.ADAPTER.encodedSizeWithTag(11, layout.getAuto_scroll_config());
        }
        if (layout.getSeparator_config() != null) {
            iE += Layout.SeparatorConfig.ADAPTER.encodedSizeWithTag(12, layout.getSeparator_config());
        }
        if (!Intrinsics.e(layout.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(13, layout.getBackground_color());
        }
        if (layout.getWidget_border_style() != null) {
            iE += Layout.WidgetBorderStyle.ADAPTER.encodedSizeWithTag(14, layout.getWidget_border_style());
        }
        if (layout.getWidget_theme() != null) {
            iE += Layout.Theme.ADAPTER.encodedSizeWithTag(15, layout.getWidget_theme());
        }
        if (!Intrinsics.e(layout.getOrdering(), Layout.Ordering.ORDERING_INVALID.INSTANCE)) {
            iE += Layout.Ordering.ADAPTER.encodedSizeWithTag(16, layout.getOrdering());
        }
        if (layout.getDot_scroll_bar() != null) {
            iE += DotScrollBar.ADAPTER.encodedSizeWithTag(17, layout.getDot_scroll_bar());
        }
        if (!Intrinsics.e(layout.getDisplay_style(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(18, layout.getDisplay_style());
        }
        if (!Intrinsics.e(layout.getBackground_asset_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(19, layout.getBackground_asset_id());
        }
        if (layout.getPage_scroll_bar() != null) {
            iE += PageScrollBar.ADAPTER.encodedSizeWithTag(20, layout.getPage_scroll_bar());
        }
        if (!Intrinsics.e(layout.getScroll_animation_type(), ScrollAnimationType.SCROLL_ANIMATION_TYPE_INVALID.INSTANCE)) {
            iE += ScrollAnimationType.ADAPTER.encodedSizeWithTag(21, layout.getScroll_animation_type());
        }
        if (layout.getForeground_asset() != null) {
            iE += Asset.ADAPTER.encodedSizeWithTag(22, layout.getForeground_asset());
        }
        if (layout.getIs_infinite_scroll()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(23, Boolean.valueOf(layout.getIs_infinite_scroll()));
        }
        if (layout.getBackground_info() != null) {
            iE += Layout.BackgroundInfo.ADAPTER.encodedSizeWithTag(24, layout.getBackground_info());
        }
        if (layout.getGyro_config() != null) {
            iE += Layout.GyroConfig.ADAPTER.encodedSizeWithTag(25, layout.getGyro_config());
        }
        if (layout.getCustom_style() != null) {
            iE += Layout.CustomStyle.ADAPTER.encodedSizeWithTag(26, layout.getCustom_style());
        }
        return layout.getArrow_enabled() ? ProtoAdapter.BOOL.encodedSizeWithTag(27, Boolean.valueOf(layout.getArrow_enabled())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Layout layout = (Layout) obj;
        Padding widget_padding = layout.getWidget_padding();
        Padding paddingRedact = widget_padding != null ? Padding.ADAPTER.redact(widget_padding) : null;
        Layout.ContainerStyle container_style = layout.getContainer_style();
        Layout.ContainerStyle containerStyleRedact = container_style != null ? Layout.ContainerStyle.ADAPTER.redact(container_style) : null;
        ScrollBar scroll_bar = layout.getScroll_bar();
        ScrollBar scrollBarRedact = scroll_bar != null ? ScrollBar.ADAPTER.redact(scroll_bar) : null;
        Layout.AutoScrollConfig auto_scroll_config = layout.getAuto_scroll_config();
        Layout.AutoScrollConfig autoScrollConfigRedact = auto_scroll_config != null ? Layout.AutoScrollConfig.ADAPTER.redact(auto_scroll_config) : null;
        Layout.SeparatorConfig separator_config = layout.getSeparator_config();
        Layout.SeparatorConfig separatorConfigRedact = separator_config != null ? Layout.SeparatorConfig.ADAPTER.redact(separator_config) : null;
        Layout.WidgetBorderStyle widget_border_style = layout.getWidget_border_style();
        Layout.WidgetBorderStyle widgetBorderStyleRedact = widget_border_style != null ? Layout.WidgetBorderStyle.ADAPTER.redact(widget_border_style) : null;
        Layout.Theme widget_theme = layout.getWidget_theme();
        Layout.Theme themeRedact = widget_theme != null ? Layout.Theme.ADAPTER.redact(widget_theme) : null;
        DotScrollBar dot_scroll_bar = layout.getDot_scroll_bar();
        DotScrollBar dotScrollBarRedact = dot_scroll_bar != null ? DotScrollBar.ADAPTER.redact(dot_scroll_bar) : null;
        PageScrollBar page_scroll_bar = layout.getPage_scroll_bar();
        PageScrollBar pageScrollBarRedact = page_scroll_bar != null ? PageScrollBar.ADAPTER.redact(page_scroll_bar) : null;
        Asset foreground_asset = layout.getForeground_asset();
        Asset assetRedact = foreground_asset != null ? Asset.ADAPTER.redact(foreground_asset) : null;
        Layout.BackgroundInfo background_info = layout.getBackground_info();
        Layout.BackgroundInfo backgroundInfoRedact = background_info != null ? Layout.BackgroundInfo.ADAPTER.redact(background_info) : null;
        Layout.GyroConfig gyro_config = layout.getGyro_config();
        Layout.GyroConfig gyroConfigRedact = gyro_config != null ? Layout.GyroConfig.ADAPTER.redact(gyro_config) : null;
        Layout.CustomStyle custom_style = layout.getCustom_style();
        return Layout.a(layout, paddingRedact, containerStyleRedact, scrollBarRedact, autoScrollConfigRedact, separatorConfigRedact, widgetBorderStyleRedact, themeRedact, dotScrollBarRedact, pageScrollBarRedact, assetRedact, backgroundInfoRedact, gyroConfigRedact, custom_style != null ? Layout.CustomStyle.ADAPTER.redact(custom_style) : null, ByteString.f88811d, 72782143);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Layout layout = (Layout) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        reverseProtoWriter.writeBytes(layout.unknownFields());
        if (layout.getArrow_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 27, Boolean.valueOf(layout.getArrow_enabled()));
        }
        if (layout.getCustom_style() != null) {
            Layout.CustomStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 26, layout.getCustom_style());
        }
        if (layout.getGyro_config() != null) {
            Layout.GyroConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 25, layout.getGyro_config());
        }
        if (layout.getBackground_info() != null) {
            Layout.BackgroundInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 24, layout.getBackground_info());
        }
        if (layout.getIs_infinite_scroll()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 23, Boolean.valueOf(layout.getIs_infinite_scroll()));
        }
        if (layout.getForeground_asset() != null) {
            Asset.ADAPTER.encodeWithTag(reverseProtoWriter, 22, layout.getForeground_asset());
        }
        if (!Intrinsics.e(layout.getScroll_animation_type(), ScrollAnimationType.SCROLL_ANIMATION_TYPE_INVALID.INSTANCE)) {
            ScrollAnimationType.ADAPTER.encodeWithTag(reverseProtoWriter, 21, layout.getScroll_animation_type());
        }
        if (layout.getPage_scroll_bar() != null) {
            PageScrollBar.ADAPTER.encodeWithTag(reverseProtoWriter, 20, layout.getPage_scroll_bar());
        }
        if (!Intrinsics.e(layout.getBackground_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 19, layout.getBackground_asset_id());
        }
        if (!Intrinsics.e(layout.getDisplay_style(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 18, layout.getDisplay_style());
        }
        if (layout.getDot_scroll_bar() != null) {
            DotScrollBar.ADAPTER.encodeWithTag(reverseProtoWriter, 17, layout.getDot_scroll_bar());
        }
        if (!Intrinsics.e(layout.getOrdering(), Layout.Ordering.ORDERING_INVALID.INSTANCE)) {
            Layout.Ordering.ADAPTER.encodeWithTag(reverseProtoWriter, 16, layout.getOrdering());
        }
        if (layout.getWidget_theme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(reverseProtoWriter, 15, layout.getWidget_theme());
        }
        if (layout.getWidget_border_style() != null) {
            Layout.WidgetBorderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 14, layout.getWidget_border_style());
        }
        if (!Intrinsics.e(layout.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, layout.getBackground_color());
        }
        if (layout.getSeparator_config() != null) {
            Layout.SeparatorConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 12, layout.getSeparator_config());
        }
        if (layout.getAuto_scroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 11, layout.getAuto_scroll_config());
        }
        if (layout.getScroll_bar() != null) {
            ScrollBar.ADAPTER.encodeWithTag(reverseProtoWriter, 10, layout.getScroll_bar());
        }
        if (!Float.valueOf(layout.getView_port()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 9, Float.valueOf(layout.getView_port()));
        }
        if (layout.getContainer_style() != null) {
            Layout.ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 8, layout.getContainer_style());
        }
        if (layout.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 7, layout.getWidget_padding());
        }
        if (!Float.valueOf(layout.getLine_spacing()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 6, Float.valueOf(layout.getLine_spacing()));
        }
        if (!Float.valueOf(layout.getItem_spacing()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 5, Float.valueOf(layout.getItem_spacing()));
        }
        if (layout.getShould_snap()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(layout.getShould_snap()));
        }
        if (layout.getHorizontal_scroll_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(layout.getHorizontal_scroll_enabled()));
        }
        if (layout.getColumns() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(layout.getColumns()));
        }
        if (layout.getRows() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(layout.getRows()));
        }
    }
}
