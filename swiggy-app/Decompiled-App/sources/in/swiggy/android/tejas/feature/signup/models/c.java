package in.swiggy.android.tejas.feature.signup.models;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.oldapi.network.requests.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/signup/models/c;", "", "Lin/swiggy/android/tejas/oldapi/network/requests/w;", "signUpReqData", "Lin/swiggy/android/tejas/oldapi/network/requests/w;", "getSignUpReqData", "()Lin/swiggy/android/tejas/oldapi/network/requests/w;", "Lin/swiggy/android/tejas/feature/signup/models/a;", "cloningSignals", "Lin/swiggy/android/tejas/feature/signup/models/a;", "getCloningSignals", "()Lin/swiggy/android/tejas/feature/signup/models/a;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("cloningSignalsData")
    @NotNull
    private final a cloningSignals;

    @SerializedName("signUp")
    @NotNull
    private final w signUpReqData;

    public c(w wVar, a aVar) {
        wVar.getClass();
        this.signUpReqData = wVar;
        this.cloningSignals = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.signUpReqData, cVar.signUpReqData) && Intrinsics.e(this.cloningSignals, cVar.cloningSignals);
    }

    public final int hashCode() {
        return this.cloningSignals.hashCode() + (this.signUpReqData.hashCode() * 31);
    }

    public final String toString() {
        return "SignUpRequest(signUpReqData=" + this.signUpReqData + ", cloningSignals=" + this.cloningSignals + ")";
    }
}
