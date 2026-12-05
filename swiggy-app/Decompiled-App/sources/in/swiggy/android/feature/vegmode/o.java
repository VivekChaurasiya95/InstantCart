package in.swiggy.android.feature.vegmode;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\f¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/feature/vegmode/o;", "", "", "a", "Ljava/lang/Integer;", "getOptionVerticalPosition", "()Ljava/lang/Integer;", "optionVerticalPosition", "", "b", "Ljava/lang/String;", "getOptionSelected", "()Ljava/lang/String;", "optionSelected", "", "c", "Ljava/lang/Boolean;", "getPersistenceFlag", "()Ljava/lang/Boolean;", "persistenceFlag", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getVegModeType", "vegModeType", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("option_vpos")
    private final Integer optionVerticalPosition;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("option_selected")
    private final String optionSelected;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("persistence_flag")
    private final Boolean persistenceFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("veg_mode_type")
    @NotNull
    private final String vegModeType;

    public o(Integer num, String str, String str2, Boolean bool) {
        str2.getClass();
        this.optionVerticalPosition = num;
        this.optionSelected = str;
        this.persistenceFlag = bool;
        this.vegModeType = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.optionVerticalPosition, oVar.optionVerticalPosition) && Intrinsics.e(this.optionSelected, oVar.optionSelected) && Intrinsics.e(this.persistenceFlag, oVar.persistenceFlag) && Intrinsics.e(this.vegModeType, oVar.vegModeType);
    }

    public final int hashCode() {
        Integer num = this.optionVerticalPosition;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.optionSelected;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.persistenceFlag;
        return this.vegModeType.hashCode() + ((iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "VegModePopupClickContext(optionVerticalPosition=" + this.optionVerticalPosition + ", optionSelected=" + this.optionSelected + ", persistenceFlag=" + this.persistenceFlag + ", vegModeType=" + this.vegModeType + ")";
    }
}
