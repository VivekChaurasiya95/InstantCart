package in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI.response;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/payment/juspayInAppUPI/response/b;", "", "Lin/swiggy/android/swiggylynx/plugin/payment/juspayInAppUPI/response/a;", "a", "Lin/swiggy/android/swiggylynx/plugin/payment/juspayInAppUPI/response/a;", "()Lin/swiggy/android/swiggylynx/plugin/payment/juspayInAppUPI/response/a;", CLConstants.LABEL_ACCOUNT, "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(CLConstants.LABEL_ACCOUNT)
    private final a account = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getAccount() {
        return this.account;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.account, ((b) obj).account);
    }

    public final int hashCode() {
        a aVar = this.account;
        if (aVar == null) {
            return 0;
        }
        return aVar.hashCode();
    }

    public final String toString() {
        return "SelectedAccount(account=" + this.account + ")";
    }
}
