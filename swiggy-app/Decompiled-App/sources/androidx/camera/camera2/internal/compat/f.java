package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import androidx.appcompat.app.d0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f966a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CameraCaptureSession f967c;

    public /* synthetic */ f(h hVar, CameraCaptureSession cameraCaptureSession, int i2) {
        this.f966a = i2;
        this.b = hVar;
        this.f967c = cameraCaptureSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f966a;
        CameraCaptureSession cameraCaptureSession = this.f967c;
        h hVar = this.b;
        switch (i2) {
            case 0:
                hVar.f971a.onActive(cameraCaptureSession);
                break;
            case 1:
                hVar.f971a.onClosed(cameraCaptureSession);
                break;
            case 2:
                d0.D(hVar.f971a, cameraCaptureSession);
                break;
            case 3:
                hVar.f971a.onConfigured(cameraCaptureSession);
                break;
            case 4:
                hVar.f971a.onReady(cameraCaptureSession);
                break;
            default:
                hVar.f971a.onConfigureFailed(cameraCaptureSession);
                break;
        }
    }
}
