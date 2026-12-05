package in.swiggy.android.tejas.commons.feature.dineout.grid.model;

import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutContentBannerEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantExploreMoreCardData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantLuxeTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantLuxeTileEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/DineoutRestaurantSectionItem;", "", "<init>", "()V", "Restaurant", "ExploreMoreCard", "ContentBanner", "Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/DineoutRestaurantSectionItem$ContentBanner;", "Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/DineoutRestaurantSectionItem$ExploreMoreCard;", "Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/DineoutRestaurantSectionItem$Restaurant;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class DineoutRestaurantSectionItem {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/DineoutRestaurantSectionItem$ContentBanner;", "Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/DineoutRestaurantSectionItem;", "entity", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutContentBannerEntity;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutContentBannerEntity;)V", "getEntity", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutContentBannerEntity;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ContentBanner extends DineoutRestaurantSectionItem {

        @NotNull
        private final DineoutContentBannerEntity entity;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContentBanner(@NotNull DineoutContentBannerEntity dineoutContentBannerEntity) {
            super(null);
            dineoutContentBannerEntity.getClass();
            this.entity = dineoutContentBannerEntity;
        }

        public static /* synthetic */ ContentBanner copy$default(ContentBanner contentBanner, DineoutContentBannerEntity dineoutContentBannerEntity, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                dineoutContentBannerEntity = contentBanner.entity;
            }
            return contentBanner.copy(dineoutContentBannerEntity);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DineoutContentBannerEntity getEntity() {
            return this.entity;
        }

        @NotNull
        public final ContentBanner copy(@NotNull DineoutContentBannerEntity entity) {
            entity.getClass();
            return new ContentBanner(entity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ContentBanner) && Intrinsics.e(this.entity, ((ContentBanner) other).entity);
        }

        @NotNull
        public final DineoutContentBannerEntity getEntity() {
            return this.entity;
        }

        public int hashCode() {
            return this.entity.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContentBanner(entity=" + this.entity + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/DineoutRestaurantSectionItem$ExploreMoreCard;", "Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/DineoutRestaurantSectionItem;", "data", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantExploreMoreCardData;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantExploreMoreCardData;)V", "getData", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantExploreMoreCardData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ExploreMoreCard extends DineoutRestaurantSectionItem {

        @NotNull
        private final DineoutRestaurantExploreMoreCardData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExploreMoreCard(@NotNull DineoutRestaurantExploreMoreCardData dineoutRestaurantExploreMoreCardData) {
            super(null);
            dineoutRestaurantExploreMoreCardData.getClass();
            this.data = dineoutRestaurantExploreMoreCardData;
        }

        public static /* synthetic */ ExploreMoreCard copy$default(ExploreMoreCard exploreMoreCard, DineoutRestaurantExploreMoreCardData dineoutRestaurantExploreMoreCardData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                dineoutRestaurantExploreMoreCardData = exploreMoreCard.data;
            }
            return exploreMoreCard.copy(dineoutRestaurantExploreMoreCardData);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DineoutRestaurantExploreMoreCardData getData() {
            return this.data;
        }

        @NotNull
        public final ExploreMoreCard copy(@NotNull DineoutRestaurantExploreMoreCardData data) {
            data.getClass();
            return new ExploreMoreCard(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExploreMoreCard) && Intrinsics.e(this.data, ((ExploreMoreCard) other).data);
        }

        @NotNull
        public final DineoutRestaurantExploreMoreCardData getData() {
            return this.data;
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExploreMoreCard(data=" + this.data + ")";
        }
    }

    public /* synthetic */ DineoutRestaurantSectionItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DineoutRestaurantSectionItem() {
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/DineoutRestaurantSectionItem$Restaurant;", "Lin/swiggy/android/tejas/commons/feature/dineout/grid/model/DineoutRestaurantSectionItem;", "entity", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantSmallTileEntity;", "luxeEntity", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantLuxeTileEntity;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantSmallTileEntity;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantLuxeTileEntity;)V", "getEntity", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantSmallTileEntity;", "getLuxeEntity", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutRestaurantLuxeTileEntity;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Restaurant extends DineoutRestaurantSectionItem {

        @NotNull
        private final DineoutRestaurantSmallTileEntity entity;

        @NotNull
        private final DineoutRestaurantLuxeTileEntity luxeEntity;

        /* JADX WARN: Illegal instructions before constructor call */
        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ Restaurant(DineoutRestaurantSmallTileEntity dineoutRestaurantSmallTileEntity, DineoutRestaurantLuxeTileEntity dineoutRestaurantLuxeTileEntity, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            int i3 = 2;
            this((i2 & 1) != 0 ? new DineoutRestaurantSmallTileEntity(new DineoutRestaurantSmallTileData(null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null), null, i3, 0 == true ? 1 : 0) : dineoutRestaurantSmallTileEntity, (i2 & 2) != 0 ? new DineoutRestaurantLuxeTileEntity(new DineoutRestaurantLuxeTileData(null, null, null, null, null, null, false, false, null, null, null, null, null, false, 16383, null), 0 == true ? 1 : 0, i3, 0 == true ? 1 : 0) : dineoutRestaurantLuxeTileEntity);
        }

        public static /* synthetic */ Restaurant copy$default(Restaurant restaurant, DineoutRestaurantSmallTileEntity dineoutRestaurantSmallTileEntity, DineoutRestaurantLuxeTileEntity dineoutRestaurantLuxeTileEntity, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                dineoutRestaurantSmallTileEntity = restaurant.entity;
            }
            if ((i2 & 2) != 0) {
                dineoutRestaurantLuxeTileEntity = restaurant.luxeEntity;
            }
            return restaurant.copy(dineoutRestaurantSmallTileEntity, dineoutRestaurantLuxeTileEntity);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DineoutRestaurantSmallTileEntity getEntity() {
            return this.entity;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final DineoutRestaurantLuxeTileEntity getLuxeEntity() {
            return this.luxeEntity;
        }

        @NotNull
        public final Restaurant copy(@NotNull DineoutRestaurantSmallTileEntity entity, @NotNull DineoutRestaurantLuxeTileEntity luxeEntity) {
            entity.getClass();
            luxeEntity.getClass();
            return new Restaurant(entity, luxeEntity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Restaurant)) {
                return false;
            }
            Restaurant restaurant = (Restaurant) other;
            return Intrinsics.e(this.entity, restaurant.entity) && Intrinsics.e(this.luxeEntity, restaurant.luxeEntity);
        }

        @NotNull
        public final DineoutRestaurantSmallTileEntity getEntity() {
            return this.entity;
        }

        @NotNull
        public final DineoutRestaurantLuxeTileEntity getLuxeEntity() {
            return this.luxeEntity;
        }

        public int hashCode() {
            return this.luxeEntity.hashCode() + (this.entity.hashCode() * 31);
        }

        @NotNull
        public String toString() {
            return "Restaurant(entity=" + this.entity + ", luxeEntity=" + this.luxeEntity + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Restaurant(@NotNull DineoutRestaurantSmallTileEntity dineoutRestaurantSmallTileEntity, @NotNull DineoutRestaurantLuxeTileEntity dineoutRestaurantLuxeTileEntity) {
            super(null);
            dineoutRestaurantSmallTileEntity.getClass();
            dineoutRestaurantLuxeTileEntity.getClass();
            this.entity = dineoutRestaurantSmallTileEntity;
            this.luxeEntity = dineoutRestaurantLuxeTileEntity;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Restaurant() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
    }
}
