package in.swiggy.android.tejas.feature.listing.rig.model;

import androidx.compose.ui.unit.a;
import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\u00020!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010'\u001a\u00020&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u0019\u001a\u0004\b,\u0010\u001bR\u001c\u0010.\u001a\u0004\u0018\u00010-8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001c\u00103\u001a\u0004\u0018\u0001028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001a\u00107\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010\u001e\u001a\u0004\b8\u0010 ¨\u00069"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/rig/model/RIGItem;", "Ljava/io/Serializable;", "", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/ListingMenuItem;", "menuItems", "Ljava/util/List;", "i", "()Ljava/util/List;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;", "restaurant", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;", "j", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Restaurant;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "b", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "restaurantAnalyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "k", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "", "id", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "", "isMenuVisitable", "Z", "m", "()Z", "Lin/swiggy/android/tejas/feature/listing/rig/model/SRPOfferVariantType;", "dishSrpOfferVariantType", "Lin/swiggy/android/tejas/feature/listing/rig/model/SRPOfferVariantType;", "e", "()Lin/swiggy/android/tejas/feature/listing/rig/model/SRPOfferVariantType;", "Lin/swiggy/android/tejas/feature/listing/rig/model/DishGroupViewType;", "dishGroupViewType", "Lin/swiggy/android/tejas/feature/listing/rig/model/DishGroupViewType;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/feature/listing/rig/model/DishGroupViewType;", "dishGroupTitle", "c", "Lin/swiggy/android/tejas/feature/listing/rig/model/ExploreEntity;", "explore", "Lin/swiggy/android/tejas/feature/listing/rig/model/ExploreEntity;", "f", "()Lin/swiggy/android/tejas/feature/listing/rig/model/ExploreEntity;", "Lin/swiggy/android/tejas/feature/listing/rig/model/HeaderAction;", "headerAction", "Lin/swiggy/android/tejas/feature/listing/rig/model/HeaderAction;", "g", "()Lin/swiggy/android/tejas/feature/listing/rig/model/HeaderAction;", "supportsMetaInfo", "l", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RIGItem implements Serializable {

    @SerializedName("cta")
    private final CTA cta;

    @SerializedName("dishGroupTitle")
    @NotNull
    private final String dishGroupTitle;

    @SerializedName("dishGroupViewType")
    @NotNull
    private final DishGroupViewType dishGroupViewType;

    @SerializedName("dishSrpOfferVariantType")
    @NotNull
    private final SRPOfferVariantType dishSrpOfferVariantType;

    @SerializedName("explore")
    private final ExploreEntity explore;

    @SerializedName("headerAction")
    private final HeaderAction headerAction;

    @SerializedName("id")
    private final String id;

    @SerializedName("isMenuVisitable")
    private final boolean isMenuVisitable;

    @SerializedName("menuItems")
    @NotNull
    private final List<ListingMenuItem> menuItems;

    @SerializedName("restaurant")
    @NotNull
    private final Restaurant restaurant;

    @SerializedName("analyticsData")
    private final AnalyticsData restaurantAnalyticsData;

    @SerializedName("supportsMetaInfo")
    private final boolean supportsMetaInfo;

    public /* synthetic */ RIGItem(ArrayList arrayList, Restaurant restaurant, CTA cta, AnalyticsData analyticsData, String str, boolean z, SRPOfferVariantType sRPOfferVariantType, DishGroupViewType dishGroupViewType, String str2, ExploreEntity exploreEntity, HeaderAction headerAction, boolean z2, int i2) {
        this(arrayList, restaurant, cta, analyticsData, (i2 & 16) != 0 ? null : str, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? SRPOfferVariantType.DISH_SRP_OFFER_VARIANT_TYPE_DEFAULT : sRPOfferVariantType, (i2 & 128) != 0 ? DishGroupViewType.DISH_GROUP_VIEW_TYPE_DEFAULT : dishGroupViewType, (i2 & 256) != 0 ? "" : str2, exploreEntity, headerAction, (i2 & Barcode.FORMAT_PDF417) != 0 ? false : z2);
    }

    public static RIGItem a(RIGItem rIGItem, ArrayList arrayList, AnalyticsData analyticsData) {
        Restaurant restaurant = rIGItem.restaurant;
        CTA cta = rIGItem.cta;
        String str = rIGItem.id;
        boolean z = rIGItem.isMenuVisitable;
        SRPOfferVariantType sRPOfferVariantType = rIGItem.dishSrpOfferVariantType;
        DishGroupViewType dishGroupViewType = rIGItem.dishGroupViewType;
        String str2 = rIGItem.dishGroupTitle;
        ExploreEntity exploreEntity = rIGItem.explore;
        HeaderAction headerAction = rIGItem.headerAction;
        boolean z2 = rIGItem.supportsMetaInfo;
        rIGItem.getClass();
        restaurant.getClass();
        sRPOfferVariantType.getClass();
        dishGroupViewType.getClass();
        str2.getClass();
        return new RIGItem(arrayList, restaurant, cta, analyticsData, str, z, sRPOfferVariantType, dishGroupViewType, str2, exploreEntity, headerAction, z2);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDishGroupTitle() {
        return this.dishGroupTitle;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final DishGroupViewType getDishGroupViewType() {
        return this.dishGroupViewType;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final SRPOfferVariantType getDishSrpOfferVariantType() {
        return this.dishSrpOfferVariantType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RIGItem)) {
            return false;
        }
        RIGItem rIGItem = (RIGItem) obj;
        return Intrinsics.e(this.menuItems, rIGItem.menuItems) && Intrinsics.e(this.restaurant, rIGItem.restaurant) && Intrinsics.e(this.cta, rIGItem.cta) && Intrinsics.e(this.restaurantAnalyticsData, rIGItem.restaurantAnalyticsData) && Intrinsics.e(this.id, rIGItem.id) && this.isMenuVisitable == rIGItem.isMenuVisitable && this.dishSrpOfferVariantType == rIGItem.dishSrpOfferVariantType && this.dishGroupViewType == rIGItem.dishGroupViewType && Intrinsics.e(this.dishGroupTitle, rIGItem.dishGroupTitle) && Intrinsics.e(this.explore, rIGItem.explore) && Intrinsics.e(this.headerAction, rIGItem.headerAction) && this.supportsMetaInfo == rIGItem.supportsMetaInfo;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final ExploreEntity getExplore() {
        return this.explore;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final HeaderAction getHeaderAction() {
        return this.headerAction;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final int hashCode() {
        int iB = o6.b(this.restaurant, this.menuItems.hashCode() * 31, 31);
        CTA cta = this.cta;
        int iHashCode = (iB + (cta == null ? 0 : cta.hashCode())) * 31;
        AnalyticsData analyticsData = this.restaurantAnalyticsData;
        int iHashCode2 = (iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str = this.id;
        int iB2 = w.b((this.dishGroupViewType.hashCode() + ((this.dishSrpOfferVariantType.hashCode() + w.c((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.isMenuVisitable)) * 31)) * 31, 31, this.dishGroupTitle);
        ExploreEntity exploreEntity = this.explore;
        int iHashCode3 = (iB2 + (exploreEntity == null ? 0 : exploreEntity.hashCode())) * 31;
        HeaderAction headerAction = this.headerAction;
        return Boolean.hashCode(this.supportsMetaInfo) + ((iHashCode3 + (headerAction != null ? headerAction.hashCode() : 0)) * 31);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final List getMenuItems() {
        return this.menuItems;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Restaurant getRestaurant() {
        return this.restaurant;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final AnalyticsData getRestaurantAnalyticsData() {
        return this.restaurantAnalyticsData;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getSupportsMetaInfo() {
        return this.supportsMetaInfo;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getIsMenuVisitable() {
        return this.isMenuVisitable;
    }

    public final String toString() {
        List<ListingMenuItem> list = this.menuItems;
        Restaurant restaurant = this.restaurant;
        CTA cta = this.cta;
        AnalyticsData analyticsData = this.restaurantAnalyticsData;
        String str = this.id;
        boolean z = this.isMenuVisitable;
        SRPOfferVariantType sRPOfferVariantType = this.dishSrpOfferVariantType;
        DishGroupViewType dishGroupViewType = this.dishGroupViewType;
        String str2 = this.dishGroupTitle;
        ExploreEntity exploreEntity = this.explore;
        HeaderAction headerAction = this.headerAction;
        boolean z2 = this.supportsMetaInfo;
        StringBuilder sb = new StringBuilder("RIGItem(menuItems=");
        sb.append(list);
        sb.append(", restaurant=");
        sb.append(restaurant);
        sb.append(", cta=");
        sb.append(cta);
        sb.append(", restaurantAnalyticsData=");
        sb.append(analyticsData);
        sb.append(", id=");
        a.A(sb, str, ", isMenuVisitable=", z, ", dishSrpOfferVariantType=");
        sb.append(sRPOfferVariantType);
        sb.append(", dishGroupViewType=");
        sb.append(dishGroupViewType);
        sb.append(", dishGroupTitle=");
        sb.append(str2);
        sb.append(", explore=");
        sb.append(exploreEntity);
        sb.append(", headerAction=");
        sb.append(headerAction);
        sb.append(", supportsMetaInfo=");
        sb.append(z2);
        sb.append(")");
        return sb.toString();
    }

    public RIGItem(List list, Restaurant restaurant, CTA cta, AnalyticsData analyticsData, String str, boolean z, SRPOfferVariantType sRPOfferVariantType, DishGroupViewType dishGroupViewType, String str2, ExploreEntity exploreEntity, HeaderAction headerAction, boolean z2) {
        sRPOfferVariantType.getClass();
        dishGroupViewType.getClass();
        str2.getClass();
        this.menuItems = list;
        this.restaurant = restaurant;
        this.cta = cta;
        this.restaurantAnalyticsData = analyticsData;
        this.id = str;
        this.isMenuVisitable = z;
        this.dishSrpOfferVariantType = sRPOfferVariantType;
        this.dishGroupViewType = dishGroupViewType;
        this.dishGroupTitle = str2;
        this.explore = exploreEntity;
        this.headerAction = headerAction;
        this.supportsMetaInfo = z2;
    }
}
