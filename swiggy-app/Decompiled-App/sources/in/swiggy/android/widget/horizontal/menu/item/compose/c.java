package in.swiggy.android.widget.horizontal.menu.item.compose;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.h1;
import androidx.compose.ui.graphics.i;
import com.facebook.appevents.iap.t;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements in.swiggy.android.dls.imageloading.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73118a;
    public final /* synthetic */ h1 b;

    public /* synthetic */ c(int i2, h1 h1Var) {
        this.f73118a = i2;
        this.b = h1Var;
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public final void s(Drawable drawable) {
        Bitmap bitmapS;
        int i2 = this.f73118a;
        androidx.compose.ui.graphics.painter.a aVar = null;
        h1 h1Var = this.b;
        switch (i2) {
            case 0:
                Bitmap bitmapS2 = t.S(drawable, 0, 0, 7);
                h1Var.setValue(bitmapS2 != null ? new androidx.compose.ui.graphics.painter.a(new i(bitmapS2)) : null);
                break;
            default:
                if (drawable != null && (bitmapS = t.S(drawable, 0, 0, 7)) != null) {
                    aVar = new androidx.compose.ui.graphics.painter.a(new i(bitmapS));
                }
                h1Var.setValue(aVar);
                break;
        }
    }

    @Override // in.swiggy.android.dls.imageloading.b
    public final void u() {
        switch (this.f73118a) {
            case 0:
                this.b.setValue(null);
                break;
            default:
                this.b.setValue(null);
                break;
        }
    }
}
