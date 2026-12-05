package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraManager;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 extends CameraManager.AvailabilityCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f913a;
    public boolean b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g0 f914c;

    public a0(g0 g0Var, String str) {
        this.f914c = g0Var;
        this.f913a = str;
    }

    public final void a() {
        if (this.f914c.f1079e == Camera2CameraImpl$InternalState.PENDING_OPEN) {
            this.f914c.K(false);
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAvailable(String str) {
        if (this.f913a.equals(str)) {
            this.b = true;
            if (this.f914c.f1079e == Camera2CameraImpl$InternalState.PENDING_OPEN) {
                this.f914c.K(false);
            }
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraUnavailable(String str) {
        if (this.f913a.equals(str)) {
            this.b = false;
        }
    }
}
