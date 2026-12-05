package androidx.camera.view;

import android.hardware.display.DisplayManager;
import android.view.Display;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements DisplayManager.DisplayListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f1991a;

    public g(h hVar) {
        this.f1991a = hVar;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i2) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i2) {
        h hVar = this.f1991a;
        Display display = hVar.getDisplay();
        if (display == null || display.getDisplayId() != i2) {
            return;
        }
        hVar.a();
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i2) {
    }
}
