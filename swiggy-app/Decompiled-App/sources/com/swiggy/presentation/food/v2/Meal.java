package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.DynamicWidget;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/presentation/food/v2/Meal;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/MealInfo;", "info", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/presentation/food/v2/Restaurant;", "restaurant", "Lcom/swiggy/gandalf/widgets/v2/DynamicWidget;", "dynamic_widget", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/MealInfo;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/presentation/food/v2/Restaurant;Lcom/swiggy/gandalf/widgets/v2/DynamicWidget;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/MealInfo;", "getInfo", "()Lcom/swiggy/presentation/food/v2/MealInfo;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/presentation/food/v2/Restaurant;", "getRestaurant", "()Lcom/swiggy/presentation/food/v2/Restaurant;", "Lcom/swiggy/gandalf/widgets/v2/DynamicWidget;", "getDynamic_widget", "()Lcom/swiggy/gandalf/widgets/v2/DynamicWidget;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Meal extends Message {

    @NotNull
    public static final ProtoAdapter<Meal> ADAPTER = new s6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Meal.class), "type.googleapis.com/swiggy.presentation.food.v2.Meal", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/meal.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicWidget#ADAPTER", jsonName = "dynamicWidget", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final DynamicWidget dynamic_widget;

    @WireField(adapter = "com.swiggy.presentation.food.v2.MealInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final MealInfo info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Restaurant#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Restaurant restaurant;

    public /* synthetic */ Meal(MealInfo mealInfo, Analytics analytics, Restaurant restaurant, DynamicWidget dynamicWidget, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : mealInfo, (i2 & 2) != 0 ? null : analytics, (i2 & 4) != 0 ? null : restaurant, (i2 & 8) != 0 ? null : dynamicWidget, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Meal)) {
            return false;
        }
        Meal meal = (Meal) obj;
        return Intrinsics.e(unknownFields(), meal.unknownFields()) && Intrinsics.e(this.info, meal.info) && Intrinsics.e(this.analytics, meal.analytics) && Intrinsics.e(this.restaurant, meal.restaurant) && Intrinsics.e(this.dynamic_widget, meal.dynamic_widget);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final DynamicWidget getDynamic_widget() {
        return this.dynamic_widget;
    }

    public final MealInfo getInfo() {
        return this.info;
    }

    public final Restaurant getRestaurant() {
        return this.restaurant;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        MealInfo mealInfo = this.info;
        int iHashCode2 = (iHashCode + (mealInfo != null ? mealInfo.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode3 = (iHashCode2 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        Restaurant restaurant = this.restaurant;
        int iHashCode4 = (iHashCode3 + (restaurant != null ? restaurant.hashCode() : 0)) * 37;
        DynamicWidget dynamicWidget = this.dynamic_widget;
        int iHashCode5 = iHashCode4 + (dynamicWidget != null ? dynamicWidget.hashCode() : 0);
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
        MealInfo mealInfo = this.info;
        if (mealInfo != null) {
            arrayList.add("info=" + mealInfo);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        Restaurant restaurant = this.restaurant;
        if (restaurant != null) {
            arrayList.add("restaurant=" + restaurant);
        }
        DynamicWidget dynamicWidget = this.dynamic_widget;
        if (dynamicWidget != null) {
            arrayList.add("dynamic_widget=" + dynamicWidget);
        }
        return CollectionsKt.b0(arrayList, ", ", "Meal{", "}", null, 56);
    }

    public Meal() {
        this(null, null, null, null, null, 31, null);
    }

    public Meal(MealInfo mealInfo, Analytics analytics, Restaurant restaurant, DynamicWidget dynamicWidget, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.info = mealInfo;
        this.analytics = analytics;
        this.restaurant = restaurant;
        this.dynamic_widget = dynamicWidget;
    }
}
