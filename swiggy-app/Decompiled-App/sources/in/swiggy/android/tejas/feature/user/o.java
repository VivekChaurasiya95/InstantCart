package in.swiggy.android.tejas.feature.user;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/user/o;", "", "<init>", "()V", "Lin/swiggy/android/tejas/feature/user/v;", "userIsSuperResponse", "Lin/swiggy/android/tejas/feature/user/v;", "getUserIsSuperResponse", "()Lin/swiggy/android/tejas/feature/user/v;", "Lin/swiggy/android/tejas/feature/user/b0;", "userSuperDetails", "Lin/swiggy/android/tejas/feature/user/b0;", "getUserSuperDetails", "()Lin/swiggy/android/tejas/feature/user/b0;", "Lin/swiggy/android/tejas/feature/user/d0;", "swiggyPayDetails", "Lin/swiggy/android/tejas/feature/user/d0;", "getSwiggyPayDetails", "()Lin/swiggy/android/tejas/feature/user/d0;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class o {

    @SerializedName("SWIGGY_PAY")
    private final d0 swiggyPayDetails;

    @SerializedName("IS_SUPER")
    private final v userIsSuperResponse;

    @SerializedName("SUPER_DETAILS")
    private final b0 userSuperDetails;

    public final c0 a() {
        b0 b0Var = this.userSuperDetails;
        if (b0Var != null) {
            return b0Var.getSuperDetailsValue();
        }
        return null;
    }

    public final boolean b() {
        e0 superValue;
        d0 d0Var = this.swiggyPayDetails;
        return Intrinsics.e((d0Var == null || (superValue = d0Var.getSuperValue()) == null) ? null : superValue.getSwiggyPayEnabled(), Boolean.TRUE);
    }
}
