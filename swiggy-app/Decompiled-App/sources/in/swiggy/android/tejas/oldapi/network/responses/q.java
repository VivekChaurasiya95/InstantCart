package in.swiggy.android.tejas.oldapi.network.responses;

import android.util.ArrayMap;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class q {

    @SerializedName("payment")
    public p croutonData;

    @SerializedName("feedback")
    public s mFeedbackData;

    @SerializedName("options")
    public ArrayMap<String, String> mSettingsList;

    @SerializedName("xp_configParams")
    public ArrayMap<String, String> xpConfigMap;

    public final boolean a() {
        ArrayList arrayListA;
        s sVar = this.mFeedbackData;
        return (sVar == null || (arrayListA = sVar.a()) == null || arrayListA.isEmpty()) ? false : true;
    }

    public final boolean b() {
        p pVar = this.croutonData;
        return (pVar == null || pVar.c() == null) ? false : true;
    }

    public final boolean c() {
        p pVar = this.croutonData;
        return (pVar == null || pVar.getRefundsDetail() == null) ? false : true;
    }

    public final String toString() {
        return "LaunchData{mSettingsList=" + this.mSettingsList + ", mFeedbackData=" + this.mFeedbackData + ", xpConfigMap=" + this.xpConfigMap + ", croutonData=" + this.croutonData + '}';
    }
}
