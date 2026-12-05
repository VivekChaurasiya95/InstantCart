package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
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
public final class d4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Layout layoutDecode = null;
        ContainerWithElements.ColumnsConfig columnsConfigDecode = null;
        GestureConfig gestureConfigDecode = null;
        Analytics analyticsDecode = null;
        ScrollAnchor scrollAnchorDecode = null;
        String strDecode = "";
        Container.Background backgroundDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ContainerWithElements(arrayList, layoutDecode, backgroundDecode, columnsConfigDecode, gestureConfigDecode, analyticsDecode, strDecode, scrollAnchorDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    arrayList.add(AnyMessage.ADAPTER.decode(protoReader));
                    break;
                case 2:
                    layoutDecode = Layout.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    backgroundDecode = Container.Background.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    columnsConfigDecode = ContainerWithElements.ColumnsConfig.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    gestureConfigDecode = GestureConfig.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    scrollAnchorDecode = ScrollAnchor.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ContainerWithElements containerWithElements = (ContainerWithElements) obj;
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, containerWithElements.getElements());
        if (containerWithElements.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(protoWriter, 2, containerWithElements.getLayout());
        }
        if (containerWithElements.getOverlay() != null) {
            Container.Background.ADAPTER.encodeWithTag(protoWriter, 3, containerWithElements.getOverlay());
        }
        if (containerWithElements.getColumns_config() != null) {
            ContainerWithElements.ColumnsConfig.ADAPTER.encodeWithTag(protoWriter, 4, containerWithElements.getColumns_config());
        }
        if (containerWithElements.getGesture_config() != null) {
            GestureConfig.ADAPTER.encodeWithTag(protoWriter, 5, containerWithElements.getGesture_config());
        }
        if (containerWithElements.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, containerWithElements.getAnalytics());
        }
        if (!Intrinsics.e(containerWithElements.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, containerWithElements.getWidget_id());
        }
        if (containerWithElements.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(protoWriter, 8, containerWithElements.getScroll_anchor());
        }
        protoWriter.writeBytes(containerWithElements.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ContainerWithElements containerWithElements = (ContainerWithElements) obj;
        int iEncodedSizeWithTag = AnyMessage.ADAPTER.asRepeated().encodedSizeWithTag(1, containerWithElements.getElements()) + containerWithElements.unknownFields().e();
        if (containerWithElements.getLayout() != null) {
            iEncodedSizeWithTag += Layout.ADAPTER.encodedSizeWithTag(2, containerWithElements.getLayout());
        }
        if (containerWithElements.getOverlay() != null) {
            iEncodedSizeWithTag += Container.Background.ADAPTER.encodedSizeWithTag(3, containerWithElements.getOverlay());
        }
        if (containerWithElements.getColumns_config() != null) {
            iEncodedSizeWithTag += ContainerWithElements.ColumnsConfig.ADAPTER.encodedSizeWithTag(4, containerWithElements.getColumns_config());
        }
        if (containerWithElements.getGesture_config() != null) {
            iEncodedSizeWithTag += GestureConfig.ADAPTER.encodedSizeWithTag(5, containerWithElements.getGesture_config());
        }
        if (containerWithElements.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(6, containerWithElements.getAnalytics());
        }
        if (!Intrinsics.e(containerWithElements.getWidget_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, containerWithElements.getWidget_id());
        }
        return containerWithElements.getScroll_anchor() != null ? ScrollAnchor.ADAPTER.encodedSizeWithTag(8, containerWithElements.getScroll_anchor()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ContainerWithElements containerWithElements = (ContainerWithElements) obj;
        List listM256redactElements = Internal.m256redactElements(containerWithElements.getElements(), AnyMessage.ADAPTER);
        Layout layout = containerWithElements.getLayout();
        Layout layoutRedact = layout != null ? Layout.ADAPTER.redact(layout) : null;
        Container.Background overlay = containerWithElements.getOverlay();
        Container.Background backgroundRedact = overlay != null ? Container.Background.ADAPTER.redact(overlay) : null;
        ContainerWithElements.ColumnsConfig columns_config = containerWithElements.getColumns_config();
        ContainerWithElements.ColumnsConfig columnsConfigRedact = columns_config != null ? ContainerWithElements.ColumnsConfig.ADAPTER.redact(columns_config) : null;
        GestureConfig gesture_config = containerWithElements.getGesture_config();
        GestureConfig gestureConfigRedact = gesture_config != null ? GestureConfig.ADAPTER.redact(gesture_config) : null;
        Analytics analytics = containerWithElements.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        ScrollAnchor scroll_anchor = containerWithElements.getScroll_anchor();
        return ContainerWithElements.a(containerWithElements, listM256redactElements, layoutRedact, backgroundRedact, columnsConfigRedact, gestureConfigRedact, analyticsRedact, scroll_anchor != null ? ScrollAnchor.ADAPTER.redact(scroll_anchor) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ContainerWithElements containerWithElements = (ContainerWithElements) obj;
        reverseProtoWriter.writeBytes(containerWithElements.unknownFields());
        if (containerWithElements.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(reverseProtoWriter, 8, containerWithElements.getScroll_anchor());
        }
        if (!Intrinsics.e(containerWithElements.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, containerWithElements.getWidget_id());
        }
        if (containerWithElements.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, containerWithElements.getAnalytics());
        }
        if (containerWithElements.getGesture_config() != null) {
            GestureConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 5, containerWithElements.getGesture_config());
        }
        if (containerWithElements.getColumns_config() != null) {
            ContainerWithElements.ColumnsConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 4, containerWithElements.getColumns_config());
        }
        if (containerWithElements.getOverlay() != null) {
            Container.Background.ADAPTER.encodeWithTag(reverseProtoWriter, 3, containerWithElements.getOverlay());
        }
        if (containerWithElements.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(reverseProtoWriter, 2, containerWithElements.getLayout());
        }
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, containerWithElements.getElements());
    }
}
