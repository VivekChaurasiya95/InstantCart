package androidx.compose.ui.platform;

import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public abstract class e3 {
    public static void a(u uVar) {
        ViewParent parent = uVar.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(uVar, uVar);
        }
    }
}
