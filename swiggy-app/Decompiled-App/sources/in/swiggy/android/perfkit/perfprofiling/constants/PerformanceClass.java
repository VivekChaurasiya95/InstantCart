package in.swiggy.android.perfkit.perfprofiling.constants;

import androidx.annotation.Keep;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE_USE})
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0005\b\u0087\u0002\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/perfkit/perfprofiling/constants/PerformanceClass;", "", "<init>", "()V", "Companion", "in/swiggy/android/perfkit/perfprofiling/constants/a", "swiggy-perfkit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Retention(RetentionPolicy.SOURCE)
public @interface PerformanceClass {
    public static final int BATTERY = 5;

    @NotNull
    public static final a Companion = a.f61970a;
    public static final int FRAME = 1;
    public static final int LAUNCH = 0;
    public static final int MEMORY = 2;
    public static final int NETWORK = 4;
    public static final int STORAGE = 3;
}
