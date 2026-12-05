package in.swiggy.android.dls.haptics;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/dls/haptics/Haptic;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "in/swiggy/android/dls/haptics/a", "Weak", "Neutral", "Strong", "LongPress", "Error", "Warning", "Success", "EdgeSwap", "None", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum Haptic {
    Weak,
    Neutral,
    Strong,
    LongPress,
    Error,
    Warning,
    Success,
    EdgeSwap,
    None;

    private static boolean isHapticsEnabled;
    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final a Companion = new a();

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
