package androidx.compose.ui.platform.coreshims;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static void a(Window window, boolean z) {
        window.setDecorFitsSystemWindows(z);
    }

    public static void b(View view) {
        view.setImportantForContentCapture(1);
    }
}
