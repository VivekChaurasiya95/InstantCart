package in.swiggy.android.tejas.feature.user;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/user/j;", "", "Lin/swiggy/android/tejas/feature/user/b;", "communicationChannels", "Lin/swiggy/android/tejas/feature/user/b;", "a", "()Lin/swiggy/android/tejas/feature/user/b;", "b", "(Lin/swiggy/android/tejas/feature/user/b;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class j {

    @SerializedName("communication_channels")
    @NotNull
    private b communicationChannels;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getCommunicationChannels() {
        return this.communicationChannels;
    }

    public final void b(b bVar) {
        this.communicationChannels = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && Intrinsics.e(this.communicationChannels, ((j) obj).communicationChannels);
    }

    public final int hashCode() {
        return this.communicationChannels.hashCode();
    }

    public final String toString() {
        return "Promotion(communicationChannels=" + this.communicationChannels + ")";
    }
}
