package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantTextBadge;", "Lcom/squareup/wire/Message;", "", "", "icon_id", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "short_description", "font_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getIcon_id", "()Ljava/lang/String;", "getDescription", "getShort_description", "getFont_color", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantTextBadge extends Message {

    @NotNull
    public static final ProtoAdapter<RestaurantTextBadge> ADAPTER = new ta(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RestaurantTextBadge.class), "type.googleapis.com/swiggy.presentation.food.v2.RestaurantTextBadge", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "fontColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String font_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String icon_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "shortDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String short_description;

    public /* synthetic */ RestaurantTextBadge(String str, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static RestaurantTextBadge a(RestaurantTextBadge restaurantTextBadge, ByteString byteString) {
        String str = restaurantTextBadge.icon_id;
        String str2 = restaurantTextBadge.description;
        String str3 = restaurantTextBadge.short_description;
        String str4 = restaurantTextBadge.font_color;
        restaurantTextBadge.getClass();
        return new RestaurantTextBadge(str, str2, str3, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RestaurantTextBadge)) {
            return false;
        }
        RestaurantTextBadge restaurantTextBadge = (RestaurantTextBadge) obj;
        return Intrinsics.e(unknownFields(), restaurantTextBadge.unknownFields()) && Intrinsics.e(this.icon_id, restaurantTextBadge.icon_id) && Intrinsics.e(this.description, restaurantTextBadge.description) && Intrinsics.e(this.short_description, restaurantTextBadge.short_description) && Intrinsics.e(this.font_color, restaurantTextBadge.font_color);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getFont_color() {
        return this.font_color;
    }

    @NotNull
    public final String getIcon_id() {
        return this.icon_id;
    }

    @NotNull
    public final String getShort_description() {
        return this.short_description;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.font_color.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.icon_id), 37, this.description), 37, this.short_description);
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
        com.google.android.gms.internal.ads.a.v("icon_id=", Internal.sanitize(this.icon_id), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        com.google.android.gms.internal.ads.a.v("short_description=", Internal.sanitize(this.short_description), arrayList);
        com.google.android.gms.internal.ads.a.v("font_color=", Internal.sanitize(this.font_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "RestaurantTextBadge{", "}", null, 56);
    }

    public RestaurantTextBadge() {
        this(null, null, null, null, null, 31, null);
    }

    public RestaurantTextBadge(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.icon_id = str;
        this.description = str2;
        this.short_description = str3;
        this.font_color = str4;
    }
}
