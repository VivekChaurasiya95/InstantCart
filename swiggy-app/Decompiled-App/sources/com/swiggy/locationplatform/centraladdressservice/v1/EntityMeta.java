package com.swiggy.locationplatform.centraladdressservice.v1;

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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/EntityMeta;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/locationplatform/centraladdressservice/v1/RestaurantMeta;", "restaurant_meta", "Lcom/swiggy/locationplatform/centraladdressservice/v1/SouchalayaMeta;", "souchalaya_meta", "Lcom/swiggy/locationplatform/centraladdressservice/v1/HotelMeta;", "hotel_meta", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/locationplatform/centraladdressservice/v1/RestaurantMeta;Lcom/swiggy/locationplatform/centraladdressservice/v1/SouchalayaMeta;Lcom/swiggy/locationplatform/centraladdressservice/v1/HotelMeta;Lokio/ByteString;)V", "Lcom/swiggy/locationplatform/centraladdressservice/v1/RestaurantMeta;", "getRestaurant_meta", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/RestaurantMeta;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/SouchalayaMeta;", "getSouchalaya_meta", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/SouchalayaMeta;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/HotelMeta;", "getHotel_meta", "()Lcom/swiggy/locationplatform/centraladdressservice/v1/HotelMeta;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EntityMeta extends Message {

    @NotNull
    public static final ProtoAdapter<EntityMeta> ADAPTER = new w(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(EntityMeta.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.EntityMeta", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.HotelMeta#ADAPTER", jsonName = "hotelMeta", oneofName = "meta", schemaIndex = 2, tag = 3)
    private final HotelMeta hotel_meta;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.RestaurantMeta#ADAPTER", jsonName = "restaurantMeta", oneofName = "meta", schemaIndex = 0, tag = 1)
    private final RestaurantMeta restaurant_meta;

    @WireField(adapter = "com.swiggy.locationplatform.centraladdressservice.v1.SouchalayaMeta#ADAPTER", jsonName = "souchalayaMeta", oneofName = "meta", schemaIndex = 1, tag = 2)
    private final SouchalayaMeta souchalaya_meta;

    public /* synthetic */ EntityMeta(RestaurantMeta restaurantMeta, SouchalayaMeta souchalayaMeta, HotelMeta hotelMeta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : restaurantMeta, (i2 & 2) != 0 ? null : souchalayaMeta, (i2 & 4) != 0 ? null : hotelMeta, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntityMeta)) {
            return false;
        }
        EntityMeta entityMeta = (EntityMeta) obj;
        return Intrinsics.e(unknownFields(), entityMeta.unknownFields()) && Intrinsics.e(this.restaurant_meta, entityMeta.restaurant_meta) && Intrinsics.e(this.souchalaya_meta, entityMeta.souchalaya_meta) && Intrinsics.e(this.hotel_meta, entityMeta.hotel_meta);
    }

    public final HotelMeta getHotel_meta() {
        return this.hotel_meta;
    }

    public final RestaurantMeta getRestaurant_meta() {
        return this.restaurant_meta;
    }

    public final SouchalayaMeta getSouchalaya_meta() {
        return this.souchalaya_meta;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        RestaurantMeta restaurantMeta = this.restaurant_meta;
        int iHashCode2 = (iHashCode + (restaurantMeta != null ? restaurantMeta.hashCode() : 0)) * 37;
        SouchalayaMeta souchalayaMeta = this.souchalaya_meta;
        int iHashCode3 = (iHashCode2 + (souchalayaMeta != null ? souchalayaMeta.hashCode() : 0)) * 37;
        HotelMeta hotelMeta = this.hotel_meta;
        int iHashCode4 = iHashCode3 + (hotelMeta != null ? hotelMeta.hashCode() : 0);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        RestaurantMeta restaurantMeta = this.restaurant_meta;
        if (restaurantMeta != null) {
            arrayList.add("restaurant_meta=" + restaurantMeta);
        }
        SouchalayaMeta souchalayaMeta = this.souchalaya_meta;
        if (souchalayaMeta != null) {
            arrayList.add("souchalaya_meta=" + souchalayaMeta);
        }
        HotelMeta hotelMeta = this.hotel_meta;
        if (hotelMeta != null) {
            arrayList.add("hotel_meta=" + hotelMeta);
        }
        return CollectionsKt.b0(arrayList, ", ", "EntityMeta{", "}", null, 56);
    }

    public EntityMeta() {
        this(null, null, null, null, 15, null);
    }

    public EntityMeta(RestaurantMeta restaurantMeta, SouchalayaMeta souchalayaMeta, HotelMeta hotelMeta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.restaurant_meta = restaurantMeta;
        this.souchalaya_meta = souchalayaMeta;
        this.hotel_meta = hotelMeta;
        if (Internal.countNonNull(restaurantMeta, souchalayaMeta, hotelMeta) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of restaurant_meta, souchalaya_meta, hotel_meta may be non-null");
        throw null;
    }
}
