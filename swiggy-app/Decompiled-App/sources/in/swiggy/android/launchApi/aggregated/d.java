package in.swiggy.android.launchApi.aggregated;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.oldapi.network.responses.l0;
import in.swiggy.android.tejas.oldapi.network.responses.o;
import in.swiggy.android.tejas.oldapi.network.responses.q;
import in.swiggy.android.tejas.oldapi.network.responses.r;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013R\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u001c\u0010#\u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010 \u001a\u0004\b!\u0010\"R:\u0010*\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010$j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u0001`%8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lin/swiggy/android/launchApi/aggregated/d;", "", "", "a", "Ljava/lang/Integer;", "f", "()Ljava/lang/Integer;", "statusCode", "", "b", "Ljava/lang/String;", "getStatusMessage", "()Ljava/lang/String;", "statusMessage", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/android/tejas/oldapi/network/responses/q;", "c", "Lin/swiggy/android/tejas/commons/api/models/a;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/commons/api/models/a;", "foodLaunchData", "Lin/swiggy/android/tejas/feature/launch/model/network/e;", "dashLaunchData", "Lin/swiggy/android/tejas/oldapi/network/responses/l0;", "e", "g", "userLaunchData", "Lin/swiggy/android/nudgeFramework/network/models/c;", "Lin/swiggy/android/nudgeFramework/network/models/c;", "()Lin/swiggy/android/nudgeFramework/network/models/c;", "nudgeFrameworkData", "Lin/swiggy/android/tejas/oldapi/network/responses/o;", "Lin/swiggy/android/tejas/oldapi/network/responses/o;", "getConfigurationV2", "()Lin/swiggy/android/tejas/oldapi/network/responses/o;", "configurationV2", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "h", "Ljava/util/HashMap;", "getAppConfigList", "()Ljava/util/HashMap;", "appConfigList", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("statusCode")
    private final Integer statusCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("statusMessage")
    private final String statusMessage;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("food")
    private final in.swiggy.android.tejas.commons.api.models.a<q> foodLaunchData;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("dash")
    private final in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.feature.launch.model.network.e> dashLaunchData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("abuse")
    private final in.swiggy.android.tejas.commons.api.models.a<l0> userLaunchData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("notification")
    private final in.swiggy.android.nudgeFramework.network.models.c nudgeFrameworkData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("configurationV2")
    private final o configurationV2;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("appConfigList")
    private final HashMap<String, String> appConfigList;

    public d(Integer num, String str, in.swiggy.android.tejas.commons.api.models.a aVar, in.swiggy.android.tejas.commons.api.models.a aVar2, in.swiggy.android.tejas.commons.api.models.a aVar3, in.swiggy.android.nudgeFramework.network.models.c cVar, o oVar, HashMap map) {
        this.statusCode = num;
        this.statusMessage = str;
        this.foodLaunchData = aVar;
        this.dashLaunchData = aVar2;
        this.userLaunchData = aVar3;
        this.nudgeFrameworkData = cVar;
        this.configurationV2 = oVar;
        this.appConfigList = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final in.swiggy.android.tejas.commons.api.models.a a() {
        Integer errorCode;
        q qVar;
        in.swiggy.android.tejas.commons.api.models.a<q> aVar = this.foodLaunchData;
        if (aVar != null) {
            errorCode = aVar.getErrorCode();
            qVar = null;
        } else {
            errorCode = null;
            qVar = null;
        }
        Integer num = this.statusCode;
        in.swiggy.android.tejas.commons.api.models.a<q> aVar2 = this.foodLaunchData;
        Object statusTitle = aVar2 != null ? aVar2.getStatusTitle() : qVar;
        String str = this.statusMessage;
        in.swiggy.android.tejas.commons.api.models.a<q> aVar3 = this.foodLaunchData;
        Object tid = aVar3 != null ? aVar3.getTid() : qVar;
        in.swiggy.android.tejas.commons.api.models.a<q> aVar4 = this.foodLaunchData;
        Object sid = aVar4 != null ? aVar4.getSid() : qVar;
        in.swiggy.android.tejas.commons.api.models.a<q> aVar5 = this.foodLaunchData;
        if (aVar5 != null) {
            qVar = (q) aVar5.getData();
        }
        return new in.swiggy.android.tejas.commons.api.models.a(errorCode, num, statusTitle, str, tid, sid, new r(qVar, this.configurationV2, this.appConfigList));
    }

    public final in.swiggy.android.tejas.commons.api.models.a b() {
        Integer num = this.statusCode;
        String str = this.statusMessage;
        in.swiggy.android.tejas.commons.api.models.a<l0> aVar = this.userLaunchData;
        return new in.swiggy.android.tejas.commons.api.models.a(num, str, aVar != null ? (l0) aVar.getData() : null);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final in.swiggy.android.tejas.commons.api.models.a getDashLaunchData() {
        return this.dashLaunchData;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final in.swiggy.android.tejas.commons.api.models.a getFoodLaunchData() {
        return this.foodLaunchData;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final in.swiggy.android.nudgeFramework.network.models.c getNudgeFrameworkData() {
        return this.nudgeFrameworkData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.statusCode, dVar.statusCode) && Intrinsics.e(this.statusMessage, dVar.statusMessage) && Intrinsics.e(this.foodLaunchData, dVar.foodLaunchData) && Intrinsics.e(this.dashLaunchData, dVar.dashLaunchData) && Intrinsics.e(this.userLaunchData, dVar.userLaunchData) && Intrinsics.e(this.nudgeFrameworkData, dVar.nudgeFrameworkData) && Intrinsics.e(this.configurationV2, dVar.configurationV2) && Intrinsics.e(this.appConfigList, dVar.appConfigList);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Integer getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final in.swiggy.android.tejas.commons.api.models.a getUserLaunchData() {
        return this.userLaunchData;
    }

    public final int hashCode() {
        Integer num = this.statusCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.statusMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        in.swiggy.android.tejas.commons.api.models.a<q> aVar = this.foodLaunchData;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.feature.launch.model.network.e> aVar2 = this.dashLaunchData;
        int iHashCode4 = (iHashCode3 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        in.swiggy.android.tejas.commons.api.models.a<l0> aVar3 = this.userLaunchData;
        int iHashCode5 = (iHashCode4 + (aVar3 == null ? 0 : aVar3.hashCode())) * 31;
        in.swiggy.android.nudgeFramework.network.models.c cVar = this.nudgeFrameworkData;
        int iHashCode6 = (iHashCode5 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        o oVar = this.configurationV2;
        int iHashCode7 = (iHashCode6 + (oVar == null ? 0 : oVar.hashCode())) * 31;
        HashMap<String, String> map = this.appConfigList;
        return iHashCode7 + (map != null ? map.hashCode() : 0);
    }
}
