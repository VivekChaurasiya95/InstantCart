package in.swiggy.android.feature.vegmode;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0005\u001a\u0004\b\u000b\u0010\u0007R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0010¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/feature/vegmode/p;", "", "", "", "a", "Ljava/util/List;", "getOptionsShown", "()Ljava/util/List;", "optionsShown", "", "b", "getOptionsVerticalPosition", "optionsVerticalPosition", "c", "Ljava/lang/String;", "getDefaultOption", "()Ljava/lang/String;", "defaultOption", "", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Ljava/lang/Boolean;", "getPersistenceFlag", "()Ljava/lang/Boolean;", "persistenceFlag", "e", "getVegModeType", "vegModeType", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("options_shown")
    private final List<String> optionsShown;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("options_vpos")
    private final List<Integer> optionsVerticalPosition;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("default_option")
    private final String defaultOption;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("persistence_flag")
    private final Boolean persistenceFlag;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("veg_mode_type")
    @NotNull
    private final String vegModeType;

    public p(ArrayList arrayList, ArrayList arrayList2, String str, Boolean bool, String str2) {
        str2.getClass();
        this.optionsShown = arrayList;
        this.optionsVerticalPosition = arrayList2;
        this.defaultOption = str;
        this.persistenceFlag = bool;
        this.vegModeType = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.optionsShown, pVar.optionsShown) && Intrinsics.e(this.optionsVerticalPosition, pVar.optionsVerticalPosition) && Intrinsics.e(this.defaultOption, pVar.defaultOption) && Intrinsics.e(this.persistenceFlag, pVar.persistenceFlag) && Intrinsics.e(this.vegModeType, pVar.vegModeType);
    }

    public final int hashCode() {
        List<String> list = this.optionsShown;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Integer> list2 = this.optionsVerticalPosition;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.defaultOption;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.persistenceFlag;
        return this.vegModeType.hashCode() + ((iHashCode3 + (bool != null ? bool.hashCode() : 0)) * 31);
    }

    public final String toString() {
        List<String> list = this.optionsShown;
        List<Integer> list2 = this.optionsVerticalPosition;
        String str = this.defaultOption;
        Boolean bool = this.persistenceFlag;
        String str2 = this.vegModeType;
        StringBuilder sbN = com.appsflyer.internal.k.n(list, list2, "VegModePopupImpressionContext(optionsShown=", ", optionsVerticalPosition=", ", defaultOption=");
        com.appsflyer.internal.k.B(sbN, str, ", persistenceFlag=", bool, ", vegModeType=");
        return androidx.camera.camera2.internal.l.v(sbN, str2, ")");
    }
}
