package in.swiggy.android.tejas.oldapi.models.cart;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV4;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuOfferNudge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class m0 {

    @SerializedName("cart_journey_ctx")
    public c cartContext;

    @SerializedName("corporatePasscode")
    public String corporatePasscode;

    @SerializedName("maxValue")
    public double eoMaxValue;

    @SerializedName(in.swiggy.android.tejas.commons.oldapi.models.reorder.a.CAFE_ORDER)
    public boolean isCafe;

    @SerializedName("isPocketHeroRestaurant")
    public boolean isPocketHeroRestaurant;

    @SerializedName("sld")
    private boolean isSld;

    @SerializedName(EntityTileTextContainer.AREA)
    private String mArea;

    @SerializedName("cloudinaryImageId")
    private String mCoverImage;

    @SerializedName("cuisineList")
    private String[] mCuisinesList;

    @SerializedName("id")
    private String mId;

    @SerializedName("isFestive")
    private boolean mIsFestive;

    @SerializedName("name")
    private String mName;

    @SerializedName("nudges")
    public List<MenuOfferNudge> nudgeBanners;

    @SerializedName("occasion_date")
    public long occasionDate;

    @SerializedName("parent_restaurant_id")
    public String parentRestaurantId;

    @SerializedName("zoneId")
    public int zoneId;

    private m0() {
    }

    public static m0 a(m0 m0Var, long j2) {
        m0 m0Var2 = new m0();
        if (m0Var == null) {
            return m0Var2;
        }
        m0Var2.mId = m0Var.mId;
        m0Var2.mName = m0Var.mName;
        m0Var2.mArea = m0Var.mArea;
        m0Var2.mCoverImage = m0Var.mCoverImage;
        m0Var2.mCuisinesList = m0Var.mCuisinesList;
        m0Var2.isCafe = m0Var.isCafe;
        m0Var2.corporatePasscode = m0Var.corporatePasscode;
        m0Var2.nudgeBanners = m0Var.nudgeBanners;
        m0Var2.zoneId = m0Var.zoneId;
        m0Var2.isPocketHeroRestaurant = m0Var.isPocketHeroRestaurant;
        m0Var2.parentRestaurantId = m0Var.parentRestaurantId;
        if (j2 > 0) {
            m0Var2.occasionDate = j2;
        } else {
            m0Var2.occasionDate = m0Var.occasionDate;
        }
        m0Var2.eoMaxValue = m0Var.eoMaxValue;
        return m0Var2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0032  */
    public static m0 d(Restaurant restaurant) {
        boolean z;
        List listA;
        if (restaurant.pocketHeroMenuPopup == null) {
            AggregatedDiscountInfoV4 aggregatedDiscountInfoV4 = restaurant.mAggregatedDiscountInfoV4;
            Object obj = null;
            if (aggregatedDiscountInfoV4 != null && (listA = aggregatedDiscountInfoV4.getDiscountInfosList()) != null) {
                for (Object obj2 : listA) {
                    if (((AggregatedDiscountInfoV3) obj2).getHeaderType() == HeaderTypeV2.HEADER_TYPE_V2_POCKET_HERO) {
                        obj = obj2;
                        break;
                    }
                }
                obj = (AggregatedDiscountInfoV3) obj;
            }
            if (obj != null) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        m0 m0Var = new m0();
        m0Var.mId = restaurant.mId;
        m0Var.mName = restaurant.mName;
        m0Var.mArea = restaurant.mArea;
        m0Var.mCoverImage = restaurant.mImagePath;
        m0Var.mCuisinesList = restaurant.mCuisinesList;
        m0Var.isCafe = restaurant.isCafe;
        m0Var.corporatePasscode = restaurant.corporatePasscode;
        m0Var.isSld = restaurant.isSld;
        m0Var.nudgeBanners = restaurant.nudgeBanners;
        m0Var.isPocketHeroRestaurant = z;
        c cVar = new c();
        m0Var.cartContext = cVar;
        List<String> list = restaurant.requestContexts;
        if (list != null) {
            cVar.i(list);
        }
        RestaurantSla restaurantSla = restaurant.sla;
        if (restaurantSla != null) {
            m0Var.zoneId = restaurantSla.zoneId;
        }
        m0Var.occasionDate = restaurant.occasionDate;
        m0Var.eoMaxValue = restaurant.f().doubleValue();
        m0Var.parentRestaurantId = restaurant.parentId;
        return m0Var;
    }

    public static m0 e(String str, String str2, String str3, String str4, boolean z, boolean z2, long j2, boolean z3, String str5) {
        m0 m0Var = new m0();
        m0Var.mId = str;
        m0Var.mName = str2;
        m0Var.mArea = str3;
        m0Var.mCoverImage = str4;
        m0Var.isCafe = z;
        m0Var.isSld = z2;
        m0Var.occasionDate = j2;
        m0Var.isPocketHeroRestaurant = z3;
        m0Var.parentRestaurantId = str5;
        return m0Var;
    }

    public final String b() {
        return com.bumptech.glide.d.a0(this.mCoverImage) ? "" : this.mCoverImage;
    }

    public final String c() {
        return com.bumptech.glide.d.a0(this.mId) ? "" : this.mId;
    }

    public final String f() {
        return com.bumptech.glide.d.a0(this.mName) ? "" : this.mName;
    }

    public final String g() {
        return com.bumptech.glide.d.a0(this.parentRestaurantId) ? "" : this.parentRestaurantId;
    }

    public final boolean h() {
        return this.isSld;
    }

    public final void i(boolean z) {
        this.isSld = z;
    }

    public final String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }
}
