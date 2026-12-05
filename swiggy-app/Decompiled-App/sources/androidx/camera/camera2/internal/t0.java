package androidx.camera.camera2.internal;

import android.hardware.camera2.TotalCaptureResult;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f1230a;

    public t0(v0 v0Var) {
        this.f1230a = v0Var;
    }

    @Override // androidx.camera.camera2.internal.w0
    public final com.google.common.util.concurrent.j a(TotalCaptureResult totalCaptureResult) {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f1230a.f1256h.iterator();
        while (it.hasNext()) {
            arrayList.add(((w0) it.next()).a(totalCaptureResult));
        }
        androidx.camera.core.impl.utils.futures.n nVar = new androidx.camera.core.impl.utils.futures.n(new ArrayList(arrayList), true, in.swiggy.android.dodineoutwidgets.di.a.m());
        androidx.appcompat.app.c0 c0Var = new androidx.appcompat.app.c0(9);
        return androidx.camera.core.impl.utils.futures.k.f(nVar, new i.c(c0Var, 8), in.swiggy.android.dodineoutwidgets.di.a.m());
    }

    @Override // androidx.camera.camera2.internal.w0
    public final boolean b() {
        Iterator it = this.f1230a.f1256h.iterator();
        while (it.hasNext()) {
            if (((w0) it.next()).b()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.camera.camera2.internal.w0
    public final void c() {
        Iterator it = this.f1230a.f1256h.iterator();
        while (it.hasNext()) {
            ((w0) it.next()).c();
        }
    }
}
