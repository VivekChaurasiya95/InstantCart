package androidx.core.view;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.google.mlkit.vision.barcode.common.Barcode;

/* JADX INFO: loaded from: classes.dex */
public class n2 extends com.facebook.appevents.cloudbridge.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsetsController f9978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Window f9979d;

    public n2(Window window, androidx.appcompat.app.v vVar) {
        this(window.getInsetsController(), vVar);
        this.f9979d = window;
    }

    @Override // com.facebook.appevents.cloudbridge.c
    public boolean B() {
        this.f9978c.setSystemBarsAppearance(0, 0);
        return (this.f9978c.getSystemBarsAppearance() & 8) != 0;
    }

    @Override // com.facebook.appevents.cloudbridge.c
    public final void Y(boolean z) {
        Window window = this.f9979d;
        if (z) {
            if (window != null) {
                j0(16);
            }
            this.f9978c.setSystemBarsAppearance(16, 16);
        } else {
            if (window != null) {
                k0(16);
            }
            this.f9978c.setSystemBarsAppearance(0, 16);
        }
    }

    @Override // com.facebook.appevents.cloudbridge.c
    public final void Z(boolean z) {
        Window window = this.f9979d;
        if (z) {
            if (window != null) {
                j0(8192);
            }
            this.f9978c.setSystemBarsAppearance(8, 8);
        } else {
            if (window != null) {
                k0(8192);
            }
            this.f9978c.setSystemBarsAppearance(0, 8);
        }
    }

    @Override // com.facebook.appevents.cloudbridge.c
    public void e0() {
        Window window = this.f9979d;
        if (window == null) {
            this.f9978c.setSystemBarsBehavior(2);
            return;
        }
        window.getDecorView().setTag(356039078, 2);
        k0(Barcode.FORMAT_PDF417);
        j0(4096);
    }

    @Override // com.facebook.appevents.cloudbridge.c
    public final void f0() {
        this.f9978c.show(519);
    }

    public final void j0(int i2) {
        View decorView = this.f9979d.getDecorView();
        decorView.setSystemUiVisibility(i2 | decorView.getSystemUiVisibility());
    }

    public final void k0(int i2) {
        View decorView = this.f9979d.getDecorView();
        decorView.setSystemUiVisibility((~i2) & decorView.getSystemUiVisibility());
    }

    @Override // com.facebook.appevents.cloudbridge.c
    public final void y() {
        this.f9978c.hide(519);
    }

    public n2(WindowInsetsController windowInsetsController, androidx.appcompat.app.v vVar) {
        this.f9978c = windowInsetsController;
    }
}
