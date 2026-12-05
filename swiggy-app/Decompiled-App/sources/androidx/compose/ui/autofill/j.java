package androidx.compose.ui.autofill;

import android.view.View;
import android.view.autofill.AutofillManager;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static void a(View view, AutofillManager autofillManager, int i2, boolean z) {
        autofillManager.notifyViewVisibilityChanged(view, i2, z);
    }
}
