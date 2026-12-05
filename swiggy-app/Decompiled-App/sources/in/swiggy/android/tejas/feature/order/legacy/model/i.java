package in.swiggy.android.tejas.feature.order.legacy.model;

import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u0018\u0010\bR$\u0010\u0019\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0011\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R$\u0010\u001c\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u0015R$\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010&\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0011\u001a\u0004\b'\u0010\u0013\"\u0004\b(\u0010\u0015R$\u0010*\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00060"}, d2 = {"Lin/swiggy/android/tejas/feature/order/legacy/model/i;", "", "", "name", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "displayName", "getDisplayName", "setDisplayName", "paymentCode", "a", "setPaymentCode", "", "enabled", "Ljava/lang/Boolean;", "getEnabled", "()Ljava/lang/Boolean;", "setEnabled", "(Ljava/lang/Boolean;)V", "groupName", "getGroupName", "setGroupName", "couponApplicable", "getCouponApplicable", "setCouponApplicable", "preferred", "getPreferred", "setPreferred", "Lin/swiggy/android/tejas/feature/order/legacy/model/h;", "meta", "Lin/swiggy/android/tejas/feature/order/legacy/model/h;", "getMeta", "()Lin/swiggy/android/tejas/feature/order/legacy/model/h;", "setMeta", "(Lin/swiggy/android/tejas/feature/order/legacy/model/h;)V", "splitPayEnabled", "getSplitPayEnabled", "setSplitPayEnabled", "", "preferredPriority", "Ljava/lang/Integer;", "getPreferredPriority", "()Ljava/lang/Integer;", "setPreferredPriority", "(Ljava/lang/Integer;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class i {

    @SerializedName("name")
    private String name = null;

    @SerializedName("displayName")
    private String displayName = null;

    @SerializedName("paymentCode")
    private String paymentCode = null;

    @SerializedName("enabled")
    private Boolean enabled = null;

    @SerializedName("groupName")
    private String groupName = null;

    @SerializedName("couponApplicable")
    private Boolean couponApplicable = null;

    @SerializedName("preferred")
    private Boolean preferred = null;

    @SerializedName("meta")
    private h meta = null;

    @SerializedName("splitPayEnabled")
    private Boolean splitPayEnabled = null;

    @SerializedName("preferredPriority")
    private Integer preferredPriority = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getPaymentCode() {
        return this.paymentCode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.name, iVar.name) && Intrinsics.e(this.displayName, iVar.displayName) && Intrinsics.e(this.paymentCode, iVar.paymentCode) && Intrinsics.e(this.enabled, iVar.enabled) && Intrinsics.e(this.groupName, iVar.groupName) && Intrinsics.e(this.couponApplicable, iVar.couponApplicable) && Intrinsics.e(this.preferred, iVar.preferred) && Intrinsics.e(this.meta, iVar.meta) && Intrinsics.e(this.splitPayEnabled, iVar.splitPayEnabled) && Intrinsics.e(this.preferredPriority, iVar.preferredPriority);
    }

    public final int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.displayName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.paymentCode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.enabled;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.groupName;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool2 = this.couponApplicable;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.preferred;
        int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        h hVar = this.meta;
        int iHashCode8 = (iHashCode7 + (hVar == null ? 0 : hVar.hashCode())) * 31;
        Boolean bool4 = this.splitPayEnabled;
        int iHashCode9 = (iHashCode8 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Integer num = this.preferredPriority;
        return iHashCode9 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        String str = this.name;
        String str2 = this.displayName;
        String str3 = this.paymentCode;
        Boolean bool = this.enabled;
        String str4 = this.groupName;
        Boolean bool2 = this.couponApplicable;
        Boolean bool3 = this.preferred;
        h hVar = this.meta;
        Boolean bool4 = this.splitPayEnabled;
        Integer num = this.preferredPriority;
        StringBuilder sbW = w.w("PaymentMethodData(name=", str, ", displayName=", str2, ", paymentCode=");
        k.B(sbW, str3, ", enabled=", bool, ", groupName=");
        k.B(sbW, str4, ", couponApplicable=", bool2, ", preferred=");
        sbW.append(bool3);
        sbW.append(", meta=");
        sbW.append(hVar);
        sbW.append(", splitPayEnabled=");
        sbW.append(bool4);
        sbW.append(", preferredPriority=");
        sbW.append(num);
        sbW.append(")");
        return sbW.toString();
    }
}
