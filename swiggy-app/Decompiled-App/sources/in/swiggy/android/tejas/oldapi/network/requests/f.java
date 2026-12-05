package in.swiggy.android.tejas.oldapi.network.requests;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class f {

    @SerializedName("areaNames")
    public List<String> mAreaNames;

    @SerializedName("lat")
    public double mLat;

    @SerializedName("lng")
    public double mLng;

    public final String toString() {
        StringBuilder sb = new StringBuilder("PostableAreaList{mAreaNames='");
        sb.append(this.mAreaNames);
        sb.append("'mLat='");
        sb.append(this.mLat);
        sb.append("'mLng='");
        return com.airbnb.lottie.compose.a.p(sb, this.mLng, "'}");
    }
}
