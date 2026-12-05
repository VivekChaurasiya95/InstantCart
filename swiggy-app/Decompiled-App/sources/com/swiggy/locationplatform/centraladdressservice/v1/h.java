package com.swiggy.locationplatform.centraladdressservice.v1;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.locationplatform.addresscorrectionservice.v1.AddressFieldAccuracy;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends ProtoAdapter {
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 3601. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // com.squareup.wire.ProtoAdapter
    public final java.lang.Object decode(com.squareup.wire.ProtoReader r22) {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swiggy.locationplatform.centraladdressservice.v1.h.decode(com.squareup.wire.ProtoReader):java.lang.Object");
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AddressIntelligence addressIntelligence = (AddressIntelligence) obj;
        if (addressIntelligence.getGeofencing_radius_mtr() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(addressIntelligence.getGeofencing_radius_mtr()));
        }
        if (addressIntelligence.getIs_verified()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(addressIntelligence.getIs_verified()));
        }
        if (!Double.valueOf(addressIntelligence.getAccuracy_confidence_score()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 3, Double.valueOf(addressIntelligence.getAccuracy_confidence_score()));
        }
        if (addressIntelligence.getCustomer_correction_required()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(addressIntelligence.getCustomer_correction_required()));
        }
        if (addressIntelligence.getDe_feedback_required()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(addressIntelligence.getDe_feedback_required()));
        }
        AddressFieldAccuracy.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, addressIntelligence.getAddress_fields_accuracy());
        if (addressIntelligence.getAddress_recency() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(addressIntelligence.getAddress_recency()));
        }
        if (addressIntelligence.getAddress_score() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 8, Integer.valueOf(addressIntelligence.getAddress_score()));
        }
        if (addressIntelligence.getGeofence() != null) {
            Geofence.ADAPTER.encodeWithTag(protoWriter, 9, addressIntelligence.getGeofence());
        }
        if (!Intrinsics.e(addressIntelligence.getAddress_accuracy(), AddressAccuracy.ADDRESS_ACCURACY_INVALID.INSTANCE)) {
            AddressAccuracy.ADAPTER.encodeWithTag(protoWriter, 10, addressIntelligence.getAddress_accuracy());
        }
        if (addressIntelligence.getIs_perfect()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 11, Boolean.valueOf(addressIntelligence.getIs_perfect()));
        }
        if (!Intrinsics.e(addressIntelligence.getIs_6m_dormant(), AddressDormancy.ADDRESS_DORMANCY_INVALID.INSTANCE)) {
            AddressDormancy.ADAPTER.encodeWithTag(protoWriter, 12, addressIntelligence.getIs_6m_dormant());
        }
        protoWriter.writeBytes(addressIntelligence.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AddressIntelligence addressIntelligence = (AddressIntelligence) obj;
        int iE = addressIntelligence.unknownFields().e();
        if (addressIntelligence.getGeofencing_radius_mtr() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(addressIntelligence.getGeofencing_radius_mtr()));
        }
        if (addressIntelligence.getIs_verified()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(addressIntelligence.getIs_verified()));
        }
        if (!Double.valueOf(addressIntelligence.getAccuracy_confidence_score()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            iE += ProtoAdapter.DOUBLE.encodedSizeWithTag(3, Double.valueOf(addressIntelligence.getAccuracy_confidence_score()));
        }
        if (addressIntelligence.getCustomer_correction_required()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(addressIntelligence.getCustomer_correction_required()));
        }
        if (addressIntelligence.getDe_feedback_required()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(addressIntelligence.getDe_feedback_required()));
        }
        int iEncodedSizeWithTag = AddressFieldAccuracy.ADAPTER.asRepeated().encodedSizeWithTag(6, addressIntelligence.getAddress_fields_accuracy()) + iE;
        if (addressIntelligence.getAddress_recency() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(addressIntelligence.getAddress_recency()));
        }
        if (addressIntelligence.getAddress_score() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(8, Integer.valueOf(addressIntelligence.getAddress_score()));
        }
        if (addressIntelligence.getGeofence() != null) {
            iEncodedSizeWithTag += Geofence.ADAPTER.encodedSizeWithTag(9, addressIntelligence.getGeofence());
        }
        if (!Intrinsics.e(addressIntelligence.getAddress_accuracy(), AddressAccuracy.ADDRESS_ACCURACY_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += AddressAccuracy.ADAPTER.encodedSizeWithTag(10, addressIntelligence.getAddress_accuracy());
        }
        if (addressIntelligence.getIs_perfect()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(11, Boolean.valueOf(addressIntelligence.getIs_perfect()));
        }
        return !Intrinsics.e(addressIntelligence.getIs_6m_dormant(), AddressDormancy.ADDRESS_DORMANCY_INVALID.INSTANCE) ? AddressDormancy.ADAPTER.encodedSizeWithTag(12, addressIntelligence.getIs_6m_dormant()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AddressIntelligence addressIntelligence = (AddressIntelligence) obj;
        List listM256redactElements = Internal.m256redactElements(addressIntelligence.getAddress_fields_accuracy(), AddressFieldAccuracy.ADAPTER);
        Geofence geofence = addressIntelligence.getGeofence();
        return AddressIntelligence.a(addressIntelligence, listM256redactElements, geofence != null ? Geofence.ADAPTER.redact(geofence) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AddressIntelligence addressIntelligence = (AddressIntelligence) obj;
        reverseProtoWriter.writeBytes(addressIntelligence.unknownFields());
        if (!Intrinsics.e(addressIntelligence.getIs_6m_dormant(), AddressDormancy.ADDRESS_DORMANCY_INVALID.INSTANCE)) {
            AddressDormancy.ADAPTER.encodeWithTag(reverseProtoWriter, 12, addressIntelligence.getIs_6m_dormant());
        }
        if (addressIntelligence.getIs_perfect()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 11, Boolean.valueOf(addressIntelligence.getIs_perfect()));
        }
        if (!Intrinsics.e(addressIntelligence.getAddress_accuracy(), AddressAccuracy.ADDRESS_ACCURACY_INVALID.INSTANCE)) {
            AddressAccuracy.ADAPTER.encodeWithTag(reverseProtoWriter, 10, addressIntelligence.getAddress_accuracy());
        }
        if (addressIntelligence.getGeofence() != null) {
            Geofence.ADAPTER.encodeWithTag(reverseProtoWriter, 9, addressIntelligence.getGeofence());
        }
        if (addressIntelligence.getAddress_score() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 8, Integer.valueOf(addressIntelligence.getAddress_score()));
        }
        if (addressIntelligence.getAddress_recency() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 7, Integer.valueOf(addressIntelligence.getAddress_recency()));
        }
        AddressFieldAccuracy.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, addressIntelligence.getAddress_fields_accuracy());
        if (addressIntelligence.getDe_feedback_required()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(addressIntelligence.getDe_feedback_required()));
        }
        if (addressIntelligence.getCustomer_correction_required()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(addressIntelligence.getCustomer_correction_required()));
        }
        if (!Double.valueOf(addressIntelligence.getAccuracy_confidence_score()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 3, Double.valueOf(addressIntelligence.getAccuracy_confidence_score()));
        }
        if (addressIntelligence.getIs_verified()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(addressIntelligence.getIs_verified()));
        }
        if (addressIntelligence.getGeofencing_radius_mtr() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 1, Long.valueOf(addressIntelligence.getGeofencing_radius_mtr()));
        }
    }
}
