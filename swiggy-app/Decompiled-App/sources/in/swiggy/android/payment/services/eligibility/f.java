package in.swiggy.android.payment.services.eligibility;

import in.juspay.services.HyperServices;
import in.swiggy.android.commons.utils.w;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f61768a;
    public final WeakReference b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f61769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f61770d;

    public f(d dVar, WeakReference weakReference, d dVar2) {
        dVar.getClass();
        weakReference.getClass();
        dVar2.getClass();
        this.f61768a = dVar;
        this.b = weakReference;
        this.f61769c = dVar2;
        this.f61770d = a0.j(dVar, dVar2);
    }

    public final void a() {
        for (d dVar : this.f61770d) {
            dVar.f61765g = true;
            dVar.f61763e = false;
            dVar.f61764f = false;
            ((io.reactivex.disposables.a) dVar.f61766h.getF87262a()).e();
            in.swiggy.android.payment.utility.juspay.b bVar = dVar.f61760a;
            HyperServices hyperServices = bVar.f61784g;
            if (hyperServices != null && hyperServices.isInitialised()) {
                try {
                    HyperServices hyperServices2 = bVar.f61784g;
                    if (hyperServices2 != null) {
                        hyperServices2.terminate();
                    }
                } catch (Exception e2) {
                    w.l("JuspaySdkWrapper", e2);
                }
            }
        }
    }
}
