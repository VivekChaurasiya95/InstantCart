package androidx.camera.camera2.internal;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.util.ArrayMap;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class y extends CameraDevice.StateCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1270a = 0;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1271c;

    public y(Executor executor, CameraDevice.StateCallback stateCallback) {
        this.f1271c = executor;
        this.b = stateCallback;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        int i2 = this.f1270a;
        Object obj = this.f1271c;
        switch (i2) {
            case 0:
                ((g0) obj).u("openCameraConfigAndClose camera closed", null);
                ((androidx.concurrent.futures.j) this.b).b(null);
                break;
            default:
                ((Executor) obj).execute(new androidx.camera.camera2.internal.compat.m(this, cameraDevice, 0));
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        int i2 = this.f1270a;
        Object obj = this.f1271c;
        switch (i2) {
            case 0:
                ((g0) obj).u("openCameraConfigAndClose camera disconnected", null);
                ((androidx.concurrent.futures.j) this.b).b(null);
                break;
            default:
                ((Executor) obj).execute(new androidx.camera.camera2.internal.compat.m(this, cameraDevice, 1));
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i2) {
        int i3 = this.f1270a;
        Object obj = this.f1271c;
        switch (i3) {
            case 0:
                ((g0) obj).u("openCameraConfigAndClose camera error " + i2, null);
                ((androidx.concurrent.futures.j) this.b).b(null);
                break;
            default:
                ((Executor) obj).execute(new androidx.activity.q(this, cameraDevice, i2, 5));
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        int i2 = this.f1270a;
        Object obj = this.f1271c;
        switch (i2) {
            case 0:
                g0 g0Var = (g0) obj;
                androidx.camera.core.impl.utils.executor.k kVar = g0Var.f1077c;
                g0Var.u("openCameraConfigAndClose camera opened", null);
                r1 r1Var = new r1(g0Var.F, new androidx.camera.core.impl.f1(Collections.EMPTY_LIST), false);
                SurfaceTexture surfaceTexture = new SurfaceTexture(0);
                surfaceTexture.setDefaultBufferSize(640, 480);
                Surface surface = new Surface(surfaceTexture);
                androidx.camera.core.o1 o1Var = new androidx.camera.core.o1(surface);
                androidx.camera.core.impl.utils.futures.k.d(o1Var.f1465e).addListener(new k(4, surface, surfaceTexture), in.swiggy.android.dodineoutwidgets.di.a.m());
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                HashSet hashSet = new HashSet();
                androidx.camera.core.impl.v0 v0VarJ = androidx.camera.core.impl.v0.j();
                ArrayList arrayList = new ArrayList();
                androidx.camera.core.impl.x0 x0VarA = androidx.camera.core.impl.x0.a();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                androidx.camera.core.imagecapture.k kVarA = androidx.camera.core.impl.e.a(o1Var);
                kVarA.f1368f = androidx.camera.core.w.f1945d;
                linkedHashSet.add(kVarA.i());
                g0Var.u("Start configAndClose.", null);
                ArrayList arrayList5 = new ArrayList(linkedHashSet);
                ArrayList arrayList6 = new ArrayList(arrayList2);
                ArrayList arrayList7 = new ArrayList(arrayList3);
                ArrayList arrayList8 = new ArrayList(arrayList4);
                ArrayList arrayList9 = new ArrayList(hashSet);
                androidx.camera.core.impl.a1 a1VarB = androidx.camera.core.impl.a1.b(v0VarJ);
                ArrayList arrayList10 = new ArrayList(arrayList);
                androidx.camera.core.impl.s1 s1Var = androidx.camera.core.impl.s1.b;
                ArrayMap arrayMap = new ArrayMap();
                ArrayMap arrayMap2 = x0VarA.f1534a;
                for (String str : arrayMap2.keySet()) {
                    arrayMap.put(str, arrayMap2.get(str));
                }
                androidx.camera.core.impl.o1 o1Var2 = new androidx.camera.core.impl.o1(arrayList5, arrayList6, arrayList7, arrayList8, new androidx.camera.core.impl.c0(arrayList9, a1VarB, 1, false, arrayList10, false, new androidx.camera.core.impl.s1(arrayMap), null), null, null, null);
                f2 f2Var = g0Var.z;
                int i3 = 0;
                androidx.camera.core.impl.utils.futures.b bVarF = androidx.camera.core.impl.utils.futures.k.f(androidx.camera.core.impl.utils.futures.d.a(in.swiggy.android.network.interceptors.v.p(new androidx.camera.core.impl.utils.futures.g(r1Var.k(o1Var2, cameraDevice, new m2((androidx.camera.core.impl.f1) f2Var.f1070e, (androidx.camera.core.impl.f1) f2Var.f1071f, (f2) f2Var.f1069d, (androidx.camera.core.impl.utils.executor.k) f2Var.f1067a, (androidx.camera.core.impl.utils.executor.d) f2Var.b, (Handler) f2Var.f1068c)), i3))), new w(i3, r1Var, o1Var), kVar);
                Objects.requireNonNull(cameraDevice);
                bVarF.addListener(new x(cameraDevice, 2), kVar);
                break;
            default:
                ((Executor) obj).execute(new androidx.camera.camera2.internal.compat.m(this, cameraDevice, 2));
                break;
        }
    }

    public y(g0 g0Var, androidx.concurrent.futures.j jVar) {
        this.f1271c = g0Var;
        this.b = jVar;
    }
}
