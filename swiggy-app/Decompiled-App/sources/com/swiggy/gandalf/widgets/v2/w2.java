package com.swiggy.gandalf.widgets.v2;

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
public final class w2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        HeaderSection headerSectionDecode = null;
        Padding paddingDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CalloutWidget(strDecode, headerSectionDecode, arrayList, paddingDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                headerSectionDecode = HeaderSection.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                arrayList.add(CalloutWidgetItem.ADAPTER.decode(protoReader));
            } else if (iNextTag == 4) {
                paddingDecode = Padding.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CalloutWidget calloutWidget = (CalloutWidget) obj;
        if (!Intrinsics.e(calloutWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, calloutWidget.getWidget_id());
        }
        if (calloutWidget.getHeader_section() != null) {
            HeaderSection.ADAPTER.encodeWithTag(protoWriter, 2, calloutWidget.getHeader_section());
        }
        CalloutWidgetItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, calloutWidget.getCallout_widget_item());
        if (calloutWidget.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 4, calloutWidget.getWidget_padding());
        }
        if (calloutWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, calloutWidget.getAnalytics());
        }
        protoWriter.writeBytes(calloutWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CalloutWidget calloutWidget = (CalloutWidget) obj;
        int iE = calloutWidget.unknownFields().e();
        if (!Intrinsics.e(calloutWidget.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, calloutWidget.getWidget_id());
        }
        if (calloutWidget.getHeader_section() != null) {
            iE += HeaderSection.ADAPTER.encodedSizeWithTag(2, calloutWidget.getHeader_section());
        }
        int iEncodedSizeWithTag = CalloutWidgetItem.ADAPTER.asRepeated().encodedSizeWithTag(3, calloutWidget.getCallout_widget_item()) + iE;
        if (calloutWidget.getWidget_padding() != null) {
            iEncodedSizeWithTag += Padding.ADAPTER.encodedSizeWithTag(4, calloutWidget.getWidget_padding());
        }
        return calloutWidget.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(5, calloutWidget.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CalloutWidget calloutWidget = (CalloutWidget) obj;
        HeaderSection header_section = calloutWidget.getHeader_section();
        HeaderSection headerSectionRedact = header_section != null ? HeaderSection.ADAPTER.redact(header_section) : null;
        List listM256redactElements = Internal.m256redactElements(calloutWidget.getCallout_widget_item(), CalloutWidgetItem.ADAPTER);
        Padding widget_padding = calloutWidget.getWidget_padding();
        Padding paddingRedact = widget_padding != null ? Padding.ADAPTER.redact(widget_padding) : null;
        Analytics analytics = calloutWidget.getAnalytics();
        return CalloutWidget.a(calloutWidget, headerSectionRedact, listM256redactElements, paddingRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CalloutWidget calloutWidget = (CalloutWidget) obj;
        reverseProtoWriter.writeBytes(calloutWidget.unknownFields());
        if (calloutWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, calloutWidget.getAnalytics());
        }
        if (calloutWidget.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 4, calloutWidget.getWidget_padding());
        }
        CalloutWidgetItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, calloutWidget.getCallout_widget_item());
        if (calloutWidget.getHeader_section() != null) {
            HeaderSection.ADAPTER.encodeWithTag(reverseProtoWriter, 2, calloutWidget.getHeader_section());
        }
        if (Intrinsics.e(calloutWidget.getWidget_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, calloutWidget.getWidget_id());
    }
}
