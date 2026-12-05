package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ug extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Badge badgeDecode = null;
        Analytics analyticsDecode = null;
        StylizedText stylizedTextDecode = null;
        String strDecode = "";
        boolean zBooleanValue = false;
        StylizedText stylizedTextDecode2 = null;
        StylizedText stylizedTextDecode3 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OrderItemRow(badgeDecode, stylizedTextDecode2, stylizedTextDecode3, strDecode, zBooleanValue, analyticsDecode, stylizedTextDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    badgeDecode = Badge.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    stylizedTextDecode2 = StylizedText.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    stylizedTextDecode3 = StylizedText.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    stylizedTextDecode = StylizedText.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OrderItemRow orderItemRow = (OrderItemRow) obj;
        if (orderItemRow.getLeading_badge() != null) {
            Badge.ADAPTER.encodeWithTag(protoWriter, 1, orderItemRow.getLeading_badge());
        }
        if (orderItemRow.getLabel() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 2, orderItemRow.getLabel());
        }
        if (orderItemRow.getTrailing_text() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 3, orderItemRow.getTrailing_text());
        }
        if (!Intrinsics.e(orderItemRow.getTrailing_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, orderItemRow.getTrailing_icon_id());
        }
        if (orderItemRow.getShow_divider()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(orderItemRow.getShow_divider()));
        }
        if (orderItemRow.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, orderItemRow.getAnalytics());
        }
        if (orderItemRow.getSubtitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 7, orderItemRow.getSubtitle());
        }
        protoWriter.writeBytes(orderItemRow.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OrderItemRow orderItemRow = (OrderItemRow) obj;
        int iE = orderItemRow.unknownFields().e();
        if (orderItemRow.getLeading_badge() != null) {
            iE += Badge.ADAPTER.encodedSizeWithTag(1, orderItemRow.getLeading_badge());
        }
        if (orderItemRow.getLabel() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(2, orderItemRow.getLabel());
        }
        if (orderItemRow.getTrailing_text() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(3, orderItemRow.getTrailing_text());
        }
        if (!Intrinsics.e(orderItemRow.getTrailing_icon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, orderItemRow.getTrailing_icon_id());
        }
        if (orderItemRow.getShow_divider()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(orderItemRow.getShow_divider()));
        }
        if (orderItemRow.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(6, orderItemRow.getAnalytics());
        }
        return orderItemRow.getSubtitle() != null ? StylizedText.ADAPTER.encodedSizeWithTag(7, orderItemRow.getSubtitle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OrderItemRow orderItemRow = (OrderItemRow) obj;
        Badge leading_badge = orderItemRow.getLeading_badge();
        Badge badgeRedact = leading_badge != null ? Badge.ADAPTER.redact(leading_badge) : null;
        StylizedText label = orderItemRow.getLabel();
        StylizedText stylizedTextRedact = label != null ? StylizedText.ADAPTER.redact(label) : null;
        StylizedText trailing_text = orderItemRow.getTrailing_text();
        StylizedText stylizedTextRedact2 = trailing_text != null ? StylizedText.ADAPTER.redact(trailing_text) : null;
        Analytics analytics = orderItemRow.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        StylizedText subtitle = orderItemRow.getSubtitle();
        return OrderItemRow.a(orderItemRow, badgeRedact, stylizedTextRedact, stylizedTextRedact2, analyticsRedact, subtitle != null ? StylizedText.ADAPTER.redact(subtitle) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OrderItemRow orderItemRow = (OrderItemRow) obj;
        reverseProtoWriter.writeBytes(orderItemRow.unknownFields());
        if (orderItemRow.getSubtitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 7, orderItemRow.getSubtitle());
        }
        if (orderItemRow.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, orderItemRow.getAnalytics());
        }
        if (orderItemRow.getShow_divider()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(orderItemRow.getShow_divider()));
        }
        if (!Intrinsics.e(orderItemRow.getTrailing_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, orderItemRow.getTrailing_icon_id());
        }
        if (orderItemRow.getTrailing_text() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 3, orderItemRow.getTrailing_text());
        }
        if (orderItemRow.getLabel() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 2, orderItemRow.getLabel());
        }
        if (orderItemRow.getLeading_badge() != null) {
            Badge.ADAPTER.encodeWithTag(reverseProtoWriter, 1, orderItemRow.getLeading_badge());
        }
    }
}
