package in.swiggy.android.apputils.models;

import com.google.gson.annotations.SerializedName;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u001a\u0010\u000b\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\f"}, d2 = {"Lin/swiggy/android/apputils/models/c;", "T", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", PayU3DS2Constants.KEY, "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "value", "apputils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(PayU3DS2Constants.KEY)
    @NotNull
    private final String key;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("value")
    private final T value;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Object getValue() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.key, cVar.key) && Intrinsics.e(this.value, cVar.value);
    }

    public final int hashCode() {
        int iHashCode = this.key.hashCode() * 31;
        T t = this.value;
        return iHashCode + (t == null ? 0 : t.hashCode());
    }

    public final String toString() {
        return "ResettableValue(key=" + this.key + ", value=" + this.value + ")";
    }
}
