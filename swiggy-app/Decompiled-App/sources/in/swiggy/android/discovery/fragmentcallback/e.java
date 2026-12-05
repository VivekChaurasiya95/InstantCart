package in.swiggy.android.discovery.fragmentcallback;

import android.view.ViewGroup;
import in.swiggy.android.commonapp.databinding.q0;
import in.swiggy.android.commonapp.databinding.z0;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.discovery.pageviewmodels.k;
import in.swiggy.android.discovery.usecases.q;
import in.swiggy.android.dish.dishviewmodels.s;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DiscoveryFragment f41947a;

    public e(DiscoveryFragment discoveryFragment) {
        discoveryFragment.getClass();
        this.f41947a = discoveryFragment;
    }

    @Override // in.swiggy.android.discovery.fragmentcallback.f
    public final void a() {
        DiscoveryFragment discoveryFragment = this.f41947a;
        ((z0) discoveryFragment.t1()).A.o(new in.swiggy.android.clusterwidget.e(2, discoveryFragment, this));
    }

    public final void b(q0 q0Var) {
        q qVar = ((k) this.f41947a.u1()).f42242d;
        ViewGroup.LayoutParams layoutParams = q0Var.B.getLayoutParams();
        layoutParams.getClass();
        com.google.android.material.appbar.e eVar = (com.google.android.material.appbar.e) layoutParams;
        if (s.O(qVar)) {
            eVar.f21877a = 1;
        } else {
            eVar.f21877a = 5;
        }
    }
}
