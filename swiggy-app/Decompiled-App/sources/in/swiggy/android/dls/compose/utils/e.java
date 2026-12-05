package in.swiggy.android.dls.compose.utils;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.h1;
import com.facebook.appevents.iap.t;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements in.swiggy.android.dls.imageloading.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44956a;
    public final /* synthetic */ h1 b;

    public /* synthetic */ e(int i2, h1 h1Var) {
        this.f44956a = i2;
        this.b = h1Var;
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public final void s(Drawable drawable) {
        int i2 = this.f44956a;
        h1 h1Var = this.b;
        switch (i2) {
            case 0:
                h1Var.setValue(new androidx.compose.ui.graphics.i(t.S(drawable, 0, 0, 7)));
                break;
            default:
                Bitmap bitmapS = t.S(drawable, 0, 0, 7);
                h1Var.setValue(bitmapS != null ? new androidx.compose.ui.graphics.painter.a(new androidx.compose.ui.graphics.i(bitmapS)) : null);
                break;
        }
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public final void u() {
        switch (this.f44956a) {
            case 0:
                break;
            default:
                this.b.setValue(null);
                break;
        }
    }

    private final void a() {
    }
}
