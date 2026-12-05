package in.swiggy.android.tejas.feature.order.model.network;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR(\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001a\u001a\u0004\b$\u0010\u001c\"\u0004\b%\u0010\u001eR$\u0010&\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0004\u001a\u0004\b'\u0010\u0006\"\u0004\b(\u0010\bR$\u0010*\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00100\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b0\u0010\u0004\u001a\u0004\b1\u0010\u0006\"\u0004\b2\u0010\bR$\u00103\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010\u0004\u001a\u0004\b4\u0010\u0006\"\u0004\b5\u0010\bR$\u00107\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010=\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B¨\u0006C"}, d2 = {"Lin/swiggy/android/tejas/feature/order/model/network/g;", "", "", "name", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "", "quantity", "I", "g", "()I", "setQuantity", "(I)V", "", "price", "Ljava/lang/Double;", "getPrice", "()Ljava/lang/Double;", "setPrice", "(Ljava/lang/Double;)V", "", "Lin/swiggy/android/tejas/feature/order/model/network/b;", "addons", "Ljava/util/List;", "a", "()Ljava/util/List;", "setAddons", "(Ljava/util/List;)V", "Lin/swiggy/android/tejas/feature/order/model/network/t;", "variants", "i", "setVariants", "images", "c", "setImages", "itemId", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "setItemId", "", "storeId", "Ljava/lang/Long;", "getStoreId", "()Ljava/lang/Long;", "setStoreId", "(Ljava/lang/Long;)V", "comment", "getComment", "setComment", "type", "h", "setType", "Lin/swiggy/android/tejas/feature/order/model/network/DashPackageDetails;", "packageDetails", "Lin/swiggy/android/tejas/feature/order/model/network/DashPackageDetails;", "f", "()Lin/swiggy/android/tejas/feature/order/model/network/DashPackageDetails;", "setPackageDetails", "(Lin/swiggy/android/tejas/feature/order/model/network/DashPackageDetails;)V", "guestCount", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "setGuestCount", "(Ljava/lang/Integer;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g {

    @SerializedName("addons")
    @NotNull
    private List<b> addons;

    @SerializedName("comment")
    private String comment;

    @SerializedName("guestCount")
    private Integer guestCount;

    @SerializedName("imageIds")
    @NotNull
    private List<String> images;

    @SerializedName("itemId")
    private String itemId;

    @SerializedName("name")
    private String name;

    @SerializedName("packageDetails")
    private DashPackageDetails packageDetails;

    @SerializedName("price")
    private Double price;

    @SerializedName("quantity")
    private int quantity;

    @SerializedName("storeId")
    private Long storeId;

    @SerializedName("type")
    private String type;

    @SerializedName("variants")
    @NotNull
    private List<t> variants;

    public g() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.name = null;
        this.quantity = 0;
        this.price = null;
        this.addons = arrayList;
        this.variants = arrayList2;
        this.images = arrayList3;
        this.itemId = null;
        this.storeId = null;
        this.comment = null;
        this.type = null;
        this.packageDetails = null;
        this.guestCount = null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getAddons() {
        return this.addons;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getGuestCount() {
        return this.guestCount;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getImages() {
        return this.images;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.name, gVar.name) && this.quantity == gVar.quantity && Intrinsics.e(this.price, gVar.price) && Intrinsics.e(this.addons, gVar.addons) && Intrinsics.e(this.variants, gVar.variants) && Intrinsics.e(this.images, gVar.images) && Intrinsics.e(this.itemId, gVar.itemId) && Intrinsics.e(this.storeId, gVar.storeId) && Intrinsics.e(this.comment, gVar.comment) && Intrinsics.e(this.type, gVar.type) && Intrinsics.e(this.packageDetails, gVar.packageDetails) && Intrinsics.e(this.guestCount, gVar.guestCount);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final DashPackageDetails getPackageDetails() {
        return this.packageDetails;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final int hashCode() {
        String str = this.name;
        int iB = androidx.camera.camera2.internal.l.b(this.quantity, (str == null ? 0 : str.hashCode()) * 31, 31);
        Double d2 = this.price;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iB + (d2 == null ? 0 : d2.hashCode())) * 31, 31, this.addons), 31, this.variants), 31, this.images);
        String str2 = this.itemId;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l2 = this.storeId;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.comment;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.type;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        DashPackageDetails dashPackageDetails = this.packageDetails;
        int iHashCode5 = (iHashCode4 + (dashPackageDetails == null ? 0 : dashPackageDetails.hashCode())) * 31;
        Integer num = this.guestCount;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final List getVariants() {
        return this.variants;
    }

    public final String toString() {
        String str = this.name;
        int i2 = this.quantity;
        Double d2 = this.price;
        List<b> list = this.addons;
        List<t> list2 = this.variants;
        List<String> list3 = this.images;
        String str2 = this.itemId;
        Long l2 = this.storeId;
        String str3 = this.comment;
        String str4 = this.type;
        DashPackageDetails dashPackageDetails = this.packageDetails;
        Integer num = this.guestCount;
        StringBuilder sbR = androidx.activity.a.r(i2, "DashItem(name=", str, ", quantity=", ", price=");
        sbR.append(d2);
        sbR.append(", addons=");
        sbR.append(list);
        sbR.append(", variants=");
        com.google.android.gms.internal.ads.a.y(sbR, list2, ", images=", list3, ", itemId=");
        sbR.append(str2);
        sbR.append(", storeId=");
        sbR.append(l2);
        sbR.append(", comment=");
        androidx.compose.ui.unit.a.z(sbR, str3, ", type=", str4, ", packageDetails=");
        sbR.append(dashPackageDetails);
        sbR.append(", guestCount=");
        sbR.append(num);
        sbR.append(")");
        return sbR.toString();
    }
}
