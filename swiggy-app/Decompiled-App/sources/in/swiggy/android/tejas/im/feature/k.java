package in.swiggy.android.tejas.im.feature;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R*\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/im/feature/k;", "", "", "productId", "Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/String;", "parentProductId", "c", "spinId", "getSpinId", "", "pageVariant", "Ljava/lang/Integer;", "getPageVariant", "()Ljava/lang/Integer;", "productAdTrackingId", "getProductAdTrackingId", "Ljava/util/ArrayList;", "Lin/swiggy/android/tejas/im/feature/a;", "Lkotlin/collections/ArrayList;", Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES, "Ljava/util/ArrayList;", "b", "()Ljava/util/ArrayList;", "Lin/swiggy/android/tejas/im/feature/l;", "productDiscoveryVariant", "Lin/swiggy/android/tejas/im/feature/l;", "getProductDiscoveryVariant", "()Lin/swiggy/android/tejas/im/feature/l;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class k {

    @SerializedName("selected_variant_attributes")
    @NotNull
    private final ArrayList<a> attributes;

    @SerializedName("page_variant")
    private final Integer pageVariant;

    @SerializedName("parent_product_id")
    private final String parentProductId;

    @SerializedName("product_ad_tracking_id")
    private final String productAdTrackingId;

    @SerializedName("discovery_variant")
    private final l productDiscoveryVariant;

    @SerializedName("product_id")
    private final String productId;

    @SerializedName("preferred_spin_id")
    private final String spinId;

    public /* synthetic */ k(String str, String str2, String str3, Integer num, String str4, ArrayList arrayList, l lVar, int i2) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? new ArrayList() : arrayList, (i2 & 64) != 0 ? null : lVar);
    }

    public static k a(k kVar, String str, String str2, String str3, int i2) {
        String str4 = kVar.parentProductId;
        Integer num = (i2 & 8) != 0 ? kVar.pageVariant : 2;
        if ((i2 & 16) != 0) {
            str3 = kVar.productAdTrackingId;
        }
        ArrayList<a> arrayList = kVar.attributes;
        l lVar = kVar.productDiscoveryVariant;
        kVar.getClass();
        arrayList.getClass();
        return new k(str, str4, str2, num, str3, arrayList, lVar);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ArrayList getAttributes() {
        return this.attributes;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getParentProductId() {
        return this.parentProductId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.productId, kVar.productId) && Intrinsics.e(this.parentProductId, kVar.parentProductId) && Intrinsics.e(this.spinId, kVar.spinId) && Intrinsics.e(this.pageVariant, kVar.pageVariant) && Intrinsics.e(this.productAdTrackingId, kVar.productAdTrackingId) && Intrinsics.e(this.attributes, kVar.attributes) && Intrinsics.e(this.productDiscoveryVariant, kVar.productDiscoveryVariant);
    }

    public final int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.parentProductId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.spinId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.pageVariant;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.productAdTrackingId;
        int iHashCode5 = (this.attributes.hashCode() + ((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31;
        l lVar = this.productDiscoveryVariant;
        return iHashCode5 + (lVar != null ? lVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.productId;
        String str2 = this.parentProductId;
        String str3 = this.spinId;
        Integer num = this.pageVariant;
        String str4 = this.productAdTrackingId;
        ArrayList<a> arrayList = this.attributes;
        l lVar = this.productDiscoveryVariant;
        StringBuilder sbW = w.w("PDPPostRequest(productId=", str, ", parentProductId=", str2, ", spinId=");
        androidx.activity.a.y(num, str3, ", pageVariant=", ", productAdTrackingId=", sbW);
        sbW.append(str4);
        sbW.append(", attributes=");
        sbW.append(arrayList);
        sbW.append(", productDiscoveryVariant=");
        sbW.append(lVar);
        sbW.append(")");
        return sbW.toString();
    }

    public k(String str, String str2, String str3, Integer num, String str4, ArrayList arrayList, l lVar) {
        arrayList.getClass();
        this.productId = str;
        this.parentProductId = str2;
        this.spinId = str3;
        this.pageVariant = num;
        this.productAdTrackingId = str4;
        this.attributes = arrayList;
        this.productDiscoveryVariant = lVar;
    }

    public k() {
        this(null, null, null, null, null, null, null, 127);
    }
}
