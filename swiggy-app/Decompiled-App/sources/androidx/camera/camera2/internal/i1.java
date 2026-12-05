package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class i1 extends CameraDevice.StateCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1109a;
    public final Object b;

    public i1(ArrayList arrayList) {
        this.f1109a = 0;
        this.b = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CameraDevice.StateCallback stateCallback = (CameraDevice.StateCallback) it.next();
            if (!(stateCallback instanceof j1)) {
                ((ArrayList) this.b).add(stateCallback);
            }
        }
    }

    public void a() {
        ArrayList<m2> arrayListS;
        synchronized (((f2) this.b).b) {
            arrayListS = ((f2) this.b).S();
            ((LinkedHashSet) ((f2) this.b).f1070e).clear();
            ((LinkedHashSet) ((f2) this.b).f1068c).clear();
            ((LinkedHashSet) ((f2) this.b).f1069d).clear();
        }
        for (m2 m2Var : arrayListS) {
            synchronized (m2Var.f1135a) {
                try {
                    List list = m2Var.f1144k;
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((androidx.camera.core.impl.h0) it.next()).b();
                        }
                        m2Var.f1144k = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            m2Var.u.r();
        }
    }

    public void b() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (((f2) this.b).b) {
            linkedHashSet.addAll((LinkedHashSet) ((f2) this.b).f1070e);
            linkedHashSet.addAll((LinkedHashSet) ((f2) this.b).f1068c);
        }
        ((androidx.camera.core.impl.utils.executor.k) ((f2) this.b).f1067a).execute(new x(linkedHashSet, 6));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        switch (this.f1109a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onClosed(cameraDevice);
                }
                break;
            default:
                b();
                a();
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.f1109a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onDisconnected(cameraDevice);
                }
                break;
            default:
                b();
                a();
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i2) {
        switch (this.f1109a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onError(cameraDevice, i2);
                }
                return;
            default:
                b();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                synchronized (((f2) this.b).b) {
                    linkedHashSet.addAll((LinkedHashSet) ((f2) this.b).f1070e);
                    linkedHashSet.addAll((LinkedHashSet) ((f2) this.b).f1068c);
                    break;
                }
                ((androidx.camera.core.impl.utils.executor.k) ((f2) this.b).f1067a).execute(new m(linkedHashSet, i2, 1));
                a();
                return;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        switch (this.f1109a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onOpened(cameraDevice);
                }
                break;
        }
    }

    private final void c(CameraDevice cameraDevice) {
    }

    public i1(f2 f2Var) {
        this.f1109a = 1;
        this.b = f2Var;
    }
}
