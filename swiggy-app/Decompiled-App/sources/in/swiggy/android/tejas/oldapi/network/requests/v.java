package in.swiggy.android.tejas.oldapi.network.requests;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes7.dex */
public class v {

    @SerializedName(Constants.INSTRUMENTATION_PROVIDER_ATTRIBUTE)
    public String mMobile;

    @SerializedName("password")
    public String mShadow;

    public final String toString() {
        StringBuilder sb = new StringBuilder("{password='");
        sb.append(this.mShadow);
        sb.append("', mobile='");
        return androidx.camera.camera2.internal.l.v(sb, this.mMobile, "'}");
    }
}
