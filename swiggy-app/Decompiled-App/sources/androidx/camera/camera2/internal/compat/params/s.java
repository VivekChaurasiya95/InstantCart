package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public interface s {
    void a(h hVar);

    List b();

    Object c();

    h d();

    int e();

    CameraCaptureSession.StateCallback f();

    void g(CaptureRequest captureRequest);

    Executor getExecutor();
}
