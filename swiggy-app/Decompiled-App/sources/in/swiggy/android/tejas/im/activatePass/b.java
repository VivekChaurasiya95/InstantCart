package in.swiggy.android.tejas.im.activatePass;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/im/activatePass/b;", "", "", "passId", "Ljava/lang/String;", "getPassId", "()Ljava/lang/String;", "", "Lin/swiggy/android/tejas/im/activatePass/g;", FirebaseAnalytics.Param.ITEMS, "Ljava/util/List;", "getItems", "()Ljava/util/List;", "Lin/swiggy/android/tejas/im/userPrefrence/d;", "locationContext", "Lin/swiggy/android/tejas/im/userPrefrence/d;", "getLocationContext", "()Lin/swiggy/android/tejas/im/userPrefrence/d;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    @NotNull
    private final List<g> items;

    @SerializedName("location_context")
    private final in.swiggy.android.tejas.im.userPrefrence.d locationContext;

    @SerializedName("pass_id")
    @NotNull
    private final String passId;

    public b(String str, List list, in.swiggy.android.tejas.im.userPrefrence.d dVar) {
        str.getClass();
        list.getClass();
        this.passId = str;
        this.items = list;
        this.locationContext = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.passId, bVar.passId) && Intrinsics.e(this.items, bVar.items) && Intrinsics.e(this.locationContext, bVar.locationContext);
    }

    public final int hashCode() {
        int iD = l.d(this.passId.hashCode() * 31, 31, this.items);
        in.swiggy.android.tejas.im.userPrefrence.d dVar = this.locationContext;
        return iD + (dVar == null ? 0 : dVar.hashCode());
    }

    public final String toString() {
        String str = this.passId;
        List<g> list = this.items;
        in.swiggy.android.tejas.im.userPrefrence.d dVar = this.locationContext;
        StringBuilder sbQ = a1.q("ActivatePassRequest(passId=", str, ", items=", list, ", locationContext=");
        sbQ.append(dVar);
        sbQ.append(")");
        return sbQ.toString();
    }
}
