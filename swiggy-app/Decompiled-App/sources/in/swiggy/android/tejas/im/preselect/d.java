package in.swiggy.android.tejas.im.preselect;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/im/preselect/d;", "", "", "", "selectedSpins", "Ljava/util/List;", "getSelectedSpins", "()Ljava/util/List;", "Lin/swiggy/android/tejas/im/preselect/b;", FirebaseAnalytics.Param.LOCATION, "Lin/swiggy/android/tejas/im/preselect/b;", "getLocation", "()Lin/swiggy/android/tejas/im/preselect/b;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {

    @SerializedName(FirebaseAnalytics.Param.LOCATION)
    @NotNull
    private final b location;

    @SerializedName("selectedSpins")
    @NotNull
    private final List<String> selectedSpins;

    public d(List list, b bVar) {
        list.getClass();
        this.selectedSpins = list;
        this.location = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.selectedSpins, dVar.selectedSpins) && Intrinsics.e(this.location, dVar.location);
    }

    public final int hashCode() {
        return this.location.hashCode() + (this.selectedSpins.hashCode() * 31);
    }

    public final String toString() {
        return "PreSelectRequest(selectedSpins=" + this.selectedSpins + ", location=" + this.location + ")";
    }
}
