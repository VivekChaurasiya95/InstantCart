package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends com.google.net.cronet.okhttptransport.b {
    @Override // com.google.net.cronet.okhttptransport.b
    public final int E(CaptureRequest captureRequest, androidx.camera.core.impl.utils.executor.k kVar, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.f23455a).setSingleRepeatingRequest(captureRequest, kVar, captureCallback);
    }

    @Override // com.google.net.cronet.okhttptransport.b
    public final int p(ArrayList arrayList, androidx.camera.core.impl.utils.executor.k kVar, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.f23455a).captureBurstRequests(arrayList, kVar, captureCallback);
    }
}
