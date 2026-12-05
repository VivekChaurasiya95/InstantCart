package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Layout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        CreativeAsset creativeAssetDecode = null;
        Analytics analyticsDecode = null;
        com.swiggy.gandalf.widgets.v2.Header headerDecode = null;
        Layout layoutDecode = null;
        TabConfig tabConfigDecode = null;
        boolean zBooleanValue = false;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedDiscoveryWidget(strDecode, strDecode2, zBooleanValue, creativeAssetDecode, arrayList, analyticsDecode, headerDecode, layoutDecode, tabConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 4:
                    creativeAssetDecode = CreativeAsset.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    arrayList.add(StackedDiscoveryEntity.ADAPTER.decode(protoReader));
                    break;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    headerDecode = com.swiggy.gandalf.widgets.v2.Header.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    layoutDecode = Layout.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    tabConfigDecode = TabConfig.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedDiscoveryWidget stackedDiscoveryWidget = (StackedDiscoveryWidget) obj;
        if (!Intrinsics.e(stackedDiscoveryWidget.getTheme_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, stackedDiscoveryWidget.getTheme_id());
        }
        if (!Intrinsics.e(stackedDiscoveryWidget.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, stackedDiscoveryWidget.getTitle());
        }
        if (stackedDiscoveryWidget.getIs_minimized_initially()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(stackedDiscoveryWidget.getIs_minimized_initially()));
        }
        if (stackedDiscoveryWidget.getBackground_asset() != null) {
            CreativeAsset.ADAPTER.encodeWithTag(protoWriter, 4, stackedDiscoveryWidget.getBackground_asset());
        }
        StackedDiscoveryEntity.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, stackedDiscoveryWidget.getEntities());
        if (stackedDiscoveryWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, stackedDiscoveryWidget.getAnalytics());
        }
        if (stackedDiscoveryWidget.getHeader_() != null) {
            com.swiggy.gandalf.widgets.v2.Header.ADAPTER.encodeWithTag(protoWriter, 7, stackedDiscoveryWidget.getHeader_());
        }
        if (stackedDiscoveryWidget.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(protoWriter, 8, stackedDiscoveryWidget.getLayout());
        }
        if (stackedDiscoveryWidget.getTab_config() != null) {
            TabConfig.ADAPTER.encodeWithTag(protoWriter, 9, stackedDiscoveryWidget.getTab_config());
        }
        protoWriter.writeBytes(stackedDiscoveryWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedDiscoveryWidget stackedDiscoveryWidget = (StackedDiscoveryWidget) obj;
        int iE = stackedDiscoveryWidget.unknownFields().e();
        if (!Intrinsics.e(stackedDiscoveryWidget.getTheme_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, stackedDiscoveryWidget.getTheme_id());
        }
        if (!Intrinsics.e(stackedDiscoveryWidget.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, stackedDiscoveryWidget.getTitle());
        }
        if (stackedDiscoveryWidget.getIs_minimized_initially()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(stackedDiscoveryWidget.getIs_minimized_initially()));
        }
        if (stackedDiscoveryWidget.getBackground_asset() != null) {
            iE += CreativeAsset.ADAPTER.encodedSizeWithTag(4, stackedDiscoveryWidget.getBackground_asset());
        }
        int iEncodedSizeWithTag = StackedDiscoveryEntity.ADAPTER.asRepeated().encodedSizeWithTag(5, stackedDiscoveryWidget.getEntities()) + iE;
        if (stackedDiscoveryWidget.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(6, stackedDiscoveryWidget.getAnalytics());
        }
        if (stackedDiscoveryWidget.getHeader_() != null) {
            iEncodedSizeWithTag += com.swiggy.gandalf.widgets.v2.Header.ADAPTER.encodedSizeWithTag(7, stackedDiscoveryWidget.getHeader_());
        }
        if (stackedDiscoveryWidget.getLayout() != null) {
            iEncodedSizeWithTag += Layout.ADAPTER.encodedSizeWithTag(8, stackedDiscoveryWidget.getLayout());
        }
        return stackedDiscoveryWidget.getTab_config() != null ? TabConfig.ADAPTER.encodedSizeWithTag(9, stackedDiscoveryWidget.getTab_config()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedDiscoveryWidget stackedDiscoveryWidget = (StackedDiscoveryWidget) obj;
        CreativeAsset background_asset = stackedDiscoveryWidget.getBackground_asset();
        CreativeAsset creativeAssetRedact = background_asset != null ? CreativeAsset.ADAPTER.redact(background_asset) : null;
        List listM256redactElements = Internal.m256redactElements(stackedDiscoveryWidget.getEntities(), StackedDiscoveryEntity.ADAPTER);
        Analytics analytics = stackedDiscoveryWidget.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        com.swiggy.gandalf.widgets.v2.Header header_ = stackedDiscoveryWidget.getHeader_();
        com.swiggy.gandalf.widgets.v2.Header headerRedact = header_ != null ? com.swiggy.gandalf.widgets.v2.Header.ADAPTER.redact(header_) : null;
        Layout layout = stackedDiscoveryWidget.getLayout();
        Layout layoutRedact = layout != null ? Layout.ADAPTER.redact(layout) : null;
        TabConfig tab_config = stackedDiscoveryWidget.getTab_config();
        return StackedDiscoveryWidget.a(stackedDiscoveryWidget, creativeAssetRedact, listM256redactElements, analyticsRedact, headerRedact, layoutRedact, tab_config != null ? TabConfig.ADAPTER.redact(tab_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedDiscoveryWidget stackedDiscoveryWidget = (StackedDiscoveryWidget) obj;
        reverseProtoWriter.writeBytes(stackedDiscoveryWidget.unknownFields());
        if (stackedDiscoveryWidget.getTab_config() != null) {
            TabConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 9, stackedDiscoveryWidget.getTab_config());
        }
        if (stackedDiscoveryWidget.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(reverseProtoWriter, 8, stackedDiscoveryWidget.getLayout());
        }
        if (stackedDiscoveryWidget.getHeader_() != null) {
            com.swiggy.gandalf.widgets.v2.Header.ADAPTER.encodeWithTag(reverseProtoWriter, 7, stackedDiscoveryWidget.getHeader_());
        }
        if (stackedDiscoveryWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, stackedDiscoveryWidget.getAnalytics());
        }
        StackedDiscoveryEntity.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, stackedDiscoveryWidget.getEntities());
        if (stackedDiscoveryWidget.getBackground_asset() != null) {
            CreativeAsset.ADAPTER.encodeWithTag(reverseProtoWriter, 4, stackedDiscoveryWidget.getBackground_asset());
        }
        if (stackedDiscoveryWidget.getIs_minimized_initially()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(stackedDiscoveryWidget.getIs_minimized_initially()));
        }
        if (!Intrinsics.e(stackedDiscoveryWidget.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, stackedDiscoveryWidget.getTitle());
        }
        if (Intrinsics.e(stackedDiscoveryWidget.getTheme_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, stackedDiscoveryWidget.getTheme_id());
    }
}
