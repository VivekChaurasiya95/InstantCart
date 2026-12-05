package in.juspay.hyper.core;

import android.content.Context;
import com.newrelic.agent.android.agentdata.HexAttribute;
import in.juspay.hyper.constants.LogCategory;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\f"}, d2 = {"Lin/juspay/hyper/core/FileProviderInterface;", "", "readFromFile", "", LogCategory.CONTEXT, "Landroid/content/Context;", HexAttribute.HEX_ATTR_FILENAME, "renewFile", "", "endPoint", "startTime", "", "hyper_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface FileProviderInterface {
    @NotNull
    String readFromFile(@NotNull Context context, @NotNull String fileName);

    void renewFile(@NotNull String endPoint, @NotNull String fileName, long startTime);
}
