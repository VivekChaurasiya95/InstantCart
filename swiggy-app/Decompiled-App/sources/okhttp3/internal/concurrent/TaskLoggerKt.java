package okhttp3.internal.concurrent;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.squareup.wire.internal.MathMethodsKt;
import defpackage.w;
import java.util.Arrays;
import java.util.logging.Logger;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a+\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Ljava/util/logging/Logger;", "Lokhttp3/internal/concurrent/Task;", "task", "Lokhttp3/internal/concurrent/TaskQueue;", "queue", "", "message", "", "log", "(Ljava/util/logging/Logger;Lokhttp3/internal/concurrent/Task;Lokhttp3/internal/concurrent/TaskQueue;Ljava/lang/String;)V", "", "ns", "formatDuration", "(J)Ljava/lang/String;", "okhttp"}, k = 2, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class TaskLoggerKt {
    @NotNull
    public static final String formatDuration(long j2) {
        String strI;
        if (j2 <= -999500000) {
            strI = w.i((j2 - 500000000) / MathMethodsKt.NANOS_PER_SECOND, " s ", new StringBuilder());
        } else if (j2 <= -999500) {
            strI = w.i((j2 - 500000) / Constants.Network.MAX_PAYLOAD_SIZE, " ms", new StringBuilder());
        } else if (j2 <= 0) {
            strI = w.i((j2 - 500) / 1000, " µs", new StringBuilder());
        } else if (j2 < 999500) {
            strI = w.i((j2 + 500) / 1000, " µs", new StringBuilder());
        } else if (j2 < 999500000) {
            strI = w.i((j2 + 500000) / Constants.Network.MAX_PAYLOAD_SIZE, " ms", new StringBuilder());
        } else {
            strI = w.i((j2 + 500000000) / MathMethodsKt.NANOS_PER_SECOND, " s ", new StringBuilder());
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{strI}, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void log(Logger logger, Task task, TaskQueue taskQueue, String str) {
        logger.fine(taskQueue.getName() + SafeJsonPrimitive.NULL_CHAR + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ComposeSessionReplayConstants.Formats.COLON_SPACE + task.getName());
    }
}
