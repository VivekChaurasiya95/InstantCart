package in.swiggy.android.payment.utility.juspay.model;

import com.google.firebase.messaging.Constants;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\b\u0010\u0010¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/payment/utility/juspay/model/a;", "", "", "a", "Ljava/lang/String;", "getCategory", "()Ljava/lang/String;", "category", "b", "getSubcategory", "subcategory", "c", Constants.ScionAnalytics.PARAM_LABEL, "Lin/swiggy/android/payment/utility/juspay/model/b;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Lin/swiggy/android/payment/utility/juspay/model/b;", "()Lin/swiggy/android/payment/utility/juspay/model/b;", "value", "payments"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("category")
    private final String category;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("subcategory")
    private final String subcategory;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName(Constants.ScionAnalytics.PARAM_LABEL)
    private final String label;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("value")
    private final b value;

    public a(String str, String str2, String str3, b bVar) {
        this.category = str;
        this.subcategory = str2;
        this.label = str3;
        this.value = bVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getValue() {
        return this.value;
    }

    public final a c() {
        String lowerCase;
        String lowerCase2;
        String lowerCase3;
        String str = this.category;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        String str2 = this.subcategory;
        if (str2 != null) {
            lowerCase2 = str2.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
        } else {
            lowerCase2 = null;
        }
        String str3 = this.label;
        if (str3 != null) {
            lowerCase3 = str3.toLowerCase(Locale.ROOT);
            lowerCase3.getClass();
        } else {
            lowerCase3 = null;
        }
        b bVar = this.value;
        return new a(lowerCase, lowerCase2, lowerCase3, bVar != null ? bVar.g() : null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.category, aVar.category) && Intrinsics.e(this.subcategory, aVar.subcategory) && Intrinsics.e(this.label, aVar.label) && Intrinsics.e(this.value, aVar.value);
    }

    public final int hashCode() {
        String str = this.category;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subcategory;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.label;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        b bVar = this.value;
        return iHashCode3 + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.category;
        String str2 = this.subcategory;
        String str3 = this.label;
        b bVar = this.value;
        StringBuilder sbW = w.w("AnalyticEventPayload(category=", str, ", subcategory=", str2, ", label=");
        sbW.append(str3);
        sbW.append(", value=");
        sbW.append(bVar);
        sbW.append(")");
        return sbW.toString();
    }
}
