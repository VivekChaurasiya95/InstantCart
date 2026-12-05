package in.juspay.hyperutil;

import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.agentdata.HexAttribute;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0005H&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\u0015"}, d2 = {"Lin/juspay/hyperutil/FileUtilCallback;", "", "copyFile", "", Constants.MessagePayloadKeys.FROM, "Ljava/io/File;", "to", "deleteFile", "fileToDelete", "getAssetFileAsInputStream", "Ljava/io/InputStream;", HexAttribute.HEX_ATTR_FILENAME, "", "getFileInAssets", "", "getFileInInternalStorage", "getMetadata", "Lorg/json/JSONObject;", "readFileFromInternalStorage", "resetMetadata", "", "hyper-util_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface FileUtilCallback {
    boolean copyFile(@NotNull File from, @NotNull File to);

    boolean deleteFile(@NotNull File fileToDelete);

    @NotNull
    InputStream getAssetFileAsInputStream(@NotNull String fileName) throws IOException;

    @NotNull
    byte[] getFileInAssets(@NotNull String fileName) throws RuntimeException;

    @NotNull
    File getFileInInternalStorage(@NotNull String fileName);

    @NotNull
    JSONObject getMetadata(@NotNull String fileName) throws JSONException;

    @NotNull
    byte[] readFileFromInternalStorage(@NotNull String fileName) throws RuntimeException, FileNotFoundException;

    void resetMetadata(@NotNull String fileName);
}
