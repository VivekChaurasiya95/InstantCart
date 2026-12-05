package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.DynamicWidget;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ce extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        DynamicWidget dynamicWidgetDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new WidgetBadgeElement(strDecode, dynamicWidgetDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                dynamicWidgetDecode = DynamicWidget.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        WidgetBadgeElement widgetBadgeElement = (WidgetBadgeElement) obj;
        if (!Intrinsics.e(widgetBadgeElement.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, widgetBadgeElement.getId());
        }
        if (widgetBadgeElement.getBadge() != null) {
            DynamicWidget.ADAPTER.encodeWithTag(protoWriter, 2, widgetBadgeElement.getBadge());
        }
        if (widgetBadgeElement.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 3, widgetBadgeElement.getAnalytics());
        }
        protoWriter.writeBytes(widgetBadgeElement.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        WidgetBadgeElement widgetBadgeElement = (WidgetBadgeElement) obj;
        int iE = widgetBadgeElement.unknownFields().e();
        if (!Intrinsics.e(widgetBadgeElement.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, widgetBadgeElement.getId());
        }
        if (widgetBadgeElement.getBadge() != null) {
            iE += DynamicWidget.ADAPTER.encodedSizeWithTag(2, widgetBadgeElement.getBadge());
        }
        return widgetBadgeElement.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(3, widgetBadgeElement.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        WidgetBadgeElement widgetBadgeElement = (WidgetBadgeElement) obj;
        DynamicWidget badge = widgetBadgeElement.getBadge();
        DynamicWidget dynamicWidgetRedact = badge != null ? DynamicWidget.ADAPTER.redact(badge) : null;
        Analytics analytics = widgetBadgeElement.getAnalytics();
        return WidgetBadgeElement.a(widgetBadgeElement, dynamicWidgetRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        WidgetBadgeElement widgetBadgeElement = (WidgetBadgeElement) obj;
        reverseProtoWriter.writeBytes(widgetBadgeElement.unknownFields());
        if (widgetBadgeElement.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 3, widgetBadgeElement.getAnalytics());
        }
        if (widgetBadgeElement.getBadge() != null) {
            DynamicWidget.ADAPTER.encodeWithTag(reverseProtoWriter, 2, widgetBadgeElement.getBadge());
        }
        if (Intrinsics.e(widgetBadgeElement.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, widgetBadgeElement.getId());
    }
}
