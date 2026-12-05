package in.swiggy.android.tejas.feature.home.model;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/feature/home/model/a;", "", "", "opened", "Z", "getOpened", "()Z", "", "nextOpenTime", "Ljava/lang/String;", "getNextOpenTime", "()Ljava/lang/String;", "nextCloseTime", "getNextCloseTime", "nextOpenMessage", "getNextOpenMessage", "inSlot", "getInSlot", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("inSlot")
    private final boolean inSlot;

    @SerializedName("nextCloseTime")
    @NotNull
    private final String nextCloseTime;

    @SerializedName("nextOpenMessage")
    @NotNull
    private final String nextOpenMessage;

    @SerializedName("nextOpenTime")
    @NotNull
    private final String nextOpenTime;

    @SerializedName("opened")
    private final boolean opened;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.opened == aVar.opened && Intrinsics.e(this.nextOpenTime, aVar.nextOpenTime) && Intrinsics.e(this.nextCloseTime, aVar.nextCloseTime) && Intrinsics.e(this.nextOpenMessage, aVar.nextOpenMessage) && this.inSlot == aVar.inSlot;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.inSlot) + w.b(w.b(w.b(Boolean.hashCode(this.opened) * 31, 31, this.nextOpenTime), 31, this.nextCloseTime), 31, this.nextOpenMessage);
    }

    public final String toString() {
        boolean z = this.opened;
        String str = this.nextOpenTime;
        String str2 = this.nextCloseTime;
        String str3 = this.nextOpenMessage;
        boolean z2 = this.inSlot;
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("Availability(opened=", ", nextOpenTime=", str, z, ", nextCloseTime=");
        androidx.compose.ui.unit.a.z(sbH, str2, ", nextOpenMessage=", str3, ", inSlot=");
        return w.q(sbH, z2, ")");
    }
}
