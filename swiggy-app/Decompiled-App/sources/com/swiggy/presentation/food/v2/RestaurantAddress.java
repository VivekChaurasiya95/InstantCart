package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantAddress;", "Lcom/squareup/wire/Message;", "", "", "name", EntityTileTextContainer.AREA, "complete_address", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "getArea", "getComplete_address", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantAddress extends Message {

    @NotNull
    public static final ProtoAdapter<RestaurantAddress> ADAPTER = new t9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RestaurantAddress.class), "type.googleapis.com/swiggy.presentation.food.v2.RestaurantAddress", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant_address.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String area;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "completeAddress", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String complete_address;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String name;

    public /* synthetic */ RestaurantAddress(String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static RestaurantAddress a(RestaurantAddress restaurantAddress, ByteString byteString) {
        String str = restaurantAddress.name;
        String str2 = restaurantAddress.area;
        String str3 = restaurantAddress.complete_address;
        restaurantAddress.getClass();
        return new RestaurantAddress(str, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RestaurantAddress)) {
            return false;
        }
        RestaurantAddress restaurantAddress = (RestaurantAddress) obj;
        return Intrinsics.e(unknownFields(), restaurantAddress.unknownFields()) && Intrinsics.e(this.name, restaurantAddress.name) && Intrinsics.e(this.area, restaurantAddress.area) && Intrinsics.e(this.complete_address, restaurantAddress.complete_address);
    }

    @NotNull
    public final String getArea() {
        return this.area;
    }

    @NotNull
    public final String getComplete_address() {
        return this.complete_address;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.complete_address.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.name), 37, this.area);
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
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        com.google.android.gms.internal.ads.a.v("area=", Internal.sanitize(this.area), arrayList);
        com.google.android.gms.internal.ads.a.v("complete_address=", Internal.sanitize(this.complete_address), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "RestaurantAddress{", "}", null, 56);
    }

    public RestaurantAddress() {
        this(null, null, null, null, 15, null);
    }

    public RestaurantAddress(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = str;
        this.area = str2;
        this.complete_address = str3;
    }
}
