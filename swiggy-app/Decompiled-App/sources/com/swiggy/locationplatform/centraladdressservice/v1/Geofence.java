package com.swiggy.locationplatform.centraladdressservice.v1;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/Geofence;", "Lcom/squareup/wire/Message;", "", "", "radius_level_1", "radius_level_2", "delivery_radius_level_1", "delivery_radius_level_2", "Lokio/ByteString;", "unknownFields", "<init>", "(DDDDLokio/ByteString;)V", "D", "getRadius_level_1", "()D", "getRadius_level_2", "getDelivery_radius_level_1", "getDelivery_radius_level_2", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Geofence extends Message {

    @NotNull
    public static final ProtoAdapter<Geofence> ADAPTER = new c0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Geofence.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.Geofence", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", jsonName = "deliveryRadiusLevel1", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final double delivery_radius_level_1;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", jsonName = "deliveryRadiusLevel2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final double delivery_radius_level_2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", jsonName = "radiusLevel1", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final double radius_level_1;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", jsonName = "radiusLevel2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final double radius_level_2;

    public /* synthetic */ Geofence(double d2, double d3, double d4, double d5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0d : d2, (i2 & 2) != 0 ? 0.0d : d3, (i2 & 4) != 0 ? 0.0d : d4, (i2 & 8) != 0 ? 0.0d : d5, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static Geofence a(Geofence geofence, ByteString byteString) {
        double d2 = geofence.radius_level_1;
        double d3 = geofence.radius_level_2;
        double d4 = geofence.delivery_radius_level_1;
        double d5 = geofence.delivery_radius_level_2;
        geofence.getClass();
        return new Geofence(d2, d3, d4, d5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Geofence)) {
            return false;
        }
        Geofence geofence = (Geofence) obj;
        return Intrinsics.e(unknownFields(), geofence.unknownFields()) && this.radius_level_1 == geofence.radius_level_1 && this.radius_level_2 == geofence.radius_level_2 && this.delivery_radius_level_1 == geofence.delivery_radius_level_1 && this.delivery_radius_level_2 == geofence.delivery_radius_level_2;
    }

    public final double getDelivery_radius_level_1() {
        return this.delivery_radius_level_1;
    }

    public final double getDelivery_radius_level_2() {
        return this.delivery_radius_level_2;
    }

    public final double getRadius_level_1() {
        return this.radius_level_1;
    }

    public final double getRadius_level_2() {
        return this.radius_level_2;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Double.hashCode(this.delivery_radius_level_2) + androidx.appcompat.widget.a1.b(this.delivery_radius_level_1, androidx.appcompat.widget.a1.b(this.radius_level_2, androidx.appcompat.widget.a1.b(this.radius_level_1, unknownFields().hashCode() * 37, 37), 37), 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.t("radius_level_1=", this.radius_level_1, arrayList);
        com.appsflyer.internal.k.t("radius_level_2=", this.radius_level_2, arrayList);
        com.appsflyer.internal.k.t("delivery_radius_level_1=", this.delivery_radius_level_1, arrayList);
        com.appsflyer.internal.k.t("delivery_radius_level_2=", this.delivery_radius_level_2, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Geofence{", "}", null, 56);
    }

    public Geofence() {
        this(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, 31, null);
    }

    public Geofence(double d2, double d3, double d4, double d5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.radius_level_1 = d2;
        this.radius_level_2 = d3;
        this.delivery_radius_level_1 = d4;
        this.delivery_radius_level_2 = d5;
    }
}
