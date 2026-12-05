package com.swiggy.pos.service.grpc.v1;

import androidx.appcompat.widget.a1;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.assure.v1.x0;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BÕ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b\u0004\u0010$R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b%\u0010$R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b)\u0010$R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b-\u0010$R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00101\u001a\u0004\b2\u00103R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010#\u001a\u0004\b\u0010\u0010$R\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010#\u001a\u0004\b\u0011\u0010$R\u001a\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00104\u001a\u0004\b5\u00106R\u001a\u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00107\u001a\u0004\b8\u00109R\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\u001a\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010&\u001a\u0004\b=\u0010(R\u001a\u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010#\u001a\u0004\b>\u0010$R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010\u001e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010#\u001a\u0004\bB\u0010$R&\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010C\u001a\u0004\bD\u0010E¨\u0006F"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/Configurations;", "Lcom/squareup/wire/Message;", "", "", "is_de_trackable", "show_map", "", "map_image_id", "show_de_path", "Lcom/swiggy/pos/service/grpc/v1/PollingIntervals;", "polling", "show_rating_info", "Lcom/swiggy/pos/service/grpc/v1/RatingMode;", "rating_mode", "", "pn_sound_max_count", "is_de_cx_conversation_allowed", "is_de_cx_conversation_enabled", "Lcom/swiggy/pos/service/grpc/v1/DeliverySpeedMode;", "delivery_speed_mode", "", "experiment_enabled", "Lcom/swiggy/pos/service/grpc/v1/AddressEditState;", "address_edit_state", "", "address_edit_permissible_radius", "order_delivered_image_id", "show_batched_order_marker", "Lcom/swiggy/pos/service/grpc/v1/MapViewInfo;", "map_view_info", "show_edit_option", "Lokio/ByteString;", "unknownFields", "<init>", "(ZZLjava/lang/String;ZLcom/swiggy/pos/service/grpc/v1/PollingIntervals;ZLcom/swiggy/pos/service/grpc/v1/RatingMode;JZZLcom/swiggy/pos/service/grpc/v1/DeliverySpeedMode;Ljava/util/Map;Lcom/swiggy/pos/service/grpc/v1/AddressEditState;FLjava/lang/String;ZLcom/swiggy/pos/service/grpc/v1/MapViewInfo;ZLokio/ByteString;)V", "Z", "()Z", "getShow_map", "Ljava/lang/String;", "getMap_image_id", "()Ljava/lang/String;", "getShow_de_path", "Lcom/swiggy/pos/service/grpc/v1/PollingIntervals;", "getPolling", "()Lcom/swiggy/pos/service/grpc/v1/PollingIntervals;", "getShow_rating_info", "Lcom/swiggy/pos/service/grpc/v1/RatingMode;", "getRating_mode", "()Lcom/swiggy/pos/service/grpc/v1/RatingMode;", "J", "getPn_sound_max_count", "()J", "Lcom/swiggy/pos/service/grpc/v1/DeliverySpeedMode;", "getDelivery_speed_mode", "()Lcom/swiggy/pos/service/grpc/v1/DeliverySpeedMode;", "Lcom/swiggy/pos/service/grpc/v1/AddressEditState;", "getAddress_edit_state", "()Lcom/swiggy/pos/service/grpc/v1/AddressEditState;", "F", "getAddress_edit_permissible_radius", "()F", "getOrder_delivered_image_id", "getShow_batched_order_marker", "Lcom/swiggy/pos/service/grpc/v1/MapViewInfo;", "getMap_view_info", "()Lcom/swiggy/pos/service/grpc/v1/MapViewInfo;", "getShow_edit_option", "Ljava/util/Map;", "getExperiment_enabled", "()Ljava/util/Map;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Configurations extends Message {

    @NotNull
    public static final ProtoAdapter<Configurations> ADAPTER = new l(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Configurations.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "addressEditPermissibleRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final float address_edit_permissible_radius;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.AddressEditState#ADAPTER", jsonName = "addressEditState", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final AddressEditState address_edit_state;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.DeliverySpeedMode#ADAPTER", jsonName = "deliverySpeedMode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final DeliverySpeedMode delivery_speed_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "experimentEnabled", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 11, tag = 12)
    @NotNull
    private final Map<String, Boolean> experiment_enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isDeCxConversationAllowed", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final boolean is_de_cx_conversation_allowed;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isDeCxConversationEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final boolean is_de_cx_conversation_enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isDeTrackable", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean is_de_trackable;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "mapImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String map_image_id;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.MapViewInfo#ADAPTER", jsonName = "mapViewInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final MapViewInfo map_view_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderDeliveredImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final String order_delivered_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "pnSoundMaxCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final long pn_sound_max_count;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.PollingIntervals#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final PollingIntervals polling;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.RatingMode#ADAPTER", jsonName = "ratingMode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final RatingMode rating_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showBatchedOrderMarker", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final boolean show_batched_order_marker;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showDePath", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean show_de_path;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showEditOption", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    private final boolean show_edit_option;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showMap", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean show_map;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showRatingInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean show_rating_info;

    public /* synthetic */ Configurations(boolean z, boolean z2, String str, boolean z3, PollingIntervals pollingIntervals, boolean z4, RatingMode ratingMode, long j2, boolean z5, boolean z6, DeliverySpeedMode deliverySpeedMode, Map map, AddressEditState addressEditState, float f2, String str2, boolean z7, MapViewInfo mapViewInfo, boolean z8, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? false : z3, (i2 & 16) != 0 ? null : pollingIntervals, (i2 & 32) != 0 ? false : z4, (i2 & 64) != 0 ? RatingMode.RATING_MODE_INVALID.INSTANCE : ratingMode, (i2 & 128) != 0 ? 0L : j2, (i2 & 256) != 0 ? false : z5, (i2 & 512) != 0 ? false : z6, (i2 & 1024) != 0 ? DeliverySpeedMode.DELIVERY_SPEED_MODE_INVALID.INSTANCE : deliverySpeedMode, (i2 & Barcode.FORMAT_PDF417) != 0 ? kotlin.collections.p0.c() : map, (i2 & 4096) != 0 ? AddressEditState.ADDRESS_EDIT_STATE_INVALID.INSTANCE : addressEditState, (i2 & 8192) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 16384) == 0 ? str2 : "", (32768 & i2) != 0 ? false : z7, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : mapViewInfo, (i2 & 131072) != 0 ? false : z8, (i2 & 262144) != 0 ? ByteString.f88811d : byteString);
    }

    public static Configurations a(Configurations configurations, PollingIntervals pollingIntervals, MapViewInfo mapViewInfo, ByteString byteString) {
        boolean z = configurations.is_de_trackable;
        boolean z2 = configurations.show_map;
        String str = configurations.map_image_id;
        boolean z3 = configurations.show_de_path;
        boolean z4 = configurations.show_rating_info;
        RatingMode ratingMode = configurations.rating_mode;
        long j2 = configurations.pn_sound_max_count;
        boolean z5 = configurations.is_de_cx_conversation_allowed;
        boolean z6 = configurations.is_de_cx_conversation_enabled;
        DeliverySpeedMode deliverySpeedMode = configurations.delivery_speed_mode;
        Map<String, Boolean> map = configurations.experiment_enabled;
        AddressEditState addressEditState = configurations.address_edit_state;
        float f2 = configurations.address_edit_permissible_radius;
        String str2 = configurations.order_delivered_image_id;
        boolean z7 = configurations.show_batched_order_marker;
        boolean z8 = configurations.show_edit_option;
        configurations.getClass();
        return new Configurations(z, z2, str, z3, pollingIntervals, z4, ratingMode, j2, z5, z6, deliverySpeedMode, map, addressEditState, f2, str2, z7, mapViewInfo, z8, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Configurations)) {
            return false;
        }
        Configurations configurations = (Configurations) obj;
        return Intrinsics.e(unknownFields(), configurations.unknownFields()) && this.is_de_trackable == configurations.is_de_trackable && this.show_map == configurations.show_map && Intrinsics.e(this.map_image_id, configurations.map_image_id) && this.show_de_path == configurations.show_de_path && Intrinsics.e(this.polling, configurations.polling) && this.show_rating_info == configurations.show_rating_info && Intrinsics.e(this.rating_mode, configurations.rating_mode) && this.pn_sound_max_count == configurations.pn_sound_max_count && this.is_de_cx_conversation_allowed == configurations.is_de_cx_conversation_allowed && this.is_de_cx_conversation_enabled == configurations.is_de_cx_conversation_enabled && Intrinsics.e(this.delivery_speed_mode, configurations.delivery_speed_mode) && Intrinsics.e(this.experiment_enabled, configurations.experiment_enabled) && Intrinsics.e(this.address_edit_state, configurations.address_edit_state) && this.address_edit_permissible_radius == configurations.address_edit_permissible_radius && Intrinsics.e(this.order_delivered_image_id, configurations.order_delivered_image_id) && this.show_batched_order_marker == configurations.show_batched_order_marker && Intrinsics.e(this.map_view_info, configurations.map_view_info) && this.show_edit_option == configurations.show_edit_option;
    }

    public final float getAddress_edit_permissible_radius() {
        return this.address_edit_permissible_radius;
    }

    @NotNull
    public final AddressEditState getAddress_edit_state() {
        return this.address_edit_state;
    }

    @NotNull
    public final DeliverySpeedMode getDelivery_speed_mode() {
        return this.delivery_speed_mode;
    }

    @NotNull
    public final Map<String, Boolean> getExperiment_enabled() {
        return this.experiment_enabled;
    }

    @NotNull
    public final String getMap_image_id() {
        return this.map_image_id;
    }

    public final MapViewInfo getMap_view_info() {
        return this.map_view_info;
    }

    @NotNull
    public final String getOrder_delivered_image_id() {
        return this.order_delivered_image_id;
    }

    public final long getPn_sound_max_count() {
        return this.pn_sound_max_count;
    }

    public final PollingIntervals getPolling() {
        return this.polling;
    }

    @NotNull
    public final RatingMode getRating_mode() {
        return this.rating_mode;
    }

    public final boolean getShow_batched_order_marker() {
        return this.show_batched_order_marker;
    }

    public final boolean getShow_de_path() {
        return this.show_de_path;
    }

    public final boolean getShow_edit_option() {
        return this.show_edit_option;
    }

    public final boolean getShow_map() {
        return this.show_map;
    }

    public final boolean getShow_rating_info() {
        return this.show_rating_info;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = defpackage.w.c(defpackage.w.b(defpackage.w.c(defpackage.w.c(unknownFields().hashCode() * 37, 37, this.is_de_trackable), 37, this.show_map), 37, this.map_image_id), 37, this.show_de_path);
        PollingIntervals pollingIntervals = this.polling;
        int iC2 = defpackage.w.c(defpackage.w.b(a1.c(this.address_edit_permissible_radius, (this.address_edit_state.hashCode() + androidx.activity.a.d(this.experiment_enabled, (this.delivery_speed_mode.hashCode() + defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.c((this.rating_mode.hashCode() + defpackage.w.c((iC + (pollingIntervals != null ? pollingIntervals.hashCode() : 0)) * 37, 37, this.show_rating_info)) * 37, 37, this.pn_sound_max_count), 37, this.is_de_cx_conversation_allowed), 37, this.is_de_cx_conversation_enabled)) * 37, 37)) * 37, 37), 37, this.order_delivered_image_id), 37, this.show_batched_order_marker);
        MapViewInfo mapViewInfo = this.map_view_info;
        int iHashCode = Boolean.hashCode(this.show_edit_option) + ((iC2 + (mapViewInfo != null ? mapViewInfo.hashCode() : 0)) * 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_de_cx_conversation_allowed, reason: from getter */
    public final boolean getIs_de_cx_conversation_allowed() {
        return this.is_de_cx_conversation_allowed;
    }

    /* JADX INFO: renamed from: is_de_cx_conversation_enabled, reason: from getter */
    public final boolean getIs_de_cx_conversation_enabled() {
        return this.is_de_cx_conversation_enabled;
    }

    /* JADX INFO: renamed from: is_de_trackable, reason: from getter */
    public final boolean getIs_de_trackable() {
        return this.is_de_trackable;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.y("is_de_trackable=", arrayList, this.is_de_trackable);
        com.appsflyer.internal.k.y("show_map=", arrayList, this.show_map);
        com.google.android.gms.internal.ads.a.v("map_image_id=", Internal.sanitize(this.map_image_id), arrayList);
        com.appsflyer.internal.k.y("show_de_path=", arrayList, this.show_de_path);
        PollingIntervals pollingIntervals = this.polling;
        if (pollingIntervals != null) {
            arrayList.add("polling=" + pollingIntervals);
        }
        com.appsflyer.internal.k.y("show_rating_info=", arrayList, this.show_rating_info);
        arrayList.add("rating_mode=" + this.rating_mode);
        com.google.android.gms.internal.ads.a.o(this.pn_sound_max_count, "pn_sound_max_count=", arrayList);
        com.appsflyer.internal.k.y("is_de_cx_conversation_allowed=", arrayList, this.is_de_cx_conversation_allowed);
        com.appsflyer.internal.k.y("is_de_cx_conversation_enabled=", arrayList, this.is_de_cx_conversation_enabled);
        arrayList.add("delivery_speed_mode=" + this.delivery_speed_mode);
        if (!this.experiment_enabled.isEmpty()) {
            x0.A("experiment_enabled=", this.experiment_enabled, arrayList);
        }
        arrayList.add("address_edit_state=" + this.address_edit_state);
        com.google.android.gms.internal.ads.a.p("address_edit_permissible_radius=", this.address_edit_permissible_radius, arrayList);
        com.google.android.gms.internal.ads.a.v("order_delivered_image_id=", Internal.sanitize(this.order_delivered_image_id), arrayList);
        com.appsflyer.internal.k.y("show_batched_order_marker=", arrayList, this.show_batched_order_marker);
        MapViewInfo mapViewInfo = this.map_view_info;
        if (mapViewInfo != null) {
            arrayList.add("map_view_info=" + mapViewInfo);
        }
        com.appsflyer.internal.k.y("show_edit_option=", arrayList, this.show_edit_option);
        return CollectionsKt.b0(arrayList, ", ", "Configurations{", "}", null, 56);
    }

    public Configurations() {
        this(false, false, null, false, null, false, null, 0L, false, false, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, false, null, false, null, 524287, null);
    }

    public Configurations(boolean z, boolean z2, @NotNull String str, boolean z3, PollingIntervals pollingIntervals, boolean z4, @NotNull RatingMode ratingMode, long j2, boolean z5, boolean z6, @NotNull DeliverySpeedMode deliverySpeedMode, @NotNull Map<String, Boolean> map, @NotNull AddressEditState addressEditState, float f2, @NotNull String str2, boolean z7, MapViewInfo mapViewInfo, boolean z8, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.is_de_trackable = z;
        this.show_map = z2;
        this.map_image_id = str;
        this.show_de_path = z3;
        this.polling = pollingIntervals;
        this.show_rating_info = z4;
        this.rating_mode = ratingMode;
        this.pn_sound_max_count = j2;
        this.is_de_cx_conversation_allowed = z5;
        this.is_de_cx_conversation_enabled = z6;
        this.delivery_speed_mode = deliverySpeedMode;
        this.address_edit_state = addressEditState;
        this.address_edit_permissible_radius = f2;
        this.order_delivered_image_id = str2;
        this.show_batched_order_marker = z7;
        this.map_view_info = mapViewInfo;
        this.show_edit_option = z8;
        this.experiment_enabled = Internal.immutableCopyOf("experiment_enabled", map);
    }
}
