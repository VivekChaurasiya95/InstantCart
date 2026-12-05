package androidx.vectordrawable.graphics.drawable;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Drawable.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12155a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f12155a = i2;
        this.b = obj;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        int i2 = this.f12155a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((f) obj).invalidateSelf();
                break;
            default:
                drawable.getClass();
                com.google.accompanist.drawablepainter.c cVar = (com.google.accompanist.drawablepainter.c) obj;
                h1 h1Var = cVar.f16527g;
                ((w2) h1Var).setValue(Integer.valueOf(((Number) ((w2) h1Var).getValue()).intValue() + 1));
                Drawable drawable2 = cVar.f16526f;
                Lazy lazy = com.google.accompanist.drawablepainter.d.f16530a;
                ((w2) cVar.f16528h).setValue(new androidx.compose.ui.geometry.e((drawable2.getIntrinsicWidth() < 0 || drawable2.getIntrinsicHeight() < 0) ? 9205357640488583168L : com.bumptech.glide.e.d(drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight())));
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
        switch (this.f12155a) {
            case 0:
                ((f) this.b).scheduleSelf(runnable, j2);
                break;
            default:
                drawable.getClass();
                runnable.getClass();
                ((Handler) com.google.accompanist.drawablepainter.d.f16530a.getF87262a()).postAtTime(runnable, j2);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        switch (this.f12155a) {
            case 0:
                ((f) this.b).unscheduleSelf(runnable);
                break;
            default:
                drawable.getClass();
                runnable.getClass();
                ((Handler) com.google.accompanist.drawablepainter.d.f16530a.getF87262a()).removeCallbacks(runnable);
                break;
        }
    }
}
