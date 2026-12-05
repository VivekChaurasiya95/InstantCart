package in.swiggy.android.screenshotcapture.kit;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/screenshotcapture/kit/SkipReason;", "", "<init>", "(Ljava/lang/String;I)V", "DISABLED", "SAMPLED_OUT", "DAILY_SAMPLED_OUT", "SCREEN_DENYLISTED", "SESSION_QUOTA_REACHED", "DAILY_QUOTA_REACHED", "SCREEN_DAILY_QUOTA_REACHED", "QUEUE_FULL", "DISK_BUDGET_REACHED", "SECURE_WINDOW", "UNSUPPORTED_API_LEVEL", "NO_VISIBLE_WINDOW", "REDACTION_INCOMPLETE", "UNCHANGED_FRAME", "USER_NOT_LOGGED_IN", "CAPTURE_IN_PROGRESS", "WIFI_UPLOAD_REQUIRED", "screenshot-capture-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum SkipReason {
    DISABLED,
    SAMPLED_OUT,
    DAILY_SAMPLED_OUT,
    SCREEN_DENYLISTED,
    SESSION_QUOTA_REACHED,
    DAILY_QUOTA_REACHED,
    SCREEN_DAILY_QUOTA_REACHED,
    QUEUE_FULL,
    DISK_BUDGET_REACHED,
    SECURE_WINDOW,
    UNSUPPORTED_API_LEVEL,
    NO_VISIBLE_WINDOW,
    REDACTION_INCOMPLETE,
    UNCHANGED_FRAME,
    USER_NOT_LOGGED_IN,
    CAPTURE_IN_PROGRESS,
    WIFI_UPLOAD_REQUIRED;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
