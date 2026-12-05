package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraDevice;
import androidx.camera.camera2.internal.y;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f976a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CameraDevice f977c;

    public /* synthetic */ m(y yVar, CameraDevice cameraDevice, int i2) {
        this.f976a = i2;
        this.b = yVar;
        this.f977c = cameraDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f976a;
        CameraDevice cameraDevice = this.f977c;
        y yVar = this.b;
        switch (i2) {
            case 0:
                ((CameraDevice.StateCallback) yVar.b).onClosed(cameraDevice);
                break;
            case 1:
                ((CameraDevice.StateCallback) yVar.b).onDisconnected(cameraDevice);
                break;
            default:
                ((CameraDevice.StateCallback) yVar.b).onOpened(cameraDevice);
                break;
        }
    }
}
