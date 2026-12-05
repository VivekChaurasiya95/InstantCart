package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.core.impl.i0;
import androidx.camera.core.r1;
import in.swiggy.android.network.interceptors.v;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class t extends i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextureView f2028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SurfaceTexture f2029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.concurrent.futures.m f2030g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public r1 f2031h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2032i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SurfaceTexture f2033j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AtomicReference f2034k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public i0 f2035l;

    @Override // androidx.camera.view.i
    public final View a() {
        return this.f2028e;
    }

    @Override // androidx.camera.view.i
    public final Bitmap b() {
        TextureView textureView = this.f2028e;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.f2028e.getBitmap();
    }

    @Override // androidx.camera.view.i
    public final void c() {
        if (!this.f2032i || this.f2033j == null) {
            return;
        }
        SurfaceTexture surfaceTexture = this.f2028e.getSurfaceTexture();
        SurfaceTexture surfaceTexture2 = this.f2033j;
        if (surfaceTexture != surfaceTexture2) {
            this.f2028e.setSurfaceTexture(surfaceTexture2);
            this.f2033j = null;
            this.f2032i = false;
        }
    }

    @Override // androidx.camera.view.i
    public final void d() {
        this.f2032i = true;
    }

    @Override // androidx.camera.view.i
    public final void e(r1 r1Var, i0 i0Var) {
        Size size = r1Var.b;
        this.f2004a = size;
        this.f2035l = i0Var;
        size.getClass();
        FrameLayout frameLayout = this.b;
        TextureView textureView = new TextureView(frameLayout.getContext());
        this.f2028e = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(this.f2004a.getWidth(), this.f2004a.getHeight()));
        this.f2028e.setSurfaceTextureListener(new s(this));
        frameLayout.removeAllViews();
        frameLayout.addView(this.f2028e);
        r1 r1Var2 = this.f2031h;
        if (r1Var2 != null) {
            r1Var2.c();
        }
        this.f2031h = r1Var;
        Executor executorD = androidx.compose.ui.graphics.b.d(this.f2028e.getContext());
        r1Var.f1868j.a(new androidx.appcompat.app.q(24, this, r1Var), executorD);
        h();
    }

    @Override // androidx.camera.view.i
    public final com.google.common.util.concurrent.j g() {
        androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
        jVar.f8881c = new androidx.concurrent.futures.o();
        androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
        jVar.b = mVar;
        jVar.f8880a = androidx.camera.camera2.internal.l.class;
        try {
            this.f2034k.set(jVar);
            jVar.f8880a = "textureViewImpl_waitForNextFrame";
            return mVar;
        } catch (Exception e2) {
            mVar.a(e2);
            return mVar;
        }
    }

    public final void h() {
        SurfaceTexture surfaceTexture;
        Size size = this.f2004a;
        if (size == null || (surfaceTexture = this.f2029f) == null || this.f2031h == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(size.getWidth(), this.f2004a.getHeight());
        Surface surface = new Surface(this.f2029f);
        r1 r1Var = this.f2031h;
        androidx.concurrent.futures.m mVarP = v.p(new androidx.camera.camera2.interop.d(6, this, surface));
        this.f2030g = mVarP;
        mVarP.addListener(new androidx.camera.camera2.internal.compat.c(this, surface, mVarP, r1Var, 4), androidx.compose.ui.graphics.b.d(this.f2028e.getContext()));
        this.f2006d = true;
        f();
    }
}
