package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001RB\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nRB\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/responses/w;", "Lin/swiggy/android/tejas/commons/api/models/b;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "mSettingsList", "Ljava/util/HashMap;", "k", "()Ljava/util/HashMap;", "setMSettingsList", "(Ljava/util/HashMap;)V", "xpConfigMap", "l", "setXpConfigMap", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class w extends in.swiggy.android.tejas.commons.api.models.b {

    @SerializedName("options")
    private HashMap<String, String> mSettingsList = null;

    @SerializedName("xp_configParams")
    private HashMap<String, String> xpConfigMap = null;

    /* JADX INFO: renamed from: k, reason: from getter */
    public final HashMap getMSettingsList() {
        return this.mSettingsList;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final HashMap getXpConfigMap() {
        return this.xpConfigMap;
    }
}
