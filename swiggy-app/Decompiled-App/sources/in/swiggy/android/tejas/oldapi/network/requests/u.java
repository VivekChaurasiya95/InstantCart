package in.swiggy.android.tejas.oldapi.network.requests;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class u {

    @SerializedName("appConfigList")
    public List<String> appConfigList;

    @SerializedName("messages")
    d messageVersion;

    @SerializedName("options")
    Map<String, String> settingsList;

    @SerializedName("xp_configParams")
    public List<String> xpExperimentList;

    public u(String str, LinkedHashMap linkedHashMap) {
        this.settingsList = linkedHashMap;
        d dVar = new d();
        dVar.version = str;
        this.messageVersion = dVar;
    }

    public final void a(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.appConfigList = list;
    }

    public final void b(List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        this.xpExperimentList = list;
    }
}
