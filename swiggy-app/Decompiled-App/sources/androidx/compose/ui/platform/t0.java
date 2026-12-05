package androidx.compose.ui.platform;

import android.content.ClipboardManager;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t0 {
    public static final void a(ClipboardManager clipboardManager) {
        clipboardManager.clearPrimaryClip();
    }
}
