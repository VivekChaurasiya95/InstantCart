package in.swiggy.android.tejas.feature.menu;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/c;", "", "", "vegClassifier", "Ljava/lang/String;", "getVegClassifier", "()Ljava/lang/String;", "setVegClassifier", "(Ljava/lang/String;)V", "spiceLevel", "getSpiceLevel", "setSpiceLevel", "portionSize", "getPortionSize", "setPortionSize", "accompaniments", "getAccompaniments", "setAccompaniments", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("vegClassifier")
    private String vegClassifier = null;

    @SerializedName("spiceLevel")
    private String spiceLevel = null;

    @SerializedName("portionSize")
    private String portionSize = null;

    @SerializedName("accompaniments")
    private String accompaniments = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.vegClassifier, cVar.vegClassifier) && Intrinsics.e(this.spiceLevel, cVar.spiceLevel) && Intrinsics.e(this.portionSize, cVar.portionSize) && Intrinsics.e(this.accompaniments, cVar.accompaniments);
    }

    public final int hashCode() {
        String str = this.vegClassifier;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.spiceLevel;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.portionSize;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.accompaniments;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.vegClassifier;
        String str2 = this.spiceLevel;
        return l.w(w.w("MenuAttributes(vegClassifier=", str, ", spiceLevel=", str2, ", portionSize="), this.portionSize, ", accompaniments=", this.accompaniments, ")");
    }
}
