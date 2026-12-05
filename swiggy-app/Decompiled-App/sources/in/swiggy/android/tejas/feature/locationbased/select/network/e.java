package in.swiggy.android.tejas.feature.locationbased.select.network;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/locationbased/select/network/e;", "Lin/swiggy/android/tejas/feature/locationbased/d;", "", "selectCashbackMaxAmount", "Ljava/lang/String;", "getSelectCashbackMaxAmount", "()Ljava/lang/String;", "setSelectCashbackMaxAmount", "(Ljava/lang/String;)V", "selectCashbackPercentage", "getSelectCashbackPercentage", "setSelectCashbackPercentage", "Lin/swiggy/android/tejas/feature/locationbased/select/network/b;", "helpText", "Lin/swiggy/android/tejas/feature/locationbased/select/network/b;", "getHelpText", "()Lin/swiggy/android/tejas/feature/locationbased/select/network/b;", "setHelpText", "(Lin/swiggy/android/tejas/feature/locationbased/select/network/b;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e extends in.swiggy.android.tejas.feature.locationbased.d {

    @SerializedName("swiggy_select_cashback_max_amount")
    private String selectCashbackMaxAmount = null;

    @SerializedName("swiggy_select_cashback_percentage")
    private String selectCashbackPercentage = null;

    @SerializedName("swiggy_assured_help_text")
    private b helpText = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.selectCashbackMaxAmount, eVar.selectCashbackMaxAmount) && Intrinsics.e(this.selectCashbackPercentage, eVar.selectCashbackPercentage) && Intrinsics.e(this.helpText, eVar.helpText);
    }

    public final int hashCode() {
        String str = this.selectCashbackMaxAmount;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.selectCashbackPercentage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        b bVar = this.helpText;
        return iHashCode2 + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.selectCashbackMaxAmount;
        String str2 = this.selectCashbackPercentage;
        b bVar = this.helpText;
        StringBuilder sbW = w.w("SelectCollectionData(selectCashbackMaxAmount=", str, ", selectCashbackPercentage=", str2, ", helpText=");
        sbW.append(bVar);
        sbW.append(")");
        return sbW.toString();
    }
}
