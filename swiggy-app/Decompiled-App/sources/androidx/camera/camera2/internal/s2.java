package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.os.Looper;
import android.util.Range;
import androidx.lifecycle.MutableLiveData;

/* JADX INFO: loaded from: classes3.dex */
public final class s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f1218a;
    public final androidx.camera.core.impl.utils.executor.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t2 f1219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableLiveData f1220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r2 f1221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1222f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q2 f1223g = new q2(this);

    /* JADX WARN: Code duplicated, block: B:10:0x0031  */
    public s2(q qVar, androidx.camera.camera2.internal.compat.l lVar, androidx.camera.core.impl.utils.executor.k kVar) {
        Range range;
        r2 aVar;
        this.f1218a = qVar;
        this.b = kVar;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                range = (Range) lVar.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
            } catch (AssertionError e2) {
                in.swiggy.android.instamart_widgets.di.b.i0("ZoomControl", "AssertionError, fail to get camera characteristic.", e2);
                range = null;
            }
            if (range != null) {
                aVar = new a(lVar);
            } else {
                aVar = new androidx.appcompat.view.f(lVar);
            }
        } else {
            aVar = new androidx.appcompat.view.f(lVar);
        }
        this.f1221e = aVar;
        t2 t2Var = new t2(aVar.n(), aVar.j());
        this.f1219c = t2Var;
        t2Var.g(1.0f);
        this.f1220d = new MutableLiveData(androidx.camera.core.internal.b.e(t2Var));
        qVar.m(this.f1223g);
    }

    public final void a(androidx.camera.core.internal.b bVar) {
        Looper looperMyLooper = Looper.myLooper();
        Looper mainLooper = Looper.getMainLooper();
        MutableLiveData mutableLiveData = this.f1220d;
        if (looperMyLooper == mainLooper) {
            mutableLiveData.setValue(bVar);
        } else {
            mutableLiveData.postValue(bVar);
        }
    }
}
