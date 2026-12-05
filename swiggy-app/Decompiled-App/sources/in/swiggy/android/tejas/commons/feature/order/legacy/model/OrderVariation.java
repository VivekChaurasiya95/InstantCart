package in.swiggy.android.tejas.commons.feature.order.legacy.model;

import androidx.appcompat.widget.a1;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J7\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/order/legacy/model/OrderVariation;", "", "groupId", "", "variationId", "price", "", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;)V", "getGroupId", "()Ljava/lang/String;", "setGroupId", "(Ljava/lang/String;)V", "getVariationId", "setVariationId", "getPrice", "()D", "setPrice", "(D)V", "getName", "setName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class OrderVariation {

    @SerializedName(alternate = {"groupId"}, value = FirebaseAnalytics.Param.GROUP_ID)
    private String groupId;

    @SerializedName("name")
    private String name;

    @SerializedName("price")
    private double price;

    @SerializedName(alternate = {"variationId"}, value = "variation_id")
    private String variationId;

    public /* synthetic */ OrderVariation(String str, String str2, double d2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d2, (i2 & 8) != 0 ? null : str3);
    }

    public static /* synthetic */ OrderVariation copy$default(OrderVariation orderVariation, String str, String str2, double d2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = orderVariation.groupId;
        }
        if ((i2 & 2) != 0) {
            str2 = orderVariation.variationId;
        }
        if ((i2 & 4) != 0) {
            d2 = orderVariation.price;
        }
        if ((i2 & 8) != 0) {
            str3 = orderVariation.name;
        }
        String str4 = str3;
        return orderVariation.copy(str, str2, d2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGroupId() {
        return this.groupId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVariationId() {
        return this.variationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final OrderVariation copy(String groupId, String variationId, double price, String name) {
        return new OrderVariation(groupId, variationId, price, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderVariation)) {
            return false;
        }
        OrderVariation orderVariation = (OrderVariation) other;
        return Intrinsics.e(this.groupId, orderVariation.groupId) && Intrinsics.e(this.variationId, orderVariation.variationId) && Double.compare(this.price, orderVariation.price) == 0 && Intrinsics.e(this.name, orderVariation.name);
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getName() {
        return this.name;
    }

    public final double getPrice() {
        return this.price;
    }

    public final String getVariationId() {
        return this.variationId;
    }

    public int hashCode() {
        String str = this.groupId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.variationId;
        int iB = a1.b(this.price, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.name;
        return iB + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPrice(double d2) {
        this.price = d2;
    }

    public final void setVariationId(String str) {
        this.variationId = str;
    }

    @NotNull
    public String toString() {
        String str = this.groupId;
        String str2 = this.variationId;
        double d2 = this.price;
        String str3 = this.name;
        StringBuilder sbW = w.w("OrderVariation(groupId=", str, ", variationId=", str2, ", price=");
        sbW.append(d2);
        sbW.append(", name=");
        sbW.append(str3);
        sbW.append(")");
        return sbW.toString();
    }

    public OrderVariation(String str, String str2, double d2, String str3) {
        this.groupId = str;
        this.variationId = str2;
        this.price = d2;
        this.name = str3;
    }

    public OrderVariation() {
        this(null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, 15, null);
    }
}
