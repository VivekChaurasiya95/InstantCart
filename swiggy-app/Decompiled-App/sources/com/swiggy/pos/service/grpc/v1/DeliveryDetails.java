package com.swiggy.pos.service.grpc.v1;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.type.LatLng;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bw\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u001a\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u001a\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b \u0010\u001dR\u001a\u0010\u000f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b!\u0010\u001dR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b\"\u0010\u0017R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/DeliveryDetails;", "Lcom/squareup/wire/Message;", "", "Lcom/google/type/LatLng;", FirebaseAnalytics.Param.LOCATION, "Lcom/swiggy/pos/service/grpc/v1/Annotation;", "annotation_", "", "delivery_exec_contact_number", "delivery_exec_image_url", "", "Lcom/swiggy/pos/service/grpc/v1/BatchedDestination;", "batched_destinations", "batched_order_message", "delivery_instruction", "delivery_exec_image_overlay_icon", "location_at_geofence_breach", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/google/type/LatLng;Lcom/swiggy/pos/service/grpc/v1/Annotation;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/type/LatLng;Lokio/ByteString;)V", "Lcom/google/type/LatLng;", "getLocation", "()Lcom/google/type/LatLng;", "Lcom/swiggy/pos/service/grpc/v1/Annotation;", "getAnnotation_", "()Lcom/swiggy/pos/service/grpc/v1/Annotation;", "Ljava/lang/String;", "getDelivery_exec_contact_number", "()Ljava/lang/String;", "getDelivery_exec_image_url", "getBatched_order_message", "getDelivery_instruction", "getDelivery_exec_image_overlay_icon", "getLocation_at_geofence_breach", "Ljava/util/List;", "getBatched_destinations", "()Ljava/util/List;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DeliveryDetails extends Message {

    @NotNull
    public static final ProtoAdapter<DeliveryDetails> ADAPTER = new p(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DeliveryDetails.class), "type.googleapis.com/swiggy.pos.service.grpc.v1.DeliveryDetails", Syntax.PROTO_3, null, "swiggy/pos/service/grpc/v1/track_order.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.Annotation#ADAPTER", declaredName = "annotation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Annotation annotation_;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.BatchedDestination#ADAPTER", jsonName = "batchedDestinations", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<BatchedDestination> batched_destinations;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "batchedOrderMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String batched_order_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "deliveryExecContactNumber", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String delivery_exec_contact_number;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "deliveryExecImageOverlayIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String delivery_exec_image_overlay_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "deliveryExecImageUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String delivery_exec_image_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "deliveryInstruction", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String delivery_instruction;

    @WireField(adapter = "com.google.type.LatLng#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final LatLng location;

    @WireField(adapter = "com.google.type.LatLng#ADAPTER", jsonName = "locationAtGeofenceBreach", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final LatLng location_at_geofence_breach;

    public DeliveryDetails(LatLng latLng, Annotation annotation, String str, String str2, List list, String str3, String str4, String str5, LatLng latLng2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : latLng, (i2 & 2) != 0 ? null : annotation, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? EmptyList.f87280a : list, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? "" : str4, (i2 & 128) != 0 ? "" : str5, (i2 & 256) != 0 ? null : latLng2, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static DeliveryDetails a(DeliveryDetails deliveryDetails, LatLng latLng, Annotation annotation, List list, LatLng latLng2, ByteString byteString) {
        String str = deliveryDetails.delivery_exec_contact_number;
        String str2 = deliveryDetails.delivery_exec_image_url;
        String str3 = deliveryDetails.batched_order_message;
        String str4 = deliveryDetails.delivery_instruction;
        String str5 = deliveryDetails.delivery_exec_image_overlay_icon;
        deliveryDetails.getClass();
        return new DeliveryDetails(latLng, annotation, str, str2, list, str3, str4, str5, latLng2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DeliveryDetails)) {
            return false;
        }
        DeliveryDetails deliveryDetails = (DeliveryDetails) obj;
        return Intrinsics.e(unknownFields(), deliveryDetails.unknownFields()) && Intrinsics.e(this.location, deliveryDetails.location) && Intrinsics.e(this.annotation_, deliveryDetails.annotation_) && Intrinsics.e(this.delivery_exec_contact_number, deliveryDetails.delivery_exec_contact_number) && Intrinsics.e(this.delivery_exec_image_url, deliveryDetails.delivery_exec_image_url) && Intrinsics.e(this.batched_destinations, deliveryDetails.batched_destinations) && Intrinsics.e(this.batched_order_message, deliveryDetails.batched_order_message) && Intrinsics.e(this.delivery_instruction, deliveryDetails.delivery_instruction) && Intrinsics.e(this.delivery_exec_image_overlay_icon, deliveryDetails.delivery_exec_image_overlay_icon) && Intrinsics.e(this.location_at_geofence_breach, deliveryDetails.location_at_geofence_breach);
    }

    public final Annotation getAnnotation_() {
        return this.annotation_;
    }

    @NotNull
    public final List<BatchedDestination> getBatched_destinations() {
        return this.batched_destinations;
    }

    @NotNull
    public final String getBatched_order_message() {
        return this.batched_order_message;
    }

    @NotNull
    public final String getDelivery_exec_contact_number() {
        return this.delivery_exec_contact_number;
    }

    @NotNull
    public final String getDelivery_exec_image_overlay_icon() {
        return this.delivery_exec_image_overlay_icon;
    }

    @NotNull
    public final String getDelivery_exec_image_url() {
        return this.delivery_exec_image_url;
    }

    @NotNull
    public final String getDelivery_instruction() {
        return this.delivery_instruction;
    }

    public final LatLng getLocation() {
        return this.location;
    }

    public final LatLng getLocation_at_geofence_breach() {
        return this.location_at_geofence_breach;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        LatLng latLng = this.location;
        int iHashCode2 = (iHashCode + (latLng != null ? latLng.hashCode() : 0)) * 37;
        Annotation annotation = this.annotation_;
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b((iHashCode2 + (annotation != null ? annotation.hashCode() : 0)) * 37, 37, this.delivery_exec_contact_number), 37, this.delivery_exec_image_url), 37, this.batched_destinations), 37, this.batched_order_message), 37, this.delivery_instruction), 37, this.delivery_exec_image_overlay_icon);
        LatLng latLng2 = this.location_at_geofence_breach;
        int iHashCode3 = iB + (latLng2 != null ? latLng2.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        LatLng latLng = this.location;
        if (latLng != null) {
            arrayList.add("location=" + latLng);
        }
        Annotation annotation = this.annotation_;
        if (annotation != null) {
            arrayList.add("annotation_=" + annotation);
        }
        com.google.android.gms.internal.ads.a.v("delivery_exec_contact_number=", Internal.sanitize(this.delivery_exec_contact_number), arrayList);
        com.google.android.gms.internal.ads.a.v("delivery_exec_image_url=", Internal.sanitize(this.delivery_exec_image_url), arrayList);
        if (!this.batched_destinations.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("batched_destinations=", arrayList, this.batched_destinations);
        }
        com.google.android.gms.internal.ads.a.v("batched_order_message=", Internal.sanitize(this.batched_order_message), arrayList);
        com.google.android.gms.internal.ads.a.v("delivery_instruction=", Internal.sanitize(this.delivery_instruction), arrayList);
        com.google.android.gms.internal.ads.a.v("delivery_exec_image_overlay_icon=", Internal.sanitize(this.delivery_exec_image_overlay_icon), arrayList);
        LatLng latLng2 = this.location_at_geofence_breach;
        if (latLng2 != null) {
            arrayList.add("location_at_geofence_breach=" + latLng2);
        }
        return CollectionsKt.b0(arrayList, ", ", "DeliveryDetails{", "}", null, 56);
    }

    public DeliveryDetails() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public DeliveryDetails(LatLng latLng, Annotation annotation, @NotNull String str, @NotNull String str2, @NotNull List<BatchedDestination> list, @NotNull String str3, @NotNull String str4, @NotNull String str5, LatLng latLng2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.location = latLng;
        this.annotation_ = annotation;
        this.delivery_exec_contact_number = str;
        this.delivery_exec_image_url = str2;
        this.batched_order_message = str3;
        this.delivery_instruction = str4;
        this.delivery_exec_image_overlay_icon = str5;
        this.location_at_geofence_breach = latLng2;
        this.batched_destinations = Internal.immutableCopyOf("batched_destinations", list);
    }
}
