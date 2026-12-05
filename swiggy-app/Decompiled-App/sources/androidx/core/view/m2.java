package androidx.core.view;

import android.view.Window;

/* JADX INFO: loaded from: classes3.dex */
public final class m2 extends l2 {
    public m2(Window window, androidx.appcompat.app.v vVar) {
        super(window, vVar);
    }

    @Override // com.facebook.appevents.cloudbridge.c
    public final void Y(boolean z) {
        if (!z) {
            k0(16);
            return;
        }
        Window window = this.f9967c;
        window.clearFlags(134217728);
        window.addFlags(Integer.MIN_VALUE);
        j0(16);
    }
}
