package in.swiggy.android.perfkit.perfprofiling.constants;

import androidx.annotation.Keep;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/perfkit/perfprofiling/constants/PerformanceLevel;", "", "", FirebaseAnalytics.Param.LEVEL, "<init>", "(Ljava/lang/String;II)V", "I", "getLevel", "()I", "Companion", "in/swiggy/android/perfkit/perfprofiling/constants/b", "UNKNOWN", "LOW", "AVERAGE", "HIGH", "EXCELLENT", "swiggy-perfkit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum PerformanceLevel {
    UNKNOWN(0),
    LOW(1),
    AVERAGE(2),
    HIGH(3),
    EXCELLENT(4);

    private final int level;
    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final b Companion = new b();

    PerformanceLevel(int i2) {
        this.level = i2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public final int getLevel() {
        return this.level;
    }
}
