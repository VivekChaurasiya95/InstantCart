package in.swiggy.android.tejas.feature.address.model;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/address/model/k;", "Lin/swiggy/android/tejas/feature/address/model/d;", "", "addressId", "Ljava/lang/String;", "R", "()Ljava/lang/String;", "T", "(Ljava/lang/String;)V", AnalyticsAttribute.USER_ID_ATTRIBUTE, "S", "U", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class k extends d {

    @SerializedName(EditReceiverDetailsProcessor.KEY_ADDRESS_ID)
    private String addressId;
    private String userId;

    public k(int i2) {
        super(0);
        this.addressId = null;
        this.userId = null;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    public final void T(String str) {
        this.addressId = str;
    }

    public final void U(String str) {
        this.userId = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.addressId, kVar.addressId) && Intrinsics.e(this.userId, kVar.userId);
    }

    public final int hashCode() {
        String str = this.addressId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.userId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String strC = m.t().c(this);
        strC.getClass();
        return strC;
    }

    public k() {
        this(0);
    }
}
