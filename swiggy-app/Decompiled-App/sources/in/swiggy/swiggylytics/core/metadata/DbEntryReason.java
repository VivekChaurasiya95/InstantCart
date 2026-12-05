package in.swiggy.swiggylytics.core.metadata;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/swiggylytics/core/metadata/DbEntryReason;", "", "<init>", "(Ljava/lang/String;I)V", "THROTTLED_AT_INTAKE", "NON_CONFIG_DB_FIRST", "LOW_BATTERY", "CONSTRAINT_OTHER", "DISPATCH_IN_FLIGHT", "BACKUP_QUEUE", "BACKUP_OFFLINE", "BACKUP_PAUSED", "BACKUP_IN_FLIGHT", "UNKNOWN", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum DbEntryReason {
    THROTTLED_AT_INTAKE,
    NON_CONFIG_DB_FIRST,
    LOW_BATTERY,
    CONSTRAINT_OTHER,
    DISPATCH_IN_FLIGHT,
    BACKUP_QUEUE,
    BACKUP_OFFLINE,
    BACKUP_PAUSED,
    BACKUP_IN_FLIGHT,
    UNKNOWN;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }
}
