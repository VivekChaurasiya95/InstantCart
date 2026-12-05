package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Container;
import com.swiggy.gandalf.widgets.v2.Layout;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class sb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        StackedWidget.TabType tabTypeDecode = StackedWidget.TabType.TAB_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        StackedWidget.TabStyle.ProgressBarConfig progressBarConfigDecode = null;
        Layout.AutoScrollConfig autoScrollConfigDecode = null;
        StackedWidget.TabStyle.SelectionIndicator selectionIndicatorDecode = null;
        Container.ContainerSize containerSizeDecode = null;
        String strDecode = "";
        while (true) {
            StackedWidget.TabType tabType = tabTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new StackedWidget.TabStyle(tabType, strDecode, progressBarConfigDecode, autoScrollConfigDecode, selectionIndicatorDecode, containerSizeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        try {
                            tabTypeDecode = StackedWidget.TabType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    case 2:
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        progressBarConfigDecode = StackedWidget.TabStyle.ProgressBarConfig.ADAPTER.decode(protoReader);
                        break;
                    case 4:
                        autoScrollConfigDecode = Layout.AutoScrollConfig.ADAPTER.decode(protoReader);
                        break;
                    case 5:
                        selectionIndicatorDecode = StackedWidget.TabStyle.SelectionIndicator.ADAPTER.decode(protoReader);
                        break;
                    case 6:
                        containerSizeDecode = Container.ContainerSize.ADAPTER.decode(protoReader);
                        break;
                    default:
                        protoReader.readUnknownField(iNextTag);
                        break;
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedWidget.TabStyle tabStyle = (StackedWidget.TabStyle) obj;
        if (!Intrinsics.e(tabStyle.getTab_type(), StackedWidget.TabType.TAB_TYPE_INVALID.INSTANCE)) {
            StackedWidget.TabType.ADAPTER.encodeWithTag(protoWriter, 1, tabStyle.getTab_type());
        }
        if (!Intrinsics.e(tabStyle.getTab_bg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, tabStyle.getTab_bg_color());
        }
        if (tabStyle.getProgress_bar_config() != null) {
            StackedWidget.TabStyle.ProgressBarConfig.ADAPTER.encodeWithTag(protoWriter, 3, tabStyle.getProgress_bar_config());
        }
        if (tabStyle.getAuto_scroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(protoWriter, 4, tabStyle.getAuto_scroll_config());
        }
        if (tabStyle.getSelection_indicator() != null) {
            StackedWidget.TabStyle.SelectionIndicator.ADAPTER.encodeWithTag(protoWriter, 5, tabStyle.getSelection_indicator());
        }
        if (tabStyle.getTab_item_image_size() != null) {
            Container.ContainerSize.ADAPTER.encodeWithTag(protoWriter, 6, tabStyle.getTab_item_image_size());
        }
        protoWriter.writeBytes(tabStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidget.TabStyle tabStyle = (StackedWidget.TabStyle) obj;
        int iE = tabStyle.unknownFields().e();
        if (!Intrinsics.e(tabStyle.getTab_type(), StackedWidget.TabType.TAB_TYPE_INVALID.INSTANCE)) {
            iE += StackedWidget.TabType.ADAPTER.encodedSizeWithTag(1, tabStyle.getTab_type());
        }
        if (!Intrinsics.e(tabStyle.getTab_bg_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, tabStyle.getTab_bg_color());
        }
        if (tabStyle.getProgress_bar_config() != null) {
            iE += StackedWidget.TabStyle.ProgressBarConfig.ADAPTER.encodedSizeWithTag(3, tabStyle.getProgress_bar_config());
        }
        if (tabStyle.getAuto_scroll_config() != null) {
            iE += Layout.AutoScrollConfig.ADAPTER.encodedSizeWithTag(4, tabStyle.getAuto_scroll_config());
        }
        if (tabStyle.getSelection_indicator() != null) {
            iE += StackedWidget.TabStyle.SelectionIndicator.ADAPTER.encodedSizeWithTag(5, tabStyle.getSelection_indicator());
        }
        return tabStyle.getTab_item_image_size() != null ? Container.ContainerSize.ADAPTER.encodedSizeWithTag(6, tabStyle.getTab_item_image_size()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedWidget.TabStyle tabStyle = (StackedWidget.TabStyle) obj;
        StackedWidget.TabStyle.ProgressBarConfig progress_bar_config = tabStyle.getProgress_bar_config();
        StackedWidget.TabStyle.ProgressBarConfig progressBarConfigRedact = progress_bar_config != null ? StackedWidget.TabStyle.ProgressBarConfig.ADAPTER.redact(progress_bar_config) : null;
        Layout.AutoScrollConfig auto_scroll_config = tabStyle.getAuto_scroll_config();
        Layout.AutoScrollConfig autoScrollConfigRedact = auto_scroll_config != null ? Layout.AutoScrollConfig.ADAPTER.redact(auto_scroll_config) : null;
        StackedWidget.TabStyle.SelectionIndicator selection_indicator = tabStyle.getSelection_indicator();
        StackedWidget.TabStyle.SelectionIndicator selectionIndicatorRedact = selection_indicator != null ? StackedWidget.TabStyle.SelectionIndicator.ADAPTER.redact(selection_indicator) : null;
        Container.ContainerSize tab_item_image_size = tabStyle.getTab_item_image_size();
        return StackedWidget.TabStyle.a(tabStyle, progressBarConfigRedact, autoScrollConfigRedact, selectionIndicatorRedact, tab_item_image_size != null ? Container.ContainerSize.ADAPTER.redact(tab_item_image_size) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidget.TabStyle tabStyle = (StackedWidget.TabStyle) obj;
        reverseProtoWriter.writeBytes(tabStyle.unknownFields());
        if (tabStyle.getTab_item_image_size() != null) {
            Container.ContainerSize.ADAPTER.encodeWithTag(reverseProtoWriter, 6, tabStyle.getTab_item_image_size());
        }
        if (tabStyle.getSelection_indicator() != null) {
            StackedWidget.TabStyle.SelectionIndicator.ADAPTER.encodeWithTag(reverseProtoWriter, 5, tabStyle.getSelection_indicator());
        }
        if (tabStyle.getAuto_scroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 4, tabStyle.getAuto_scroll_config());
        }
        if (tabStyle.getProgress_bar_config() != null) {
            StackedWidget.TabStyle.ProgressBarConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 3, tabStyle.getProgress_bar_config());
        }
        if (!Intrinsics.e(tabStyle.getTab_bg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, tabStyle.getTab_bg_color());
        }
        if (Intrinsics.e(tabStyle.getTab_type(), StackedWidget.TabType.TAB_TYPE_INVALID.INSTANCE)) {
            return;
        }
        StackedWidget.TabType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, tabStyle.getTab_type());
    }
}
