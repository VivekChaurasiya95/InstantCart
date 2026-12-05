package in.swiggy.android.tejas.commons.instamart.analytics;

import android.os.Parcel;
import android.os.Parcelable;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BS\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010!\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0017\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001eJ\t\u0010&\u001a\u00020\u000bHÆ\u0003J^\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010(J\u0006\u0010)\u001a\u00020\rJ\u0013\u0010*\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020\rHÖ\u0001J\t\u0010.\u001a\u00020\bHÖ\u0001J\u0016\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\rR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010 ¨\u00064"}, d2 = {"Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "item", "Lin/swiggy/android/instamart_base/product/InstamartProduct;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "frontSpinId", "", "variantsWishlistMap", "", "", "shoppingListQuantity", "", "isAvailableAtStore", "<init>", "(Lin/swiggy/android/instamart_base/product/InstamartProduct;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Integer;Z)V", "getItem", "()Lin/swiggy/android/instamart_base/product/InstamartProduct;", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getFrontSpinId", "()Ljava/lang/String;", "setFrontSpinId", "(Ljava/lang/String;)V", "getVariantsWishlistMap", "()Ljava/util/Map;", "setVariantsWishlistMap", "(Ljava/util/Map;)V", "getShoppingListQuantity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lin/swiggy/android/instamart_base/product/InstamartProduct;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Integer;Z)Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class IMProductWithAnalytics implements Serializable, Parcelable {

    @NotNull
    public static final Parcelable.Creator<IMProductWithAnalytics> CREATOR = new Creator();
    private final AnalyticsData analyticsData;
    private String frontSpinId;
    private final boolean isAvailableAtStore;

    @NotNull
    private final InstamartProduct item;
    private final Integer shoppingListQuantity;
    private Map<String, Boolean> variantsWishlistMap;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Creator implements Parcelable.Creator<IMProductWithAnalytics> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final IMProductWithAnalytics createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            parcel.getClass();
            InstamartProduct instamartProduct = (InstamartProduct) parcel.readParcelable(IMProductWithAnalytics.class.getClassLoader());
            AnalyticsData analyticsDataCreateFromParcel = parcel.readInt() == 0 ? null : AnalyticsData.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i2 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    linkedHashMap.put(parcel.readString(), Boolean.valueOf(parcel.readInt() != 0));
                }
            }
            return new IMProductWithAnalytics(instamartProduct, analyticsDataCreateFromParcel, string, linkedHashMap, parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final IMProductWithAnalytics[] newArray(int i2) {
            return new IMProductWithAnalytics[i2];
        }
    }

    public /* synthetic */ IMProductWithAnalytics(InstamartProduct instamartProduct, AnalyticsData analyticsData, String str, Map map, Integer num, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(instamartProduct, analyticsData, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : map, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? true : z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IMProductWithAnalytics copy$default(IMProductWithAnalytics iMProductWithAnalytics, InstamartProduct instamartProduct, AnalyticsData analyticsData, String str, Map map, Integer num, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            instamartProduct = iMProductWithAnalytics.item;
        }
        if ((i2 & 2) != 0) {
            analyticsData = iMProductWithAnalytics.analyticsData;
        }
        if ((i2 & 4) != 0) {
            str = iMProductWithAnalytics.frontSpinId;
        }
        if ((i2 & 8) != 0) {
            map = iMProductWithAnalytics.variantsWishlistMap;
        }
        if ((i2 & 16) != 0) {
            num = iMProductWithAnalytics.shoppingListQuantity;
        }
        if ((i2 & 32) != 0) {
            z = iMProductWithAnalytics.isAvailableAtStore;
        }
        Integer num2 = num;
        boolean z2 = z;
        return iMProductWithAnalytics.copy(instamartProduct, analyticsData, str, map, num2, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InstamartProduct getItem() {
        return this.item;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFrontSpinId() {
        return this.frontSpinId;
    }

    public final Map<String, Boolean> component4() {
        return this.variantsWishlistMap;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getShoppingListQuantity() {
        return this.shoppingListQuantity;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsAvailableAtStore() {
        return this.isAvailableAtStore;
    }

    @NotNull
    public final IMProductWithAnalytics copy(@NotNull InstamartProduct item, AnalyticsData analyticsData, String frontSpinId, Map<String, Boolean> variantsWishlistMap, Integer shoppingListQuantity, boolean isAvailableAtStore) {
        item.getClass();
        return new IMProductWithAnalytics(item, analyticsData, frontSpinId, variantsWishlistMap, shoppingListQuantity, isAvailableAtStore);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IMProductWithAnalytics)) {
            return false;
        }
        IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) other;
        return Intrinsics.e(this.item, iMProductWithAnalytics.item) && Intrinsics.e(this.analyticsData, iMProductWithAnalytics.analyticsData) && Intrinsics.e(this.frontSpinId, iMProductWithAnalytics.frontSpinId) && Intrinsics.e(this.variantsWishlistMap, iMProductWithAnalytics.variantsWishlistMap) && Intrinsics.e(this.shoppingListQuantity, iMProductWithAnalytics.shoppingListQuantity) && this.isAvailableAtStore == iMProductWithAnalytics.isAvailableAtStore;
    }

    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    public final String getFrontSpinId() {
        return this.frontSpinId;
    }

    @NotNull
    public final InstamartProduct getItem() {
        return this.item;
    }

    public final Integer getShoppingListQuantity() {
        return this.shoppingListQuantity;
    }

    public final Map<String, Boolean> getVariantsWishlistMap() {
        return this.variantsWishlistMap;
    }

    public int hashCode() {
        int iHashCode = this.item.hashCode() * 31;
        AnalyticsData analyticsData = this.analyticsData;
        int iHashCode2 = (iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str = this.frontSpinId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Boolean> map = this.variantsWishlistMap;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        Integer num = this.shoppingListQuantity;
        return Boolean.hashCode(this.isAvailableAtStore) + ((iHashCode4 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final boolean isAvailableAtStore() {
        return this.isAvailableAtStore;
    }

    public final void setFrontSpinId(String str) {
        this.frontSpinId = str;
    }

    public final void setVariantsWishlistMap(Map<String, Boolean> map) {
        this.variantsWishlistMap = map;
    }

    @NotNull
    public String toString() {
        return "IMProductWithAnalytics(item=" + this.item + ", analyticsData=" + this.analyticsData + ", frontSpinId=" + this.frontSpinId + ", variantsWishlistMap=" + this.variantsWishlistMap + ", shoppingListQuantity=" + this.shoppingListQuantity + ", isAvailableAtStore=" + this.isAvailableAtStore + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeParcelable(this.item, flags);
        AnalyticsData analyticsData = this.analyticsData;
        if (analyticsData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            analyticsData.writeToParcel(dest, flags);
        }
        dest.writeString(this.frontSpinId);
        Map<String, Boolean> map = this.variantsWishlistMap;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<String, Boolean> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                dest.writeInt(entry.getValue().booleanValue() ? 1 : 0);
            }
        }
        Integer num = this.shoppingListQuantity;
        if (num == null) {
            dest.writeInt(0);
        } else {
            o6.s(dest, 1, num);
        }
        dest.writeInt(this.isAvailableAtStore ? 1 : 0);
    }

    public IMProductWithAnalytics(@NotNull InstamartProduct instamartProduct, AnalyticsData analyticsData, String str, Map<String, Boolean> map, Integer num, boolean z) {
        instamartProduct.getClass();
        this.item = instamartProduct;
        this.analyticsData = analyticsData;
        this.frontSpinId = str;
        this.variantsWishlistMap = map;
        this.shoppingListQuantity = num;
        this.isAvailableAtStore = z;
    }
}
