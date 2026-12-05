package in.swiggy.android.tejas.payment.model.savedcards;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/payment/model/savedcards/b;", "", "", "vpa", "Ljava/lang/String;", "getVpa", "()Ljava/lang/String;", "setVpa", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/payment/model/savedcards/a;", "vpaMeta", "Lin/swiggy/android/tejas/payment/model/savedcards/a;", "getVpaMeta", "()Lin/swiggy/android/tejas/payment/model/savedcards/a;", "setVpaMeta", "(Lin/swiggy/android/tejas/payment/model/savedcards/a;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("vpa")
    @NotNull
    private String vpa;

    @SerializedName("meta")
    @NotNull
    private a vpaMeta;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.vpa, bVar.vpa) && Intrinsics.e(this.vpaMeta, bVar.vpaMeta);
    }

    public final int hashCode() {
        return this.vpaMeta.hashCode() + (this.vpa.hashCode() * 31);
    }

    public final String toString() {
        return "VpaModel(vpa=" + this.vpa + ", vpaMeta=" + this.vpaMeta + ")";
    }
}
