package in.juspay.airborne.services;

import androidx.camera.camera2.internal.l;
import androidx.work.impl.model.p;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.agentdata.HexAttribute;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import kotlin.Metadata;
import org.apache.commons.io.IOUtils;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003J\u0013\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0016¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u001aR\u000e\u0010\t\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lin/juspay/airborne/services/TempWriter;", "", "s", "", "m", "Lin/juspay/airborne/services/FileProviderService$Mode;", "otaServices", "Lin/juspay/airborne/services/OTAServices;", "(Ljava/lang/String;Lin/juspay/airborne/services/FileProviderService$Mode;Lin/juspay/airborne/services/OTAServices;)V", "LOG_TAG", "dirName", "getDirName", "()Ljava/lang/String;", "fileProviderService", "Lin/juspay/airborne/services/FileProviderService;", "tempDir", "Ljava/io/File;", "copyToMain", "", HexAttribute.HEX_ATTR_FILENAME, "dest", "list", "", "()[Ljava/lang/String;", "write", FirebaseAnalytics.Param.CONTENT, "", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TempWriter {

    @NotNull
    private final String LOG_TAG;

    @NotNull
    private final FileProviderService fileProviderService;

    @NotNull
    private final OTAServices otaServices;

    @NotNull
    private final File tempDir;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FileProviderService.Mode.values().length];
            try {
                iArr[FileProviderService.Mode.NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FileProviderService.Mode.RE_OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TempWriter(@NotNull String str, @NotNull FileProviderService.Mode mode, @NotNull OTAServices oTAServices) throws FileNotFoundException {
        str.getClass();
        mode.getClass();
        oTAServices.getClass();
        this.otaServices = oTAServices;
        this.fileProviderService = oTAServices.getFileProviderService();
        this.LOG_TAG = "TEMP_WRITER";
        int i2 = WhenMappings.$EnumSwitchMapping$0[mode.ordinal()];
        if (i2 == 1) {
            File fileOpenInCache = oTAServices.getWorkspace().openInCache(String.format("temp-%s-%s", Arrays.copyOf(new Object[]{str, Long.valueOf(System.currentTimeMillis())}, 2)));
            this.tempDir = fileOpenInCache;
            fileOpenInCache.mkdir();
            return;
        }
        if (i2 != 2) {
            p.j();
            throw null;
        }
        File fileOpenInCache2 = oTAServices.getWorkspace().openInCache(str);
        this.tempDir = fileOpenInCache2;
        if (!fileOpenInCache2.exists()) {
            throw new FileNotFoundException(l.o(str, " does not exist in cache!"));
        }
    }

    public final boolean copyToMain(@NotNull String fileName, @NotNull String dest) {
        fileName.getClass();
        dest.getClass();
        if (!this.otaServices.getFromAirborne()) {
            return this.otaServices.getFileProviderService().hyperFileUtil.copyFile(this.tempDir, dest, fileName);
        }
        return this.fileProviderService.copyFile(new File(this.tempDir, fileName), this.fileProviderService.getFileFromInternalStorage(dest + IOUtils.DIR_SEPARATOR_UNIX + fileName));
    }

    @NotNull
    public final String getDirName() {
        String name = this.tempDir.getName();
        name.getClass();
        return name;
    }

    public final String[] list() {
        return this.fileProviderService.listFilesRecursive(this.tempDir);
    }

    public final boolean write(@NotNull String fileName, @NotNull byte[] content) {
        fileName.getClass();
        content.getClass();
        File file = new File(this.tempDir, fileName);
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        return this.fileProviderService.writeToFile(file, content, false);
    }
}
