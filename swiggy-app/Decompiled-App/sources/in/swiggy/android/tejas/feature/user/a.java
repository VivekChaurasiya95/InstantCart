package in.swiggy.android.tejas.feature.user;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/feature/user/a;", "", "Lin/swiggy/android/tejas/feature/user/d;", "communicationTypes", "Lin/swiggy/android/tejas/feature/user/d;", "a", "()Lin/swiggy/android/tejas/feature/user/d;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("communication_types")
    @NotNull
    private final d communicationTypes;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final d getCommunicationTypes() {
        return this.communicationTypes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.communicationTypes, ((a) obj).communicationTypes);
    }

    public final int hashCode() {
        return this.communicationTypes.hashCode();
    }

    public final String toString() {
        return "AllCategory(communicationTypes=" + this.communicationTypes + ")";
    }
}
