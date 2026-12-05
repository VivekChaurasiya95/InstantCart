package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Badges;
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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BK\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantBadges;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/RestaurantImageBadge;", "image_badges", "Lcom/swiggy/presentation/food/v2/RestaurantTextBadge;", "text_badges", "text_extended_badges", "", "flip_duration_in_milli_seconds", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;ILokio/ByteString;)V", "I", "getFlip_duration_in_milli_seconds", "()I", "Ljava/util/List;", "getImage_badges", "()Ljava/util/List;", "getText_badges", "getText_extended_badges", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantBadges extends Message {

    @NotNull
    public static final ProtoAdapter<RestaurantBadges> ADAPTER = new x9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RestaurantBadges.class), "type.googleapis.com/swiggy.presentation.food.v2.RestaurantBadges", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "flipDurationInMilliSeconds", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int flip_duration_in_milli_seconds;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantImageBadge#ADAPTER", jsonName = "imageBadges", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<RestaurantImageBadge> image_badges;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantTextBadge#ADAPTER", jsonName = "textBadges", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<RestaurantTextBadge> text_badges;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantTextBadge#ADAPTER", jsonName = Badges.TEXT_EXTENDED_BADGE, label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<RestaurantTextBadge> text_extended_badges;

    public RestaurantBadges(List list, List list2, List list3, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? EmptyList.f87280a : list, (i3 & 2) != 0 ? EmptyList.f87280a : list2, (i3 & 4) != 0 ? EmptyList.f87280a : list3, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static RestaurantBadges a(RestaurantBadges restaurantBadges, List list, List list2, List list3, ByteString byteString) {
        int i2 = restaurantBadges.flip_duration_in_milli_seconds;
        restaurantBadges.getClass();
        return new RestaurantBadges(list, list2, list3, i2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RestaurantBadges)) {
            return false;
        }
        RestaurantBadges restaurantBadges = (RestaurantBadges) obj;
        return Intrinsics.e(unknownFields(), restaurantBadges.unknownFields()) && Intrinsics.e(this.image_badges, restaurantBadges.image_badges) && Intrinsics.e(this.text_badges, restaurantBadges.text_badges) && Intrinsics.e(this.text_extended_badges, restaurantBadges.text_extended_badges) && this.flip_duration_in_milli_seconds == restaurantBadges.flip_duration_in_milli_seconds;
    }

    public final int getFlip_duration_in_milli_seconds() {
        return this.flip_duration_in_milli_seconds;
    }

    @NotNull
    public final List<RestaurantImageBadge> getImage_badges() {
        return this.image_badges;
    }

    @NotNull
    public final List<RestaurantTextBadge> getText_badges() {
        return this.text_badges;
    }

    @NotNull
    public final List<RestaurantTextBadge> getText_extended_badges() {
        return this.text_extended_badges;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.flip_duration_in_milli_seconds) + androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.image_badges), 37, this.text_badges), 37, this.text_extended_badges);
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
        if (!this.image_badges.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("image_badges=", arrayList, this.image_badges);
        }
        if (!this.text_badges.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("text_badges=", arrayList, this.text_badges);
        }
        if (!this.text_extended_badges.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("text_extended_badges=", arrayList, this.text_extended_badges);
        }
        com.appsflyer.internal.k.q(this.flip_duration_in_milli_seconds, "flip_duration_in_milli_seconds=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "RestaurantBadges{", "}", null, 56);
    }

    public RestaurantBadges(@NotNull List<RestaurantImageBadge> list, @NotNull List<RestaurantTextBadge> list2, @NotNull List<RestaurantTextBadge> list3, int i2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.flip_duration_in_milli_seconds = i2;
        this.image_badges = Internal.immutableCopyOf("image_badges", list);
        this.text_badges = Internal.immutableCopyOf("text_badges", list2);
        this.text_extended_badges = Internal.immutableCopyOf("text_extended_badges", list3);
    }

    public RestaurantBadges() {
        this(null, null, null, 0, null, 31, null);
    }
}
