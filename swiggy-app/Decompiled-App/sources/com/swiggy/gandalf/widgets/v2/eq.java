package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class eq extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        TrackToolbarWidget.HamburgerMenu hamburgerMenuDecode = null;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TrackToolbarWidget.Order(strDecode, strDecode5, strDecode2, hamburgerMenuDecode, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    hamburgerMenuDecode = TrackToolbarWidget.HamburgerMenu.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TrackToolbarWidget.Order order = (TrackToolbarWidget.Order) obj;
        if (!Intrinsics.e(order.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, order.getTitle());
        }
        if (!Intrinsics.e(order.getOrder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, order.getOrder_id());
        }
        if (!Intrinsics.e(order.getRestaurant_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, order.getRestaurant_name());
        }
        if (order.getHamburger_menu() != null) {
            TrackToolbarWidget.HamburgerMenu.ADAPTER.encodeWithTag(protoWriter, 4, order.getHamburger_menu());
        }
        if (!Intrinsics.e(order.getHeader_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, order.getHeader_());
        }
        if (!Intrinsics.e(order.getTracking_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, order.getTracking_id());
        }
        protoWriter.writeBytes(order.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TrackToolbarWidget.Order order = (TrackToolbarWidget.Order) obj;
        int iE = order.unknownFields().e();
        if (!Intrinsics.e(order.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, order.getTitle());
        }
        if (!Intrinsics.e(order.getOrder_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, order.getOrder_id());
        }
        if (!Intrinsics.e(order.getRestaurant_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, order.getRestaurant_name());
        }
        if (order.getHamburger_menu() != null) {
            iE += TrackToolbarWidget.HamburgerMenu.ADAPTER.encodedSizeWithTag(4, order.getHamburger_menu());
        }
        if (!Intrinsics.e(order.getHeader_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, order.getHeader_());
        }
        return !Intrinsics.e(order.getTracking_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(6, order.getTracking_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TrackToolbarWidget.Order order = (TrackToolbarWidget.Order) obj;
        TrackToolbarWidget.HamburgerMenu hamburger_menu = order.getHamburger_menu();
        return TrackToolbarWidget.Order.a(order, hamburger_menu != null ? TrackToolbarWidget.HamburgerMenu.ADAPTER.redact(hamburger_menu) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TrackToolbarWidget.Order order = (TrackToolbarWidget.Order) obj;
        reverseProtoWriter.writeBytes(order.unknownFields());
        if (!Intrinsics.e(order.getTracking_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, order.getTracking_id());
        }
        if (!Intrinsics.e(order.getHeader_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, order.getHeader_());
        }
        if (order.getHamburger_menu() != null) {
            TrackToolbarWidget.HamburgerMenu.ADAPTER.encodeWithTag(reverseProtoWriter, 4, order.getHamburger_menu());
        }
        if (!Intrinsics.e(order.getRestaurant_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, order.getRestaurant_name());
        }
        if (!Intrinsics.e(order.getOrder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, order.getOrder_id());
        }
        if (Intrinsics.e(order.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, order.getTitle());
    }
}
