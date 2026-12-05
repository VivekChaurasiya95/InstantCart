package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.FrequencyCapping;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.gandalf.widgets.v2.Tab;
import com.swiggy.im.v1.ItemCollectionCard;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class nb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ItemCollectionCard.ViewType viewTypeDecode = ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Layout.SeparatorConfig separatorConfigDecode = null;
        Analytics analyticsDecode = null;
        StackedWidget.TabStyle tabStyleDecode = null;
        FrequencyCapping frequencyCappingDecode = null;
        Layout.ContainerStyle containerStyleDecode = null;
        Layout.CustomStyle customStyleDecode = null;
        LinearGradient linearGradientDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        boolean zBooleanValue = false;
        Header headerDecode = null;
        Layout.Theme themeDecode = null;
        while (true) {
            ItemCollectionCard.ViewType viewType = viewTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedWidget(headerDecode, arrayList, themeDecode, separatorConfigDecode, strDecode, arrayList2, analyticsDecode, tabStyleDecode, strDecode2, viewType, frequencyCappingDecode, strDecode3, strDecode4, containerStyleDecode, zBooleanValue, customStyleDecode, linearGradientDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    headerDecode = Header.ADAPTER.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                case 2:
                    arrayList.add(Tab.ADAPTER.decode(protoReader));
                    viewTypeDecode = viewType;
                    headerDecode = headerDecode;
                    themeDecode = themeDecode;
                    separatorConfigDecode = separatorConfigDecode;
                    break;
                case 3:
                    themeDecode = Layout.Theme.ADAPTER.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                case 4:
                    separatorConfigDecode = Layout.SeparatorConfig.ADAPTER.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                case 5:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                case 6:
                    arrayList2.add(StackedWidget.InfoWithStyle.ADAPTER.decode(protoReader));
                    viewTypeDecode = viewType;
                    headerDecode = headerDecode;
                    themeDecode = themeDecode;
                    separatorConfigDecode = separatorConfigDecode;
                    break;
                case 7:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                case 8:
                    tabStyleDecode = StackedWidget.TabStyle.ADAPTER.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                case 9:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                case 10:
                    try {
                        viewTypeDecode = ItemCollectionCard.ViewType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        viewTypeDecode = viewType;
                        headerDecode = headerDecode;
                        themeDecode = themeDecode;
                        separatorConfigDecode = separatorConfigDecode;
                    }
                    break;
                case 11:
                    frequencyCappingDecode = FrequencyCapping.ADAPTER.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                case 12:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                case 13:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                case 14:
                    containerStyleDecode = Layout.ContainerStyle.ADAPTER.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                case 15:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    viewTypeDecode = viewType;
                    break;
                case 16:
                    customStyleDecode = Layout.CustomStyle.ADAPTER.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                case 17:
                    linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
                    viewTypeDecode = viewType;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    viewTypeDecode = viewType;
                    headerDecode = headerDecode;
                    themeDecode = themeDecode;
                    separatorConfigDecode = separatorConfigDecode;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedWidget stackedWidget = (StackedWidget) obj;
        if (stackedWidget.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(protoWriter, 1, stackedWidget.getHeader_());
        }
        Tab.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, stackedWidget.getTabs());
        if (stackedWidget.getWidget_theme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(protoWriter, 3, stackedWidget.getWidget_theme());
        }
        if (stackedWidget.getWidget_separator_config() != null) {
            Layout.SeparatorConfig.ADAPTER.encodeWithTag(protoWriter, 4, stackedWidget.getWidget_separator_config());
        }
        if (!Intrinsics.e(stackedWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, stackedWidget.getId());
        }
        StackedWidget.InfoWithStyle.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, stackedWidget.getInfo());
        if (stackedWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 7, stackedWidget.getAnalytics());
        }
        if (stackedWidget.getTab_style() != null) {
            StackedWidget.TabStyle.ADAPTER.encodeWithTag(protoWriter, 8, stackedWidget.getTab_style());
        }
        if (!Intrinsics.e(stackedWidget.getBackground_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, stackedWidget.getBackground_asset_id());
        }
        if (!Intrinsics.e(stackedWidget.getView_type(), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ItemCollectionCard.ViewType.ADAPTER.encodeWithTag(protoWriter, 10, stackedWidget.getView_type());
        }
        if (stackedWidget.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 11, stackedWidget.getFrequency_capping());
        }
        if (!Intrinsics.e(stackedWidget.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, stackedWidget.getEntity_id());
        }
        if (!Intrinsics.e(stackedWidget.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, stackedWidget.getEntity_type());
        }
        if (stackedWidget.getContainer_style() != null) {
            Layout.ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 14, stackedWidget.getContainer_style());
        }
        if (stackedWidget.getChange_tabs_on_scroll()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 15, Boolean.valueOf(stackedWidget.getChange_tabs_on_scroll()));
        }
        if (stackedWidget.getCustom_style() != null) {
            Layout.CustomStyle.ADAPTER.encodeWithTag(protoWriter, 16, stackedWidget.getCustom_style());
        }
        if (stackedWidget.getBackground_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 17, stackedWidget.getBackground_gradient());
        }
        protoWriter.writeBytes(stackedWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidget stackedWidget = (StackedWidget) obj;
        int iE = stackedWidget.unknownFields().e();
        if (stackedWidget.getHeader_() != null) {
            iE += Header.ADAPTER.encodedSizeWithTag(1, stackedWidget.getHeader_());
        }
        int iEncodedSizeWithTag = Tab.ADAPTER.asRepeated().encodedSizeWithTag(2, stackedWidget.getTabs()) + iE;
        if (stackedWidget.getWidget_theme() != null) {
            iEncodedSizeWithTag += Layout.Theme.ADAPTER.encodedSizeWithTag(3, stackedWidget.getWidget_theme());
        }
        if (stackedWidget.getWidget_separator_config() != null) {
            iEncodedSizeWithTag += Layout.SeparatorConfig.ADAPTER.encodedSizeWithTag(4, stackedWidget.getWidget_separator_config());
        }
        if (!Intrinsics.e(stackedWidget.getId(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(5, stackedWidget.getId());
        }
        int iEncodedSizeWithTag2 = StackedWidget.InfoWithStyle.ADAPTER.asRepeated().encodedSizeWithTag(6, stackedWidget.getInfo()) + iEncodedSizeWithTag;
        if (stackedWidget.getAnalytics() != null) {
            iEncodedSizeWithTag2 += Analytics.ADAPTER.encodedSizeWithTag(7, stackedWidget.getAnalytics());
        }
        if (stackedWidget.getTab_style() != null) {
            iEncodedSizeWithTag2 += StackedWidget.TabStyle.ADAPTER.encodedSizeWithTag(8, stackedWidget.getTab_style());
        }
        if (!Intrinsics.e(stackedWidget.getBackground_asset_id(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(9, stackedWidget.getBackground_asset_id());
        }
        if (!Intrinsics.e(stackedWidget.getView_type(), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag2 += ItemCollectionCard.ViewType.ADAPTER.encodedSizeWithTag(10, stackedWidget.getView_type());
        }
        if (stackedWidget.getFrequency_capping() != null) {
            iEncodedSizeWithTag2 += FrequencyCapping.ADAPTER.encodedSizeWithTag(11, stackedWidget.getFrequency_capping());
        }
        if (!Intrinsics.e(stackedWidget.getEntity_id(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(12, stackedWidget.getEntity_id());
        }
        if (!Intrinsics.e(stackedWidget.getEntity_type(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(13, stackedWidget.getEntity_type());
        }
        if (stackedWidget.getContainer_style() != null) {
            iEncodedSizeWithTag2 += Layout.ContainerStyle.ADAPTER.encodedSizeWithTag(14, stackedWidget.getContainer_style());
        }
        if (stackedWidget.getChange_tabs_on_scroll()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(15, Boolean.valueOf(stackedWidget.getChange_tabs_on_scroll()));
        }
        if (stackedWidget.getCustom_style() != null) {
            iEncodedSizeWithTag2 += Layout.CustomStyle.ADAPTER.encodedSizeWithTag(16, stackedWidget.getCustom_style());
        }
        return stackedWidget.getBackground_gradient() != null ? LinearGradient.ADAPTER.encodedSizeWithTag(17, stackedWidget.getBackground_gradient()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedWidget stackedWidget = (StackedWidget) obj;
        Header header_ = stackedWidget.getHeader_();
        Header headerRedact = header_ != null ? Header.ADAPTER.redact(header_) : null;
        List listM256redactElements = Internal.m256redactElements(stackedWidget.getTabs(), Tab.ADAPTER);
        Layout.Theme widget_theme = stackedWidget.getWidget_theme();
        Layout.Theme themeRedact = widget_theme != null ? Layout.Theme.ADAPTER.redact(widget_theme) : null;
        Layout.SeparatorConfig widget_separator_config = stackedWidget.getWidget_separator_config();
        Layout.SeparatorConfig separatorConfigRedact = widget_separator_config != null ? Layout.SeparatorConfig.ADAPTER.redact(widget_separator_config) : null;
        List listM256redactElements2 = Internal.m256redactElements(stackedWidget.getInfo(), StackedWidget.InfoWithStyle.ADAPTER);
        Analytics analytics = stackedWidget.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        StackedWidget.TabStyle tab_style = stackedWidget.getTab_style();
        StackedWidget.TabStyle tabStyleRedact = tab_style != null ? StackedWidget.TabStyle.ADAPTER.redact(tab_style) : null;
        FrequencyCapping frequency_capping = stackedWidget.getFrequency_capping();
        FrequencyCapping frequencyCappingRedact = frequency_capping != null ? FrequencyCapping.ADAPTER.redact(frequency_capping) : null;
        Layout.ContainerStyle container_style = stackedWidget.getContainer_style();
        Layout.ContainerStyle containerStyleRedact = container_style != null ? Layout.ContainerStyle.ADAPTER.redact(container_style) : null;
        Layout.CustomStyle custom_style = stackedWidget.getCustom_style();
        Layout.CustomStyle customStyleRedact = custom_style != null ? Layout.CustomStyle.ADAPTER.redact(custom_style) : null;
        LinearGradient background_gradient = stackedWidget.getBackground_gradient();
        return StackedWidget.a(stackedWidget, headerRedact, listM256redactElements, themeRedact, separatorConfigRedact, listM256redactElements2, analyticsRedact, tabStyleRedact, frequencyCappingRedact, containerStyleRedact, customStyleRedact, background_gradient != null ? LinearGradient.ADAPTER.redact(background_gradient) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidget stackedWidget = (StackedWidget) obj;
        reverseProtoWriter.writeBytes(stackedWidget.unknownFields());
        if (stackedWidget.getBackground_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 17, stackedWidget.getBackground_gradient());
        }
        if (stackedWidget.getCustom_style() != null) {
            Layout.CustomStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 16, stackedWidget.getCustom_style());
        }
        if (stackedWidget.getChange_tabs_on_scroll()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 15, Boolean.valueOf(stackedWidget.getChange_tabs_on_scroll()));
        }
        if (stackedWidget.getContainer_style() != null) {
            Layout.ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 14, stackedWidget.getContainer_style());
        }
        if (!Intrinsics.e(stackedWidget.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, stackedWidget.getEntity_type());
        }
        if (!Intrinsics.e(stackedWidget.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, stackedWidget.getEntity_id());
        }
        if (stackedWidget.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 11, stackedWidget.getFrequency_capping());
        }
        if (!Intrinsics.e(stackedWidget.getView_type(), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ItemCollectionCard.ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 10, stackedWidget.getView_type());
        }
        if (!Intrinsics.e(stackedWidget.getBackground_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, stackedWidget.getBackground_asset_id());
        }
        if (stackedWidget.getTab_style() != null) {
            StackedWidget.TabStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 8, stackedWidget.getTab_style());
        }
        if (stackedWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 7, stackedWidget.getAnalytics());
        }
        StackedWidget.InfoWithStyle.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, stackedWidget.getInfo());
        if (!Intrinsics.e(stackedWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, stackedWidget.getId());
        }
        if (stackedWidget.getWidget_separator_config() != null) {
            Layout.SeparatorConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 4, stackedWidget.getWidget_separator_config());
        }
        if (stackedWidget.getWidget_theme() != null) {
            Layout.Theme.ADAPTER.encodeWithTag(reverseProtoWriter, 3, stackedWidget.getWidget_theme());
        }
        Tab.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, stackedWidget.getTabs());
        if (stackedWidget.getHeader_() != null) {
            Header.ADAPTER.encodeWithTag(reverseProtoWriter, 1, stackedWidget.getHeader_());
        }
    }
}
