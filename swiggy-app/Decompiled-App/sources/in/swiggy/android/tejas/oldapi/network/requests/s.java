package in.swiggy.android.tejas.oldapi.network.requests;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001R.\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R*\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/requests/s;", "", "", "", "mSettingsList", "Ljava/util/Map;", "getMSettingsList", "()Ljava/util/Map;", "setMSettingsList", "(Ljava/util/Map;)V", "", "xpExperimentList", "Ljava/util/List;", "getXpExperimentList", "()Ljava/util/List;", "setXpExperimentList", "(Ljava/util/List;)V", "appConfigList", "getAppConfigList", "setAppConfigList", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class s {

    @SerializedName("appConfigList")
    private List<String> appConfigList;

    @SerializedName("options")
    @NotNull
    private Map<String, String> mSettingsList;

    @SerializedName("xp_configParams")
    @NotNull
    private List<String> xpExperimentList;

    public s(LinkedHashMap linkedHashMap, List list, List list2) {
        list.getClass();
        this.mSettingsList = linkedHashMap;
        this.xpExperimentList = list;
        this.appConfigList = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.mSettingsList, sVar.mSettingsList) && Intrinsics.e(this.xpExperimentList, sVar.xpExperimentList) && Intrinsics.e(this.appConfigList, sVar.appConfigList);
    }

    public final int hashCode() {
        int iD = androidx.camera.camera2.internal.l.d(this.mSettingsList.hashCode() * 31, 31, this.xpExperimentList);
        List<String> list = this.appConfigList;
        return iD + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        Map<String, String> map = this.mSettingsList;
        List<String> list = this.xpExperimentList;
        List<String> list2 = this.appConfigList;
        StringBuilder sb = new StringBuilder("PostablePreLaunchRequest(mSettingsList=");
        sb.append(map);
        sb.append(", xpExperimentList=");
        sb.append(list);
        sb.append(", appConfigList=");
        return a1.m(sb, list2, ")");
    }
}
