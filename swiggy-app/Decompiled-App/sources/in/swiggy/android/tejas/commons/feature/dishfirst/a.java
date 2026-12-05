package in.swiggy.android.tejas.commons.feature.dishfirst;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\u0017R\"\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010'\u001a\u0004\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010+\u001a\u0004\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R\u001c\u0010-\u001a\u0004\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*R\u001c\u00100\u001a\u0004\u0018\u00010/8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00064"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dishfirst/a;", "", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/ListingMenuItem;", "menuItem", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/ListingMenuItem;", "f", "()Lin/swiggy/android/tejas/commons/feature/listing/dish/model/ListingMenuItem;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "b", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "redirectionCta", "g", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "restaurantAnalyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "h", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "", "showMetaInfo", "Z", "i", "()Z", "hideRestaurantDetails", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "", "gridPosition", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "showOneBanner", "j", "", "comboItems", "Ljava/util/List;", "a", "()Ljava/util/List;", "", "comboName", "Ljava/lang/String;", "getComboName", "()Ljava/lang/String;", "comboFinalPrice", "getComboFinalPrice", "comboPriceStrikethrough", "getComboPriceStrikethrough", "Lin/swiggy/android/tejas/commons/feature/menu/virtualcombos/model/MenuComboEntity;", "menuComboEntity", "Lin/swiggy/android/tejas/commons/feature/menu/virtualcombos/model/MenuComboEntity;", "e", "()Lin/swiggy/android/tejas/commons/feature/menu/virtualcombos/model/MenuComboEntity;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("comboFinalPrice")
    private final String comboFinalPrice;

    @SerializedName("comboItems")
    private final List<ListingMenuItem> comboItems;

    @SerializedName("comboName")
    private final String comboName;

    @SerializedName("comboPriceStrikethrough")
    private final String comboPriceStrikethrough;

    @SerializedName("cta")
    private final CTA cta;

    @SerializedName("gridPos")
    private final Integer gridPosition;

    @SerializedName("hideRestaurantDetails")
    private final boolean hideRestaurantDetails;

    @SerializedName("menuComboEntity")
    private final MenuComboEntity menuComboEntity;

    @SerializedName("menuItem")
    @NotNull
    private final ListingMenuItem menuItem;

    @SerializedName("redirectionCta")
    private final CTA redirectionCta;

    @SerializedName("analyticsData")
    private final AnalyticsData restaurantAnalyticsData;

    @SerializedName("showMetaInfo")
    private final boolean showMetaInfo;

    @SerializedName("showOneBanner")
    private final boolean showOneBanner;

    public a(ListingMenuItem listingMenuItem, CTA cta, CTA cta2, AnalyticsData analyticsData, boolean z, Integer num, boolean z2, int i2) {
        z = (i2 & 32) != 0 ? false : z;
        num = (i2 & 64) != 0 ? null : num;
        z2 = (i2 & 128) != 0 ? true : z2;
        listingMenuItem.getClass();
        this.menuItem = listingMenuItem;
        this.cta = cta;
        this.redirectionCta = cta2;
        this.restaurantAnalyticsData = analyticsData;
        this.showMetaInfo = false;
        this.hideRestaurantDetails = z;
        this.gridPosition = num;
        this.showOneBanner = z2;
        this.comboItems = null;
        this.comboName = null;
        this.comboFinalPrice = null;
        this.comboPriceStrikethrough = null;
        this.menuComboEntity = null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getComboItems() {
        return this.comboItems;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getGridPosition() {
        return this.gridPosition;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getHideRestaurantDetails() {
        return this.hideRestaurantDetails;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final MenuComboEntity getMenuComboEntity() {
        return this.menuComboEntity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.menuItem, aVar.menuItem) && Intrinsics.e(this.cta, aVar.cta) && Intrinsics.e(this.redirectionCta, aVar.redirectionCta) && Intrinsics.e(this.restaurantAnalyticsData, aVar.restaurantAnalyticsData) && this.showMetaInfo == aVar.showMetaInfo && this.hideRestaurantDetails == aVar.hideRestaurantDetails && Intrinsics.e(this.gridPosition, aVar.gridPosition) && this.showOneBanner == aVar.showOneBanner && Intrinsics.e(this.comboItems, aVar.comboItems) && Intrinsics.e(this.comboName, aVar.comboName) && Intrinsics.e(this.comboFinalPrice, aVar.comboFinalPrice) && Intrinsics.e(this.comboPriceStrikethrough, aVar.comboPriceStrikethrough) && Intrinsics.e(this.menuComboEntity, aVar.menuComboEntity);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final ListingMenuItem getMenuItem() {
        return this.menuItem;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final CTA getRedirectionCta() {
        return this.redirectionCta;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final AnalyticsData getRestaurantAnalyticsData() {
        return this.restaurantAnalyticsData;
    }

    public final int hashCode() {
        int iHashCode = this.menuItem.hashCode() * 31;
        CTA cta = this.cta;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        CTA cta2 = this.redirectionCta;
        int iHashCode3 = (iHashCode2 + (cta2 == null ? 0 : cta2.hashCode())) * 31;
        AnalyticsData analyticsData = this.restaurantAnalyticsData;
        int iC = w.c(w.c((iHashCode3 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31, 31, this.showMetaInfo), 31, this.hideRestaurantDetails);
        Integer num = this.gridPosition;
        int iC2 = w.c((iC + (num == null ? 0 : num.hashCode())) * 31, 31, this.showOneBanner);
        List<ListingMenuItem> list = this.comboItems;
        int iHashCode4 = (iC2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.comboName;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.comboFinalPrice;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.comboPriceStrikethrough;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        MenuComboEntity menuComboEntity = this.menuComboEntity;
        return iHashCode7 + (menuComboEntity != null ? menuComboEntity.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getShowMetaInfo() {
        return this.showMetaInfo;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getShowOneBanner() {
        return this.showOneBanner;
    }

    public final String toString() {
        ListingMenuItem listingMenuItem = this.menuItem;
        CTA cta = this.cta;
        CTA cta2 = this.redirectionCta;
        AnalyticsData analyticsData = this.restaurantAnalyticsData;
        boolean z = this.showMetaInfo;
        boolean z2 = this.hideRestaurantDetails;
        Integer num = this.gridPosition;
        boolean z3 = this.showOneBanner;
        List<ListingMenuItem> list = this.comboItems;
        String str = this.comboName;
        String str2 = this.comboFinalPrice;
        String str3 = this.comboPriceStrikethrough;
        MenuComboEntity menuComboEntity = this.menuComboEntity;
        StringBuilder sb = new StringBuilder("DishFirstItem(menuItem=");
        sb.append(listingMenuItem);
        sb.append(", cta=");
        sb.append(cta);
        sb.append(", redirectionCta=");
        sb.append(cta2);
        sb.append(", restaurantAnalyticsData=");
        sb.append(analyticsData);
        sb.append(", showMetaInfo=");
        com.airbnb.lottie.compose.a.A(sb, z, ", hideRestaurantDetails=", z2, ", gridPosition=");
        sb.append(num);
        sb.append(", showOneBanner=");
        sb.append(z3);
        sb.append(", comboItems=");
        androidx.activity.a.B(sb, list, ", comboName=", str, ", comboFinalPrice=");
        androidx.compose.ui.unit.a.z(sb, str2, ", comboPriceStrikethrough=", str3, ", menuComboEntity=");
        sb.append(menuComboEntity);
        sb.append(")");
        return sb.toString();
    }
}
