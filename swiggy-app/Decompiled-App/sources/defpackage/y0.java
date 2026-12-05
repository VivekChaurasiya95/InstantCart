package defpackage;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import java.io.File;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f91178a;

    public y0(Context context) {
        context.getClass();
        this.f91178a = context;
    }

    public static Pair a() {
        try {
            File dataDirectory = Environment.getDataDirectory();
            if (!dataDirectory.exists()) {
                return null;
            }
            StatFs statFs = new StatFs(dataDirectory.getPath());
            long blockSizeLong = statFs.getBlockSizeLong();
            return new Pair(Long.valueOf(statFs.getBlockCountLong() * blockSizeLong), Long.valueOf(statFs.getAvailableBlocksLong() * blockSizeLong));
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return null;
        }
    }
}
