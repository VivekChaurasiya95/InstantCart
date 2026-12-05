package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: classes.dex */
public final class p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.facebook.appevents.cloudbridge.c f9986a;

    public p2(Window window, View view) {
        androidx.appcompat.app.v vVar = new androidx.appcompat.app.v(view);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            this.f9986a = new o2(window, vVar);
            return;
        }
        if (i2 >= 30) {
            this.f9986a = new n2(window, vVar);
        } else if (i2 >= 26) {
            this.f9986a = new m2(window, vVar);
        } else {
            this.f9986a = new l2(window, vVar);
        }
    }

    public final void a(boolean z) {
        this.f9986a.Z(z);
    }

    public p2(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f9986a = new o2(windowInsetsController, new androidx.appcompat.app.v(windowInsetsController));
        } else {
            this.f9986a = new n2(windowInsetsController, new androidx.appcompat.app.v(windowInsetsController));
        }
    }
}
