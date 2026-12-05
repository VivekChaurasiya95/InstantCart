package in.swiggy.android.foodcart.partialcart;

import android.content.Intent;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.j1;
import in.swiggy.android.compose.screen.host.k;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.partialcart.a0;
import in.swiggy.android.partialcart.b0;
import in.swiggy.android.partialcart.w;
import in.swiggy.android.partialcart.z;
import in.swiggy.android.repositories.cart.services.ICartPageLifecycleObserver;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.swiggylynx.plugin.cart.changeWebViewHeight.ChangeWebViewHeightType;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.d1;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements z, in.swiggy.android.foodcart.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f51189a;
    public final in.swiggy.android.repositories.interfaces.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f51190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.repositories.cart.interfaces.c f51191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.repositories.cart.interfaces.f f51192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFoodCartMetadataService f51193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.navigation.a f51194g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.foodcart.overlay.a f51195h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ICartPageLifecycleObserver f51196i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j9 f51197j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public k f51198k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PartialCartWebBridgeFragment f51199l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public j f51200m;
    public boolean n;
    public Pair o;
    public b0 p;
    public w q;

    public e(SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar, IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.cart.interfaces.c cVar, in.swiggy.android.repositories.cart.interfaces.f fVar, IFoodCartMetadataService iFoodCartMetadataService, in.swiggy.android.navigation.a aVar, in.swiggy.android.foodcart.overlay.a aVar2, ICartPageLifecycleObserver iCartPageLifecycleObserver, j9 j9Var) {
        sharedPreferences.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        cVar.getClass();
        fVar.getClass();
        iFoodCartMetadataService.getClass();
        aVar.getClass();
        aVar2.getClass();
        iCartPageLifecycleObserver.getClass();
        j9Var.getClass();
        this.f51189a = sharedPreferences;
        this.b = bVar;
        this.f51190c = iFeatureFlags;
        this.f51191d = cVar;
        this.f51192e = fVar;
        this.f51193f = iFoodCartMetadataService;
        this.f51194g = aVar;
        this.f51195h = aVar2;
        this.f51196i = iCartPageLifecycleObserver;
        this.f51197j = j9Var;
        this.q = new w("", null, null, 0, 62);
    }

    @Override // in.swiggy.android.foodcart.c
    public final void M() {
        j jVarN = n();
        if (jVarN != null) {
            jVarN.dismiss();
        }
        k kVar = this.f51198k;
        if (kVar != null) {
            j1 j1Var = kVar.f35140a;
            j1Var.O3().f61693g.c();
            j1Var.R2.k(null);
            j1Var.O3().h();
        }
    }

    @Override // in.swiggy.android.foodcart.c
    public final void T0(boolean z) {
        j jVarN = n();
        if (jVarN != null) {
            jVarN.f(z);
        }
    }

    @Override // in.swiggy.android.partialcart.z, in.swiggy.android.foodcart.c
    public final void a(int i2, ChangeWebViewHeightType changeWebViewHeightType, Function0 function0) {
        changeWebViewHeightType.getClass();
        function0.getClass();
        j jVarN = n();
        if (jVarN != null) {
            jVarN.a(i2, changeWebViewHeightType, function0);
        } else {
            function0.invoke();
        }
    }

    @Override // in.swiggy.android.partialcart.z
    public final void b(a0 a0Var, w wVar) {
        a0Var.getClass();
        wVar.getClass();
        this.q = wVar;
        j jVarN = n();
        if (jVarN == null) {
            this.o = new Pair(a0Var, wVar);
        } else {
            jVarN.q(a0Var);
        }
    }

    @Override // in.swiggy.android.partialcart.z
    public final boolean c() {
        j jVarN = n();
        return jVarN != null && jVarN.c();
    }

    @Override // in.swiggy.android.foodcart.c
    public final void c1(String str) {
        str.getClass();
        k kVar = this.f51198k;
        if (kVar != null) {
            j1 j1Var = kVar.f35140a;
            j1Var.O3().h();
            b2 b2Var = j1Var.f35088e;
            b2Var.f69854a.a(d1.f69865a);
        }
    }

    @Override // in.swiggy.android.partialcart.z, in.swiggy.android.foodcart.c
    public final void d(String str) {
        str.getClass();
        j jVarN = n();
        if (jVarN != null) {
            jVarN.d(str);
        }
    }

    @Override // in.swiggy.android.partialcart.z
    public final void dismiss() {
        j jVarN = n();
        if (jVarN != null) {
            jVarN.dismiss();
        }
    }

    @Override // in.swiggy.android.partialcart.z
    public final boolean e() {
        j jVarN = n();
        return jVarN != null && jVarN.e();
    }

    @Override // in.swiggy.android.partialcart.z
    public final void f(boolean z) {
        j jVarN = n();
        if (jVarN != null) {
            jVarN.f(z);
        }
    }

    @Override // in.swiggy.android.partialcart.z
    public final boolean g() {
        j jVarN = n();
        return jVarN != null && jVarN.g();
    }

    @Override // in.swiggy.android.partialcart.z
    public final void h() {
        j jVarN = n();
        if (jVarN != null) {
            jVarN.h();
        }
    }

    @Override // in.swiggy.android.partialcart.z
    public final void i() {
        this.n = true;
        j jVar = this.f51200m;
        if (jVar != null) {
            jVar.r(false);
        }
        this.f51200m = null;
        PartialCartWebBridgeFragment partialCartWebBridgeFragment = this.f51199l;
        if (partialCartWebBridgeFragment != null) {
            partialCartWebBridgeFragment.O = null;
            if (partialCartWebBridgeFragment.isAdded()) {
                q1 q1VarBeginTransaction = partialCartWebBridgeFragment.getParentFragmentManager().beginTransaction();
                q1VarBeginTransaction.i(partialCartWebBridgeFragment);
                q1VarBeginTransaction.f();
            }
        }
        this.f51199l = null;
        this.o = null;
        this.p = null;
        this.q = new w("", null, null, 0, 62);
    }

    @Override // in.swiggy.android.partialcart.z
    public final void j(b0 b0Var) {
        b0Var.getClass();
        j jVarN = n();
        if (jVarN == null || !jVarN.f51214l) {
            this.p = b0Var;
        } else {
            jVarN.j(b0Var);
        }
    }

    @Override // in.swiggy.android.partialcart.z
    public final void k(FrameLayout frameLayout, FragmentManager fragmentManager) {
        frameLayout.getClass();
        fragmentManager.getClass();
        this.n = false;
        PartialCartWebBridgeFragment partialCartWebBridgeFragment = this.f51199l;
        if (partialCartWebBridgeFragment == null || !partialCartWebBridgeFragment.isAdded() || partialCartWebBridgeFragment.N == null) {
            Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("partial_cart_web_bridge");
            if (fragmentFindFragmentByTag != null) {
                q1 q1VarBeginTransaction = fragmentManager.beginTransaction();
                q1VarBeginTransaction.i(fragmentFindFragmentByTag);
                q1VarBeginTransaction.f();
            }
            this.f51199l = null;
            this.f51200m = null;
            this.p = null;
            PartialCartWebBridgeFragment partialCartWebBridgeFragment2 = new PartialCartWebBridgeFragment();
            q1 q1VarBeginTransaction2 = fragmentManager.beginTransaction();
            q1VarBeginTransaction2.g(frameLayout.getId(), partialCartWebBridgeFragment2, "partial_cart_web_bridge", 1);
            q1VarBeginTransaction2.e();
            this.f51199l = partialCartWebBridgeFragment2;
            partialCartWebBridgeFragment2.O = this;
            partialCartWebBridgeFragment2.N = this.f51197j;
            View view = partialCartWebBridgeFragment2.getView();
            if (view != null) {
                view.post(new in.swiggy.android.commonsui.bindingadapters.b(26, this, partialCartWebBridgeFragment2));
            }
        }
    }

    @Override // in.swiggy.android.partialcart.z
    public final boolean l() {
        j jVarN = n();
        return jVarN != null && jVarN.l();
    }

    @Override // in.swiggy.android.foodcart.c
    public final void l0() {
        j jVarN = n();
        if (jVarN != null) {
            jVarN.h();
        }
    }

    @Override // in.swiggy.android.partialcart.z
    public final void m() {
        j jVarN = n();
        if (jVarN != null) {
            jVarN.m();
        }
    }

    public final j n() {
        PartialCartWebBridgeFragment partialCartWebBridgeFragment = this.f51199l;
        if (this.f51200m != null && (partialCartWebBridgeFragment == null || !partialCartWebBridgeFragment.isAdded())) {
            j jVar = this.f51200m;
            if (jVar != null) {
                jVar.r(false);
            }
            this.f51200m = null;
            this.f51199l = null;
        }
        return this.f51200m;
    }

    @Override // in.swiggy.android.partialcart.z
    public final void onActivityResult(int i2, int i3, Intent intent) {
        j jVarN = n();
        if (jVarN != null) {
            jVarN.onActivityResult(i2, i3, intent);
        }
    }

    @Override // in.swiggy.android.foodcart.c
    public final void w0() {
        e eVar;
        k kVar = this.f51198k;
        if (kVar != null) {
            j1 j1Var = kVar.f35140a;
            boolean z = j1Var.N2;
            boolean z2 = true;
            if (!j1Var.i3 && ((eVar = j1Var.j3) == null || !eVar.e())) {
                z2 = false;
            }
            j1Var.i3 = z2;
            if (z) {
                j1Var.b4();
            }
            j1Var.Y3();
            if (z) {
                j1Var.O3().i();
            }
        }
    }
}
