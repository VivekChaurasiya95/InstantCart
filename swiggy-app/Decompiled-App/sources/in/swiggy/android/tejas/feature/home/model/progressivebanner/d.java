package in.swiggy.android.tejas.feature.home.model.progressivebanner;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/feature/home/model/progressivebanner/d;", "", "", "disableFilterTriggerCount", "Ljava/lang/Integer;", "a", "()Ljava/lang/Integer;", "enableFilterTriggerCount", "b", "Lin/swiggy/android/tejas/feature/home/model/progressivebanner/a;", "endState", "Lin/swiggy/android/tejas/feature/home/model/progressivebanner/a;", "c", "()Lin/swiggy/android/tejas/feature/home/model/progressivebanner/a;", "inProgressState", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "", "loaderLottieUrl", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "loaderBgColor", "e", "loaderText", "g", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName("disableFilterTriggerCount")
    private final Integer disableFilterTriggerCount;

    @SerializedName("enableFilterTriggerCount")
    private final Integer enableFilterTriggerCount;

    @SerializedName("endState")
    private final a endState;

    @SerializedName("inProgressState")
    private final a inProgressState;

    @SerializedName("loaderBgColor")
    private final String loaderBgColor;

    @SerializedName("loaderLottieUrl")
    private final String loaderLottieUrl;

    @SerializedName("loaderText")
    private final String loaderText;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getDisableFilterTriggerCount() {
        return this.disableFilterTriggerCount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getEnableFilterTriggerCount() {
        return this.enableFilterTriggerCount;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final a getEndState() {
        return this.endState;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final a getInProgressState() {
        return this.inProgressState;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getLoaderBgColor() {
        return this.loaderBgColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.disableFilterTriggerCount, dVar.disableFilterTriggerCount) && Intrinsics.e(this.enableFilterTriggerCount, dVar.enableFilterTriggerCount) && Intrinsics.e(this.endState, dVar.endState) && Intrinsics.e(this.inProgressState, dVar.inProgressState) && Intrinsics.e(this.loaderLottieUrl, dVar.loaderLottieUrl) && Intrinsics.e(this.loaderBgColor, dVar.loaderBgColor) && Intrinsics.e(this.loaderText, dVar.loaderText);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getLoaderLottieUrl() {
        return this.loaderLottieUrl;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getLoaderText() {
        return this.loaderText;
    }

    public final int hashCode() {
        Integer num = this.disableFilterTriggerCount;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.enableFilterTriggerCount;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        a aVar = this.endState;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        a aVar2 = this.inProgressState;
        int iHashCode4 = (iHashCode3 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31;
        String str = this.loaderLottieUrl;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.loaderBgColor;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.loaderText;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        Integer num = this.disableFilterTriggerCount;
        Integer num2 = this.enableFilterTriggerCount;
        a aVar = this.endState;
        a aVar2 = this.inProgressState;
        String str = this.loaderLottieUrl;
        String str2 = this.loaderBgColor;
        String str3 = this.loaderText;
        StringBuilder sb = new StringBuilder("ProgressiveBannerConfig(disableFilterTriggerCount=");
        sb.append(num);
        sb.append(", enableFilterTriggerCount=");
        sb.append(num2);
        sb.append(", endState=");
        sb.append(aVar);
        sb.append(", inProgressState=");
        sb.append(aVar2);
        sb.append(", loaderLottieUrl=");
        androidx.compose.ui.unit.a.z(sb, str, ", loaderBgColor=", str2, ", loaderText=");
        return l.v(sb, str3, ")");
    }
}
