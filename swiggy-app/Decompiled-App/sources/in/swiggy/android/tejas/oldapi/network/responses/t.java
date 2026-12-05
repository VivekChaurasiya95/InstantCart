package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class t {

    @SerializedName("active")
    public String mActive;

    @SerializedName("passwordEnabled")
    public String mPasswordEnabled;

    @SerializedName("registered")
    public String mRegistered;

    @SerializedName("verified")
    public String mVerified;

    public final String toString() {
        StringBuilder sb = new StringBuilder("LoginCheckParamsData{verified='");
        sb.append(this.mVerified);
        sb.append("'registered='");
        sb.append(this.mRegistered);
        sb.append("'passwordEnabled='");
        sb.append(this.mPasswordEnabled);
        sb.append("'active='");
        return androidx.camera.camera2.internal.l.v(sb, this.mActive, "'}");
    }
}
