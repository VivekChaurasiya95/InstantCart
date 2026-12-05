package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.swiggy.gandalf.widgets.v2.Analytics;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bu\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b#\u0010\"R\u001a\u0010\f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b$\u0010\"R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/swiggy/presentation/food/v2/Dish;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/DishInfo;", "info", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/presentation/food/v2/Restaurant;", "restaurant", "", "hide_restaurant_details", "hide_restaurant_rating", "hide_dish_rating", "Lcom/swiggy/presentation/food/v2/AddButtonConfiguration;", "add_button_configuration", "Lcom/swiggy/presentation/food/v2/ApplicableFacets;", "applicable_facets", "Lcom/swiggy/presentation/food/v2/WidgetType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/DishInfo;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/presentation/food/v2/Restaurant;ZZZLcom/swiggy/presentation/food/v2/AddButtonConfiguration;Lcom/swiggy/presentation/food/v2/ApplicableFacets;Lcom/swiggy/presentation/food/v2/WidgetType;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/DishInfo;", "getInfo", "()Lcom/swiggy/presentation/food/v2/DishInfo;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/presentation/food/v2/Restaurant;", "getRestaurant", "()Lcom/swiggy/presentation/food/v2/Restaurant;", "Z", "getHide_restaurant_details", "()Z", "getHide_restaurant_rating", "getHide_dish_rating", "Lcom/swiggy/presentation/food/v2/AddButtonConfiguration;", "getAdd_button_configuration", "()Lcom/swiggy/presentation/food/v2/AddButtonConfiguration;", "Lcom/swiggy/presentation/food/v2/ApplicableFacets;", "getApplicable_facets", "()Lcom/swiggy/presentation/food/v2/ApplicableFacets;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "getWidget_type", "()Lcom/swiggy/presentation/food/v2/WidgetType;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Dish extends Message {

    @NotNull
    public static final ProtoAdapter<Dish> ADAPTER = new x2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Dish.class), "type.googleapis.com/swiggy.presentation.food.v2.Dish", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AddButtonConfiguration#ADAPTER", jsonName = "addButtonConfiguration", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final AddButtonConfiguration add_button_configuration;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ApplicableFacets#ADAPTER", jsonName = "applicableFacets", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final ApplicableFacets applicable_facets;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hideDishRating", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean hide_dish_rating;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hideRestaurantDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean hide_restaurant_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hideRestaurantRating", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean hide_restaurant_rating;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DishInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final DishInfo info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Restaurant#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Restaurant restaurant;

    @WireField(adapter = "com.swiggy.presentation.food.v2.WidgetType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final WidgetType widget_type;

    public /* synthetic */ Dish(DishInfo dishInfo, Analytics analytics, Restaurant restaurant, boolean z, boolean z2, boolean z3, AddButtonConfiguration addButtonConfiguration, ApplicableFacets applicableFacets, WidgetType widgetType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : dishInfo, (i2 & 2) != 0 ? null : analytics, (i2 & 4) != 0 ? null : restaurant, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? false : z3, (i2 & 64) != 0 ? null : addButtonConfiguration, (i2 & 128) != 0 ? null : applicableFacets, (i2 & 256) != 0 ? WidgetType.WIDGET_TYPE_INVALID.INSTANCE : widgetType, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static Dish a(Dish dish, DishInfo dishInfo, Analytics analytics, Restaurant restaurant, AddButtonConfiguration addButtonConfiguration, ApplicableFacets applicableFacets, ByteString byteString) {
        boolean z = dish.hide_restaurant_details;
        boolean z2 = dish.hide_restaurant_rating;
        boolean z3 = dish.hide_dish_rating;
        WidgetType widgetType = dish.widget_type;
        dish.getClass();
        return new Dish(dishInfo, analytics, restaurant, z, z2, z3, addButtonConfiguration, applicableFacets, widgetType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Dish)) {
            return false;
        }
        Dish dish = (Dish) obj;
        return Intrinsics.e(unknownFields(), dish.unknownFields()) && Intrinsics.e(this.info, dish.info) && Intrinsics.e(this.analytics, dish.analytics) && Intrinsics.e(this.restaurant, dish.restaurant) && this.hide_restaurant_details == dish.hide_restaurant_details && this.hide_restaurant_rating == dish.hide_restaurant_rating && this.hide_dish_rating == dish.hide_dish_rating && Intrinsics.e(this.add_button_configuration, dish.add_button_configuration) && Intrinsics.e(this.applicable_facets, dish.applicable_facets) && Intrinsics.e(this.widget_type, dish.widget_type);
    }

    public final AddButtonConfiguration getAdd_button_configuration() {
        return this.add_button_configuration;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final ApplicableFacets getApplicable_facets() {
        return this.applicable_facets;
    }

    public final boolean getHide_dish_rating() {
        return this.hide_dish_rating;
    }

    public final boolean getHide_restaurant_details() {
        return this.hide_restaurant_details;
    }

    public final boolean getHide_restaurant_rating() {
        return this.hide_restaurant_rating;
    }

    public final DishInfo getInfo() {
        return this.info;
    }

    public final Restaurant getRestaurant() {
        return this.restaurant;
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
        int iHashCode = unknownFields().hashCode() * 37;
        DishInfo dishInfo = this.info;
        int iHashCode2 = (iHashCode + (dishInfo != null ? dishInfo.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode3 = (iHashCode2 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        Restaurant restaurant = this.restaurant;
        int iC = defpackage.w.c(defpackage.w.c(defpackage.w.c((iHashCode3 + (restaurant != null ? restaurant.hashCode() : 0)) * 37, 37, this.hide_restaurant_details), 37, this.hide_restaurant_rating), 37, this.hide_dish_rating);
        AddButtonConfiguration addButtonConfiguration = this.add_button_configuration;
        int iHashCode4 = (iC + (addButtonConfiguration != null ? addButtonConfiguration.hashCode() : 0)) * 37;
        ApplicableFacets applicableFacets = this.applicable_facets;
        int iHashCode5 = this.widget_type.hashCode() + ((iHashCode4 + (applicableFacets != null ? applicableFacets.hashCode() : 0)) * 37);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        DishInfo dishInfo = this.info;
        if (dishInfo != null) {
            arrayList.add("info=" + dishInfo);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        Restaurant restaurant = this.restaurant;
        if (restaurant != null) {
            arrayList.add("restaurant=" + restaurant);
        }
        com.appsflyer.internal.k.y("hide_restaurant_details=", arrayList, this.hide_restaurant_details);
        com.appsflyer.internal.k.y("hide_restaurant_rating=", arrayList, this.hide_restaurant_rating);
        com.appsflyer.internal.k.y("hide_dish_rating=", arrayList, this.hide_dish_rating);
        AddButtonConfiguration addButtonConfiguration = this.add_button_configuration;
        if (addButtonConfiguration != null) {
            arrayList.add("add_button_configuration=" + addButtonConfiguration);
        }
        ApplicableFacets applicableFacets = this.applicable_facets;
        if (applicableFacets != null) {
            arrayList.add("applicable_facets=" + applicableFacets);
        }
        arrayList.add("widget_type=" + this.widget_type);
        return CollectionsKt.b0(arrayList, ", ", "Dish{", "}", null, 56);
    }

    public Dish() {
        this(null, null, null, false, false, false, null, null, null, null, 1023, null);
    }

    public Dish(DishInfo dishInfo, Analytics analytics, Restaurant restaurant, boolean z, boolean z2, boolean z3, AddButtonConfiguration addButtonConfiguration, ApplicableFacets applicableFacets, @NotNull WidgetType widgetType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.info = dishInfo;
        this.analytics = analytics;
        this.restaurant = restaurant;
        this.hide_restaurant_details = z;
        this.hide_restaurant_rating = z2;
        this.hide_dish_rating = z3;
        this.add_button_configuration = addButtonConfiguration;
        this.applicable_facets = applicableFacets;
        this.widget_type = widgetType;
    }
}
