package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import com.payu.threeDS2.constants.LoggingConstants;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class v {

    @SerializedName("values")
    public Map<String, String> values;

    @SerializedName(LoggingConstants.VERSION_KEY)
    public String version;

    public final String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }
}
