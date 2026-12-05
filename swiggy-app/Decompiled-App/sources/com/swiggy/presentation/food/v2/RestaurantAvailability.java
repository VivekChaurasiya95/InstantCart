package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bw\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\r\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b \u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantAvailability;", "Lcom/squareup/wire/Message;", "", "", "next_close_message", "next_open_time_message", "next_open_message", "next_close_time", "next_open_time", "closed_reason", "close_message", "", "visibility", "opened", "Lcom/swiggy/presentation/food/v2/RestaurantClosedMeta;", "restaurant_closed_meta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/swiggy/presentation/food/v2/RestaurantClosedMeta;Lokio/ByteString;)V", "Ljava/lang/String;", "getNext_close_message", "()Ljava/lang/String;", "getNext_open_time_message", "getNext_open_message", "getNext_close_time", "getNext_open_time", "getClosed_reason", "getClose_message", "Z", "getVisibility", "()Z", "getOpened", "Lcom/swiggy/presentation/food/v2/RestaurantClosedMeta;", "getRestaurant_closed_meta", "()Lcom/swiggy/presentation/food/v2/RestaurantClosedMeta;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantAvailability extends Message {

    @NotNull
    public static final ProtoAdapter<RestaurantAvailability> ADAPTER = new w9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RestaurantAvailability.class), "type.googleapis.com/swiggy.presentation.food.v2.RestaurantAvailability", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "closeMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String close_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "closedReason", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String closed_reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "nextCloseMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String next_close_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "nextCloseTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String next_close_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "nextOpenMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String next_open_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "nextOpenTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String next_open_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "nextOpenTimeMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String next_open_time_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final boolean opened;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantClosedMeta#ADAPTER", jsonName = "restaurantClosedMeta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final RestaurantClosedMeta restaurant_closed_meta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final boolean visibility;

    public /* synthetic */ RestaurantAvailability(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2, RestaurantClosedMeta restaurantClosedMeta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6, (i2 & 64) != 0 ? "" : str7, (i2 & 128) != 0 ? false : z, (i2 & 256) != 0 ? false : z2, (i2 & 512) != 0 ? null : restaurantClosedMeta, (i2 & 1024) != 0 ? ByteString.f88811d : byteString);
    }

    public static RestaurantAvailability a(RestaurantAvailability restaurantAvailability, RestaurantClosedMeta restaurantClosedMeta, ByteString byteString) {
        String str = restaurantAvailability.next_close_message;
        String str2 = restaurantAvailability.next_open_time_message;
        String str3 = restaurantAvailability.next_open_message;
        String str4 = restaurantAvailability.next_close_time;
        String str5 = restaurantAvailability.next_open_time;
        String str6 = restaurantAvailability.closed_reason;
        String str7 = restaurantAvailability.close_message;
        boolean z = restaurantAvailability.visibility;
        boolean z2 = restaurantAvailability.opened;
        restaurantAvailability.getClass();
        return new RestaurantAvailability(str, str2, str3, str4, str5, str6, str7, z, z2, restaurantClosedMeta, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RestaurantAvailability)) {
            return false;
        }
        RestaurantAvailability restaurantAvailability = (RestaurantAvailability) obj;
        return Intrinsics.e(unknownFields(), restaurantAvailability.unknownFields()) && Intrinsics.e(this.next_close_message, restaurantAvailability.next_close_message) && Intrinsics.e(this.next_open_time_message, restaurantAvailability.next_open_time_message) && Intrinsics.e(this.next_open_message, restaurantAvailability.next_open_message) && Intrinsics.e(this.next_close_time, restaurantAvailability.next_close_time) && Intrinsics.e(this.next_open_time, restaurantAvailability.next_open_time) && Intrinsics.e(this.closed_reason, restaurantAvailability.closed_reason) && Intrinsics.e(this.close_message, restaurantAvailability.close_message) && this.visibility == restaurantAvailability.visibility && this.opened == restaurantAvailability.opened && Intrinsics.e(this.restaurant_closed_meta, restaurantAvailability.restaurant_closed_meta);
    }

    @NotNull
    public final String getClose_message() {
        return this.close_message;
    }

    @NotNull
    public final String getClosed_reason() {
        return this.closed_reason;
    }

    @NotNull
    public final String getNext_close_message() {
        return this.next_close_message;
    }

    @NotNull
    public final String getNext_close_time() {
        return this.next_close_time;
    }

    @NotNull
    public final String getNext_open_message() {
        return this.next_open_message;
    }

    @NotNull
    public final String getNext_open_time() {
        return this.next_open_time;
    }

    @NotNull
    public final String getNext_open_time_message() {
        return this.next_open_time_message;
    }

    public final boolean getOpened() {
        return this.opened;
    }

    public final RestaurantClosedMeta getRestaurant_closed_meta() {
        return this.restaurant_closed_meta;
    }

    public final boolean getVisibility() {
        return this.visibility;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = defpackage.w.c(defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.next_close_message), 37, this.next_open_time_message), 37, this.next_open_message), 37, this.next_close_time), 37, this.next_open_time), 37, this.closed_reason), 37, this.close_message), 37, this.visibility), 37, this.opened);
        RestaurantClosedMeta restaurantClosedMeta = this.restaurant_closed_meta;
        int iHashCode = iC + (restaurantClosedMeta != null ? restaurantClosedMeta.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("next_close_message=", Internal.sanitize(this.next_close_message), arrayList);
        com.google.android.gms.internal.ads.a.v("next_open_time_message=", Internal.sanitize(this.next_open_time_message), arrayList);
        com.google.android.gms.internal.ads.a.v("next_open_message=", Internal.sanitize(this.next_open_message), arrayList);
        com.google.android.gms.internal.ads.a.v("next_close_time=", Internal.sanitize(this.next_close_time), arrayList);
        com.google.android.gms.internal.ads.a.v("next_open_time=", Internal.sanitize(this.next_open_time), arrayList);
        com.google.android.gms.internal.ads.a.v("closed_reason=", Internal.sanitize(this.closed_reason), arrayList);
        com.google.android.gms.internal.ads.a.v("close_message=", Internal.sanitize(this.close_message), arrayList);
        com.appsflyer.internal.k.y("visibility=", arrayList, this.visibility);
        com.appsflyer.internal.k.y("opened=", arrayList, this.opened);
        RestaurantClosedMeta restaurantClosedMeta = this.restaurant_closed_meta;
        if (restaurantClosedMeta != null) {
            arrayList.add("restaurant_closed_meta=" + restaurantClosedMeta);
        }
        return CollectionsKt.b0(arrayList, ", ", "RestaurantAvailability{", "}", null, 56);
    }

    public RestaurantAvailability() {
        this(null, null, null, null, null, null, null, false, false, null, null, 2047, null);
    }

    public RestaurantAvailability(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, boolean z, boolean z2, RestaurantClosedMeta restaurantClosedMeta, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.next_close_message = str;
        this.next_open_time_message = str2;
        this.next_open_message = str3;
        this.next_close_time = str4;
        this.next_open_time = str5;
        this.closed_reason = str6;
        this.close_message = str7;
        this.visibility = z;
        this.opened = z2;
        this.restaurant_closed_meta = restaurantClosedMeta;
    }
}
