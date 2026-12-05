package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.android.gms.internal.ads.a;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.deferredaction.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b!\u0010\"Jl\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u0015J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b2\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b3\u0010\u0019R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00104\u001a\u0004\b5\u0010\u001cR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u00106\u001a\u0004\b7\u0010\u001eR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00108\u001a\u0004\b9\u0010 R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010:\u001a\u0004\b;\u0010\"R$\u0010=\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B¨\u0006C"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/MealEntity;", "", "", "id", "", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/MenuItemV2Entity;", "dishes", "", "price", "finalPrice", "Lin/swiggy/android/tejas/commons/listing/grid/model/MealMastheadPresentation;", "mastheadPresentation", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsData", "Lin/swiggy/android/tejas/commons/feature/listing/restaurant/model/RestaurantEntity;", "restaurant", "Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetConfig;", "dynamicWidgetConfig", "<init>", "(Ljava/lang/String;Ljava/util/List;FFLin/swiggy/android/tejas/commons/listing/grid/model/MealMastheadPresentation;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Lin/swiggy/android/tejas/commons/feature/listing/restaurant/model/RestaurantEntity;Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetConfig;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()F", "component4", "component5", "()Lin/swiggy/android/tejas/commons/listing/grid/model/MealMastheadPresentation;", "component6", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "component7", "()Lin/swiggy/android/tejas/commons/feature/listing/restaurant/model/RestaurantEntity;", "component8", "()Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetConfig;", "copy", "(Ljava/lang/String;Ljava/util/List;FFLin/swiggy/android/tejas/commons/listing/grid/model/MealMastheadPresentation;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Lin/swiggy/android/tejas/commons/feature/listing/restaurant/model/RestaurantEntity;Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetConfig;)Lin/swiggy/android/tejas/commons/listing/grid/model/MealEntity;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Ljava/util/List;", "getDishes", "F", "getPrice", "getFinalPrice", "Lin/swiggy/android/tejas/commons/listing/grid/model/MealMastheadPresentation;", "getMastheadPresentation", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getAnalyticsData", "Lin/swiggy/android/tejas/commons/feature/listing/restaurant/model/RestaurantEntity;", "getRestaurant", "Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicWidgetConfig;", "getDynamicWidgetConfig", "Lin/swiggy/android/tejas/feature/deferredaction/d;", "deferredAction", "Lin/swiggy/android/tejas/feature/deferredaction/d;", "getDeferredAction", "()Lin/swiggy/android/tejas/feature/deferredaction/d;", "setDeferredAction", "(Lin/swiggy/android/tejas/feature/deferredaction/d;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MealEntity {
    private final AnalyticsData analyticsData;
    private d deferredAction;

    @NotNull
    private final List<MenuItemV2Entity> dishes;
    private final DynamicWidgetConfig dynamicWidgetConfig;
    private final float finalPrice;

    @NotNull
    private final String id;
    private final MealMastheadPresentation mastheadPresentation;
    private final float price;

    @NotNull
    private final RestaurantEntity restaurant;

    public MealEntity(@NotNull String str, @NotNull List<MenuItemV2Entity> list, float f2, float f3, MealMastheadPresentation mealMastheadPresentation, AnalyticsData analyticsData, @NotNull RestaurantEntity restaurantEntity, DynamicWidgetConfig dynamicWidgetConfig) {
        str.getClass();
        list.getClass();
        restaurantEntity.getClass();
        this.id = str;
        this.dishes = list;
        this.price = f2;
        this.finalPrice = f3;
        this.mastheadPresentation = mealMastheadPresentation;
        this.analyticsData = analyticsData;
        this.restaurant = restaurantEntity;
        this.dynamicWidgetConfig = dynamicWidgetConfig;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MealEntity copy$default(MealEntity mealEntity, String str, List list, float f2, float f3, MealMastheadPresentation mealMastheadPresentation, AnalyticsData analyticsData, RestaurantEntity restaurantEntity, DynamicWidgetConfig dynamicWidgetConfig, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = mealEntity.id;
        }
        if ((i2 & 2) != 0) {
            list = mealEntity.dishes;
        }
        if ((i2 & 4) != 0) {
            f2 = mealEntity.price;
        }
        if ((i2 & 8) != 0) {
            f3 = mealEntity.finalPrice;
        }
        if ((i2 & 16) != 0) {
            mealMastheadPresentation = mealEntity.mastheadPresentation;
        }
        if ((i2 & 32) != 0) {
            analyticsData = mealEntity.analyticsData;
        }
        if ((i2 & 64) != 0) {
            restaurantEntity = mealEntity.restaurant;
        }
        if ((i2 & 128) != 0) {
            dynamicWidgetConfig = mealEntity.dynamicWidgetConfig;
        }
        RestaurantEntity restaurantEntity2 = restaurantEntity;
        DynamicWidgetConfig dynamicWidgetConfig2 = dynamicWidgetConfig;
        MealMastheadPresentation mealMastheadPresentation2 = mealMastheadPresentation;
        AnalyticsData analyticsData2 = analyticsData;
        return mealEntity.copy(str, list, f2, f3, mealMastheadPresentation2, analyticsData2, restaurantEntity2, dynamicWidgetConfig2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<MenuItemV2Entity> component2() {
        return this.dishes;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getFinalPrice() {
        return this.finalPrice;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MealMastheadPresentation getMastheadPresentation() {
        return this.mastheadPresentation;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final RestaurantEntity getRestaurant() {
        return this.restaurant;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final DynamicWidgetConfig getDynamicWidgetConfig() {
        return this.dynamicWidgetConfig;
    }

    @NotNull
    public final MealEntity copy(@NotNull String id, @NotNull List<MenuItemV2Entity> dishes, float price, float finalPrice, MealMastheadPresentation mastheadPresentation, AnalyticsData analyticsData, @NotNull RestaurantEntity restaurant, DynamicWidgetConfig dynamicWidgetConfig) {
        id.getClass();
        dishes.getClass();
        restaurant.getClass();
        return new MealEntity(id, dishes, price, finalPrice, mastheadPresentation, analyticsData, restaurant, dynamicWidgetConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MealEntity)) {
            return false;
        }
        MealEntity mealEntity = (MealEntity) other;
        return Intrinsics.e(this.id, mealEntity.id) && Intrinsics.e(this.dishes, mealEntity.dishes) && Float.compare(this.price, mealEntity.price) == 0 && Float.compare(this.finalPrice, mealEntity.finalPrice) == 0 && Intrinsics.e(this.mastheadPresentation, mealEntity.mastheadPresentation) && Intrinsics.e(this.analyticsData, mealEntity.analyticsData) && Intrinsics.e(this.restaurant, mealEntity.restaurant) && Intrinsics.e(this.dynamicWidgetConfig, mealEntity.dynamicWidgetConfig);
    }

    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    public final d getDeferredAction() {
        return this.deferredAction;
    }

    @NotNull
    public final List<MenuItemV2Entity> getDishes() {
        return this.dishes;
    }

    public final DynamicWidgetConfig getDynamicWidgetConfig() {
        return this.dynamicWidgetConfig;
    }

    public final float getFinalPrice() {
        return this.finalPrice;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final MealMastheadPresentation getMastheadPresentation() {
        return this.mastheadPresentation;
    }

    public final float getPrice() {
        return this.price;
    }

    @NotNull
    public final RestaurantEntity getRestaurant() {
        return this.restaurant;
    }

    public int hashCode() {
        int iC = a1.c(this.finalPrice, a1.c(this.price, l.d(this.id.hashCode() * 31, 31, this.dishes), 31), 31);
        MealMastheadPresentation mealMastheadPresentation = this.mastheadPresentation;
        int iHashCode = (iC + (mealMastheadPresentation == null ? 0 : mealMastheadPresentation.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        int iHashCode2 = (this.restaurant.hashCode() + ((iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31)) * 31;
        DynamicWidgetConfig dynamicWidgetConfig = this.dynamicWidgetConfig;
        return iHashCode2 + (dynamicWidgetConfig != null ? dynamicWidgetConfig.hashCode() : 0);
    }

    public final void setDeferredAction(d dVar) {
        this.deferredAction = dVar;
    }

    @NotNull
    public String toString() {
        String str = this.id;
        List<MenuItemV2Entity> list = this.dishes;
        float f2 = this.price;
        float f3 = this.finalPrice;
        MealMastheadPresentation mealMastheadPresentation = this.mastheadPresentation;
        AnalyticsData analyticsData = this.analyticsData;
        RestaurantEntity restaurantEntity = this.restaurant;
        DynamicWidgetConfig dynamicWidgetConfig = this.dynamicWidgetConfig;
        StringBuilder sbQ = a1.q("MealEntity(id=", str, ", dishes=", list, ", price=");
        a.x(sbQ, f2, ", finalPrice=", f3, ", mastheadPresentation=");
        sbQ.append(mealMastheadPresentation);
        sbQ.append(", analyticsData=");
        sbQ.append(analyticsData);
        sbQ.append(", restaurant=");
        sbQ.append(restaurantEntity);
        sbQ.append(", dynamicWidgetConfig=");
        sbQ.append(dynamicWidgetConfig);
        sbQ.append(")");
        return sbQ.toString();
    }
}
