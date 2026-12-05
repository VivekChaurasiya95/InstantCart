package com.swiggy.presentation.food.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0004FGHIBÇ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b(\u0010'R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b)\u0010'R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b0\u0010$R\u001a\u0010\u000e\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010*\u001a\u0004\b1\u0010,R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00105\u001a\u0004\b6\u00107R\u001a\u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00108\u001a\u0004\b9\u0010:R\u001a\u0010\u0015\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010-\u001a\u0004\b;\u0010/R\u001a\u0010\u0016\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010-\u001a\u0004\b<\u0010/R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u0019\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010%\u001a\u0004\b@\u0010'R\u001a\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\"\u001a\u0004\bA\u0010$R\u001a\u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\"\u001a\u0004\bB\u0010$R\u001a\u0010\u001d\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010C\u001a\u0004\bD\u0010E¨\u0006J"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla;", "Lcom/squareup/wire/Message;", "", "", CollectionLinkProcessor.QUERY_PARAM_REST_ID, "", "delivery_time", "min_delivery_time", "max_delivery_time", "", "last_mile_travel", "", "thirty_min_or_free", "serviceability", "stress_factor", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason;", "non_serviceable_reason", "Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode;", "rain_mode", "Lcom/swiggy/presentation/food/v2/RestaurantSla$LongDistance;", "long_distance", "preferential_service", "batchable", "Lcom/swiggy/presentation/food/v2/Surge;", "surge", "zone_id", "sla_string", "last_mile_travel_string", "Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType;", "icon_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;IIIFZLjava/lang/String;FLcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason;Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode;Lcom/swiggy/presentation/food/v2/RestaurantSla$LongDistance;ZZLcom/swiggy/presentation/food/v2/Surge;ILjava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType;Lokio/ByteString;)V", "Ljava/lang/String;", "getRestaurant_id", "()Ljava/lang/String;", "I", "getDelivery_time", "()I", "getMin_delivery_time", "getMax_delivery_time", "F", "getLast_mile_travel", "()F", "Z", "getThirty_min_or_free", "()Z", "getServiceability", "getStress_factor", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason;", "getNon_serviceable_reason", "()Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode;", "getRain_mode", "()Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$LongDistance;", "getLong_distance", "()Lcom/swiggy/presentation/food/v2/RestaurantSla$LongDistance;", "getPreferential_service", "getBatchable", "Lcom/swiggy/presentation/food/v2/Surge;", "getSurge", "()Lcom/swiggy/presentation/food/v2/Surge;", "getZone_id", "getSla_string", "getLast_mile_travel_string", "Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType;", "getIcon_type", "()Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType;", "IconType", "NonServiceableReason", "RainMode", "LongDistance", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantSla extends Message {

    @NotNull
    public static final ProtoAdapter<RestaurantSla> ADAPTER = new ma(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RestaurantSla.class), "type.googleapis.com/swiggy.presentation.food.v2.RestaurantSla", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final boolean batchable;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "deliveryTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int delivery_time;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantSla$IconType#ADAPTER", jsonName = "iconType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    @NotNull
    private final IconType icon_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "lastMileTravel", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final float last_mile_travel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lastMileTravelString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    @NotNull
    private final String last_mile_travel_string;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantSla$LongDistance#ADAPTER", jsonName = "longDistance", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final LongDistance long_distance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxDeliveryTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int max_delivery_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "minDeliveryTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int min_delivery_time;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantSla$NonServiceableReason#ADAPTER", jsonName = "nonServiceableReason", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final NonServiceableReason non_serviceable_reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "preferentialService", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final boolean preferential_service;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantSla$RainMode#ADAPTER", jsonName = "rainMode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final RainMode rain_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String restaurant_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String serviceability;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "slaString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    @NotNull
    private final String sla_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "stressFactor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final float stress_factor;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Surge#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final Surge surge;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "thirtyMinOrFree", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean thirty_min_or_free;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "zoneId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final int zone_id;

    public /* synthetic */ RestaurantSla(String str, int i2, int i3, int i4, float f2, boolean z, String str2, float f3, NonServiceableReason nonServiceableReason, RainMode rainMode, LongDistance longDistance, boolean z2, boolean z3, Surge surge, int i5, String str3, String str4, IconType iconType, ByteString byteString, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? "" : str, (i6 & 2) != 0 ? 0 : i2, (i6 & 4) != 0 ? 0 : i3, (i6 & 8) != 0 ? 0 : i4, (i6 & 16) != 0 ? 0.0f : f2, (i6 & 32) != 0 ? false : z, (i6 & 64) != 0 ? "" : str2, (i6 & 128) == 0 ? f3 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (i6 & 256) != 0 ? NonServiceableReason.NON_SERVICEABLE_REASON_INVALID.INSTANCE : nonServiceableReason, (i6 & 512) != 0 ? RainMode.RAIN_MODE_INVALID.INSTANCE : rainMode, (i6 & 1024) != 0 ? LongDistance.LONG_DISTANCE_INVALID.INSTANCE : longDistance, (i6 & Barcode.FORMAT_PDF417) != 0 ? false : z2, (i6 & 4096) != 0 ? false : z3, (i6 & 8192) != 0 ? null : surge, (i6 & 16384) != 0 ? 0 : i5, (i6 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? "" : str3, (i6 & Streams.DEFAULT_BUFFER_SIZE) == 0 ? str4 : "", (i6 & 131072) != 0 ? IconType.ICON_TYPE_INVALID.INSTANCE : iconType, (i6 & 262144) != 0 ? ByteString.f88811d : byteString);
    }

    public static RestaurantSla a(RestaurantSla restaurantSla, Surge surge, ByteString byteString) {
        String str = restaurantSla.restaurant_id;
        int i2 = restaurantSla.delivery_time;
        int i3 = restaurantSla.min_delivery_time;
        int i4 = restaurantSla.max_delivery_time;
        float f2 = restaurantSla.last_mile_travel;
        boolean z = restaurantSla.thirty_min_or_free;
        String str2 = restaurantSla.serviceability;
        float f3 = restaurantSla.stress_factor;
        NonServiceableReason nonServiceableReason = restaurantSla.non_serviceable_reason;
        RainMode rainMode = restaurantSla.rain_mode;
        LongDistance longDistance = restaurantSla.long_distance;
        boolean z2 = restaurantSla.preferential_service;
        boolean z3 = restaurantSla.batchable;
        int i5 = restaurantSla.zone_id;
        String str3 = restaurantSla.sla_string;
        String str4 = restaurantSla.last_mile_travel_string;
        IconType iconType = restaurantSla.icon_type;
        restaurantSla.getClass();
        return new RestaurantSla(str, i2, i3, i4, f2, z, str2, f3, nonServiceableReason, rainMode, longDistance, z2, z3, surge, i5, str3, str4, iconType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RestaurantSla)) {
            return false;
        }
        RestaurantSla restaurantSla = (RestaurantSla) obj;
        return Intrinsics.e(unknownFields(), restaurantSla.unknownFields()) && Intrinsics.e(this.restaurant_id, restaurantSla.restaurant_id) && this.delivery_time == restaurantSla.delivery_time && this.min_delivery_time == restaurantSla.min_delivery_time && this.max_delivery_time == restaurantSla.max_delivery_time && this.last_mile_travel == restaurantSla.last_mile_travel && this.thirty_min_or_free == restaurantSla.thirty_min_or_free && Intrinsics.e(this.serviceability, restaurantSla.serviceability) && this.stress_factor == restaurantSla.stress_factor && Intrinsics.e(this.non_serviceable_reason, restaurantSla.non_serviceable_reason) && Intrinsics.e(this.rain_mode, restaurantSla.rain_mode) && Intrinsics.e(this.long_distance, restaurantSla.long_distance) && this.preferential_service == restaurantSla.preferential_service && this.batchable == restaurantSla.batchable && Intrinsics.e(this.surge, restaurantSla.surge) && this.zone_id == restaurantSla.zone_id && Intrinsics.e(this.sla_string, restaurantSla.sla_string) && Intrinsics.e(this.last_mile_travel_string, restaurantSla.last_mile_travel_string) && Intrinsics.e(this.icon_type, restaurantSla.icon_type);
    }

    public final boolean getBatchable() {
        return this.batchable;
    }

    public final int getDelivery_time() {
        return this.delivery_time;
    }

    @NotNull
    public final IconType getIcon_type() {
        return this.icon_type;
    }

    public final float getLast_mile_travel() {
        return this.last_mile_travel;
    }

    @NotNull
    public final String getLast_mile_travel_string() {
        return this.last_mile_travel_string;
    }

    @NotNull
    public final LongDistance getLong_distance() {
        return this.long_distance;
    }

    public final int getMax_delivery_time() {
        return this.max_delivery_time;
    }

    public final int getMin_delivery_time() {
        return this.min_delivery_time;
    }

    @NotNull
    public final NonServiceableReason getNon_serviceable_reason() {
        return this.non_serviceable_reason;
    }

    public final boolean getPreferential_service() {
        return this.preferential_service;
    }

    @NotNull
    public final RainMode getRain_mode() {
        return this.rain_mode;
    }

    @NotNull
    public final String getRestaurant_id() {
        return this.restaurant_id;
    }

    @NotNull
    public final String getServiceability() {
        return this.serviceability;
    }

    @NotNull
    public final String getSla_string() {
        return this.sla_string;
    }

    public final float getStress_factor() {
        return this.stress_factor;
    }

    public final Surge getSurge() {
        return this.surge;
    }

    public final boolean getThirty_min_or_free() {
        return this.thirty_min_or_free;
    }

    public final int getZone_id() {
        return this.zone_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = defpackage.w.c(defpackage.w.c((this.long_distance.hashCode() + ((this.rain_mode.hashCode() + ((this.non_serviceable_reason.hashCode() + androidx.appcompat.widget.a1.c(this.stress_factor, defpackage.w.b(defpackage.w.c(androidx.appcompat.widget.a1.c(this.last_mile_travel, androidx.camera.camera2.internal.l.b(this.max_delivery_time, androidx.camera.camera2.internal.l.b(this.min_delivery_time, androidx.camera.camera2.internal.l.b(this.delivery_time, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.restaurant_id), 37), 37), 37), 37), 37, this.thirty_min_or_free), 37, this.serviceability), 37)) * 37)) * 37)) * 37, 37, this.preferential_service), 37, this.batchable);
        Surge surge = this.surge;
        int iHashCode = this.icon_type.hashCode() + defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.zone_id, (iC + (surge != null ? surge.hashCode() : 0)) * 37, 37), 37, this.sla_string), 37, this.last_mile_travel_string);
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
        com.google.android.gms.internal.ads.a.v("restaurant_id=", Internal.sanitize(this.restaurant_id), arrayList);
        com.appsflyer.internal.k.q(this.delivery_time, "delivery_time=", arrayList);
        com.appsflyer.internal.k.q(this.min_delivery_time, "min_delivery_time=", arrayList);
        com.appsflyer.internal.k.q(this.max_delivery_time, "max_delivery_time=", arrayList);
        com.google.android.gms.internal.ads.a.p("last_mile_travel=", this.last_mile_travel, arrayList);
        com.appsflyer.internal.k.y("thirty_min_or_free=", arrayList, this.thirty_min_or_free);
        com.google.android.gms.internal.ads.a.v("serviceability=", Internal.sanitize(this.serviceability), arrayList);
        com.google.android.gms.internal.ads.a.p("stress_factor=", this.stress_factor, arrayList);
        arrayList.add("non_serviceable_reason=" + this.non_serviceable_reason);
        arrayList.add("rain_mode=" + this.rain_mode);
        arrayList.add("long_distance=" + this.long_distance);
        com.appsflyer.internal.k.y("preferential_service=", arrayList, this.preferential_service);
        com.appsflyer.internal.k.y("batchable=", arrayList, this.batchable);
        Surge surge = this.surge;
        if (surge != null) {
            arrayList.add("surge=" + surge);
        }
        com.appsflyer.internal.k.q(this.zone_id, "zone_id=", arrayList);
        com.google.android.gms.internal.ads.a.v("sla_string=", Internal.sanitize(this.sla_string), arrayList);
        com.google.android.gms.internal.ads.a.v("last_mile_travel_string=", Internal.sanitize(this.last_mile_travel_string), arrayList);
        arrayList.add("icon_type=" + this.icon_type);
        return CollectionsKt.b0(arrayList, ", ", "RestaurantSla{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ICON_TYPE_INVALID", "ICON_TYPE_EMPTY", "ICON_TYPE_BOLT", "ICON_TYPE_EXPRESS", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType$ICON_TYPE_BOLT;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType$ICON_TYPE_EMPTY;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType$ICON_TYPE_EXPRESS;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType$ICON_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class IconType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<IconType> ADAPTER = new na(kotlin.jvm.internal.q.a(IconType.class), Syntax.PROTO_3, ICON_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27121a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static IconType a(int i2) {
                if (i2 == 0) {
                    return ICON_TYPE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return ICON_TYPE_EMPTY.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : ICON_TYPE_EXPRESS.INSTANCE;
                }
                return ICON_TYPE_BOLT.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType$ICON_TYPE_BOLT;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ICON_TYPE_BOLT extends IconType {

            @NotNull
            public static final ICON_TYPE_BOLT INSTANCE = new ICON_TYPE_BOLT();

            private ICON_TYPE_BOLT() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ICON_TYPE_BOLT);
            }

            public final int hashCode() {
                return -1811558525;
            }

            public final String toString() {
                return "ICON_TYPE_BOLT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType$ICON_TYPE_EMPTY;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ICON_TYPE_EMPTY extends IconType {

            @NotNull
            public static final ICON_TYPE_EMPTY INSTANCE = new ICON_TYPE_EMPTY();

            private ICON_TYPE_EMPTY() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ICON_TYPE_EMPTY);
            }

            public final int hashCode() {
                return -321024513;
            }

            public final String toString() {
                return "ICON_TYPE_EMPTY";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType$ICON_TYPE_EXPRESS;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ICON_TYPE_EXPRESS extends IconType {

            @NotNull
            public static final ICON_TYPE_EXPRESS INSTANCE = new ICON_TYPE_EXPRESS();

            private ICON_TYPE_EXPRESS() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ICON_TYPE_EXPRESS);
            }

            public final int hashCode() {
                return 1047932834;
            }

            public final String toString() {
                return "ICON_TYPE_EXPRESS";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType$ICON_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ICON_TYPE_INVALID extends IconType {

            @NotNull
            public static final ICON_TYPE_INVALID INSTANCE = new ICON_TYPE_INVALID();

            private ICON_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ICON_TYPE_INVALID);
            }

            public final int hashCode() {
                return 21729833;
            }

            public final String toString() {
                return "ICON_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$IconType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends IconType {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.presentation.food.v2.RestaurantSla.IconType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27124a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private IconType(int i2) {
            this.f27121a = i2;
        }

        @NotNull
        public static final IconType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27124a() {
            return this.f27121a;
        }

        public /* synthetic */ IconType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$LongDistance;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "LONG_DISTANCE_INVALID", "LONG_DISTANCE_NOT_LONG_DISTANCE", "LONG_DISTANCE_IT_IS_LONG_DISTANCE", "Unrecognized", "Lcom/swiggy/presentation/food/v2/RestaurantSla$LongDistance$LONG_DISTANCE_INVALID;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$LongDistance$LONG_DISTANCE_IT_IS_LONG_DISTANCE;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$LongDistance$LONG_DISTANCE_NOT_LONG_DISTANCE;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$LongDistance$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class LongDistance implements WireEnum {

        @NotNull
        public static final ProtoAdapter<LongDistance> ADAPTER = new oa(kotlin.jvm.internal.q.a(LongDistance.class), Syntax.PROTO_3, LONG_DISTANCE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27122a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$LongDistance$LONG_DISTANCE_INVALID;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$LongDistance;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LONG_DISTANCE_INVALID extends LongDistance {

            @NotNull
            public static final LONG_DISTANCE_INVALID INSTANCE = new LONG_DISTANCE_INVALID();

            private LONG_DISTANCE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LONG_DISTANCE_INVALID);
            }

            public final int hashCode() {
                return -710739073;
            }

            public final String toString() {
                return "LONG_DISTANCE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$LongDistance$LONG_DISTANCE_IT_IS_LONG_DISTANCE;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$LongDistance;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LONG_DISTANCE_IT_IS_LONG_DISTANCE extends LongDistance {

            @NotNull
            public static final LONG_DISTANCE_IT_IS_LONG_DISTANCE INSTANCE = new LONG_DISTANCE_IT_IS_LONG_DISTANCE();

            private LONG_DISTANCE_IT_IS_LONG_DISTANCE() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LONG_DISTANCE_IT_IS_LONG_DISTANCE);
            }

            public final int hashCode() {
                return -801588673;
            }

            public final String toString() {
                return "LONG_DISTANCE_IT_IS_LONG_DISTANCE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$LongDistance$LONG_DISTANCE_NOT_LONG_DISTANCE;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$LongDistance;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class LONG_DISTANCE_NOT_LONG_DISTANCE extends LongDistance {

            @NotNull
            public static final LONG_DISTANCE_NOT_LONG_DISTANCE INSTANCE = new LONG_DISTANCE_NOT_LONG_DISTANCE();

            private LONG_DISTANCE_NOT_LONG_DISTANCE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof LONG_DISTANCE_NOT_LONG_DISTANCE);
            }

            public final int hashCode() {
                return 163041652;
            }

            public final String toString() {
                return "LONG_DISTANCE_NOT_LONG_DISTANCE";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$LongDistance$Unrecognized;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$LongDistance;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends LongDistance {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.presentation.food.v2.RestaurantSla.LongDistance, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27124a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private LongDistance(int i2) {
            this.f27122a = i2;
        }

        @NotNull
        public static final LongDistance fromValue(int i2) {
            if (i2 == 0) {
                return LONG_DISTANCE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : LONG_DISTANCE_IT_IS_LONG_DISTANCE.INSTANCE;
            }
            return LONG_DISTANCE_NOT_LONG_DISTANCE.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27124a() {
            return this.f27122a;
        }

        public /* synthetic */ LongDistance(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000f\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u000e\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"¨\u0006#"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "NON_SERVICEABLE_REASON_INVALID", "NON_SERVICEABLE_REASON_LAST_MILE", "NON_SERVICEABLE_REASON_MAX_SLA", "NON_SERVICEABLE_REASON_ITEMS_EXCEED", "NON_SERVICEABLE_REASON_RAIN", "NON_SERVICEABLE_REASON_TEMP_LAST_MILE", "NON_SERVICEABLE_REASON_ZONE_NOT_OPEN", "NON_SERVICEABLE_REASON_RESTAURANT_NOT_OPEN", "NON_SERVICEABLE_REASON_BANNER_FACTOR", "NON_SERVICEABLE_REASON_NON_BATCHABLE_ACTIVE_ORDER", "NON_SERVICEABLE_REASON_BLACK_ZONE", "NON_SERVICEABLE_REASON_SERVICE_DOWN", "NON_SERVICEABLE_REASON_CAPACITY_MAX_OUT", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_BANNER_FACTOR;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_BLACK_ZONE;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_CAPACITY_MAX_OUT;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_INVALID;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_ITEMS_EXCEED;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_LAST_MILE;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_MAX_SLA;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_NON_BATCHABLE_ACTIVE_ORDER;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_RAIN;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_RESTAURANT_NOT_OPEN;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_SERVICE_DOWN;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_TEMP_LAST_MILE;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_ZONE_NOT_OPEN;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class NonServiceableReason implements WireEnum {

        @NotNull
        public static final ProtoAdapter<NonServiceableReason> ADAPTER = new pa(kotlin.jvm.internal.q.a(NonServiceableReason.class), Syntax.PROTO_3, NON_SERVICEABLE_REASON_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27123a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static NonServiceableReason a(int i2) {
                switch (i2) {
                    case 0:
                        return NON_SERVICEABLE_REASON_INVALID.INSTANCE;
                    case 1:
                        return NON_SERVICEABLE_REASON_LAST_MILE.INSTANCE;
                    case 2:
                        return NON_SERVICEABLE_REASON_MAX_SLA.INSTANCE;
                    case 3:
                        return NON_SERVICEABLE_REASON_ITEMS_EXCEED.INSTANCE;
                    case 4:
                        return NON_SERVICEABLE_REASON_RAIN.INSTANCE;
                    case 5:
                        return NON_SERVICEABLE_REASON_TEMP_LAST_MILE.INSTANCE;
                    case 6:
                        return NON_SERVICEABLE_REASON_ZONE_NOT_OPEN.INSTANCE;
                    case 7:
                        return NON_SERVICEABLE_REASON_RESTAURANT_NOT_OPEN.INSTANCE;
                    case 8:
                        return NON_SERVICEABLE_REASON_BANNER_FACTOR.INSTANCE;
                    case 9:
                        return NON_SERVICEABLE_REASON_NON_BATCHABLE_ACTIVE_ORDER.INSTANCE;
                    case 10:
                        return NON_SERVICEABLE_REASON_BLACK_ZONE.INSTANCE;
                    case 11:
                        return NON_SERVICEABLE_REASON_SERVICE_DOWN.INSTANCE;
                    case 12:
                        return NON_SERVICEABLE_REASON_CAPACITY_MAX_OUT.INSTANCE;
                    default:
                        return new Unrecognized(i2);
                }
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_BANNER_FACTOR;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_BANNER_FACTOR extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_BANNER_FACTOR INSTANCE = new NON_SERVICEABLE_REASON_BANNER_FACTOR();

            private NON_SERVICEABLE_REASON_BANNER_FACTOR() {
                super(8, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_BANNER_FACTOR);
            }

            public final int hashCode() {
                return 775082245;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_BANNER_FACTOR";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_BLACK_ZONE;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_BLACK_ZONE extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_BLACK_ZONE INSTANCE = new NON_SERVICEABLE_REASON_BLACK_ZONE();

            private NON_SERVICEABLE_REASON_BLACK_ZONE() {
                super(10, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_BLACK_ZONE);
            }

            public final int hashCode() {
                return 528993193;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_BLACK_ZONE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_CAPACITY_MAX_OUT;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_CAPACITY_MAX_OUT extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_CAPACITY_MAX_OUT INSTANCE = new NON_SERVICEABLE_REASON_CAPACITY_MAX_OUT();

            private NON_SERVICEABLE_REASON_CAPACITY_MAX_OUT() {
                super(12, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_CAPACITY_MAX_OUT);
            }

            public final int hashCode() {
                return 137506059;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_CAPACITY_MAX_OUT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_INVALID;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_INVALID extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_INVALID INSTANCE = new NON_SERVICEABLE_REASON_INVALID();

            private NON_SERVICEABLE_REASON_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_INVALID);
            }

            public final int hashCode() {
                return -591663270;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_ITEMS_EXCEED;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_ITEMS_EXCEED extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_ITEMS_EXCEED INSTANCE = new NON_SERVICEABLE_REASON_ITEMS_EXCEED();

            private NON_SERVICEABLE_REASON_ITEMS_EXCEED() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_ITEMS_EXCEED);
            }

            public final int hashCode() {
                return -247187056;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_ITEMS_EXCEED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_LAST_MILE;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_LAST_MILE extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_LAST_MILE INSTANCE = new NON_SERVICEABLE_REASON_LAST_MILE();

            private NON_SERVICEABLE_REASON_LAST_MILE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_LAST_MILE);
            }

            public final int hashCode() {
                return -1767729951;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_LAST_MILE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_MAX_SLA;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_MAX_SLA extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_MAX_SLA INSTANCE = new NON_SERVICEABLE_REASON_MAX_SLA();

            private NON_SERVICEABLE_REASON_MAX_SLA() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_MAX_SLA);
            }

            public final int hashCode() {
                return -1706047216;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_MAX_SLA";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_NON_BATCHABLE_ACTIVE_ORDER;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_NON_BATCHABLE_ACTIVE_ORDER extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_NON_BATCHABLE_ACTIVE_ORDER INSTANCE = new NON_SERVICEABLE_REASON_NON_BATCHABLE_ACTIVE_ORDER();

            private NON_SERVICEABLE_REASON_NON_BATCHABLE_ACTIVE_ORDER() {
                super(9, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_NON_BATCHABLE_ACTIVE_ORDER);
            }

            public final int hashCode() {
                return -293372145;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_NON_BATCHABLE_ACTIVE_ORDER";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_RAIN;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_RAIN extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_RAIN INSTANCE = new NON_SERVICEABLE_REASON_RAIN();

            private NON_SERVICEABLE_REASON_RAIN() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_RAIN);
            }

            public final int hashCode() {
                return -1411909391;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_RAIN";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_RESTAURANT_NOT_OPEN;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_RESTAURANT_NOT_OPEN extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_RESTAURANT_NOT_OPEN INSTANCE = new NON_SERVICEABLE_REASON_RESTAURANT_NOT_OPEN();

            private NON_SERVICEABLE_REASON_RESTAURANT_NOT_OPEN() {
                super(7, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_RESTAURANT_NOT_OPEN);
            }

            public final int hashCode() {
                return -1176964069;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_RESTAURANT_NOT_OPEN";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_SERVICE_DOWN;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_SERVICE_DOWN extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_SERVICE_DOWN INSTANCE = new NON_SERVICEABLE_REASON_SERVICE_DOWN();

            private NON_SERVICEABLE_REASON_SERVICE_DOWN() {
                super(11, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_SERVICE_DOWN);
            }

            public final int hashCode() {
                return 1264181353;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_SERVICE_DOWN";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_TEMP_LAST_MILE;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_TEMP_LAST_MILE extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_TEMP_LAST_MILE INSTANCE = new NON_SERVICEABLE_REASON_TEMP_LAST_MILE();

            private NON_SERVICEABLE_REASON_TEMP_LAST_MILE() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_TEMP_LAST_MILE);
            }

            public final int hashCode() {
                return 1358912144;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_TEMP_LAST_MILE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$NON_SERVICEABLE_REASON_ZONE_NOT_OPEN;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class NON_SERVICEABLE_REASON_ZONE_NOT_OPEN extends NonServiceableReason {

            @NotNull
            public static final NON_SERVICEABLE_REASON_ZONE_NOT_OPEN INSTANCE = new NON_SERVICEABLE_REASON_ZONE_NOT_OPEN();

            private NON_SERVICEABLE_REASON_ZONE_NOT_OPEN() {
                super(6, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof NON_SERVICEABLE_REASON_ZONE_NOT_OPEN);
            }

            public final int hashCode() {
                return -1707582772;
            }

            public final String toString() {
                return "NON_SERVICEABLE_REASON_ZONE_NOT_OPEN";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason$Unrecognized;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$NonServiceableReason;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends NonServiceableReason {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.presentation.food.v2.RestaurantSla.NonServiceableReason, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27124a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private NonServiceableReason(int i2) {
            this.f27123a = i2;
        }

        @NotNull
        public static final NonServiceableReason fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27124a() {
            return this.f27123a;
        }

        public /* synthetic */ NonServiceableReason(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "RAIN_MODE_INVALID", "RAIN_MODE_NONE", "RAIN_MODE_HEAVY", "RAIN_MODE_LIGHT", "RAIN_MODE_DEFAULT", "RAIN_MODE_EXTREME", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode$RAIN_MODE_DEFAULT;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode$RAIN_MODE_EXTREME;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode$RAIN_MODE_HEAVY;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode$RAIN_MODE_INVALID;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode$RAIN_MODE_LIGHT;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode$RAIN_MODE_NONE;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class RainMode implements WireEnum {

        @NotNull
        public static final ProtoAdapter<RainMode> ADAPTER = new qa(kotlin.jvm.internal.q.a(RainMode.class), Syntax.PROTO_3, RAIN_MODE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27124a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static RainMode a(int i2) {
                if (i2 == 0) {
                    return RAIN_MODE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return RAIN_MODE_NONE.INSTANCE;
                }
                if (i2 == 2) {
                    return RAIN_MODE_HEAVY.INSTANCE;
                }
                if (i2 == 3) {
                    return RAIN_MODE_LIGHT.INSTANCE;
                }
                if (i2 != 4) {
                    return i2 != 5 ? new Unrecognized(i2) : RAIN_MODE_EXTREME.INSTANCE;
                }
                return RAIN_MODE_DEFAULT.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode$RAIN_MODE_DEFAULT;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RAIN_MODE_DEFAULT extends RainMode {

            @NotNull
            public static final RAIN_MODE_DEFAULT INSTANCE = new RAIN_MODE_DEFAULT();

            private RAIN_MODE_DEFAULT() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RAIN_MODE_DEFAULT);
            }

            public final int hashCode() {
                return 2131130277;
            }

            public final String toString() {
                return "RAIN_MODE_DEFAULT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode$RAIN_MODE_EXTREME;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RAIN_MODE_EXTREME extends RainMode {

            @NotNull
            public static final RAIN_MODE_EXTREME INSTANCE = new RAIN_MODE_EXTREME();

            private RAIN_MODE_EXTREME() {
                super(5, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RAIN_MODE_EXTREME);
            }

            public final int hashCode() {
                return -718959088;
            }

            public final String toString() {
                return "RAIN_MODE_EXTREME";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode$RAIN_MODE_HEAVY;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RAIN_MODE_HEAVY extends RainMode {

            @NotNull
            public static final RAIN_MODE_HEAVY INSTANCE = new RAIN_MODE_HEAVY();

            private RAIN_MODE_HEAVY() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RAIN_MODE_HEAVY);
            }

            public final int hashCode() {
                return -280125653;
            }

            public final String toString() {
                return "RAIN_MODE_HEAVY";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode$RAIN_MODE_INVALID;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RAIN_MODE_INVALID extends RainMode {

            @NotNull
            public static final RAIN_MODE_INVALID INSTANCE = new RAIN_MODE_INVALID();

            private RAIN_MODE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RAIN_MODE_INVALID);
            }

            public final int hashCode() {
                return -1748855973;
            }

            public final String toString() {
                return "RAIN_MODE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode$RAIN_MODE_LIGHT;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RAIN_MODE_LIGHT extends RainMode {

            @NotNull
            public static final RAIN_MODE_LIGHT INSTANCE = new RAIN_MODE_LIGHT();

            private RAIN_MODE_LIGHT() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RAIN_MODE_LIGHT);
            }

            public final int hashCode() {
                return -276307078;
            }

            public final String toString() {
                return "RAIN_MODE_LIGHT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode$RAIN_MODE_NONE;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RAIN_MODE_NONE extends RainMode {

            @NotNull
            public static final RAIN_MODE_NONE INSTANCE = new RAIN_MODE_NONE();

            private RAIN_MODE_NONE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RAIN_MODE_NONE);
            }

            public final int hashCode() {
                return 268247092;
            }

            public final String toString() {
                return "RAIN_MODE_NONE";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode$Unrecognized;", "Lcom/swiggy/presentation/food/v2/RestaurantSla$RainMode;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends RainMode {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.presentation.food.v2.RestaurantSla.RainMode, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27124a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private RainMode(int i2) {
            this.f27124a = i2;
        }

        @NotNull
        public static final RainMode fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27124a() {
            return this.f27124a;
        }

        public /* synthetic */ RainMode(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public RestaurantSla() {
        this(null, 0, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, false, null, 0, null, null, null, null, 524287, null);
    }

    public RestaurantSla(@NotNull String str, int i2, int i3, int i4, float f2, boolean z, @NotNull String str2, float f3, @NotNull NonServiceableReason nonServiceableReason, @NotNull RainMode rainMode, @NotNull LongDistance longDistance, boolean z2, boolean z3, Surge surge, int i5, @NotNull String str3, @NotNull String str4, @NotNull IconType iconType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.restaurant_id = str;
        this.delivery_time = i2;
        this.min_delivery_time = i3;
        this.max_delivery_time = i4;
        this.last_mile_travel = f2;
        this.thirty_min_or_free = z;
        this.serviceability = str2;
        this.stress_factor = f3;
        this.non_serviceable_reason = nonServiceableReason;
        this.rain_mode = rainMode;
        this.long_distance = longDistance;
        this.preferential_service = z2;
        this.batchable = z3;
        this.surge = surge;
        this.zone_id = i5;
        this.sla_string = str3;
        this.last_mile_travel_string = str4;
        this.icon_type = iconType;
    }
}
