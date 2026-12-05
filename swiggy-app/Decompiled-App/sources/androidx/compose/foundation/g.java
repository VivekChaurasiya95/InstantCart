package androidx.compose.foundation;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends s implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f3040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Surface f3041g;

    public g(kotlinx.coroutines.d0 d0Var) {
        super(d0Var);
        this.f3040f = new Matrix();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        int i4;
        int i5;
        if (androidx.compose.ui.unit.m.b(0L, 0L)) {
            i4 = i2;
            i5 = i3;
        } else {
            surfaceTexture.setDefaultBufferSize(0, 0);
            i4 = 0;
            i5 = 0;
        }
        Surface surface = new Surface(surfaceTexture);
        this.f3041g = surface;
        if (this.b != null) {
            this.f4479e = kotlinx.coroutines.n.w(this.f4476a, null, CoroutineStart.UNDISPATCHED, new BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1(this, surface, i4, i5, null), 1);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.f3041g;
        surface.getClass();
        Function1 function1 = this.f4478d;
        if (function1 != null) {
            function1.invoke(surface);
        }
        kotlinx.coroutines.u1 u1Var = this.f4479e;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f3041g = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
        if (!androidx.compose.ui.unit.m.b(0L, 0L)) {
            i2 = 0;
            surfaceTexture.setDefaultBufferSize(0, 0);
            i3 = 0;
        }
        Surface surface = this.f3041g;
        surface.getClass();
        in.swiggy.android.widget.grid.open.item.v4.compose.n0 n0Var = this.f4477c;
        if (n0Var != null) {
            n0Var.invoke(surface, Integer.valueOf(i2), Integer.valueOf(i3));
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
