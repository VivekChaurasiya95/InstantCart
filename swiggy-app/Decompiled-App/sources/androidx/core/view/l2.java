package androidx.core.view;

import android.view.View;
import android.view.Window;
import com.google.mlkit.vision.barcode.common.Barcode;

/* JADX INFO: loaded from: classes3.dex */
public class l2 extends com.facebook.appevents.cloudbridge.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window f9967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.appcompat.app.v f9968d;

    public l2(Window window, androidx.appcompat.app.v vVar) {
        this.f9967c = window;
        this.f9968d = vVar;
    }

    @Override // com.facebook.appevents.cloudbridge.c
    public final boolean B() {
        return (this.f9967c.getDecorView().getSystemUiVisibility() & 8192) != 0;
    }

    @Override // com.facebook.appevents.cloudbridge.c
    public final void Z(boolean z) {
        if (!z) {
            k0(8192);
            return;
        }
        Window window = this.f9967c;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        j0(8192);
    }

    @Override // com.facebook.appevents.cloudbridge.c
    public final void e0() {
        this.f9967c.getDecorView().setTag(356039078, 2);
        k0(Barcode.FORMAT_PDF417);
        j0(4096);
    }

    @Override // com.facebook.appevents.cloudbridge.c
    public final void f0() {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((519 & i2) != 0) {
                if (i2 == 1) {
                    k0(4);
                    this.f9967c.clearFlags(1024);
                } else if (i2 == 2) {
                    k0(2);
                } else if (i2 == 8) {
                    ((androidx.appcompat.app.w) this.f9968d.b).w();
                }
            }
        }
    }

    public final void j0(int i2) {
        View decorView = this.f9967c.getDecorView();
        decorView.setSystemUiVisibility(i2 | decorView.getSystemUiVisibility());
    }

    public final void k0(int i2) {
        View decorView = this.f9967c.getDecorView();
        decorView.setSystemUiVisibility((~i2) & decorView.getSystemUiVisibility());
    }

    @Override // com.facebook.appevents.cloudbridge.c
    public final void y() {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((519 & i2) != 0) {
                if (i2 == 1) {
                    j0(4);
                } else if (i2 == 2) {
                    j0(2);
                } else if (i2 == 8) {
                    ((androidx.appcompat.app.w) this.f9968d.b).s();
                }
            }
        }
    }
}
