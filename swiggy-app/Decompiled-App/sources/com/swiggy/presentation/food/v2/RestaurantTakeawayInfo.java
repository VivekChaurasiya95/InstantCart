package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.oldapi.models.FeeDetail;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantTakeawayInfo;", "Lcom/squareup/wire/Message;", "", "", "prep_time_string", "distance_string", "prep_time", FeeDetail.FEE_TYPE_LONG_DISTANCE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getPrep_time_string", "()Ljava/lang/String;", "getDistance_string", "getPrep_time", "getDistance", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantTakeawayInfo extends Message {

    @NotNull
    public static final ProtoAdapter<RestaurantTakeawayInfo> ADAPTER = new sa(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RestaurantTakeawayInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.RestaurantTakeawayInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String distance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "distanceString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String distance_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "prepTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String prep_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "prepTimeString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String prep_time_string;

    public /* synthetic */ RestaurantTakeawayInfo(String str, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static RestaurantTakeawayInfo a(RestaurantTakeawayInfo restaurantTakeawayInfo, ByteString byteString) {
        String str = restaurantTakeawayInfo.prep_time_string;
        String str2 = restaurantTakeawayInfo.distance_string;
        String str3 = restaurantTakeawayInfo.prep_time;
        String str4 = restaurantTakeawayInfo.distance;
        restaurantTakeawayInfo.getClass();
        return new RestaurantTakeawayInfo(str, str2, str3, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RestaurantTakeawayInfo)) {
            return false;
        }
        RestaurantTakeawayInfo restaurantTakeawayInfo = (RestaurantTakeawayInfo) obj;
        return Intrinsics.e(unknownFields(), restaurantTakeawayInfo.unknownFields()) && Intrinsics.e(this.prep_time_string, restaurantTakeawayInfo.prep_time_string) && Intrinsics.e(this.distance_string, restaurantTakeawayInfo.distance_string) && Intrinsics.e(this.prep_time, restaurantTakeawayInfo.prep_time) && Intrinsics.e(this.distance, restaurantTakeawayInfo.distance);
    }

    @NotNull
    public final String getDistance() {
        return this.distance;
    }

    @NotNull
    public final String getDistance_string() {
        return this.distance_string;
    }

    @NotNull
    public final String getPrep_time() {
        return this.prep_time;
    }

    @NotNull
    public final String getPrep_time_string() {
        return this.prep_time_string;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.distance.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.prep_time_string), 37, this.distance_string), 37, this.prep_time);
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
        com.google.android.gms.internal.ads.a.v("prep_time_string=", Internal.sanitize(this.prep_time_string), arrayList);
        com.google.android.gms.internal.ads.a.v("distance_string=", Internal.sanitize(this.distance_string), arrayList);
        com.google.android.gms.internal.ads.a.v("prep_time=", Internal.sanitize(this.prep_time), arrayList);
        com.google.android.gms.internal.ads.a.v("distance=", Internal.sanitize(this.distance), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "RestaurantTakeawayInfo{", "}", null, 56);
    }

    public RestaurantTakeawayInfo() {
        this(null, null, null, null, null, 31, null);
    }

    public RestaurantTakeawayInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.prep_time_string = str;
        this.distance_string = str2;
        this.prep_time = str3;
        this.distance = str4;
    }
}
