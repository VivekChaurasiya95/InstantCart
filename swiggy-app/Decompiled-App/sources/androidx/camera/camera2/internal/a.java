package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import androidx.camera.core.CameraControl$OperationCanceledException;
import androidx.camera.core.impl.Config$OptionPriority;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.l f908a;
    public final Range b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.concurrent.futures.j f910d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f912f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f909c = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f911e = 1.0f;

    public a(androidx.camera.camera2.internal.compat.l lVar) {
        this.f912f = false;
        this.f908a = lVar;
        this.b = (Range) lVar.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        this.f912f = lVar.c();
    }

    @Override // androidx.camera.camera2.internal.r2
    public final void a(TotalCaptureResult totalCaptureResult) {
        if (this.f910d != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Float f2 = request == null ? null : (Float) request.get(CaptureRequest.CONTROL_ZOOM_RATIO);
            if (f2 == null) {
                return;
            }
            if (this.f911e == f2.floatValue()) {
                this.f910d.b(null);
                this.f910d = null;
            }
        }
    }

    @Override // androidx.camera.camera2.internal.r2
    public final void b(androidx.camera.camera2.impl.a aVar) {
        CaptureRequest.Key key = CaptureRequest.CONTROL_ZOOM_RATIO;
        Float fValueOf = Float.valueOf(this.f909c);
        Config$OptionPriority config$OptionPriority = Config$OptionPriority.REQUIRED;
        aVar.e(key, fValueOf, config$OptionPriority);
        if (this.f912f) {
            androidx.camera.camera2.internal.compat.params.a.e(aVar, config$OptionPriority);
        }
    }

    @Override // androidx.camera.camera2.internal.r2
    public final void e(float f2, androidx.concurrent.futures.j jVar) {
        this.f909c = f2;
        androidx.concurrent.futures.j jVar2 = this.f910d;
        if (jVar2 != null) {
            jVar2.d(new CameraControl$OperationCanceledException("There is a new zoomRatio being set"));
        }
        this.f911e = this.f909c;
        this.f910d = jVar;
    }

    @Override // androidx.camera.camera2.internal.r2
    public final float j() {
        return ((Float) this.b.getLower()).floatValue();
    }

    @Override // androidx.camera.camera2.internal.r2
    public final void l() {
        this.f909c = 1.0f;
        androidx.concurrent.futures.j jVar = this.f910d;
        if (jVar != null) {
            jVar.d(new CameraControl$OperationCanceledException("Camera is not active."));
            this.f910d = null;
        }
    }

    @Override // androidx.camera.camera2.internal.r2
    public final float n() {
        return ((Float) this.b.getUpper()).floatValue();
    }

    @Override // androidx.camera.camera2.internal.r2
    public final Rect p() {
        Rect rect = (Rect) this.f908a.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        rect.getClass();
        return rect;
    }
}
