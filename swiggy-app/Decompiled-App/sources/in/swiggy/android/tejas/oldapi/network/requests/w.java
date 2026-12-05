package in.swiggy.android.tejas.oldapi.network.requests;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes7.dex */
public class w {

    @SerializedName("email")
    public String mEmail;

    @SerializedName(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE)
    public String mMobile;

    @SerializedName("name")
    public String mName;

    @SerializedName("referral_code")
    public String mReferralCode;

    public w(String str, String str2, String str3, String str4) {
        this.mName = str;
        this.mMobile = str2;
        this.mEmail = str3;
        this.mReferralCode = str4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{name='");
        sb.append(this.mName);
        sb.append("', mobile='");
        sb.append(this.mMobile);
        sb.append("', email='");
        sb.append(this.mEmail);
        sb.append("', referral_code='");
        return androidx.camera.camera2.internal.l.v(sb, this.mReferralCode, "'}");
    }
}
