package androidx.appcompat.app;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.textclassifier.TextClassifier;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.camera.core.f1;
import androidx.camera.core.r1;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c0 implements androidx.arch.core.util.a, f1, androidx.compose.foundation.layout.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f230a;

    public /* synthetic */ c0(boolean z) {
        this.f230a = 25;
    }

    public static /* bridge */ /* synthetic */ TextClassifier d(Object obj) {
        return (TextClassifier) obj;
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedCallback f(Object obj) {
        return (OnBackInvokedCallback) obj;
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedDispatcher g(Object obj) {
        return (OnBackInvokedDispatcher) obj;
    }

    @Override // androidx.arch.core.util.a
    /* JADX INFO: renamed from: apply */
    public Object mo2apply(Object obj) {
        switch (this.f230a) {
            case 6:
                return Boolean.TRUE;
            case 7:
                return null;
            case 9:
                return Boolean.valueOf(((List) obj).contains(Boolean.TRUE));
            case 10:
                return Boolean.FALSE;
            case 20:
                return null;
            default:
                androidx.camera.core.p0 p0Var = androidx.camera.core.u0.z;
                return null;
        }
    }

    @Override // androidx.camera.core.f1
    public void c(r1 r1Var) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(r1Var.b.getWidth(), r1Var.b.getHeight());
        surfaceTexture.detachFromGLContext();
        Surface surface = new Surface(surfaceTexture);
        r1Var.a(surface, in.swiggy.android.dodineoutwidgets.di.a.m(), new androidx.camera.core.internal.d(0, surface, surfaceTexture));
    }

    @Override // androidx.compose.foundation.layout.i
    public int e(int i2, LayoutDirection layoutDirection) {
        return Math.round((1.0f + (layoutDirection == LayoutDirection.Ltr ? -1.0f : 1.0f)) * (i2 / 2.0f));
    }

    public /* synthetic */ c0(int i2) {
        this.f230a = i2;
    }
}
