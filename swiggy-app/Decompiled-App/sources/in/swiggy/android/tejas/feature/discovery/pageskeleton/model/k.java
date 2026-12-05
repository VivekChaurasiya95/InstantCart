package in.swiggy.android.tejas.feature.discovery.pageskeleton.model;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.payu.threeDS2.constants.LoggingConstants;
import com.swiggy.gandalf.widgets.v2.SkeletonAPISuccessResponse;
import defpackage.w;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0018\u0010\fR(\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR(\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001eR(\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001eR(\u0010%\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b&\u0010\u001eR(\u0010'\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\u001c\u001a\u0004\b(\u0010\u001eR\u001c\u0010)\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u0014\u001a\u0004\b*\u0010\u0016¨\u0006+"}, d2 = {"Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/k;", "", "", "Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/f;", "cardInfoList", "Ljava/util/List;", "a", "()Ljava/util/List;", "", "statusMessage", "Ljava/lang/String;", "getStatusMessage", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse$UXVersion;", LoggingConstants.VERSION_KEY, "Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse$UXVersion;", "j", "()Lcom/swiggy/gandalf/widgets/v2/SkeletonAPISuccessResponse$UXVersion;", "", "enableFoodPrefetch", "Ljava/lang/Boolean;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/Boolean;", "requestId", "h", "", "Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/DineoutNativeScreenXP;", "dineoutRnStack", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/DineoutScenesXP;", "dineoutScenes", "c", "experimentMap", "e", "Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/InstamartScreenXP;", "imStack", "g", "imL2Stack", "f", "showSearchBarOnHomePage", "i", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class k {

    @SerializedName("cardInfoList")
    private final List<f> cardInfoList;

    @SerializedName("dineout_rn_stack")
    private final Map<DineoutNativeScreenXP, Boolean> dineoutRnStack;

    @SerializedName("dineout_scenes")
    private final Map<DineoutScenesXP, Boolean> dineoutScenes;

    @SerializedName("enable_food_prefetch")
    private final Boolean enableFoodPrefetch;

    @SerializedName("experiment_map")
    private final Map<String, Boolean> experimentMap;

    @SerializedName("im_l2_stack")
    private final Map<InstamartScreenXP, Boolean> imL2Stack;

    @SerializedName("im_stack")
    private final Map<InstamartScreenXP, Boolean> imStack;

    @SerializedName("requestId")
    @NotNull
    private final String requestId;

    @SerializedName("showSearchBarOnHomePage")
    private final Boolean showSearchBarOnHomePage;

    @SerializedName("statusMessage")
    @NotNull
    private final String statusMessage;

    @SerializedName(LoggingConstants.VERSION_KEY)
    @NotNull
    private final SkeletonAPISuccessResponse.UXVersion version;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getCardInfoList() {
        return this.cardInfoList;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Map getDineoutRnStack() {
        return this.dineoutRnStack;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Map getDineoutScenes() {
        return this.dineoutScenes;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getEnableFoodPrefetch() {
        return this.enableFoodPrefetch;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Map getExperimentMap() {
        return this.experimentMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.cardInfoList, kVar.cardInfoList) && Intrinsics.e(this.statusMessage, kVar.statusMessage) && Intrinsics.e(this.version, kVar.version) && Intrinsics.e(this.enableFoodPrefetch, kVar.enableFoodPrefetch) && Intrinsics.e(this.requestId, kVar.requestId) && Intrinsics.e(this.dineoutRnStack, kVar.dineoutRnStack) && Intrinsics.e(this.dineoutScenes, kVar.dineoutScenes) && Intrinsics.e(this.experimentMap, kVar.experimentMap) && Intrinsics.e(this.imStack, kVar.imStack) && Intrinsics.e(this.imL2Stack, kVar.imL2Stack) && Intrinsics.e(this.showSearchBarOnHomePage, kVar.showSearchBarOnHomePage);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Map getImL2Stack() {
        return this.imL2Stack;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Map getImStack() {
        return this.imStack;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    public final int hashCode() {
        List<f> list = this.cardInfoList;
        int iHashCode = (this.version.hashCode() + w.b((list == null ? 0 : list.hashCode()) * 31, 31, this.statusMessage)) * 31;
        Boolean bool = this.enableFoodPrefetch;
        int iB = w.b((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.requestId);
        Map<DineoutNativeScreenXP, Boolean> map = this.dineoutRnStack;
        int iHashCode2 = (iB + (map == null ? 0 : map.hashCode())) * 31;
        Map<DineoutScenesXP, Boolean> map2 = this.dineoutScenes;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Boolean> map3 = this.experimentMap;
        int iHashCode4 = (iHashCode3 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<InstamartScreenXP, Boolean> map4 = this.imStack;
        int iHashCode5 = (iHashCode4 + (map4 == null ? 0 : map4.hashCode())) * 31;
        Map<InstamartScreenXP, Boolean> map5 = this.imL2Stack;
        int iHashCode6 = (iHashCode5 + (map5 == null ? 0 : map5.hashCode())) * 31;
        Boolean bool2 = this.showSearchBarOnHomePage;
        return iHashCode6 + (bool2 != null ? bool2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Boolean getShowSearchBarOnHomePage() {
        return this.showSearchBarOnHomePage;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final SkeletonAPISuccessResponse.UXVersion getVersion() {
        return this.version;
    }

    public final String toString() {
        List<f> list = this.cardInfoList;
        String str = this.statusMessage;
        SkeletonAPISuccessResponse.UXVersion uXVersion = this.version;
        Boolean bool = this.enableFoodPrefetch;
        String str2 = this.requestId;
        Map<DineoutNativeScreenXP, Boolean> map = this.dineoutRnStack;
        Map<DineoutScenesXP, Boolean> map2 = this.dineoutScenes;
        Map<String, Boolean> map3 = this.experimentMap;
        Map<InstamartScreenXP, Boolean> map4 = this.imStack;
        Map<InstamartScreenXP, Boolean> map5 = this.imL2Stack;
        Boolean bool2 = this.showSearchBarOnHomePage;
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("SkeletonJsonResponse(cardInfoList=", ", statusMessage=", str, list, ", version=");
        sbK.append(uXVersion);
        sbK.append(", enableFoodPrefetch=");
        sbK.append(bool);
        sbK.append(", requestId=");
        sbK.append(str2);
        sbK.append(", dineoutRnStack=");
        sbK.append(map);
        sbK.append(", dineoutScenes=");
        sbK.append(map2);
        sbK.append(", experimentMap=");
        sbK.append(map3);
        sbK.append(", imStack=");
        sbK.append(map4);
        sbK.append(", imL2Stack=");
        sbK.append(map5);
        sbK.append(", showSearchBarOnHomePage=");
        return com.appsflyer.internal.k.j(sbK, bool2, ")");
    }
}
