package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        StylizedText stylizedTextDecode = null;
        Analytics analyticsDecode = null;
        boolean zBooleanValue = false;
        StylizedText stylizedTextDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CalloutItemGroup(stylizedTextDecode, stylizedTextDecode2, arrayList, zBooleanValue, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                stylizedTextDecode = StylizedText.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                stylizedTextDecode2 = StylizedText.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                arrayList.add(OrderItemRow.ADAPTER.decode(protoReader));
            } else if (iNextTag == 4) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CalloutItemGroup calloutItemGroup = (CalloutItemGroup) obj;
        if (calloutItemGroup.getTitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 1, calloutItemGroup.getTitle());
        }
        if (calloutItemGroup.getSubtitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 2, calloutItemGroup.getSubtitle());
        }
        OrderItemRow.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, calloutItemGroup.getItems());
        if (calloutItemGroup.getShow_divider()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(calloutItemGroup.getShow_divider()));
        }
        if (calloutItemGroup.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, calloutItemGroup.getAnalytics());
        }
        protoWriter.writeBytes(calloutItemGroup.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CalloutItemGroup calloutItemGroup = (CalloutItemGroup) obj;
        int iE = calloutItemGroup.unknownFields().e();
        if (calloutItemGroup.getTitle() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(1, calloutItemGroup.getTitle());
        }
        if (calloutItemGroup.getSubtitle() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(2, calloutItemGroup.getSubtitle());
        }
        int iEncodedSizeWithTag = OrderItemRow.ADAPTER.asRepeated().encodedSizeWithTag(3, calloutItemGroup.getItems()) + iE;
        if (calloutItemGroup.getShow_divider()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(calloutItemGroup.getShow_divider()));
        }
        return calloutItemGroup.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(5, calloutItemGroup.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CalloutItemGroup calloutItemGroup = (CalloutItemGroup) obj;
        StylizedText title = calloutItemGroup.getTitle();
        StylizedText stylizedTextRedact = title != null ? StylizedText.ADAPTER.redact(title) : null;
        StylizedText subtitle = calloutItemGroup.getSubtitle();
        StylizedText stylizedTextRedact2 = subtitle != null ? StylizedText.ADAPTER.redact(subtitle) : null;
        List listM256redactElements = Internal.m256redactElements(calloutItemGroup.getItems(), OrderItemRow.ADAPTER);
        Analytics analytics = calloutItemGroup.getAnalytics();
        return CalloutItemGroup.a(calloutItemGroup, stylizedTextRedact, stylizedTextRedact2, listM256redactElements, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CalloutItemGroup calloutItemGroup = (CalloutItemGroup) obj;
        reverseProtoWriter.writeBytes(calloutItemGroup.unknownFields());
        if (calloutItemGroup.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, calloutItemGroup.getAnalytics());
        }
        if (calloutItemGroup.getShow_divider()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(calloutItemGroup.getShow_divider()));
        }
        OrderItemRow.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, calloutItemGroup.getItems());
        if (calloutItemGroup.getSubtitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 2, calloutItemGroup.getSubtitle());
        }
        if (calloutItemGroup.getTitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 1, calloutItemGroup.getTitle());
        }
    }
}
