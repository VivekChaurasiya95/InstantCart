package androidx.camera.view;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f2027a;

    public s(t tVar) {
        this.f2027a = tVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        in.swiggy.android.instamart_widgets.di.b.s("TextureViewImpl", "SurfaceTexture available. Size: " + i2 + ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR + i3);
        t tVar = this.f2027a;
        tVar.f2029f = surfaceTexture;
        if (tVar.f2030g == null) {
            tVar.h();
            return;
        }
        tVar.f2031h.getClass();
        in.swiggy.android.instamart_widgets.di.b.s("TextureViewImpl", "Surface invalidated " + tVar.f2031h);
        tVar.f2031h.f1869k.a();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        t tVar = this.f2027a;
        tVar.f2029f = null;
        androidx.concurrent.futures.m mVar = tVar.f2030g;
        if (mVar == null) {
            in.swiggy.android.instamart_widgets.di.b.s("TextureViewImpl", "SurfaceTexture about to be destroyed");
            return true;
        }
        in.swiggy.android.web.intentChooser.b bVar = new in.swiggy.android.web.intentChooser.b(this, surfaceTexture, false, 2);
        mVar.addListener(new androidx.camera.core.impl.utils.futures.j(0, mVar, bVar), androidx.compose.ui.graphics.b.d(tVar.f2028e.getContext()));
        tVar.f2033j = surfaceTexture;
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
        in.swiggy.android.instamart_widgets.di.b.s("TextureViewImpl", "SurfaceTexture size changed: " + i2 + ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR + i3);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        androidx.concurrent.futures.j jVar = (androidx.concurrent.futures.j) this.f2027a.f2034k.getAndSet(null);
        if (jVar != null) {
            jVar.b(null);
        }
    }
}
