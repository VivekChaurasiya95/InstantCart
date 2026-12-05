package androidx.compose.foundation;

import android.graphics.Rect;
import android.view.Surface;
import android.view.SurfaceHolder;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends s implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3487g;

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        if (this.f3486f == i3 && this.f3487g == i4) {
            return;
        }
        this.f3486f = i3;
        this.f3487g = i4;
        Surface surface = surfaceHolder.getSurface();
        in.swiggy.android.widget.grid.open.item.v4.compose.n0 n0Var = this.f4477c;
        if (n0Var != null) {
            n0Var.invoke(surface, Integer.valueOf(i3), Integer.valueOf(i4));
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
        this.f3486f = surfaceFrame.width();
        this.f3487g = surfaceFrame.height();
        Surface surface = surfaceHolder.getSurface();
        int i2 = this.f3486f;
        int i3 = this.f3487g;
        if (this.b != null) {
            this.f4479e = kotlinx.coroutines.n.w(this.f4476a, null, CoroutineStart.UNDISPATCHED, new BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1(this, surface, i2, i3, null), 1);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Surface surface = surfaceHolder.getSurface();
        Function1 function1 = this.f4478d;
        if (function1 != null) {
            function1.invoke(surface);
        }
        kotlinx.coroutines.u1 u1Var = this.f4479e;
        if (u1Var != null) {
            u1Var.e(null);
        }
    }
}
