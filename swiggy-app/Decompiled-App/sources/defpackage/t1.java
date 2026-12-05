package defpackage;

import android.content.Context;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.facebook.appevents.c;
import java.io.File;
import java.util.zip.ZipFile;
import kotlin.collections.x;

/* JADX INFO: loaded from: classes3.dex */
public final class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f91096a;

    public t1(Context context) {
        context.getClass();
        this.f91096a = context;
    }

    public final boolean a(String str) {
        try {
            ZipFile zipFile = new ZipFile(this.f91096a.getPackageCodePath());
            try {
                boolean z = zipFile.getEntry(str) != null;
                zipFile.close();
                return z;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    c.j(zipFile, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            ExceptionSafeExecutorKt.logError(th3);
            return false;
        }
    }

    public final boolean b(String str) {
        try {
            String[] list = this.f91096a.getAssets().list("");
            return list != null && x.u(list, str);
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return false;
        }
    }

    public final boolean c(String str) {
        return new File(this.f91096a.getApplicationInfo().nativeLibraryDir, w.D("lib", str, ".so")).exists();
    }
}
