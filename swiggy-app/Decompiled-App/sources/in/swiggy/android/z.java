package in.swiggy.android;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class z implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f79591a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public dagger.a f79592c;

    public z(Context context, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f79591a = uncaughtExceptionHandler;
        this.b = context;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        thread.getClass();
        th.getClass();
        try {
            dagger.a aVar = this.f79592c;
            if (aVar == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            Object obj = aVar.get();
            obj.getClass();
            String string = ((SharedPreferences) obj).getString("ignore_crash_packages", "com.excelliance.multiaccounts");
            if (string == null) {
                string = "";
            }
            List<String> listSplit$default = StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null);
            String path = this.b.getFilesDir().getPath();
            in.swiggy.android.commons.utils.w.e("SwiggyGlobalExceptionHandler", "Installed path " + path);
            for (String str : listSplit$default) {
                path.getClass();
                if (StringsKt.K(path, str, false)) {
                    in.swiggy.android.commons.utils.w.l("SwiggyGlobalExceptionHandler", new Exception("Swallowing Exception, Match found " + str));
                    System.exit(0);
                    throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                }
            }
            if ((th instanceof SQLiteException) || (th instanceof SQLiteDiskIOException)) {
                in.swiggy.android.commons.utils.w.l("SwiggyGlobalExceptionHandler", th);
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }
            in.swiggy.android.commons.utils.w.e("SwiggyGlobalExceptionHandler", "Logging to crashlytics");
            this.f79591a.uncaughtException(thread, th);
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("SwiggyGlobalExceptionHandler", e2);
        }
    }
}
