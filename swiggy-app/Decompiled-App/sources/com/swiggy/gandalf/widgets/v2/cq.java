package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class cq extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x002c. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        String strDecode;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String str = "";
        String strDecode2 = str;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        LinearGradient linearGradientDecode = null;
        TrackToolbarWidget.HamburgerMenu hamburgerMenuDecode = null;
        TrackToolbarWidget.TopStrip topStripDecode = null;
        TrackToolbarWidget.ToolTip toolTipDecode = null;
        TrackToolbarWidget.OrdersDetail ordersDetailDecode = null;
        boolean zBooleanValue = false;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str2 = strDecode5;
            if (iNextTag == -1) {
                return new TrackToolbarWidget(str, linearGradientDecode, str2, strDecode6, zBooleanValue, strDecode2, arrayList, hamburgerMenuDecode, topStripDecode, strDecode3, toolTipDecode, ordersDetailDecode, arrayList2, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode5 = str2;
                    break;
                case 2:
                    linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 3:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    break;
                case 4:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 5:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 7:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    strDecode = str;
                    strDecode5 = str2;
                    break;
                case 8:
                    hamburgerMenuDecode = TrackToolbarWidget.HamburgerMenu.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 9:
                    topStripDecode = TrackToolbarWidget.TopStrip.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 10:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 11:
                    toolTipDecode = TrackToolbarWidget.ToolTip.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 12:
                    ordersDetailDecode = TrackToolbarWidget.OrdersDetail.ADAPTER.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                case 13:
                    arrayList2.add(TrackToolbarWidget.Order.ADAPTER.decode(protoReader));
                    strDecode = str;
                    strDecode5 = str2;
                    break;
                case 14:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode5 = str2;
                    strDecode = str;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode = str;
                    strDecode5 = str2;
                    break;
            }
            str = strDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TrackToolbarWidget trackToolbarWidget = (TrackToolbarWidget) obj;
        if (!Intrinsics.e(trackToolbarWidget.getStatus_bar_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, trackToolbarWidget.getStatus_bar_color());
        }
        if (trackToolbarWidget.getToolbar_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 2, trackToolbarWidget.getToolbar_gradient());
        }
        if (!Intrinsics.e(trackToolbarWidget.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, trackToolbarWidget.getTitle());
        }
        if (!Intrinsics.e(trackToolbarWidget.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, trackToolbarWidget.getSub_title());
        }
        if (trackToolbarWidget.getIs_dark_theme()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(trackToolbarWidget.getIs_dark_theme()));
        }
        if (!Intrinsics.e(trackToolbarWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, trackToolbarWidget.getId());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 7, trackToolbarWidget.getOrder_ids());
        if (trackToolbarWidget.getHamburger_menu() != null) {
            TrackToolbarWidget.HamburgerMenu.ADAPTER.encodeWithTag(protoWriter, 8, trackToolbarWidget.getHamburger_menu());
        }
        if (trackToolbarWidget.getTop_strip() != null) {
            TrackToolbarWidget.TopStrip.ADAPTER.encodeWithTag(protoWriter, 9, trackToolbarWidget.getTop_strip());
        }
        if (!Intrinsics.e(trackToolbarWidget.getOrder_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 10, trackToolbarWidget.getOrder_id());
        }
        if (trackToolbarWidget.getTool_tip() != null) {
            TrackToolbarWidget.ToolTip.ADAPTER.encodeWithTag(protoWriter, 11, trackToolbarWidget.getTool_tip());
        }
        if (trackToolbarWidget.getOrders_detail() != null) {
            TrackToolbarWidget.OrdersDetail.ADAPTER.encodeWithTag(protoWriter, 12, trackToolbarWidget.getOrders_detail());
        }
        TrackToolbarWidget.Order.ADAPTER.asRepeated().encodeWithTag(protoWriter, 13, trackToolbarWidget.getLive_orders());
        if (!Intrinsics.e(trackToolbarWidget.getHeader_image_url(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 14, trackToolbarWidget.getHeader_image_url());
        }
        protoWriter.writeBytes(trackToolbarWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TrackToolbarWidget trackToolbarWidget = (TrackToolbarWidget) obj;
        int iE = trackToolbarWidget.unknownFields().e();
        if (!Intrinsics.e(trackToolbarWidget.getStatus_bar_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, trackToolbarWidget.getStatus_bar_color());
        }
        if (trackToolbarWidget.getToolbar_gradient() != null) {
            iE += LinearGradient.ADAPTER.encodedSizeWithTag(2, trackToolbarWidget.getToolbar_gradient());
        }
        if (!Intrinsics.e(trackToolbarWidget.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, trackToolbarWidget.getTitle());
        }
        if (!Intrinsics.e(trackToolbarWidget.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, trackToolbarWidget.getSub_title());
        }
        if (trackToolbarWidget.getIs_dark_theme()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(trackToolbarWidget.getIs_dark_theme()));
        }
        if (!Intrinsics.e(trackToolbarWidget.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, trackToolbarWidget.getId());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(7, trackToolbarWidget.getOrder_ids()) + iE;
        if (trackToolbarWidget.getHamburger_menu() != null) {
            iEncodedSizeWithTag += TrackToolbarWidget.HamburgerMenu.ADAPTER.encodedSizeWithTag(8, trackToolbarWidget.getHamburger_menu());
        }
        if (trackToolbarWidget.getTop_strip() != null) {
            iEncodedSizeWithTag += TrackToolbarWidget.TopStrip.ADAPTER.encodedSizeWithTag(9, trackToolbarWidget.getTop_strip());
        }
        if (!Intrinsics.e(trackToolbarWidget.getOrder_id(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(10, trackToolbarWidget.getOrder_id());
        }
        if (trackToolbarWidget.getTool_tip() != null) {
            iEncodedSizeWithTag += TrackToolbarWidget.ToolTip.ADAPTER.encodedSizeWithTag(11, trackToolbarWidget.getTool_tip());
        }
        if (trackToolbarWidget.getOrders_detail() != null) {
            iEncodedSizeWithTag += TrackToolbarWidget.OrdersDetail.ADAPTER.encodedSizeWithTag(12, trackToolbarWidget.getOrders_detail());
        }
        int iEncodedSizeWithTag2 = TrackToolbarWidget.Order.ADAPTER.asRepeated().encodedSizeWithTag(13, trackToolbarWidget.getLive_orders()) + iEncodedSizeWithTag;
        return !Intrinsics.e(trackToolbarWidget.getHeader_image_url(), "") ? protoAdapter.encodedSizeWithTag(14, trackToolbarWidget.getHeader_image_url()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TrackToolbarWidget trackToolbarWidget = (TrackToolbarWidget) obj;
        LinearGradient toolbar_gradient = trackToolbarWidget.getToolbar_gradient();
        LinearGradient linearGradientRedact = toolbar_gradient != null ? LinearGradient.ADAPTER.redact(toolbar_gradient) : null;
        TrackToolbarWidget.HamburgerMenu hamburger_menu = trackToolbarWidget.getHamburger_menu();
        TrackToolbarWidget.HamburgerMenu hamburgerMenuRedact = hamburger_menu != null ? TrackToolbarWidget.HamburgerMenu.ADAPTER.redact(hamburger_menu) : null;
        TrackToolbarWidget.TopStrip top_strip = trackToolbarWidget.getTop_strip();
        TrackToolbarWidget.TopStrip topStripRedact = top_strip != null ? TrackToolbarWidget.TopStrip.ADAPTER.redact(top_strip) : null;
        TrackToolbarWidget.ToolTip tool_tip = trackToolbarWidget.getTool_tip();
        TrackToolbarWidget.ToolTip toolTipRedact = tool_tip != null ? TrackToolbarWidget.ToolTip.ADAPTER.redact(tool_tip) : null;
        TrackToolbarWidget.OrdersDetail orders_detail = trackToolbarWidget.getOrders_detail();
        return TrackToolbarWidget.a(trackToolbarWidget, linearGradientRedact, hamburgerMenuRedact, topStripRedact, toolTipRedact, orders_detail != null ? TrackToolbarWidget.OrdersDetail.ADAPTER.redact(orders_detail) : null, Internal.m256redactElements(trackToolbarWidget.getLive_orders(), TrackToolbarWidget.Order.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TrackToolbarWidget trackToolbarWidget = (TrackToolbarWidget) obj;
        reverseProtoWriter.writeBytes(trackToolbarWidget.unknownFields());
        if (!Intrinsics.e(trackToolbarWidget.getHeader_image_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, trackToolbarWidget.getHeader_image_url());
        }
        TrackToolbarWidget.Order.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 13, trackToolbarWidget.getLive_orders());
        if (trackToolbarWidget.getOrders_detail() != null) {
            TrackToolbarWidget.OrdersDetail.ADAPTER.encodeWithTag(reverseProtoWriter, 12, trackToolbarWidget.getOrders_detail());
        }
        if (trackToolbarWidget.getTool_tip() != null) {
            TrackToolbarWidget.ToolTip.ADAPTER.encodeWithTag(reverseProtoWriter, 11, trackToolbarWidget.getTool_tip());
        }
        if (!Intrinsics.e(trackToolbarWidget.getOrder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, trackToolbarWidget.getOrder_id());
        }
        if (trackToolbarWidget.getTop_strip() != null) {
            TrackToolbarWidget.TopStrip.ADAPTER.encodeWithTag(reverseProtoWriter, 9, trackToolbarWidget.getTop_strip());
        }
        if (trackToolbarWidget.getHamburger_menu() != null) {
            TrackToolbarWidget.HamburgerMenu.ADAPTER.encodeWithTag(reverseProtoWriter, 8, trackToolbarWidget.getHamburger_menu());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 7, trackToolbarWidget.getOrder_ids());
        if (!Intrinsics.e(trackToolbarWidget.getId(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 6, trackToolbarWidget.getId());
        }
        if (trackToolbarWidget.getIs_dark_theme()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(trackToolbarWidget.getIs_dark_theme()));
        }
        if (!Intrinsics.e(trackToolbarWidget.getSub_title(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, trackToolbarWidget.getSub_title());
        }
        if (!Intrinsics.e(trackToolbarWidget.getTitle(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, trackToolbarWidget.getTitle());
        }
        if (trackToolbarWidget.getToolbar_gradient() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 2, trackToolbarWidget.getToolbar_gradient());
        }
        if (Intrinsics.e(trackToolbarWidget.getStatus_bar_color(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, trackToolbarWidget.getStatus_bar_color());
    }
}
