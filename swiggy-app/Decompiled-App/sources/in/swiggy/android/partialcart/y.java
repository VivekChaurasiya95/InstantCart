package in.swiggy.android.partialcart;

import android.content.Intent;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import in.swiggy.android.swiggylynx.plugin.cart.changeWebViewHeight.ChangeWebViewHeightType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f61721a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f61722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f61723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public z f61724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b0 f61725f;

    public y(Function1 function1, Function0 function0, Function0 function2) {
        in.swiggy.android.mxn.grid.nativemxn.i iVar = new in.swiggy.android.mxn.grid.nativemxn.i(29);
        this.f61721a = function1;
        this.b = function0;
        this.f61722c = function2;
        this.f61723d = iVar;
    }

    public final void a(boolean z) {
        z zVar;
        if (z && (zVar = this.f61724e) != null) {
            zVar.dismiss();
        }
        z zVar2 = this.f61724e;
        if (zVar2 != null) {
            zVar2.i();
        }
        this.f61724e = null;
        this.f61725f = null;
    }

    public final void b() {
        z zVar = this.f61724e;
        if (zVar != null) {
            zVar.dismiss();
        }
        this.f61725f = null;
        this.f61722c.invoke();
    }

    public final boolean c() {
        z zVar = this.f61724e;
        return zVar != null && zVar.g();
    }

    public final boolean d() {
        z zVar = this.f61724e;
        return zVar != null && zVar.e();
    }

    public final boolean e() {
        z zVar = this.f61724e;
        return zVar != null && zVar.c();
    }

    public final boolean f() {
        z zVar = this.f61724e;
        return zVar != null && zVar.l();
    }

    public final void g(LifecycleOwner lifecycleOwner, LiveData liveData, LiveData liveData2, LiveData liveData3) {
        lifecycleOwner.getClass();
        liveData.getClass();
        liveData2.getClass();
        liveData3.getClass();
        final int i2 = 0;
        liveData.observe(lifecycleOwner, new in.swiggy.android.commons.utils.m(new Function1(this) { // from class: in.swiggy.android.partialcart.x
            public final /* synthetic */ y b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i2) {
                    case 0:
                        a0 a0Var = (a0) obj;
                        a0Var.getClass();
                        y yVar = this.b;
                        yVar.f61725f = (b0) yVar.b.invoke();
                        z zVar = yVar.f61724e;
                        if (zVar == null) {
                            zVar = (z) yVar.f61721a.invoke(new PartialCartWebCoordinator$delegate$1(0, yVar, y.class, "onWebReady", "onWebReady()V", 0));
                            yVar.f61724e = zVar;
                        }
                        zVar.b(a0Var, (w) yVar.f61723d.invoke());
                        break;
                    default:
                        ((Unit) obj).getClass();
                        this.b.b();
                        break;
                }
                return Unit.f87273a;
            }
        }));
        final int i3 = 1;
        liveData2.observe(lifecycleOwner, new in.swiggy.android.commons.utils.m(new Function1(this) { // from class: in.swiggy.android.partialcart.x
            public final /* synthetic */ y b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i3) {
                    case 0:
                        a0 a0Var = (a0) obj;
                        a0Var.getClass();
                        y yVar = this.b;
                        yVar.f61725f = (b0) yVar.b.invoke();
                        z zVar = yVar.f61724e;
                        if (zVar == null) {
                            zVar = (z) yVar.f61721a.invoke(new PartialCartWebCoordinator$delegate$1(0, yVar, y.class, "onWebReady", "onWebReady()V", 0));
                            yVar.f61724e = zVar;
                        }
                        zVar.b(a0Var, (w) yVar.f61723d.invoke());
                        break;
                    default:
                        ((Unit) obj).getClass();
                        this.b.b();
                        break;
                }
                return Unit.f87273a;
            }
        }));
        liveData3.observe(lifecycleOwner, new in.swiggy.android.commons.utils.m(new PartialCartWebCoordinator$observe$3(1, this, y.class, "onBridgeUpdate", "onBridgeUpdate(Lin/swiggy/android/partialcart/QuickCheckoutBridgeUpdate;)V", 0)));
    }

    public final void h(int i2, int i3, Intent intent) {
        z zVar = this.f61724e;
        if (zVar != null) {
            zVar.onActivityResult(i2, i3, intent);
        }
    }

    public final void i() {
        z zVar = this.f61724e;
        if (zVar != null) {
            zVar.h();
        }
    }

    public final void j(boolean z) {
        z zVar = this.f61724e;
        if (zVar != null) {
            zVar.f(z);
        }
    }

    public final void k(String str) {
        str.getClass();
        z zVar = this.f61724e;
        if (zVar != null) {
            zVar.d(str);
        }
    }

    public final void l(int i2, ChangeWebViewHeightType changeWebViewHeightType, Function0 function0) {
        changeWebViewHeightType.getClass();
        function0.getClass();
        z zVar = this.f61724e;
        if (zVar != null) {
            zVar.a(i2, changeWebViewHeightType, function0);
        } else {
            function0.invoke();
        }
    }
}
