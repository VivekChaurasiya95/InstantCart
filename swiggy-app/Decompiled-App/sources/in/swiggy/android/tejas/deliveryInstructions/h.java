package in.swiggy.android.tejas.deliveryInstructions;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/deliveryInstructions/h;", "", "", "phoneNo", "Ljava/lang/String;", "getPhoneNo", "()Ljava/lang/String;", "coach", "getCoach", "berth", "getBerth", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class h {

    @SerializedName("berth")
    private final String berth;

    @SerializedName("coach")
    private final String coach;

    @SerializedName("phone_no")
    private final String phoneNo;

    public h(String str, String str2, String str3) {
        this.phoneNo = str;
        this.coach = str2;
        this.berth = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.phoneNo, hVar.phoneNo) && Intrinsics.e(this.coach, hVar.coach) && Intrinsics.e(this.berth, hVar.berth);
    }

    public final int hashCode() {
        String str = this.phoneNo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.coach;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.berth;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.phoneNo;
        String str2 = this.coach;
        return l.v(w.w("IrctcUserDetails(phoneNo=", str, ", coach=", str2, ", berth="), this.berth, ")");
    }

    public h() {
        this(null, null, null);
    }
}
