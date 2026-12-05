package androidx.camera.view;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.core.impl.i0;
import androidx.camera.core.r1;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class r extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SurfaceView f2025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f2026f;

    public r(FrameLayout frameLayout, e eVar) {
        super(frameLayout, eVar);
        this.f2026f = new q(this);
    }

    @Override // androidx.camera.view.i
    public final View a() {
        return this.f2025e;
    }

    @Override // androidx.camera.view.i
    public final Bitmap b() {
        SurfaceView surfaceView = this.f2025e;
        if (surfaceView == null || surfaceView.getHolder().getSurface() == null || !this.f2025e.getHolder().getSurface().isValid()) {
            return null;
        }
        final Semaphore semaphore = new Semaphore(0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f2025e.getWidth(), this.f2025e.getHeight(), Bitmap.Config.ARGB_8888);
        HandlerThread handlerThread = new HandlerThread("pixelCopyRequest Thread");
        handlerThread.start();
        PixelCopy.request(this.f2025e, bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: androidx.camera.view.p
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i2) {
                if (i2 == 0) {
                    in.swiggy.android.instamart_widgets.di.b.s("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() succeeded");
                } else {
                    in.swiggy.android.instamart_widgets.di.b.u("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() failed with error " + i2);
                }
                semaphore.release();
            }
        }, new Handler(handlerThread.getLooper()));
        try {
            if (!semaphore.tryAcquire(1, 100L, TimeUnit.MILLISECONDS)) {
                in.swiggy.android.instamart_widgets.di.b.u("SurfaceViewImpl", "Timed out while trying to acquire screenshot.");
            }
            return bitmapCreateBitmap;
        } catch (InterruptedException e2) {
            in.swiggy.android.instamart_widgets.di.b.v("SurfaceViewImpl", "Interrupted while trying to acquire screenshot.", e2);
            return bitmapCreateBitmap;
        } finally {
            handlerThread.quitSafely();
        }
    }

    @Override // androidx.camera.view.i
    public final void c() {
    }

    @Override // androidx.camera.view.i
    public final void d() {
    }

    @Override // androidx.camera.view.i
    public final void e(r1 r1Var, i0 i0Var) {
        SurfaceView surfaceView = this.f2025e;
        boolean zEquals = Objects.equals(this.f2004a, r1Var.b);
        if (surfaceView == null || !zEquals) {
            Size size = r1Var.b;
            this.f2004a = size;
            size.getClass();
            FrameLayout frameLayout = this.b;
            SurfaceView surfaceView2 = new SurfaceView(frameLayout.getContext());
            this.f2025e = surfaceView2;
            surfaceView2.setLayoutParams(new FrameLayout.LayoutParams(this.f2004a.getWidth(), this.f2004a.getHeight()));
            frameLayout.removeAllViews();
            frameLayout.addView(this.f2025e);
            this.f2025e.getHolder().addCallback(this.f2026f);
        }
        Executor executorD = androidx.compose.ui.graphics.b.d(this.f2025e.getContext());
        r1Var.f1868j.a(new androidx.activity.o(i0Var, 17), executorD);
        this.f2025e.post(new androidx.camera.camera2.internal.compat.g(8, this, r1Var, i0Var));
    }

    @Override // androidx.camera.view.i
    public final com.google.common.util.concurrent.j g() {
        return androidx.camera.core.impl.utils.futures.m.f1593c;
    }
}
