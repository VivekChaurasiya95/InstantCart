package com.swiggy.pos.service.grpc.v1;

import com.google.type.LatLng;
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
public final class p extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        LatLng latLngDecode = null;
        LatLng latLngDecode2 = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        Annotation annotationDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DeliveryDetails(latLngDecode, annotationDecode, strDecode, strDecode2, arrayList, strDecode3, strDecode4, strDecode5, latLngDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    latLngDecode = LatLng.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    annotationDecode = Annotation.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    arrayList.add(BatchedDestination.ADAPTER.decode(protoReader));
                    break;
                case 6:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    latLngDecode2 = LatLng.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DeliveryDetails deliveryDetails = (DeliveryDetails) obj;
        if (deliveryDetails.getLocation() != null) {
            LatLng.ADAPTER.encodeWithTag(protoWriter, 1, deliveryDetails.getLocation());
        }
        if (deliveryDetails.getAnnotation_() != null) {
            Annotation.ADAPTER.encodeWithTag(protoWriter, 2, deliveryDetails.getAnnotation_());
        }
        if (!Intrinsics.e(deliveryDetails.getDelivery_exec_contact_number(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, deliveryDetails.getDelivery_exec_contact_number());
        }
        if (!Intrinsics.e(deliveryDetails.getDelivery_exec_image_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, deliveryDetails.getDelivery_exec_image_url());
        }
        BatchedDestination.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, deliveryDetails.getBatched_destinations());
        if (!Intrinsics.e(deliveryDetails.getBatched_order_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, deliveryDetails.getBatched_order_message());
        }
        if (!Intrinsics.e(deliveryDetails.getDelivery_instruction(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, deliveryDetails.getDelivery_instruction());
        }
        if (!Intrinsics.e(deliveryDetails.getDelivery_exec_image_overlay_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, deliveryDetails.getDelivery_exec_image_overlay_icon());
        }
        if (deliveryDetails.getLocation_at_geofence_breach() != null) {
            LatLng.ADAPTER.encodeWithTag(protoWriter, 9, deliveryDetails.getLocation_at_geofence_breach());
        }
        protoWriter.writeBytes(deliveryDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DeliveryDetails deliveryDetails = (DeliveryDetails) obj;
        int iE = deliveryDetails.unknownFields().e();
        if (deliveryDetails.getLocation() != null) {
            iE += LatLng.ADAPTER.encodedSizeWithTag(1, deliveryDetails.getLocation());
        }
        if (deliveryDetails.getAnnotation_() != null) {
            iE += Annotation.ADAPTER.encodedSizeWithTag(2, deliveryDetails.getAnnotation_());
        }
        if (!Intrinsics.e(deliveryDetails.getDelivery_exec_contact_number(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, deliveryDetails.getDelivery_exec_contact_number());
        }
        if (!Intrinsics.e(deliveryDetails.getDelivery_exec_image_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, deliveryDetails.getDelivery_exec_image_url());
        }
        int iEncodedSizeWithTag = BatchedDestination.ADAPTER.asRepeated().encodedSizeWithTag(5, deliveryDetails.getBatched_destinations()) + iE;
        if (!Intrinsics.e(deliveryDetails.getBatched_order_message(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(6, deliveryDetails.getBatched_order_message());
        }
        if (!Intrinsics.e(deliveryDetails.getDelivery_instruction(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, deliveryDetails.getDelivery_instruction());
        }
        if (!Intrinsics.e(deliveryDetails.getDelivery_exec_image_overlay_icon(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(8, deliveryDetails.getDelivery_exec_image_overlay_icon());
        }
        return deliveryDetails.getLocation_at_geofence_breach() != null ? LatLng.ADAPTER.encodedSizeWithTag(9, deliveryDetails.getLocation_at_geofence_breach()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DeliveryDetails deliveryDetails = (DeliveryDetails) obj;
        LatLng location = deliveryDetails.getLocation();
        LatLng latLngRedact = location != null ? LatLng.ADAPTER.redact(location) : null;
        Annotation annotation_ = deliveryDetails.getAnnotation_();
        Annotation annotationRedact = annotation_ != null ? Annotation.ADAPTER.redact(annotation_) : null;
        List listM256redactElements = Internal.m256redactElements(deliveryDetails.getBatched_destinations(), BatchedDestination.ADAPTER);
        LatLng location_at_geofence_breach = deliveryDetails.getLocation_at_geofence_breach();
        return DeliveryDetails.a(deliveryDetails, latLngRedact, annotationRedact, listM256redactElements, location_at_geofence_breach != null ? LatLng.ADAPTER.redact(location_at_geofence_breach) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DeliveryDetails deliveryDetails = (DeliveryDetails) obj;
        reverseProtoWriter.writeBytes(deliveryDetails.unknownFields());
        if (deliveryDetails.getLocation_at_geofence_breach() != null) {
            LatLng.ADAPTER.encodeWithTag(reverseProtoWriter, 9, deliveryDetails.getLocation_at_geofence_breach());
        }
        if (!Intrinsics.e(deliveryDetails.getDelivery_exec_image_overlay_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, deliveryDetails.getDelivery_exec_image_overlay_icon());
        }
        if (!Intrinsics.e(deliveryDetails.getDelivery_instruction(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, deliveryDetails.getDelivery_instruction());
        }
        if (!Intrinsics.e(deliveryDetails.getBatched_order_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, deliveryDetails.getBatched_order_message());
        }
        BatchedDestination.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, deliveryDetails.getBatched_destinations());
        if (!Intrinsics.e(deliveryDetails.getDelivery_exec_image_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, deliveryDetails.getDelivery_exec_image_url());
        }
        if (!Intrinsics.e(deliveryDetails.getDelivery_exec_contact_number(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, deliveryDetails.getDelivery_exec_contact_number());
        }
        if (deliveryDetails.getAnnotation_() != null) {
            Annotation.ADAPTER.encodeWithTag(reverseProtoWriter, 2, deliveryDetails.getAnnotation_());
        }
        if (deliveryDetails.getLocation() != null) {
            LatLng.ADAPTER.encodeWithTag(reverseProtoWriter, 1, deliveryDetails.getLocation());
        }
    }
}
