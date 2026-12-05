package in.swiggy.android.discovery.splitpage;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.y;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f42509a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableInt f42510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f42511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f42512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f42513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f42514g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u1 f42515h;

    public b(dagger.a aVar, in.swiggy.android.mvvm.services.k kVar, ObservableInt observableInt, boolean z) {
        aVar.getClass();
        kVar.getClass();
        observableInt.getClass();
        this.f42509a = aVar;
        this.b = kVar;
        this.f42510c = observableInt;
        this.f42511d = z;
        this.f42513f = new ObservableInt(kVar.a(in.swiggy.android.dls.g.slate05));
        this.f42514g = new ObservableBoolean(false);
    }

    public final void a(d0 d0Var) {
        d0Var.getClass();
        kotlinx.coroutines.n.w(d0Var, null, null, new SplitCardBottomSpacingUseCase$listenForCartUpdates$1(this, d0Var, null), 3);
    }

    public final void b(boolean z, boolean z2) {
        boolean z3 = this.f42512e;
        in.swiggy.android.mvvm.services.k kVar = this.b;
        int iN = z3 ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_56dp) : 0;
        if (z) {
            iN += kVar.n(in.swiggy.android.commonsui.ui.g.dimen_72dp);
        }
        if (z2) {
            iN += kVar.n(in.swiggy.android.commonsui.ui.g.dimen_38dp);
        }
        if (!this.f42511d) {
            iN += kVar.e();
        }
        this.f42510c.f(iN);
    }

    public final void c(boolean z) {
        this.f42512e = z;
        e0 cart = ((y) this.f42509a.get()).getCart();
        boolean z2 = false;
        if ((cart instanceof c0) && !((c0) cart).f52017a.b.isEmpty()) {
            z2 = true;
        }
        b(z2, true);
    }
}
