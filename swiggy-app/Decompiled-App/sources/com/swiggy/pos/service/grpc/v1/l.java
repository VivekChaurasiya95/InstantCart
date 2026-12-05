package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.swiggy.gandalf.widgets.v2.cp;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27040a;

    public l(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.pos.service.grpc.v1.Configurations", syntax, (Object) null, "swiggy/pos/service/grpc/v1/track_order.proto");
        this.f27040a = LazyKt.lazy(new cp(8));
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 5461. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // com.squareup.wire.ProtoAdapter
    public final java.lang.Object decode(com.squareup.wire.ProtoReader r28) {
        /*
            Method dump skipped, instruction units count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swiggy.pos.service.grpc.v1.l.decode(com.squareup.wire.ProtoReader):java.lang.Object");
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Configurations configurations = (Configurations) obj;
        if (configurations.getIs_de_trackable()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(configurations.getIs_de_trackable()));
        }
        if (configurations.getShow_map()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(configurations.getShow_map()));
        }
        if (!Intrinsics.e(configurations.getMap_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, configurations.getMap_image_id());
        }
        if (configurations.getShow_de_path()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(configurations.getShow_de_path()));
        }
        if (configurations.getPolling() != null) {
            PollingIntervals.ADAPTER.encodeWithTag(protoWriter, 5, configurations.getPolling());
        }
        if (configurations.getShow_rating_info()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(configurations.getShow_rating_info()));
        }
        if (!Intrinsics.e(configurations.getRating_mode(), RatingMode.RATING_MODE_INVALID.INSTANCE)) {
            RatingMode.ADAPTER.encodeWithTag(protoWriter, 7, configurations.getRating_mode());
        }
        if (configurations.getPn_sound_max_count() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 8, Long.valueOf(configurations.getPn_sound_max_count()));
        }
        if (configurations.getIs_de_cx_conversation_allowed()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 9, Boolean.valueOf(configurations.getIs_de_cx_conversation_allowed()));
        }
        if (configurations.getIs_de_cx_conversation_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 10, Boolean.valueOf(configurations.getIs_de_cx_conversation_enabled()));
        }
        if (!Intrinsics.e(configurations.getDelivery_speed_mode(), DeliverySpeedMode.DELIVERY_SPEED_MODE_INVALID.INSTANCE)) {
            DeliverySpeedMode.ADAPTER.encodeWithTag(protoWriter, 11, configurations.getDelivery_speed_mode());
        }
        ((ProtoAdapter) this.f27040a.getF87262a()).encodeWithTag(protoWriter, 12, configurations.getExperiment_enabled());
        if (!Intrinsics.e(configurations.getAddress_edit_state(), AddressEditState.ADDRESS_EDIT_STATE_INVALID.INSTANCE)) {
            AddressEditState.ADAPTER.encodeWithTag(protoWriter, 13, configurations.getAddress_edit_state());
        }
        if (!Float.valueOf(configurations.getAddress_edit_permissible_radius()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 14, Float.valueOf(configurations.getAddress_edit_permissible_radius()));
        }
        if (!Intrinsics.e(configurations.getOrder_delivered_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 15, configurations.getOrder_delivered_image_id());
        }
        if (configurations.getShow_batched_order_marker()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 16, Boolean.valueOf(configurations.getShow_batched_order_marker()));
        }
        if (configurations.getMap_view_info() != null) {
            MapViewInfo.ADAPTER.encodeWithTag(protoWriter, 17, configurations.getMap_view_info());
        }
        if (configurations.getShow_edit_option()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 18, Boolean.valueOf(configurations.getShow_edit_option()));
        }
        protoWriter.writeBytes(configurations.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Configurations configurations = (Configurations) obj;
        int iE = configurations.unknownFields().e();
        if (configurations.getIs_de_trackable()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(configurations.getIs_de_trackable()));
        }
        if (configurations.getShow_map()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(configurations.getShow_map()));
        }
        if (!Intrinsics.e(configurations.getMap_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, configurations.getMap_image_id());
        }
        if (configurations.getShow_de_path()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(configurations.getShow_de_path()));
        }
        if (configurations.getPolling() != null) {
            iE += PollingIntervals.ADAPTER.encodedSizeWithTag(5, configurations.getPolling());
        }
        if (configurations.getShow_rating_info()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(configurations.getShow_rating_info()));
        }
        if (!Intrinsics.e(configurations.getRating_mode(), RatingMode.RATING_MODE_INVALID.INSTANCE)) {
            iE += RatingMode.ADAPTER.encodedSizeWithTag(7, configurations.getRating_mode());
        }
        if (configurations.getPn_sound_max_count() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(8, Long.valueOf(configurations.getPn_sound_max_count()));
        }
        if (configurations.getIs_de_cx_conversation_allowed()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(9, Boolean.valueOf(configurations.getIs_de_cx_conversation_allowed()));
        }
        if (configurations.getIs_de_cx_conversation_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(10, Boolean.valueOf(configurations.getIs_de_cx_conversation_enabled()));
        }
        if (!Intrinsics.e(configurations.getDelivery_speed_mode(), DeliverySpeedMode.DELIVERY_SPEED_MODE_INVALID.INSTANCE)) {
            iE += DeliverySpeedMode.ADAPTER.encodedSizeWithTag(11, configurations.getDelivery_speed_mode());
        }
        int iEncodedSizeWithTag = ((ProtoAdapter) this.f27040a.getF87262a()).encodedSizeWithTag(12, configurations.getExperiment_enabled()) + iE;
        if (!Intrinsics.e(configurations.getAddress_edit_state(), AddressEditState.ADDRESS_EDIT_STATE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += AddressEditState.ADAPTER.encodedSizeWithTag(13, configurations.getAddress_edit_state());
        }
        if (!Float.valueOf(configurations.getAddress_edit_permissible_radius()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iEncodedSizeWithTag += ProtoAdapter.FLOAT.encodedSizeWithTag(14, Float.valueOf(configurations.getAddress_edit_permissible_radius()));
        }
        if (!Intrinsics.e(configurations.getOrder_delivered_image_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(15, configurations.getOrder_delivered_image_id());
        }
        if (configurations.getShow_batched_order_marker()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(16, Boolean.valueOf(configurations.getShow_batched_order_marker()));
        }
        if (configurations.getMap_view_info() != null) {
            iEncodedSizeWithTag += MapViewInfo.ADAPTER.encodedSizeWithTag(17, configurations.getMap_view_info());
        }
        return configurations.getShow_edit_option() ? ProtoAdapter.BOOL.encodedSizeWithTag(18, Boolean.valueOf(configurations.getShow_edit_option())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Configurations configurations = (Configurations) obj;
        PollingIntervals polling = configurations.getPolling();
        PollingIntervals pollingIntervalsRedact = polling != null ? PollingIntervals.ADAPTER.redact(polling) : null;
        MapViewInfo map_view_info = configurations.getMap_view_info();
        return Configurations.a(configurations, pollingIntervalsRedact, map_view_info != null ? MapViewInfo.ADAPTER.redact(map_view_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Configurations configurations = (Configurations) obj;
        reverseProtoWriter.writeBytes(configurations.unknownFields());
        if (configurations.getShow_edit_option()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 18, Boolean.valueOf(configurations.getShow_edit_option()));
        }
        if (configurations.getMap_view_info() != null) {
            MapViewInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 17, configurations.getMap_view_info());
        }
        if (configurations.getShow_batched_order_marker()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 16, Boolean.valueOf(configurations.getShow_batched_order_marker()));
        }
        if (!Intrinsics.e(configurations.getOrder_delivered_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 15, configurations.getOrder_delivered_image_id());
        }
        if (!Float.valueOf(configurations.getAddress_edit_permissible_radius()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 14, Float.valueOf(configurations.getAddress_edit_permissible_radius()));
        }
        if (!Intrinsics.e(configurations.getAddress_edit_state(), AddressEditState.ADDRESS_EDIT_STATE_INVALID.INSTANCE)) {
            AddressEditState.ADAPTER.encodeWithTag(reverseProtoWriter, 13, configurations.getAddress_edit_state());
        }
        ((ProtoAdapter) this.f27040a.getF87262a()).encodeWithTag(reverseProtoWriter, 12, configurations.getExperiment_enabled());
        if (!Intrinsics.e(configurations.getDelivery_speed_mode(), DeliverySpeedMode.DELIVERY_SPEED_MODE_INVALID.INSTANCE)) {
            DeliverySpeedMode.ADAPTER.encodeWithTag(reverseProtoWriter, 11, configurations.getDelivery_speed_mode());
        }
        if (configurations.getIs_de_cx_conversation_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 10, Boolean.valueOf(configurations.getIs_de_cx_conversation_enabled()));
        }
        if (configurations.getIs_de_cx_conversation_allowed()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 9, Boolean.valueOf(configurations.getIs_de_cx_conversation_allowed()));
        }
        if (configurations.getPn_sound_max_count() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 8, Long.valueOf(configurations.getPn_sound_max_count()));
        }
        if (!Intrinsics.e(configurations.getRating_mode(), RatingMode.RATING_MODE_INVALID.INSTANCE)) {
            RatingMode.ADAPTER.encodeWithTag(reverseProtoWriter, 7, configurations.getRating_mode());
        }
        if (configurations.getShow_rating_info()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(configurations.getShow_rating_info()));
        }
        if (configurations.getPolling() != null) {
            PollingIntervals.ADAPTER.encodeWithTag(reverseProtoWriter, 5, configurations.getPolling());
        }
        if (configurations.getShow_de_path()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(configurations.getShow_de_path()));
        }
        if (!Intrinsics.e(configurations.getMap_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, configurations.getMap_image_id());
        }
        if (configurations.getShow_map()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(configurations.getShow_map()));
        }
        if (configurations.getIs_de_trackable()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(configurations.getIs_de_trackable()));
        }
    }
}
