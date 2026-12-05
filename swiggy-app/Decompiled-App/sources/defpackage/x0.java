package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;

/* JADX INFO: loaded from: classes3.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f91174a;
    public DisplayManager b;

    public final int a() {
        try {
            return this.f91174a.getResources().getDisplayMetrics().densityDpi;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return -1;
        }
    }

    public final String b() {
        try {
            int i2 = this.f91174a.getResources().getConfiguration().screenLayout & 15;
            if (i2 == 1) {
                return "Small screen";
            }
            if (i2 != 2) {
                return i2 != 3 ? "Screen size is neither large, normal or small" : "Large screen";
            }
            return "Normal screen";
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return "";
        }
    }

    public final int c() {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Object systemService = this.f91174a.getSystemService("window");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
            }
            ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
            return displayMetrics.heightPixels;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return -1;
        }
    }

    public final int d() {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Object systemService = this.f91174a.getSystemService("window");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.WindowManager");
            }
            ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
            return displayMetrics.widthPixels;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return -1;
        }
    }

    public final int e() {
        try {
            return Settings.System.getInt(this.f91174a.getContentResolver(), "screen_brightness");
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return -1;
        }
    }

    public final int f() {
        try {
            return this.b.getDisplays().length;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return -1;
        }
    }
}
