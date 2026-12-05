package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1153a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1154c;

    public o(int i2) {
        this.f1153a = i2;
        switch (i2) {
            case 3:
                androidx.concurrent.futures.j jVar = new androidx.concurrent.futures.j();
                jVar.f8881c = new androidx.concurrent.futures.o();
                androidx.concurrent.futures.m mVar = new androidx.concurrent.futures.m(jVar);
                jVar.b = mVar;
                jVar.f8880a = l.class;
                try {
                    this.f1154c = jVar;
                    jVar.f8880a = "RequestCompleteListener[" + this + "]";
                } catch (Exception e2) {
                    mVar.a(e2);
                }
                this.b = mVar;
                break;
            default:
                this.f1154c = null;
                this.b = new HashMap();
                break;
        }
    }

    public void a(CaptureRequest captureRequest, List list) {
        HashMap map = (HashMap) this.b;
        List list2 = (List) map.get(captureRequest);
        if (list2 == null) {
            map.put(captureRequest, list);
            return;
        }
        ArrayList arrayList = new ArrayList(list2.size() + list.size());
        arrayList.addAll(list);
        arrayList.addAll(list2);
        map.put(captureRequest, arrayList);
    }

    public void b() {
        androidx.concurrent.futures.j jVar = (androidx.concurrent.futures.j) this.f1154c;
        if (jVar != null) {
            jVar.b(null);
            this.f1154c = null;
        }
    }

    public List c(CaptureRequest captureRequest) {
        List list = (List) ((HashMap) this.b).get(captureRequest);
        return list != null ? list : Collections.EMPTY_LIST;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureBufferLost(final CameraCaptureSession cameraCaptureSession, final CaptureRequest captureRequest, final Surface surface, final long j2) {
        switch (this.f1153a) {
            case 1:
                Iterator it = c(captureRequest).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.CaptureCallback) it.next()).onCaptureBufferLost(cameraCaptureSession, captureRequest, surface, j2);
                }
                break;
            case 2:
                ((androidx.camera.core.impl.utils.executor.k) this.f1154c).execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((CameraCaptureSession.CaptureCallback) this.f962a.b).onCaptureBufferLost(cameraCaptureSession, captureRequest, surface, j2);
                    }
                });
                break;
            default:
                super.onCaptureBufferLost(cameraCaptureSession, captureRequest, surface, j2);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        switch (this.f1153a) {
            case 0:
                ((androidx.camera.core.impl.utils.executor.k) this.f1154c).execute(new k(2, this, totalCaptureResult));
                break;
            case 1:
                Iterator it = c(captureRequest).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.CaptureCallback) it.next()).onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
                }
                break;
            case 2:
                ((androidx.camera.core.impl.utils.executor.k) this.f1154c).execute(new androidx.camera.camera2.internal.compat.c(this, cameraCaptureSession, captureRequest, totalCaptureResult, 0));
                break;
            default:
                b();
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        switch (this.f1153a) {
            case 1:
                Iterator it = c(captureRequest).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.CaptureCallback) it.next()).onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                }
                break;
            case 2:
                ((androidx.camera.core.impl.utils.executor.k) this.f1154c).execute(new androidx.camera.camera2.internal.compat.c(this, cameraCaptureSession, captureRequest, captureFailure, 2));
                break;
            case 3:
                b();
                break;
            default:
                super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
        switch (this.f1153a) {
            case 1:
                Iterator it = c(captureRequest).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.CaptureCallback) it.next()).onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
                }
                break;
            case 2:
                ((androidx.camera.core.impl.utils.executor.k) this.f1154c).execute(new androidx.camera.camera2.internal.compat.c(this, cameraCaptureSession, captureRequest, captureResult, 1));
                break;
            default:
                super.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i2) {
        switch (this.f1153a) {
            case 1:
                Iterator it = ((HashMap) this.b).values().iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((List) it.next()).iterator();
                    while (it2.hasNext()) {
                        ((CameraCaptureSession.CaptureCallback) it2.next()).onCaptureSequenceAborted(cameraCaptureSession, i2);
                    }
                }
                o1 o1Var = (o1) this.f1154c;
                if (o1Var != null) {
                    o1Var.a();
                }
                break;
            case 2:
                ((androidx.camera.core.impl.utils.executor.k) this.f1154c).execute(new androidx.activity.q(this, cameraCaptureSession, i2, 4));
                break;
            case 3:
                b();
                break;
            default:
                super.onCaptureSequenceAborted(cameraCaptureSession, i2);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i2, long j2) {
        switch (this.f1153a) {
            case 1:
                Iterator it = ((HashMap) this.b).values().iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((List) it.next()).iterator();
                    while (it2.hasNext()) {
                        ((CameraCaptureSession.CaptureCallback) it2.next()).onCaptureSequenceCompleted(cameraCaptureSession, i2, j2);
                    }
                }
                o1 o1Var = (o1) this.f1154c;
                if (o1Var != null) {
                    o1Var.a();
                }
                break;
            case 2:
                ((androidx.camera.core.impl.utils.executor.k) this.f1154c).execute(new androidx.camera.camera2.internal.compat.d(this, cameraCaptureSession, i2, j2));
                break;
            case 3:
                b();
                break;
            default:
                super.onCaptureSequenceCompleted(cameraCaptureSession, i2, j2);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureStarted(final CameraCaptureSession cameraCaptureSession, final CaptureRequest captureRequest, final long j2, final long j3) {
        switch (this.f1153a) {
            case 1:
                Iterator it = c(captureRequest).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.CaptureCallback) it.next()).onCaptureStarted(cameraCaptureSession, captureRequest, j2, j3);
                }
                break;
            case 2:
                ((androidx.camera.core.impl.utils.executor.k) this.f1154c).execute(new Runnable() { // from class: androidx.camera.camera2.internal.compat.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((CameraCaptureSession.CaptureCallback) this.f950a.b).onCaptureStarted(cameraCaptureSession, captureRequest, j2, j3);
                    }
                });
                break;
            case 3:
                b();
                break;
            default:
                super.onCaptureStarted(cameraCaptureSession, captureRequest, j2, j3);
                break;
        }
    }

    public o(androidx.camera.core.impl.utils.executor.k kVar, CameraCaptureSession.CaptureCallback captureCallback) {
        this.f1153a = 2;
        this.f1154c = kVar;
        this.b = captureCallback;
    }

    public o(androidx.camera.core.impl.utils.executor.k kVar) {
        this.f1153a = 0;
        this.b = new HashSet();
        this.f1154c = kVar;
    }
}
