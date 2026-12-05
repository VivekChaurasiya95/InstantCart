package in.swiggy.android.screenshotcapture.kit;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/screenshotcapture/kit/ScreenshotState;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "in/swiggy/android/screenshotcapture/kit/u", "PENDING", "UPLOADING", "UPLOADED", "FAILED", "screenshot-capture-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum ScreenshotState {
    PENDING,
    UPLOADING,
    UPLOADED,
    FAILED;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final u Companion = new u();

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
