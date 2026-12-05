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
public final class pl extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        boolean zBooleanValue = false;
        RatingInfo ratingInfoDecode = null;
        RatingInfo ratingInfoDecode2 = null;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Shipment(strDecode, strDecode3, strDecode4, strDecode2, zBooleanValue, arrayList, ratingInfoDecode, ratingInfoDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 6:
                    arrayList.add(PastOrderCTA.ADAPTER.decode(protoReader));
                    break;
                case 7:
                    ratingInfoDecode = RatingInfo.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    ratingInfoDecode2 = RatingInfo.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Shipment shipment = (Shipment) obj;
        if (!Intrinsics.e(shipment.getOrder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, shipment.getOrder_id());
        }
        if (!Intrinsics.e(shipment.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, shipment.getTitle());
        }
        if (!Intrinsics.e(shipment.getOrder_status(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, shipment.getOrder_status());
        }
        if (!Intrinsics.e(shipment.getOrdered_items(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, shipment.getOrdered_items());
        }
        if (shipment.getIs_active_order()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(shipment.getIs_active_order()));
        }
        PastOrderCTA.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, shipment.getActions());
        if (shipment.getFood_rating() != null) {
            RatingInfo.ADAPTER.encodeWithTag(protoWriter, 7, shipment.getFood_rating());
        }
        if (shipment.getDelivery_rating() != null) {
            RatingInfo.ADAPTER.encodeWithTag(protoWriter, 8, shipment.getDelivery_rating());
        }
        protoWriter.writeBytes(shipment.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Shipment shipment = (Shipment) obj;
        int iE = shipment.unknownFields().e();
        if (!Intrinsics.e(shipment.getOrder_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, shipment.getOrder_id());
        }
        if (!Intrinsics.e(shipment.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, shipment.getTitle());
        }
        if (!Intrinsics.e(shipment.getOrder_status(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, shipment.getOrder_status());
        }
        if (!Intrinsics.e(shipment.getOrdered_items(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, shipment.getOrdered_items());
        }
        if (shipment.getIs_active_order()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(shipment.getIs_active_order()));
        }
        int iEncodedSizeWithTag = PastOrderCTA.ADAPTER.asRepeated().encodedSizeWithTag(6, shipment.getActions()) + iE;
        if (shipment.getFood_rating() != null) {
            iEncodedSizeWithTag += RatingInfo.ADAPTER.encodedSizeWithTag(7, shipment.getFood_rating());
        }
        return shipment.getDelivery_rating() != null ? RatingInfo.ADAPTER.encodedSizeWithTag(8, shipment.getDelivery_rating()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Shipment shipment = (Shipment) obj;
        List listM256redactElements = Internal.m256redactElements(shipment.getActions(), PastOrderCTA.ADAPTER);
        RatingInfo food_rating = shipment.getFood_rating();
        RatingInfo ratingInfoRedact = food_rating != null ? RatingInfo.ADAPTER.redact(food_rating) : null;
        RatingInfo delivery_rating = shipment.getDelivery_rating();
        return Shipment.a(shipment, listM256redactElements, ratingInfoRedact, delivery_rating != null ? RatingInfo.ADAPTER.redact(delivery_rating) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Shipment shipment = (Shipment) obj;
        reverseProtoWriter.writeBytes(shipment.unknownFields());
        if (shipment.getDelivery_rating() != null) {
            RatingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 8, shipment.getDelivery_rating());
        }
        if (shipment.getFood_rating() != null) {
            RatingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 7, shipment.getFood_rating());
        }
        PastOrderCTA.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, shipment.getActions());
        if (shipment.getIs_active_order()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(shipment.getIs_active_order()));
        }
        if (!Intrinsics.e(shipment.getOrdered_items(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, shipment.getOrdered_items());
        }
        if (!Intrinsics.e(shipment.getOrder_status(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, shipment.getOrder_status());
        }
        if (!Intrinsics.e(shipment.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, shipment.getTitle());
        }
        if (Intrinsics.e(shipment.getOrder_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, shipment.getOrder_id());
    }
}
