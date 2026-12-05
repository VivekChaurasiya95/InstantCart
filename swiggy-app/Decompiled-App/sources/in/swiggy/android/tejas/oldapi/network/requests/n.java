package in.swiggy.android.tejas.oldapi.network.requests;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class n {

    @SerializedName("options")
    Map<String, String> mSettingsList;

    @SerializedName("xp_configParams")
    public List<String> xpExperimentList;

    @SerializedName("track_enabled")
    boolean sendTrackData = true;

    @SerializedName("feedback_enabled")
    boolean sendFeedbackData = true;

    public n(LinkedHashMap linkedHashMap) {
        this.mSettingsList = linkedHashMap;
    }

    public final void a(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.xpExperimentList = list;
    }

    public final String toString() {
        return a1.n(new StringBuilder("{mSettingsList : "), this.mSettingsList, "}");
    }
}
