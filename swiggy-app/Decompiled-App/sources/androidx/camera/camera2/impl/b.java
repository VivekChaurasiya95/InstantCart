package androidx.camera.camera2.impl;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.impl.c;
import com.google.android.gms.auth.api.signin.internal.h;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f902d = new c("camera2.captureRequest.templateType", Integer.TYPE, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f903e = new c("camera2.cameraCaptureSession.streamUseCase", Long.TYPE, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f904f = new c("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f905g = new c("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f906h = new c("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f907i = new c("camera2.cameraCaptureSession.physicalCameraId", String.class, null);

    public static c q0(CaptureRequest.Key key) {
        return new c("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }
}
