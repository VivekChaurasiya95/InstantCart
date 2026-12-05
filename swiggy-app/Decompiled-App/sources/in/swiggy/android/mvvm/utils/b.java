package in.swiggy.android.mvvm.utils;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.rive.p;
import in.swiggy.android.rive.q;
import in.swiggy.android.rive.s;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57950a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f57950a = i2;
        this.b = obj;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        int i2 = this.f57950a;
        Object obj = this.b;
        lifecycleOwner.getClass();
        switch (i2) {
            case 0:
                ((c) obj).b = null;
                break;
            case 1:
                ((f) obj).f57956c = null;
                break;
            default:
                in.swiggy.android.rive.e eVar = (in.swiggy.android.rive.e) obj;
                eVar.M0();
                p pVar = (p) eVar.N.b;
                coil3.svg.internal.a aVar = pVar != null ? pVar.f62943a : null;
                if (aVar instanceof s) {
                    try {
                        ((s) aVar).b.release();
                        break;
                    } catch (Exception unused) {
                    }
                }
                q qVar = eVar.B;
                if (qVar != null) {
                    qVar.release();
                }
                eVar.B = null;
                super.onDestroy(lifecycleOwner);
                break;
        }
    }
}
