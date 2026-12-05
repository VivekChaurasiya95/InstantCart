package androidx.appcompat.view;

import android.view.Window;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o {
    public static void a(Window.Callback callback, boolean z) {
        callback.onPointerCaptureChanged(z);
    }
}
