package in.swiggy.android.tejas.giftStore.models;

import androidx.camera.camera2.internal.l;
import androidx.work.impl.model.p;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\u0082\u0001\u0002\u001c\u001d¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/giftStore/models/ProductCardWidgetDataModel;", "Ljava/io/Serializable;", "<init>", "()V", "typeName", "", "getTypeName", "()Ljava/lang/String;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "actionCta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getActionCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "productId", "getProductId", "asMenuItemV2Entity", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/MenuItemV2Entity;", "getAsMenuItemV2Entity", "()Lin/swiggy/android/tejas/commons/feature/listing/dish/model/MenuItemV2Entity;", "asIMProductWithAnalytics", "Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;", "getAsIMProductWithAnalytics", "()Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;", "FoodItem", "MartItem", "Lin/swiggy/android/tejas/giftStore/models/ProductCardWidgetDataModel$FoodItem;", "Lin/swiggy/android/tejas/giftStore/models/ProductCardWidgetDataModel$MartItem;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ProductCardWidgetDataModel implements Serializable {
    public /* synthetic */ ProductCardWidgetDataModel(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final CTA getActionCta() {
        if (this instanceof FoodItem) {
            return ((FoodItem) this).getCta();
        }
        if (this instanceof MartItem) {
            return ((MartItem) this).getCta();
        }
        p.j();
        return null;
    }

    public final AnalyticsData getAnalyticsData() {
        if (this instanceof FoodItem) {
            return ((FoodItem) this).getDishItem().getAnalyticsData();
        }
        if (this instanceof MartItem) {
            return ((MartItem) this).getProduct().getAnalyticsData();
        }
        p.j();
        return null;
    }

    public final IMProductWithAnalytics getAsIMProductWithAnalytics() {
        if (this instanceof MartItem) {
            return ((MartItem) this).getProduct();
        }
        return null;
    }

    public final MenuItemV2Entity getAsMenuItemV2Entity() {
        if (this instanceof FoodItem) {
            return ((FoodItem) this).getDishItem();
        }
        return null;
    }

    @NotNull
    public final String getProductId() {
        String productId;
        if (this instanceof FoodItem) {
            productId = ((FoodItem) this).getDishItem().getData().getMenuItem().mId;
        } else {
            if (!(this instanceof MartItem)) {
                p.j();
                return null;
            }
            productId = ((MartItem) this).getProduct().getItem().getProductId();
        }
        return productId == null ? "" : productId;
    }

    @NotNull
    public final String getTypeName() {
        String strF = q.a(getClass()).f();
        return strF == null ? "Unknown" : strF;
    }

    private ProductCardWidgetDataModel() {
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/giftStore/models/ProductCardWidgetDataModel$FoodItem;", "Lin/swiggy/android/tejas/giftStore/models/ProductCardWidgetDataModel;", "dishItem", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/MenuItemV2Entity;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "collectionId", "", "<init>", "(Lin/swiggy/android/tejas/commons/feature/listing/dish/model/MenuItemV2Entity;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/lang/String;)V", "getDishItem", "()Lin/swiggy/android/tejas/commons/feature/listing/dish/model/MenuItemV2Entity;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCollectionId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FoodItem extends ProductCardWidgetDataModel {
        private final String collectionId;
        private final CTA cta;

        @NotNull
        private final MenuItemV2Entity dishItem;

        public /* synthetic */ FoodItem(MenuItemV2Entity menuItemV2Entity, CTA cta, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(menuItemV2Entity, (i2 & 2) != 0 ? null : cta, (i2 & 4) != 0 ? null : str);
        }

        public static /* synthetic */ FoodItem copy$default(FoodItem foodItem, MenuItemV2Entity menuItemV2Entity, CTA cta, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                menuItemV2Entity = foodItem.dishItem;
            }
            if ((i2 & 2) != 0) {
                cta = foodItem.cta;
            }
            if ((i2 & 4) != 0) {
                str = foodItem.collectionId;
            }
            return foodItem.copy(menuItemV2Entity, cta, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MenuItemV2Entity getDishItem() {
            return this.dishItem;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CTA getCta() {
            return this.cta;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCollectionId() {
            return this.collectionId;
        }

        @NotNull
        public final FoodItem copy(@NotNull MenuItemV2Entity dishItem, CTA cta, String collectionId) {
            dishItem.getClass();
            return new FoodItem(dishItem, cta, collectionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FoodItem)) {
                return false;
            }
            FoodItem foodItem = (FoodItem) other;
            return Intrinsics.e(this.dishItem, foodItem.dishItem) && Intrinsics.e(this.cta, foodItem.cta) && Intrinsics.e(this.collectionId, foodItem.collectionId);
        }

        public final String getCollectionId() {
            return this.collectionId;
        }

        public final CTA getCta() {
            return this.cta;
        }

        @NotNull
        public final MenuItemV2Entity getDishItem() {
            return this.dishItem;
        }

        public int hashCode() {
            int iHashCode = this.dishItem.hashCode() * 31;
            CTA cta = this.cta;
            int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
            String str = this.collectionId;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            MenuItemV2Entity menuItemV2Entity = this.dishItem;
            CTA cta = this.cta;
            String str = this.collectionId;
            StringBuilder sb = new StringBuilder("FoodItem(dishItem=");
            sb.append(menuItemV2Entity);
            sb.append(", cta=");
            sb.append(cta);
            sb.append(", collectionId=");
            return l.v(sb, str, ")");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FoodItem(@NotNull MenuItemV2Entity menuItemV2Entity, CTA cta, String str) {
            super(null);
            menuItemV2Entity.getClass();
            this.dishItem = menuItemV2Entity;
            this.cta = cta;
            this.collectionId = str;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/giftStore/models/ProductCardWidgetDataModel$MartItem;", "Lin/swiggy/android/tejas/giftStore/models/ProductCardWidgetDataModel;", "product", "Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "collectionId", "", "<init>", "(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/lang/String;)V", "getProduct", "()Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCollectionId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class MartItem extends ProductCardWidgetDataModel {
        private final String collectionId;
        private final CTA cta;

        @NotNull
        private final IMProductWithAnalytics product;

        public /* synthetic */ MartItem(IMProductWithAnalytics iMProductWithAnalytics, CTA cta, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(iMProductWithAnalytics, (i2 & 2) != 0 ? null : cta, (i2 & 4) != 0 ? null : str);
        }

        public static /* synthetic */ MartItem copy$default(MartItem martItem, IMProductWithAnalytics iMProductWithAnalytics, CTA cta, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                iMProductWithAnalytics = martItem.product;
            }
            if ((i2 & 2) != 0) {
                cta = martItem.cta;
            }
            if ((i2 & 4) != 0) {
                str = martItem.collectionId;
            }
            return martItem.copy(iMProductWithAnalytics, cta, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final IMProductWithAnalytics getProduct() {
            return this.product;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final CTA getCta() {
            return this.cta;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCollectionId() {
            return this.collectionId;
        }

        @NotNull
        public final MartItem copy(@NotNull IMProductWithAnalytics product, CTA cta, String collectionId) {
            product.getClass();
            return new MartItem(product, cta, collectionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MartItem)) {
                return false;
            }
            MartItem martItem = (MartItem) other;
            return Intrinsics.e(this.product, martItem.product) && Intrinsics.e(this.cta, martItem.cta) && Intrinsics.e(this.collectionId, martItem.collectionId);
        }

        public final String getCollectionId() {
            return this.collectionId;
        }

        public final CTA getCta() {
            return this.cta;
        }

        @NotNull
        public final IMProductWithAnalytics getProduct() {
            return this.product;
        }

        public int hashCode() {
            int iHashCode = this.product.hashCode() * 31;
            CTA cta = this.cta;
            int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
            String str = this.collectionId;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            IMProductWithAnalytics iMProductWithAnalytics = this.product;
            CTA cta = this.cta;
            String str = this.collectionId;
            StringBuilder sb = new StringBuilder("MartItem(product=");
            sb.append(iMProductWithAnalytics);
            sb.append(", cta=");
            sb.append(cta);
            sb.append(", collectionId=");
            return l.v(sb, str, ")");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MartItem(@NotNull IMProductWithAnalytics iMProductWithAnalytics, CTA cta, String str) {
            super(null);
            iMProductWithAnalytics.getClass();
            this.product = iMProductWithAnalytics;
            this.cta = cta;
            this.collectionId = str;
        }
    }
}
