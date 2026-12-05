package in.swiggy.android.tejas.feature.menu.vegfilter.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/vegfilter/model/a;", "", "", "isEnabled", "Ljava/lang/Boolean;", "a", "()Ljava/lang/Boolean;", "shouldAutoScroll", "getShouldAutoScroll", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("enabled")
    private final Boolean isEnabled;

    @SerializedName("should_auto_scroll")
    private final Boolean shouldAutoScroll;

    public a(Boolean bool, Boolean bool2) {
        this.isEnabled = bool;
        this.shouldAutoScroll = bool2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.isEnabled, aVar.isEnabled) && Intrinsics.e(this.shouldAutoScroll, aVar.shouldAutoScroll);
    }

    public final int hashCode() {
        Boolean bool = this.isEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.shouldAutoScroll;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        return "FtueBehaviour(isEnabled=" + this.isEnabled + ", shouldAutoScroll=" + this.shouldAutoScroll + ")";
    }

    public a() {
        this(null, null);
    }
}
