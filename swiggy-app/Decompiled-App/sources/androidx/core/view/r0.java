package androidx.core.view;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class r0 {
    public static int a(View view) {
        return view.getImportantForAutofill();
    }

    public static void b(View view, int i2) {
        view.setImportantForAutofill(i2);
    }
}
