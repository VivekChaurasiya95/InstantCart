package in.swiggy.android.tejas.im.preselect;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/im/preselect/e;", "", "data", "Ljava/lang/Object;", "getData", "()Ljava/lang/Object;", "", "statusCode", "I", "a", "()I", "", "statusMessage", "Ljava/lang/String;", "getStatusMessage", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    @SerializedName("data")
    private final Object data;

    @SerializedName("statusCode")
    private final int statusCode;

    @SerializedName("statusMessage")
    private final String statusMessage;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.data, eVar.data) && this.statusCode == eVar.statusCode && Intrinsics.e(this.statusMessage, eVar.statusMessage);
    }

    public final int hashCode() {
        Object obj = this.data;
        int iB = l.b(this.statusCode, (obj == null ? 0 : obj.hashCode()) * 31, 31);
        String str = this.statusMessage;
        return iB + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        Object obj = this.data;
        int i2 = this.statusCode;
        String str = this.statusMessage;
        StringBuilder sb = new StringBuilder("PreSelectResponse(data=");
        sb.append(obj);
        sb.append(", statusCode=");
        sb.append(i2);
        sb.append(", statusMessage=");
        return l.v(sb, str, ")");
    }
}
