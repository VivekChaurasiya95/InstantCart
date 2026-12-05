package in.swiggy.android.tejas.commons.feature.menu.pockethero;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/menu/pockethero/MenuHeaderLottie;", "Ljava/io/Serializable;", "", "menuHeaderLottie", "Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/String;", "entityId", "a", "entityType", "b", "Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "frequencyCapping", "Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "c", "()Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MenuHeaderLottie implements Serializable {

    @SerializedName("entity_id")
    private final String entityId;

    @SerializedName("entity_type")
    private final String entityType;

    @SerializedName("frequency_capping")
    private final FrequencyCapping frequencyCapping;

    @SerializedName("menu_header_lottie")
    private final String menuHeaderLottie;

    public MenuHeaderLottie(String str, String str2, String str3, FrequencyCapping frequencyCapping) {
        this.menuHeaderLottie = str;
        this.entityId = str2;
        this.entityType = str3;
        this.frequencyCapping = frequencyCapping;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEntityId() {
        return this.entityId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEntityType() {
        return this.entityType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final FrequencyCapping getFrequencyCapping() {
        return this.frequencyCapping;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getMenuHeaderLottie() {
        return this.menuHeaderLottie;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MenuHeaderLottie)) {
            return false;
        }
        MenuHeaderLottie menuHeaderLottie = (MenuHeaderLottie) obj;
        return Intrinsics.e(this.menuHeaderLottie, menuHeaderLottie.menuHeaderLottie) && Intrinsics.e(this.entityId, menuHeaderLottie.entityId) && Intrinsics.e(this.entityType, menuHeaderLottie.entityType) && Intrinsics.e(this.frequencyCapping, menuHeaderLottie.frequencyCapping);
    }

    public final int hashCode() {
        String str = this.menuHeaderLottie;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.entityId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.entityType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        return iHashCode3 + (frequencyCapping != null ? frequencyCapping.hashCode() : 0);
    }

    public final String toString() {
        String str = this.menuHeaderLottie;
        String str2 = this.entityId;
        String str3 = this.entityType;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        StringBuilder sbW = w.w("MenuHeaderLottie(menuHeaderLottie=", str, ", entityId=", str2, ", entityType=");
        sbW.append(str3);
        sbW.append(", frequencyCapping=");
        sbW.append(frequencyCapping);
        sbW.append(")");
        return sbW.toString();
    }
}
