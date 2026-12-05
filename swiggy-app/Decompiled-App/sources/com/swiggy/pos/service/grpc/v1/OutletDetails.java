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
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BG\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/OutletDetails;", "Lcom/squareup/wire/Message;", "", "Lcom/google/type/LatLng;", FirebaseAnalytics.Param.LOCATION, "Lcom/swiggy/pos/service/grpc/v1/Annotation;", "annotation_", "", "contact_number", "outlet_id", "image_url", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/google/type/LatLng;Lcom/swiggy/pos/service/grpc/v1/Annotation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/google/type/LatLng;", "getLocation", "()Lcom/google/type/LatLng;", "Lcom/swiggy/pos/service/grpc/v1/Annotation;", "getAnnotation_", "()Lcom/swiggy/pos/service/grpc/v1/Annotation;", "Ljava/lang/String;", "getContact_number", "()Ljava/lang/String;", "getOutlet_id", "getImage_url", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OutletDetails extends Message {

    @NotNull
    public static final ProtoAdapter<OutletDetails> ADAPTER = new c0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OutletDetails.class), "type.googleapis.com/swiggy.pos.service.grpc.v1.OutletDetails", Syntax.PROTO_3, null, "swiggy/pos/service/grpc/v1/track_order.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.pos.service.grpc.v1.Annotation#ADAPTER", declaredName = "annotation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Annotation annotation_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "contactNumber", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String contact_number;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String image_url;

    @WireField(adapter = "com.google.type.LatLng#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final LatLng location;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "outletId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String outlet_id;

    public /* synthetic */ OutletDetails(LatLng latLng, Annotation annotation, String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : latLng, (i2 & 2) != 0 ? null : annotation, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static OutletDetails a(OutletDetails outletDetails, LatLng latLng, Annotation annotation, ByteString byteString) {
        String str = outletDetails.contact_number;
        String str2 = outletDetails.outlet_id;
        String str3 = outletDetails.image_url;
        outletDetails.getClass();
        return new OutletDetails(latLng, annotation, str, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OutletDetails)) {
            return false;
        }
        OutletDetails outletDetails = (OutletDetails) obj;
        return Intrinsics.e(unknownFields(), outletDetails.unknownFields()) && Intrinsics.e(this.location, outletDetails.location) && Intrinsics.e(this.annotation_, outletDetails.annotation_) && Intrinsics.e(this.contact_number, outletDetails.contact_number) && Intrinsics.e(this.outlet_id, outletDetails.outlet_id) && Intrinsics.e(this.image_url, outletDetails.image_url);
    }

    public final Annotation getAnnotation_() {
        return this.annotation_;
    }

    @NotNull
    public final String getContact_number() {
        return this.contact_number;
    }

    @NotNull
    public final String getImage_url() {
        return this.image_url;
    }

    public final LatLng getLocation() {
        return this.location;
    }

    @NotNull
    public final String getOutlet_id() {
        return this.outlet_id;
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
        int iHashCode3 = this.image_url.hashCode() + defpackage.w.b(defpackage.w.b((iHashCode2 + (annotation != null ? annotation.hashCode() : 0)) * 37, 37, this.contact_number), 37, this.outlet_id);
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
        com.google.android.gms.internal.ads.a.v("contact_number=", Internal.sanitize(this.contact_number), arrayList);
        com.google.android.gms.internal.ads.a.v("outlet_id=", Internal.sanitize(this.outlet_id), arrayList);
        com.google.android.gms.internal.ads.a.v("image_url=", Internal.sanitize(this.image_url), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "OutletDetails{", "}", null, 56);
    }

    public OutletDetails() {
        this(null, null, null, null, null, null, 63, null);
    }

    public OutletDetails(LatLng latLng, Annotation annotation, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.location = latLng;
        this.annotation_ = annotation;
        this.contact_number = str;
        this.outlet_id = str2;
        this.image_url = str3;
    }
}
