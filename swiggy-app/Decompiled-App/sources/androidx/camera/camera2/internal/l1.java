package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;

/* JADX INFO: loaded from: classes3.dex */
public final class l1 extends androidx.camera.core.impl.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CameraCaptureSession.CaptureCallback f1128a;

    public l1(CameraCaptureSession.CaptureCallback captureCallback) {
        if (captureCallback != null) {
            this.f1128a = captureCallback;
        } else {
            com.google.gson.internal.c.s("captureCallback is null");
            throw null;
        }
    }
}
