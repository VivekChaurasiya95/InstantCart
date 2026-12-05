package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class g0 extends in.swiggy.android.tejas.commons.api.models.b {

    @SerializedName("appConfigList")
    public HashMap<String, String> appConfigList;

    @SerializedName("messages_response")
    public v messages;

    @SerializedName("options")
    public Map<String, String> options;

    @SerializedName("xp_configParams")
    public HashMap<String, String> xpConfigMap;

    public final String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }
}
