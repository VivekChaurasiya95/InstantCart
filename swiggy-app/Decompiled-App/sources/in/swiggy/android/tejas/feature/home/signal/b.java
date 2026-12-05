package in.swiggy.android.tejas.feature.home.signal;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/tejas/feature/home/signal/b;", "", "", "Lin/swiggy/android/tejas/feature/home/signal/a;", Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES, "Ljava/util/List;", "getAttributes", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("profileAttributes")
    @NotNull
    private final List<a> attributes;

    public b(List list) {
        list.getClass();
        this.attributes = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.attributes, ((b) obj).attributes);
    }

    public final int hashCode() {
        return this.attributes.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("ProfilingSignalRequest(attributes=", ")", this.attributes);
    }
}
