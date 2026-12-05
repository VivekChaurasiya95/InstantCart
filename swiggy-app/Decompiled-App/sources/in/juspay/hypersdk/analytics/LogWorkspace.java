package in.juspay.hypersdk.analytics;

import in.juspay.airborne.services.Workspace;
import java.io.File;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lin/juspay/hypersdk/analytics/LogWorkspace;", "Lin/juspay/airborne/services/Workspace;", "workspace", "(Lin/juspay/airborne/services/Workspace;)V", "logsDir", "Ljava/io/File;", "Companion", "hyper-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LogWorkspace extends Workspace {

    @NotNull
    private static final String LOGS_DIR_NAME = "juspay_logs";

    @NotNull
    public final File logsDir;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogWorkspace(@NotNull Workspace workspace) {
        super(workspace);
        workspace.getClass();
        File fileOpenInCache = openInCache(LOGS_DIR_NAME);
        this.logsDir = fileOpenInCache;
        if (!fileOpenInCache.exists()) {
            fileOpenInCache.mkdir();
        }
        setRoot(fileOpenInCache);
    }
}
