package in.swiggy.android.feature.fingerprint.apiintegrity;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\b\u0018\u0000 \t2\u00020\u0001:\u0002\n\u000bR$\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lin/swiggy/android/feature/fingerprint/apiintegrity/l;", "", "", "", "a", "Ljava/util/List;", "getDeviceRecognitionVerdict", "()Ljava/util/List;", "deviceRecognitionVerdict", "Companion", "in/swiggy/android/feature/fingerprint/apiintegrity/j", "in/swiggy/android/feature/fingerprint/apiintegrity/k", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class l {

    @NotNull
    public static final k Companion = new k();
    public static final Lazy[] b = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.feature.collection.compose.a(12))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("deviceRecognitionVerdict")
    private final List<String> deviceRecognitionVerdict;

    public /* synthetic */ l(int i2, List list) {
        if (1 == (i2 & 1)) {
            this.deviceRecognitionVerdict = list;
        } else {
            a2.b(i2, 1, j.f48824a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && Intrinsics.e(this.deviceRecognitionVerdict, ((l) obj).deviceRecognitionVerdict);
    }

    public final int hashCode() {
        List<String> list = this.deviceRecognitionVerdict;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("DeviceIntegrity(deviceRecognitionVerdict=", ")", this.deviceRecognitionVerdict);
    }
}
