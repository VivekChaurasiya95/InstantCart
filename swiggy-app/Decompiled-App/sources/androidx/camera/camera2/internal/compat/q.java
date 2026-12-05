package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraManager;
import androidx.camera.camera2.internal.a0;

/* JADX INFO: loaded from: classes3.dex */
public final class q extends CameraManager.AvailabilityCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.core.impl.utils.executor.k f999a;
    public final a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1000c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1001d = false;

    public q(androidx.camera.core.impl.utils.executor.k kVar, a0 a0Var) {
        this.f999a = kVar;
        this.b = a0Var;
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAccessPrioritiesChanged() {
        synchronized (this.f1000c) {
            try {
                if (!this.f1001d) {
                    this.f999a.execute(new androidx.activity.o(this, 2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAvailable(String str) {
        synchronized (this.f1000c) {
            try {
                if (!this.f1001d) {
                    this.f999a.execute(new p(this, str, 0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraUnavailable(String str) {
        synchronized (this.f1000c) {
            try {
                if (!this.f1001d) {
                    this.f999a.execute(new p(this, str, 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
