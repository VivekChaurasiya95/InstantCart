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
public final class vg extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        OrderItemsCalloutWidget.Placement placementDecode = OrderItemsCalloutWidget.Placement.PLACEMENT_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        OrderItemsHeader orderItemsHeaderDecode = null;
        OrderItemsSummary orderItemsSummaryDecode = null;
        OrderItemsFooter orderItemsFooterDecode = null;
        Padding paddingDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            String str = strDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new OrderItemsCalloutWidget(str, orderItemsHeaderDecode, arrayList, orderItemsSummaryDecode, orderItemsFooterDecode, paddingDecode, analyticsDecode, placementDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        break;
                    case 2:
                        orderItemsHeaderDecode = OrderItemsHeader.ADAPTER.decode(protoReader);
                        break;
                    case 3:
                        arrayList.add(CalloutItemGroup.ADAPTER.decode(protoReader));
                        break;
                    case 4:
                        orderItemsSummaryDecode = OrderItemsSummary.ADAPTER.decode(protoReader);
                        break;
                    case 5:
                        orderItemsFooterDecode = OrderItemsFooter.ADAPTER.decode(protoReader);
                        break;
                    case 6:
                        paddingDecode = Padding.ADAPTER.decode(protoReader);
                        break;
                    case 7:
                        analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                        break;
                    case 8:
                        try {
                            placementDecode = OrderItemsCalloutWidget.Placement.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    default:
                        protoReader.readUnknownField(iNextTag);
                        break;
                }
            }
            strDecode = ProtoAdapter.STRING.decode(protoReader);
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OrderItemsCalloutWidget orderItemsCalloutWidget = (OrderItemsCalloutWidget) obj;
        if (!Intrinsics.e(orderItemsCalloutWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, orderItemsCalloutWidget.getWidget_id());
        }
        if (orderItemsCalloutWidget.getHeader_() != null) {
            OrderItemsHeader.ADAPTER.encodeWithTag(protoWriter, 2, orderItemsCalloutWidget.getHeader_());
        }
        CalloutItemGroup.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, orderItemsCalloutWidget.getItem_groups());
        if (orderItemsCalloutWidget.getSummary() != null) {
            OrderItemsSummary.ADAPTER.encodeWithTag(protoWriter, 4, orderItemsCalloutWidget.getSummary());
        }
        if (orderItemsCalloutWidget.getFooter() != null) {
            OrderItemsFooter.ADAPTER.encodeWithTag(protoWriter, 5, orderItemsCalloutWidget.getFooter());
        }
        if (orderItemsCalloutWidget.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 6, orderItemsCalloutWidget.getWidget_padding());
        }
        if (orderItemsCalloutWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 7, orderItemsCalloutWidget.getAnalytics());
        }
        if (!Intrinsics.e(orderItemsCalloutWidget.getPlacement(), OrderItemsCalloutWidget.Placement.PLACEMENT_INVALID.INSTANCE)) {
            OrderItemsCalloutWidget.Placement.ADAPTER.encodeWithTag(protoWriter, 8, orderItemsCalloutWidget.getPlacement());
        }
        protoWriter.writeBytes(orderItemsCalloutWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OrderItemsCalloutWidget orderItemsCalloutWidget = (OrderItemsCalloutWidget) obj;
        int iE = orderItemsCalloutWidget.unknownFields().e();
        if (!Intrinsics.e(orderItemsCalloutWidget.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, orderItemsCalloutWidget.getWidget_id());
        }
        if (orderItemsCalloutWidget.getHeader_() != null) {
            iE += OrderItemsHeader.ADAPTER.encodedSizeWithTag(2, orderItemsCalloutWidget.getHeader_());
        }
        int iEncodedSizeWithTag = CalloutItemGroup.ADAPTER.asRepeated().encodedSizeWithTag(3, orderItemsCalloutWidget.getItem_groups()) + iE;
        if (orderItemsCalloutWidget.getSummary() != null) {
            iEncodedSizeWithTag += OrderItemsSummary.ADAPTER.encodedSizeWithTag(4, orderItemsCalloutWidget.getSummary());
        }
        if (orderItemsCalloutWidget.getFooter() != null) {
            iEncodedSizeWithTag += OrderItemsFooter.ADAPTER.encodedSizeWithTag(5, orderItemsCalloutWidget.getFooter());
        }
        if (orderItemsCalloutWidget.getWidget_padding() != null) {
            iEncodedSizeWithTag += Padding.ADAPTER.encodedSizeWithTag(6, orderItemsCalloutWidget.getWidget_padding());
        }
        if (orderItemsCalloutWidget.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(7, orderItemsCalloutWidget.getAnalytics());
        }
        return !Intrinsics.e(orderItemsCalloutWidget.getPlacement(), OrderItemsCalloutWidget.Placement.PLACEMENT_INVALID.INSTANCE) ? OrderItemsCalloutWidget.Placement.ADAPTER.encodedSizeWithTag(8, orderItemsCalloutWidget.getPlacement()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OrderItemsCalloutWidget orderItemsCalloutWidget = (OrderItemsCalloutWidget) obj;
        OrderItemsHeader header_ = orderItemsCalloutWidget.getHeader_();
        OrderItemsHeader orderItemsHeaderRedact = header_ != null ? OrderItemsHeader.ADAPTER.redact(header_) : null;
        List listM256redactElements = Internal.m256redactElements(orderItemsCalloutWidget.getItem_groups(), CalloutItemGroup.ADAPTER);
        OrderItemsSummary summary = orderItemsCalloutWidget.getSummary();
        OrderItemsSummary orderItemsSummaryRedact = summary != null ? OrderItemsSummary.ADAPTER.redact(summary) : null;
        OrderItemsFooter footer = orderItemsCalloutWidget.getFooter();
        OrderItemsFooter orderItemsFooterRedact = footer != null ? OrderItemsFooter.ADAPTER.redact(footer) : null;
        Padding widget_padding = orderItemsCalloutWidget.getWidget_padding();
        Padding paddingRedact = widget_padding != null ? Padding.ADAPTER.redact(widget_padding) : null;
        Analytics analytics = orderItemsCalloutWidget.getAnalytics();
        return OrderItemsCalloutWidget.a(orderItemsCalloutWidget, orderItemsHeaderRedact, listM256redactElements, orderItemsSummaryRedact, orderItemsFooterRedact, paddingRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OrderItemsCalloutWidget orderItemsCalloutWidget = (OrderItemsCalloutWidget) obj;
        reverseProtoWriter.writeBytes(orderItemsCalloutWidget.unknownFields());
        if (!Intrinsics.e(orderItemsCalloutWidget.getPlacement(), OrderItemsCalloutWidget.Placement.PLACEMENT_INVALID.INSTANCE)) {
            OrderItemsCalloutWidget.Placement.ADAPTER.encodeWithTag(reverseProtoWriter, 8, orderItemsCalloutWidget.getPlacement());
        }
        if (orderItemsCalloutWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 7, orderItemsCalloutWidget.getAnalytics());
        }
        if (orderItemsCalloutWidget.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 6, orderItemsCalloutWidget.getWidget_padding());
        }
        if (orderItemsCalloutWidget.getFooter() != null) {
            OrderItemsFooter.ADAPTER.encodeWithTag(reverseProtoWriter, 5, orderItemsCalloutWidget.getFooter());
        }
        if (orderItemsCalloutWidget.getSummary() != null) {
            OrderItemsSummary.ADAPTER.encodeWithTag(reverseProtoWriter, 4, orderItemsCalloutWidget.getSummary());
        }
        CalloutItemGroup.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, orderItemsCalloutWidget.getItem_groups());
        if (orderItemsCalloutWidget.getHeader_() != null) {
            OrderItemsHeader.ADAPTER.encodeWithTag(reverseProtoWriter, 2, orderItemsCalloutWidget.getHeader_());
        }
        if (Intrinsics.e(orderItemsCalloutWidget.getWidget_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, orderItemsCalloutWidget.getWidget_id());
    }
}
