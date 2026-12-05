package in.swiggy.android.feature.dineout.overlay;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"in/swiggy/android/feature/dineout/overlay/FullScreenOverlayUseCase$WelcomeLottiePreloadMissOutcome", "", "Lin/swiggy/android/feature/dineout/overlay/FullScreenOverlayUseCase$WelcomeLottiePreloadMissOutcome;", "", "clickstreamValue", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getClickstreamValue", "()Ljava/lang/String;", "BYPASSED_TIMEOUT", "DOWNLOAD_FAILED", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
enum FullScreenOverlayUseCase$WelcomeLottiePreloadMissOutcome {
    BYPASSED_TIMEOUT("bypassed_timeout"),
    DOWNLOAD_FAILED("download_failed");

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    private final String clickstreamValue;

    FullScreenOverlayUseCase$WelcomeLottiePreloadMissOutcome(String str) {
        this.clickstreamValue = str;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getClickstreamValue() {
        return this.clickstreamValue;
    }
}
