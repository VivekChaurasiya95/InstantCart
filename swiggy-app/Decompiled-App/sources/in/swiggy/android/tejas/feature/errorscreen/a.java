package in.swiggy.android.tejas.feature.errorscreen;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.swiggy.assure.v1.x0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u0011\u0010\u000bR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/feature/errorscreen/a;", "", "", "drawableRes", "I", "getDrawableRes", "()I", "", "header", "Ljava/lang/String;", "getHeader", "()Ljava/lang/String;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "getDescription", "buttonText1", "getButtonText1", "buttonText2", "getButtonText2", "Lkotlin/Function0;", "", "buttonAction1", "Lkotlin/jvm/functions/Function0;", "getButtonAction1", "()Lkotlin/jvm/functions/Function0;", "buttonAction2", "getButtonAction2", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @NotNull
    private final Function0<Unit> buttonAction1;

    @NotNull
    private final Function0<Unit> buttonAction2;

    @SerializedName("buttonText1")
    private final String buttonText1;

    @SerializedName("buttonText2")
    private final String buttonText2;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private final String description;

    @SerializedName("drawableRes")
    private final int drawableRes;

    @SerializedName("header")
    private final String header;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.drawableRes == aVar.drawableRes && Intrinsics.e(this.header, aVar.header) && Intrinsics.e(this.description, aVar.description) && Intrinsics.e(this.buttonText1, aVar.buttonText1) && Intrinsics.e(this.buttonText2, aVar.buttonText2) && Intrinsics.e(this.buttonAction1, aVar.buttonAction1) && Intrinsics.e(this.buttonAction2, aVar.buttonAction2);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.drawableRes) * 31;
        String str = this.header;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.buttonText1;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.buttonText2;
        return this.buttonAction2.hashCode() + androidx.activity.a.e(this.buttonAction1, (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        int i2 = this.drawableRes;
        String str = this.header;
        String str2 = this.description;
        String str3 = this.buttonText1;
        String str4 = this.buttonText2;
        Function0<Unit> function0 = this.buttonAction1;
        Function0<Unit> function1 = this.buttonAction2;
        StringBuilder sbN = androidx.compose.ui.unit.a.n(i2, "ErrorScreenData(drawableRes=", ", header=", str, ", description=");
        androidx.compose.ui.unit.a.z(sbN, str2, ", buttonText1=", str3, ", buttonText2=");
        sbN.append(str4);
        sbN.append(", buttonAction1=");
        sbN.append(function0);
        sbN.append(", buttonAction2=");
        return x0.o(sbN, function1, ")");
    }
}
