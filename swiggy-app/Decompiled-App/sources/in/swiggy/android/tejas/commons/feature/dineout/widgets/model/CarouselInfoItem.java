package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.MealEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/CarouselInfoItem;", "", "<init>", "()V", "DynamicWidget", "FoodBytes", "Meal", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/CarouselInfoItem$DynamicWidget;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/CarouselInfoItem$FoodBytes;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/CarouselInfoItem$Meal;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class CarouselInfoItem {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/CarouselInfoItem$DynamicWidget;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/CarouselInfoItem;", PaymentConstants.Category.CONFIG, "Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicCreativeConfig;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicCreativeConfig;)V", "getConfig", "()Lin/swiggy/android/tejas/commons/feature/dynamicwidget/model/DynamicCreativeConfig;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DynamicWidget extends CarouselInfoItem {

        @NotNull
        private final DynamicCreativeConfig config;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DynamicWidget(@NotNull DynamicCreativeConfig dynamicCreativeConfig) {
            super(null);
            dynamicCreativeConfig.getClass();
            this.config = dynamicCreativeConfig;
        }

        public static /* synthetic */ DynamicWidget copy$default(DynamicWidget dynamicWidget, DynamicCreativeConfig dynamicCreativeConfig, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                dynamicCreativeConfig = dynamicWidget.config;
            }
            return dynamicWidget.copy(dynamicCreativeConfig);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DynamicCreativeConfig getConfig() {
            return this.config;
        }

        @NotNull
        public final DynamicWidget copy(@NotNull DynamicCreativeConfig config) {
            config.getClass();
            return new DynamicWidget(config);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DynamicWidget) && Intrinsics.e(this.config, ((DynamicWidget) other).config);
        }

        @NotNull
        public final DynamicCreativeConfig getConfig() {
            return this.config;
        }

        public int hashCode() {
            return this.config.hashCode();
        }

        @NotNull
        public String toString() {
            return "DynamicWidget(config=" + this.config + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/CarouselInfoItem$FoodBytes;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/CarouselInfoItem;", "reelEntity", "Lin/swiggy/android/tejas/commons/feature/reels/ReelListingEntity;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/reels/ReelListingEntity;)V", "getReelEntity", "()Lin/swiggy/android/tejas/commons/feature/reels/ReelListingEntity;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FoodBytes extends CarouselInfoItem {

        @NotNull
        private final ReelListingEntity reelEntity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FoodBytes(@NotNull ReelListingEntity reelListingEntity) {
            super(null);
            reelListingEntity.getClass();
            this.reelEntity = reelListingEntity;
        }

        public static /* synthetic */ FoodBytes copy$default(FoodBytes foodBytes, ReelListingEntity reelListingEntity, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                reelListingEntity = foodBytes.reelEntity;
            }
            return foodBytes.copy(reelListingEntity);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ReelListingEntity getReelEntity() {
            return this.reelEntity;
        }

        @NotNull
        public final FoodBytes copy(@NotNull ReelListingEntity reelEntity) {
            reelEntity.getClass();
            return new FoodBytes(reelEntity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FoodBytes) && Intrinsics.e(this.reelEntity, ((FoodBytes) other).reelEntity);
        }

        @NotNull
        public final ReelListingEntity getReelEntity() {
            return this.reelEntity;
        }

        public int hashCode() {
            return this.reelEntity.hashCode();
        }

        @NotNull
        public String toString() {
            return "FoodBytes(reelEntity=" + this.reelEntity + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/CarouselInfoItem$Meal;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/CarouselInfoItem;", "entity", "Lin/swiggy/android/tejas/commons/listing/grid/model/MealEntity;", "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/MealEntity;)V", "getEntity", "()Lin/swiggy/android/tejas/commons/listing/grid/model/MealEntity;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Meal extends CarouselInfoItem {

        @NotNull
        private final MealEntity entity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Meal(@NotNull MealEntity mealEntity) {
            super(null);
            mealEntity.getClass();
            this.entity = mealEntity;
        }

        public static /* synthetic */ Meal copy$default(Meal meal, MealEntity mealEntity, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                mealEntity = meal.entity;
            }
            return meal.copy(mealEntity);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MealEntity getEntity() {
            return this.entity;
        }

        @NotNull
        public final Meal copy(@NotNull MealEntity entity) {
            entity.getClass();
            return new Meal(entity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Meal) && Intrinsics.e(this.entity, ((Meal) other).entity);
        }

        @NotNull
        public final MealEntity getEntity() {
            return this.entity;
        }

        public int hashCode() {
            return this.entity.hashCode();
        }

        @NotNull
        public String toString() {
            return "Meal(entity=" + this.entity + ")";
        }
    }

    public /* synthetic */ CarouselInfoItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CarouselInfoItem() {
    }
}
