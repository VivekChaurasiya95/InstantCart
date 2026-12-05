package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/responses/z;", "", "Lin/swiggy/android/tejas/oldapi/network/responses/l;", "giftRevealData", "Lin/swiggy/android/tejas/oldapi/network/responses/l;", "a", "()Lin/swiggy/android/tejas/oldapi/network/responses/l;", "Lin/swiggy/android/tejas/oldapi/network/responses/m;", "giftRevealErrorData", "Lin/swiggy/android/tejas/oldapi/network/responses/m;", "b", "()Lin/swiggy/android/tejas/oldapi/network/responses/m;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class z {

    @SerializedName("reveal_data")
    private final l giftRevealData;

    @SerializedName("error_data")
    @NotNull
    private final m giftRevealErrorData;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final l getGiftRevealData() {
        return this.giftRevealData;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final m getGiftRevealErrorData() {
        return this.giftRevealErrorData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Intrinsics.e(this.giftRevealData, zVar.giftRevealData) && Intrinsics.e(this.giftRevealErrorData, zVar.giftRevealErrorData);
    }

    public final int hashCode() {
        l lVar = this.giftRevealData;
        return this.giftRevealErrorData.hashCode() + ((lVar == null ? 0 : lVar.hashCode()) * 31);
    }

    public final String toString() {
        return "RefereeRevealData(giftRevealData=" + this.giftRevealData + ", giftRevealErrorData=" + this.giftRevealErrorData + ")";
    }
}
