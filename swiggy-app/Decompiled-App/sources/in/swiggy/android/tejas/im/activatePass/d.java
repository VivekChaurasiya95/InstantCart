package in.swiggy.android.tejas.im.activatePass;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/im/activatePass/d;", "", "Lin/swiggy/android/tejas/im/activatePass/i;", "userPass", "Lin/swiggy/android/tejas/im/activatePass/i;", "getUserPass", "()Lin/swiggy/android/tejas/im/activatePass/i;", "", CLConstants.FIELD_ERROR_CODE, "I", "getErrorCode", "()I", "", "errorMessage", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("userPass")
    private final i userPass = null;

    @SerializedName(CLConstants.FIELD_ERROR_CODE)
    private final int errorCode = 0;

    @SerializedName("errorMessage")
    @NotNull
    private final String errorMessage = "";

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.userPass, dVar.userPass) && this.errorCode == dVar.errorCode && Intrinsics.e(this.errorMessage, dVar.errorMessage);
    }

    public final int hashCode() {
        i iVar = this.userPass;
        return this.errorMessage.hashCode() + l.b(this.errorCode, (iVar == null ? 0 : iVar.hashCode()) * 31, 31);
    }

    public final String toString() {
        i iVar = this.userPass;
        int i2 = this.errorCode;
        String str = this.errorMessage;
        StringBuilder sb = new StringBuilder("FailedUserPass(userPass=");
        sb.append(iVar);
        sb.append(", errorCode=");
        sb.append(i2);
        sb.append(", errorMessage=");
        return l.v(sb, str, ")");
    }
}
