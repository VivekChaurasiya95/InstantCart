package in.swiggy.android.tejas.im.feature.model.cartdata;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jg\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012¨\u0006+"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/PostCartData;", "", "source", "", "cartAnalyticsMetaInfo", "Lin/swiggy/android/tejas/im/feature/model/cartdata/CartAnalyticsMetaInfo;", FirebaseAnalytics.Param.LOCATION, "Lin/swiggy/android/tejas/im/feature/model/cartdata/Location;", FirebaseAnalytics.Param.ITEMS, "", "Lin/swiggy/android/tejas/im/feature/model/cartdata/Item;", "supplementaryItems", "cartMetaData", "Lin/swiggy/android/tejas/im/feature/model/cartdata/CartMetaData;", "cartType", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/CartAnalyticsMetaInfo;Lin/swiggy/android/tejas/im/feature/model/cartdata/Location;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/tejas/im/feature/model/cartdata/CartMetaData;Ljava/lang/String;)V", "getSource", "()Ljava/lang/String;", "getCartAnalyticsMetaInfo", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/CartAnalyticsMetaInfo;", "getLocation", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/Location;", "getItems", "()Ljava/util/List;", "getSupplementaryItems", "getCartMetaData", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/CartMetaData;", "getCartType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PostCartData {

    @SerializedName("cartAnalyticsMetaInfo")
    private final CartAnalyticsMetaInfo cartAnalyticsMetaInfo;

    @SerializedName("cartMetaData")
    private final CartMetaData cartMetaData;

    @SerializedName("cartType")
    private final String cartType;

    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    @NotNull
    private final List<Item> items;

    @SerializedName(FirebaseAnalytics.Param.LOCATION)
    private final Location location;

    @SerializedName("source")
    private final String source;

    @SerializedName("supplementaryItems")
    private final List<Item> supplementaryItems;

    public PostCartData(String str, CartAnalyticsMetaInfo cartAnalyticsMetaInfo, Location location, List list, List list2, CartMetaData cartMetaData, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? new CartAnalyticsMetaInfo(null, null, null, 7, null) : cartAnalyticsMetaInfo, (i2 & 4) != 0 ? new Location(null, null, 3, null) : location, (i2 & 8) != 0 ? EmptyList.f87280a : list, (i2 & 16) != 0 ? null : list2, (i2 & 32) != 0 ? new CartMetaData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null) : cartMetaData, (i2 & 64) != 0 ? null : str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PostCartData copy$default(PostCartData postCartData, String str, CartAnalyticsMetaInfo cartAnalyticsMetaInfo, Location location, List list, List list2, CartMetaData cartMetaData, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = postCartData.source;
        }
        if ((i2 & 2) != 0) {
            cartAnalyticsMetaInfo = postCartData.cartAnalyticsMetaInfo;
        }
        if ((i2 & 4) != 0) {
            location = postCartData.location;
        }
        if ((i2 & 8) != 0) {
            list = postCartData.items;
        }
        if ((i2 & 16) != 0) {
            list2 = postCartData.supplementaryItems;
        }
        if ((i2 & 32) != 0) {
            cartMetaData = postCartData.cartMetaData;
        }
        if ((i2 & 64) != 0) {
            str2 = postCartData.cartType;
        }
        CartMetaData cartMetaData2 = cartMetaData;
        String str3 = str2;
        List list3 = list2;
        Location location2 = location;
        return postCartData.copy(str, cartAnalyticsMetaInfo, location2, list, list3, cartMetaData2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CartAnalyticsMetaInfo getCartAnalyticsMetaInfo() {
        return this.cartAnalyticsMetaInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Location getLocation() {
        return this.location;
    }

    @NotNull
    public final List<Item> component4() {
        return this.items;
    }

    public final List<Item> component5() {
        return this.supplementaryItems;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final CartMetaData getCartMetaData() {
        return this.cartMetaData;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCartType() {
        return this.cartType;
    }

    @NotNull
    public final PostCartData copy(String source, CartAnalyticsMetaInfo cartAnalyticsMetaInfo, Location location, @NotNull List<Item> items, List<Item> supplementaryItems, CartMetaData cartMetaData, String cartType) {
        items.getClass();
        return new PostCartData(source, cartAnalyticsMetaInfo, location, items, supplementaryItems, cartMetaData, cartType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostCartData)) {
            return false;
        }
        PostCartData postCartData = (PostCartData) other;
        return Intrinsics.e(this.source, postCartData.source) && Intrinsics.e(this.cartAnalyticsMetaInfo, postCartData.cartAnalyticsMetaInfo) && Intrinsics.e(this.location, postCartData.location) && Intrinsics.e(this.items, postCartData.items) && Intrinsics.e(this.supplementaryItems, postCartData.supplementaryItems) && Intrinsics.e(this.cartMetaData, postCartData.cartMetaData) && Intrinsics.e(this.cartType, postCartData.cartType);
    }

    public final CartAnalyticsMetaInfo getCartAnalyticsMetaInfo() {
        return this.cartAnalyticsMetaInfo;
    }

    public final CartMetaData getCartMetaData() {
        return this.cartMetaData;
    }

    public final String getCartType() {
        return this.cartType;
    }

    @NotNull
    public final List<Item> getItems() {
        return this.items;
    }

    public final Location getLocation() {
        return this.location;
    }

    public final String getSource() {
        return this.source;
    }

    public final List<Item> getSupplementaryItems() {
        return this.supplementaryItems;
    }

    public int hashCode() {
        String str = this.source;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CartAnalyticsMetaInfo cartAnalyticsMetaInfo = this.cartAnalyticsMetaInfo;
        int iHashCode2 = (iHashCode + (cartAnalyticsMetaInfo == null ? 0 : cartAnalyticsMetaInfo.hashCode())) * 31;
        Location location = this.location;
        int iD = l.d((iHashCode2 + (location == null ? 0 : location.hashCode())) * 31, 31, this.items);
        List<Item> list = this.supplementaryItems;
        int iHashCode3 = (iD + (list == null ? 0 : list.hashCode())) * 31;
        CartMetaData cartMetaData = this.cartMetaData;
        int iHashCode4 = (iHashCode3 + (cartMetaData == null ? 0 : cartMetaData.hashCode())) * 31;
        String str2 = this.cartType;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.source;
        CartAnalyticsMetaInfo cartAnalyticsMetaInfo = this.cartAnalyticsMetaInfo;
        Location location = this.location;
        List<Item> list = this.items;
        List<Item> list2 = this.supplementaryItems;
        CartMetaData cartMetaData = this.cartMetaData;
        String str2 = this.cartType;
        StringBuilder sb = new StringBuilder("PostCartData(source=");
        sb.append(str);
        sb.append(", cartAnalyticsMetaInfo=");
        sb.append(cartAnalyticsMetaInfo);
        sb.append(", location=");
        sb.append(location);
        sb.append(", items=");
        sb.append(list);
        sb.append(", supplementaryItems=");
        sb.append(list2);
        sb.append(", cartMetaData=");
        sb.append(cartMetaData);
        sb.append(", cartType=");
        return l.v(sb, str2, ")");
    }

    public PostCartData(String str, CartAnalyticsMetaInfo cartAnalyticsMetaInfo, Location location, @NotNull List<Item> list, List<Item> list2, CartMetaData cartMetaData, String str2) {
        list.getClass();
        this.source = str;
        this.cartAnalyticsMetaInfo = cartAnalyticsMetaInfo;
        this.location = location;
        this.items = list;
        this.supplementaryItems = list2;
        this.cartMetaData = cartMetaData;
        this.cartType = str2;
    }

    public PostCartData() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}
