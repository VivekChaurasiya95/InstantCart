package in.swiggy.android.menucommons.instrumentation;

import android.content.Intent;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    public static void a(Intent intent, long j2) {
        intent.getClass();
        intent.putExtra("menu_nav_start_uptime_ms", j2);
    }

    public static /* synthetic */ void b(Intent intent) {
        a(intent, SystemClock.uptimeMillis());
    }

    public static void c(Intent intent) {
        if (intent.hasExtra("menu_nav_start_uptime_ms")) {
            return;
        }
        b(intent);
    }
}
