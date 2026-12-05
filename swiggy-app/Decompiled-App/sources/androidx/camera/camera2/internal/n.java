package androidx.camera.camera2.internal;

import android.util.ArrayMap;
import java.util.HashSet;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends androidx.camera.core.impl.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1147a = 0;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1148c;

    public n(androidx.concurrent.futures.j jVar, androidx.camera.core.impl.u uVar) {
        this.b = jVar;
        this.f1148c = uVar;
    }

    @Override // androidx.camera.core.impl.j
    public void a(int i2) {
        switch (this.f1147a) {
            case 0:
                for (androidx.camera.core.impl.j jVar : (HashSet) this.b) {
                    try {
                        ((Executor) ((ArrayMap) this.f1148c).get(jVar)).execute(new m(jVar, i2, 0));
                    } catch (RejectedExecutionException e2) {
                        in.swiggy.android.instamart_widgets.di.b.v("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e2);
                    }
                }
                break;
        }
    }

    @Override // androidx.camera.core.impl.j
    public final void b(int i2, androidx.camera.core.impl.m mVar) {
        switch (this.f1147a) {
            case 0:
                for (androidx.camera.core.impl.j jVar : (HashSet) this.b) {
                    try {
                        ((Executor) ((ArrayMap) this.f1148c).get(jVar)).execute(new androidx.activity.q(jVar, i2, mVar, 3));
                    } catch (RejectedExecutionException e2) {
                        in.swiggy.android.instamart_widgets.di.b.v("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e2);
                    }
                }
                break;
            default:
                ((androidx.concurrent.futures.j) this.b).b(null);
                ((androidx.camera.core.impl.u) this.f1148c).f(this);
                break;
        }
    }

    @Override // androidx.camera.core.impl.j
    public void c(int i2, i.c cVar) {
        switch (this.f1147a) {
            case 0:
                for (androidx.camera.core.impl.j jVar : (HashSet) this.b) {
                    try {
                        ((Executor) ((ArrayMap) this.f1148c).get(jVar)).execute(new androidx.activity.q(jVar, i2, cVar, 2));
                    } catch (RejectedExecutionException e2) {
                        in.swiggy.android.instamart_widgets.di.b.v("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e2);
                    }
                }
                break;
        }
    }

    public /* synthetic */ n() {
    }
}
