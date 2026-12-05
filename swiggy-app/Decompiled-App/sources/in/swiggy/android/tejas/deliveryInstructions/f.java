package in.swiggy.android.tejas.deliveryInstructions;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/deliveryInstructions/f;", "", "", "code", "I", "a", "()I", "", "message", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/deliveryInstructions/g;", "data", "Lin/swiggy/android/tejas/deliveryInstructions/g;", "b", "()Lin/swiggy/android/tejas/deliveryInstructions/g;", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {
    public static final int STATUS_ADDRESS_UPDATE_ERROR = 3;
    public static final int STATUS_SUCCESS = 0;

    @SerializedName("statusCode")
    private final int code;

    @SerializedName("data")
    @NotNull
    private final g data;

    @SerializedName("statusMessage")
    @NotNull
    private final String message;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final g getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.code == fVar.code && Intrinsics.e(this.message, fVar.message) && Intrinsics.e(this.data, fVar.data);
    }

    public final int hashCode() {
        return this.data.hashCode() + w.b(Integer.hashCode(this.code) * 31, 31, this.message);
    }

    public final String toString() {
        int i2 = this.code;
        String str = this.message;
        g gVar = this.data;
        StringBuilder sbN = androidx.compose.ui.unit.a.n(i2, "EditOrderResponse(code=", ", message=", str, ", data=");
        sbN.append(gVar);
        sbN.append(")");
        return sbN.toString();
    }
}
