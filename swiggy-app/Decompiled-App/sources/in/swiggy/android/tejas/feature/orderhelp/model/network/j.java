package in.swiggy.android.tejas.feature.orderhelp.model.network;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/feature/orderhelp/model/network/j;", "", "Lin/swiggy/android/tejas/feature/orderhelp/model/network/e;", "issues", "Lin/swiggy/android/tejas/feature/orderhelp/model/network/e;", "getIssues", "()Lin/swiggy/android/tejas/feature/orderhelp/model/network/e;", "setIssues", "(Lin/swiggy/android/tejas/feature/orderhelp/model/network/e;)V", "Lin/swiggy/android/tejas/feature/orderhelp/model/network/b;", "conversations", "Lin/swiggy/android/tejas/feature/orderhelp/model/network/b;", "getConversations", "()Lin/swiggy/android/tejas/feature/orderhelp/model/network/b;", "setConversations", "(Lin/swiggy/android/tejas/feature/orderhelp/model/network/b;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class j {

    @SerializedName("issues")
    private e issues = null;

    @SerializedName("conversations")
    private b conversations = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.issues, jVar.issues) && Intrinsics.e(this.conversations, jVar.conversations);
    }

    public final int hashCode() {
        e eVar = this.issues;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        b bVar = this.conversations;
        return iHashCode + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        return "OrderHelp(issues=" + this.issues + ", conversations=" + this.conversations + ")";
    }
}
