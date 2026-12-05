package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.util.Constants;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BG\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/swiggy/presentation/food/v2/MenuVegFilterAndBadgeV2;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/Filter;", "filter", "Lcom/swiggy/presentation/food/v2/RestaurantBadges;", "badges", "Lcom/swiggy/presentation/food/v2/RestaurantAttributes;", Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES, "Lcom/swiggy/presentation/food/v2/WidgetType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/presentation/food/v2/RestaurantBadges;Ljava/util/List;Lcom/swiggy/presentation/food/v2/WidgetType;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/RestaurantBadges;", "getBadges", "()Lcom/swiggy/presentation/food/v2/RestaurantBadges;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "getWidget_type", "()Lcom/swiggy/presentation/food/v2/WidgetType;", "Ljava/util/List;", "getFilter", "()Ljava/util/List;", "getAttributes", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuVegFilterAndBadgeV2 extends Message {

    @NotNull
    public static final ProtoAdapter<MenuVegFilterAndBadgeV2> ADAPTER = new i7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MenuVegFilterAndBadgeV2.class), "type.googleapis.com/swiggy.presentation.food.v2.MenuVegFilterAndBadgeV2", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/menu_veg_filter_and_badge.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantAttributes#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<RestaurantAttributes> attributes;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantBadges#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final RestaurantBadges badges;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Filter#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<Filter> filter;

    @WireField(adapter = "com.swiggy.presentation.food.v2.WidgetType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final WidgetType widget_type;

    public MenuVegFilterAndBadgeV2(List list, RestaurantBadges restaurantBadges, List list2, WidgetType widgetType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : restaurantBadges, (i2 & 4) != 0 ? EmptyList.f87280a : list2, (i2 & 8) != 0 ? WidgetType.WIDGET_TYPE_INVALID.INSTANCE : widgetType, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static MenuVegFilterAndBadgeV2 a(MenuVegFilterAndBadgeV2 menuVegFilterAndBadgeV2, List list, RestaurantBadges restaurantBadges, List list2, ByteString byteString) {
        WidgetType widgetType = menuVegFilterAndBadgeV2.widget_type;
        menuVegFilterAndBadgeV2.getClass();
        return new MenuVegFilterAndBadgeV2(list, restaurantBadges, list2, widgetType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MenuVegFilterAndBadgeV2)) {
            return false;
        }
        MenuVegFilterAndBadgeV2 menuVegFilterAndBadgeV2 = (MenuVegFilterAndBadgeV2) obj;
        return Intrinsics.e(unknownFields(), menuVegFilterAndBadgeV2.unknownFields()) && Intrinsics.e(this.filter, menuVegFilterAndBadgeV2.filter) && Intrinsics.e(this.badges, menuVegFilterAndBadgeV2.badges) && Intrinsics.e(this.attributes, menuVegFilterAndBadgeV2.attributes) && Intrinsics.e(this.widget_type, menuVegFilterAndBadgeV2.widget_type);
    }

    @NotNull
    public final List<RestaurantAttributes> getAttributes() {
        return this.attributes;
    }

    public final RestaurantBadges getBadges() {
        return this.badges;
    }

    @NotNull
    public final List<Filter> getFilter() {
        return this.filter;
    }

    @NotNull
    public final WidgetType getWidget_type() {
        return this.widget_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.filter);
        RestaurantBadges restaurantBadges = this.badges;
        int iHashCode = this.widget_type.hashCode() + androidx.camera.camera2.internal.l.d((iD + (restaurantBadges != null ? restaurantBadges.hashCode() : 0)) * 37, 37, this.attributes);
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
        if (!this.filter.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("filter=", arrayList, this.filter);
        }
        RestaurantBadges restaurantBadges = this.badges;
        if (restaurantBadges != null) {
            arrayList.add("badges=" + restaurantBadges);
        }
        if (!this.attributes.isEmpty()) {
            com.google.android.gms.internal.ads.a.w(Constants.SessionReplay.URL_ATTRIBUTES_PARAM, arrayList, this.attributes);
        }
        arrayList.add("widget_type=" + this.widget_type);
        return CollectionsKt.b0(arrayList, ", ", "MenuVegFilterAndBadgeV2{", "}", null, 56);
    }

    public MenuVegFilterAndBadgeV2(@NotNull List<Filter> list, RestaurantBadges restaurantBadges, @NotNull List<RestaurantAttributes> list2, @NotNull WidgetType widgetType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.badges = restaurantBadges;
        this.widget_type = widgetType;
        this.filter = Internal.immutableCopyOf("filter", list);
        this.attributes = Internal.immutableCopyOf(Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES, list2);
    }

    public MenuVegFilterAndBadgeV2() {
        this(null, null, null, null, null, 31, null);
    }
}
