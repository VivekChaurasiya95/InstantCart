package androidx.camera.camera2.internal;

import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.CameraCaptureFailure$Reason;
import androidx.camera.core.impl.CameraControlInternal$CameraControlException;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 extends androidx.camera.core.impl.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1236a;
    public final /* synthetic */ androidx.concurrent.futures.j b;

    public /* synthetic */ u0(androidx.concurrent.futures.j jVar, int i2) {
        this.f1236a = i2;
        this.b = jVar;
    }

    @Override // androidx.camera.core.impl.j
    public final void a(int i2) {
        int i3 = this.f1236a;
        androidx.concurrent.futures.j jVar = this.b;
        switch (i3) {
            case 0:
                jVar.d(new ImageCaptureException("Capture request is cancelled because camera is closed", null));
                break;
            default:
                jVar.d(new CameraControl$OperationCanceledException("Camera is closed"));
                break;
        }
    }

    @Override // androidx.camera.core.impl.j
    public final void b(int i2, androidx.camera.core.impl.m mVar) {
        int i3 = this.f1236a;
        androidx.concurrent.futures.j jVar = this.b;
        switch (i3) {
            case 0:
                jVar.b(null);
                break;
            default:
                in.swiggy.android.instamart_widgets.di.b.s("FocusMeteringControl", "triggerAePrecapture: triggering capture request completed");
                jVar.b(null);
                break;
        }
    }

    @Override // androidx.camera.core.impl.j
    public final void c(int i2, i.c cVar) {
        int i3 = this.f1236a;
        androidx.concurrent.futures.j jVar = this.b;
        switch (i3) {
            case 0:
                jVar.d(new ImageCaptureException("Capture request failed with reason " + ((CameraCaptureFailure$Reason) cVar.b), null));
                break;
            default:
                jVar.d(new CameraControlInternal$CameraControlException());
                break;
        }
    }
}
