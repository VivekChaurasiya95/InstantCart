package in.swiggy.android.foodcart.partialcart;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import androidx.constraintlayout.motion.widget.u;
import androidx.core.view.h2;
import androidx.core.view.k2;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import in.swiggy.android.foodcart.fragments.CartLynxFragment;
import in.swiggy.android.partialcart.a0;
import in.swiggy.android.partialcart.b0;
import in.swiggy.android.partialcart.w;
import in.swiggy.android.partialcart.z;
import in.swiggy.android.repositories.cart.services.ICartPageLifecycleObserver;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.swiggylynx.plugin.cart.changeWebViewHeight.ChangeWebViewHeightType;
import in.swiggy.android.swiggylynx.plugin.cart.quickcheckout.QuickCheckoutData;
import in.swiggy.android.swiggylynx.plugin.cart.quickcheckout.QuickCheckoutPayload;
import in.swiggy.android.swiggylynx.plugin.cart.quickcheckout.QuickCheckoutType;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.t;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.oldapi.models.cart.d1;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.k;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f51204a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FragmentManager f51205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.navigation.a f51206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f51207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f51208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f51209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.foodcart.overlay.a f51210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ICartPageLifecycleObserver f51211i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final kotlin.jvm.functions.c f51212j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public u f51213k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f51214l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f51215m;
    public ShimmerFrameLayout n;
    public boolean o;
    public View p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final String t;
    public final i u;
    public final i v;

    /* JADX WARN: Type inference failed for: r4v2, types: [in.swiggy.android.foodcart.partialcart.i] */
    /* JADX WARN: Type inference failed for: r4v3, types: [in.swiggy.android.foodcart.partialcart.i] */
    public j(View view, View view2, FragmentManager fragmentManager, in.swiggy.android.navigation.a aVar, Function0 function0, Function0 function1, boolean z, in.swiggy.android.foodcart.overlay.a aVar2, ICartPageLifecycleObserver iCartPageLifecycleObserver, in.swiggy.android.dogallery.ui.gallery.tab.a aVar3, int i2) {
        final int i3 = 0;
        z = (i2 & 64) != 0 ? false : z;
        aVar2 = (i2 & 128) != 0 ? null : aVar2;
        aVar3 = (i2 & 512) != 0 ? null : aVar3;
        view.getClass();
        fragmentManager.getClass();
        aVar.getClass();
        function1.getClass();
        this.f51204a = view;
        this.b = view2;
        this.f51205c = fragmentManager;
        this.f51206d = aVar;
        this.f51207e = function0;
        this.f51208f = function1;
        this.f51209g = z;
        this.f51210h = aVar2;
        this.f51211i = iCartPageLifecycleObserver;
        this.f51212j = aVar3;
        this.t = androidx.compose.ui.unit.a.g();
        this.u = new Runnable(this) { // from class: in.swiggy.android.foodcart.partialcart.i
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i4 = i3;
                j jVar = this.b;
                switch (i4) {
                    case 0:
                        if (!jVar.f51214l && !jVar.o) {
                            View view3 = jVar.p;
                            if (view3 == null || view3.getVisibility() != 0) {
                                jVar.s();
                            }
                            break;
                        }
                        break;
                    default:
                        jVar.p();
                        break;
                }
            }
        };
        final int i4 = 1;
        this.v = new Runnable(this) { // from class: in.swiggy.android.foodcart.partialcart.i
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i5 = i4;
                j jVar = this.b;
                switch (i5) {
                    case 0:
                        if (!jVar.f51214l && !jVar.o) {
                            View view3 = jVar.p;
                            if (view3 == null || view3.getVisibility() != 0) {
                                jVar.s();
                            }
                            break;
                        }
                        break;
                    default:
                        jVar.p();
                        break;
                }
            }
        };
    }

    public static void n(View view, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null || marginLayoutParams.bottomMargin == i2) {
            return;
        }
        marginLayoutParams.bottomMargin = i2;
        view.setLayoutParams(marginLayoutParams);
    }

    public static int u(k2 k2Var) {
        h2 h2Var = k2Var.f9964a;
        return Math.max(h2Var.g(519).f9753d, h2Var.g(128).f9753d);
    }

    @Override // in.swiggy.android.partialcart.z, in.swiggy.android.foodcart.c
    public final void a(int i2, ChangeWebViewHeightType changeWebViewHeightType, Function0 function0) {
        changeWebViewHeightType.getClass();
        function0.getClass();
        u uVar = this.f51213k;
        if (uVar == null) {
            function0.invoke();
            return;
        }
        in.swiggy.android.feature.home.b bVar = new in.swiggy.android.feature.home.b(18, this, function0);
        int iL = uVar.l(i2, changeWebViewHeightType);
        if (iL == uVar.b) {
            bVar.invoke();
        } else {
            uVar.a(iL);
            uVar.k();
            in.swiggy.address.utils.e eVar = new in.swiggy.address.utils.e(1, uVar, bVar);
            uVar.f9406f = eVar;
            ((View) uVar.f9403c).getViewTreeObserver().addOnPreDrawListener(eVar);
        }
        t();
    }

    @Override // in.swiggy.android.partialcart.z
    public final void b(a0 a0Var, w wVar) {
        a0Var.getClass();
        wVar.getClass();
        q(a0Var);
    }

    @Override // in.swiggy.android.partialcart.z
    public final boolean c() {
        u uVar;
        int i2;
        return l() && (uVar = this.f51213k) != null && (i2 = uVar.f9402a) > 0 && uVar.b >= i2;
    }

    @Override // in.swiggy.android.partialcart.z, in.swiggy.android.foodcart.c
    public final void d(String str) {
        View view;
        str.getClass();
        if ((str.equals("QUICK_CHECKOUT") || x.p(str, "QUICK_CHECKOUT", false)) && !this.f51214l) {
            this.f51214l = true;
            i iVar = this.u;
            View view2 = this.f51204a;
            view2.removeCallbacks(iVar);
            u uVar = this.f51213k;
            if (uVar != null && (view = (SwiggyLynxWebView) ((in.swiggy.android.feature.landing.service.a) uVar.f9404d).invoke()) != null) {
                View view3 = (View) uVar.f9403c;
                ViewParent parent = view.getParent();
                while ((parent instanceof View) && parent != view3) {
                    view = (View) parent;
                    parent = view.getParent();
                }
                if (parent != view3) {
                    view = null;
                }
                if (view != null) {
                    u.h(view, uVar.n());
                }
            }
            this.o = true;
            i iVar2 = this.v;
            view2.removeCallbacks(iVar2);
            view2.postDelayed(iVar2, 100L);
            View view4 = this.p;
            if (view4 != null) {
                view4.setVisibility(8);
            }
            this.f51208f.invoke();
        }
    }

    @Override // in.swiggy.android.partialcart.z
    public final void dismiss() {
        CartLynxFragment cartLynxFragmentO = o();
        if (cartLynxFragmentO != null) {
            q1 q1VarBeginTransaction = this.f51205c.beginTransaction();
            q1VarBeginTransaction.i(cartLynxFragmentO);
            q1VarBeginTransaction.f();
        }
        i iVar = this.u;
        View view = this.f51204a;
        view.removeCallbacks(iVar);
        p();
        View view2 = this.p;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        view.setVisibility(8);
        View view3 = this.b;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        u uVar = this.f51213k;
        if (uVar != null) {
            uVar.k();
            View view4 = (View) uVar.f9403c;
            view4.removeOnLayoutChangeListener((androidx.camera.view.f) uVar.f9407g);
            ViewGroup viewGroup = view4 instanceof ViewGroup ? (ViewGroup) view4 : null;
            if (viewGroup != null) {
                viewGroup.setOnHierarchyChangeListener(null);
            }
            View view5 = (View) uVar.f9405e;
            if (view5 != null) {
                view5.setVisibility(8);
            }
        }
        this.f51213k = null;
        this.f51214l = false;
        this.o = false;
        this.s = false;
        in.swiggy.android.foodcart.overlay.a aVar = this.f51210h;
        if (aVar != null) {
            aVar.a(this.t);
        }
        kotlin.jvm.functions.c cVar = this.f51212j;
        if (cVar != null) {
            Boolean bool = Boolean.FALSE;
            cVar.invoke(0, bool, bool);
        }
        t();
    }

    @Override // in.swiggy.android.partialcart.z
    public final boolean e() {
        if (!l()) {
            return false;
        }
        View view = this.b;
        this.s = view != null && view.getVisibility() == 0;
        this.f51204a.setVisibility(8);
        if (view != null) {
            view.setVisibility(8);
        }
        in.swiggy.android.foodcart.overlay.a aVar = this.f51210h;
        if (aVar != null) {
            aVar.a(this.t);
        }
        kotlin.jvm.functions.c cVar = this.f51212j;
        if (cVar != null) {
            Boolean bool = Boolean.FALSE;
            cVar.invoke(0, bool, bool);
        }
        r(false);
        return true;
    }

    @Override // in.swiggy.android.partialcart.z
    public final void f(boolean z) {
        if (!z) {
            View view = this.p;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        boolean zL = l();
        View view2 = this.f51204a;
        if (zL || view2.getVisibility() == 0) {
            view2.removeCallbacks(this.u);
            p();
            View viewInflate = this.p;
            if (viewInflate == null) {
                ViewStub viewStub = (ViewStub) view2.findViewById(in.swiggy.android.foodcart.i.partial_cart_error_stub);
                viewInflate = viewStub != null ? viewStub.inflate() : null;
                if (viewInflate == null) {
                    viewInflate = view2.findViewById(in.swiggy.android.foodcart.i.partial_cart_error);
                    viewInflate.getClass();
                }
            }
            this.p = viewInflate;
            viewInflate.setVisibility(0);
            viewInflate.bringToFront();
            View viewFindViewById = viewInflate.findViewById(in.swiggy.android.foodcart.i.partial_cart_error_try_again);
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(new in.swiggy.android.dogallery.ui.a(this, 6));
            }
        }
    }

    @Override // in.swiggy.android.partialcart.z
    public final boolean g() {
        CartLynxFragment cartLynxFragmentO;
        if (!l() || !this.f51214l) {
            return false;
        }
        View view = this.p;
        if (view != null && view.getVisibility() == 0) {
            return false;
        }
        View view2 = this.f51215m;
        if ((view2 == null || view2.getVisibility() != 0) && (cartLynxFragmentO = o()) != null) {
            return cartLynxFragmentO.V1();
        }
        return false;
    }

    @Override // in.swiggy.android.partialcart.z
    public final void h() {
        View view;
        if (this.f51214l) {
            return;
        }
        View view2 = this.p;
        if (view2 == null || view2.getVisibility() != 0) {
            i iVar = this.u;
            View view3 = this.f51204a;
            view3.removeCallbacks(iVar);
            u uVar = this.f51213k;
            if (uVar != null && (view = (SwiggyLynxWebView) ((in.swiggy.android.feature.landing.service.a) uVar.f9404d).invoke()) != null) {
                View view4 = (View) uVar.f9403c;
                ViewParent parent = view.getParent();
                while ((parent instanceof View) && parent != view4) {
                    view = (View) parent;
                    parent = view.getParent();
                }
                if (parent != view4) {
                    view = null;
                }
                if (view != null) {
                    u.h(view, uVar.n());
                }
            }
            this.o = true;
            i iVar2 = this.v;
            view3.removeCallbacks(iVar2);
            view3.postDelayed(iVar2, 100L);
        }
    }

    @Override // in.swiggy.android.partialcart.z
    public final void i() {
        r(false);
    }

    @Override // in.swiggy.android.partialcart.z
    public final void j(b0 b0Var) {
        List listE0;
        List<d1> list;
        l zVar;
        Object failure;
        Object failure2;
        Object failure3;
        l lVar;
        Object failure4;
        l lVar2;
        List childCarts;
        Object failure5;
        b0Var.getClass();
        CartLynxFragment cartLynxFragmentO = o();
        if (cartLynxFragmentO != null) {
            String str = b0Var.f61659a;
            String str2 = b0Var.b;
            String str3 = b0Var.f61660c;
            Bundle arguments = cartLynxFragmentO.getArguments();
            FlowContext flowContext = arguments != null ? (FlowContext) arguments.getParcelable("flowContext") : null;
            if (flowContext == null) {
                flowContext = null;
            }
            String strZ1 = cartLynxFragmentO.z1();
            if (StringsKt.T(strZ1)) {
                strZ1 = null;
            }
            if (strZ1 == null) {
                listE0 = cartLynxFragmentO.P1();
            } else {
                List<MroCartEntry> activeCartEntriesForScope = cartLynxFragmentO.B1().getActiveCartEntriesForScope(strZ1);
                ArrayList<MroCartEntry> arrayList = new ArrayList();
                for (Object obj : activeCartEntriesForScope) {
                    if (!((MroCartEntry) obj).getCart().isEmpty()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (MroCartEntry mroCartEntry : arrayList) {
                    String restaurantId = mroCartEntry.getContext().getRestaurantId();
                    if (StringsKt.T(restaurantId)) {
                        String strG0 = mroCartEntry.getCart().g0();
                        if (strG0 == null) {
                            strG0 = "";
                        }
                        restaurantId = strG0;
                    }
                    if (StringsKt.T(restaurantId)) {
                        restaurantId = null;
                    }
                    if (restaurantId != null) {
                        arrayList2.add(restaurantId);
                    }
                }
                listE0 = CollectionsKt.E0(CollectionsKt.H0(arrayList2));
                if (listE0.isEmpty()) {
                    listE0 = null;
                }
                if (listE0 == null) {
                    listE0 = cartLynxFragmentO.P1();
                }
            }
            ICartServiceProvider.retainSelectedRestaurantIds$default(cartLynxFragmentO.B1(), null, listE0 == null ? EmptyList.f87280a : listE0, 1, null);
            r rVar = in.swiggy.android.swiggylynx.plugin.cart.i.f65078a;
            in.swiggy.android.dependencyconfig.g gVarJ1 = cartLynxFragmentO.J1();
            in.swiggy.android.repositories.cart.interfaces.c cVarY1 = cartLynxFragmentO.y1();
            in.swiggy.android.repositories.cart.interfaces.f fVarM1 = cartLynxFragmentO.M1();
            String strZ2 = cartLynxFragmentO.z1();
            MroCartScope mroCartScopeFromScopeValue = MroCartScope.INSTANCE.fromScopeValue(cartLynxFragmentO.z1());
            int i2 = mroCartScopeFromScopeValue == null ? -1 : in.swiggy.android.swiggylynx.utils.c.f66057a[mroCartScopeFromScopeValue.ordinal()];
            String scopeValue = i2 != 1 ? i2 != 2 ? null : MroCartScope.MRO.getScopeValue() : MroCartScope.AIP.getScopeValue();
            r rVar2 = in.swiggy.android.swiggylynx.plugin.cart.i.f65078a;
            String strA = in.swiggy.android.swiggylynx.utils.d.a(scopeValue);
            if (strA == null) {
                strA = strZ2;
            }
            String str4 = listE0 != null ? (String) CollectionsKt.firstOrNull(listE0) : null;
            if (gVarJ1.m(scopeValue)) {
                in.swiggy.android.tejas.oldapi.models.cart.b0 b0VarH = gVarJ1.h(scopeValue);
                if (b0VarH == null || (childCarts = b0VarH.getChildCarts()) == null || childCarts.isEmpty()) {
                    zVar = new kotlinx.serialization.json.z(p0.c());
                } else {
                    String json = GsonInstrumentation.toJson(new Gson(), b0VarH);
                    r rVar3 = in.swiggy.android.swiggylynx.utils.b.f66056a;
                    json.getClass();
                    String strA2 = in.swiggy.android.swiggylynx.utils.b.a(json, cVarY1, fVarM1, strA);
                    try {
                        k kVar = Result.b;
                        failure5 = m.j(rVar2.e(strA2));
                    } catch (Throwable th) {
                        k kVar2 = Result.b;
                        failure5 = new Result.Failure(th);
                    }
                    if (Result.a(failure5) != null) {
                        failure5 = new kotlinx.serialization.json.z(p0.c());
                    }
                    zVar = (l) failure5;
                }
            } else {
                in.swiggy.android.tejas.oldapi.models.cart.d dVarG = gVarJ1.g(scopeValue, str4, strZ2);
                List<in.swiggy.android.tejas.commons.oldapi.models.cart.a> list2 = dVarG.mCartItems;
                if ((list2 == null || !(!list2.isEmpty())) && ((list = dVarG.subscriptionCartItems) == null || !(!list.isEmpty()))) {
                    zVar = new kotlinx.serialization.json.z(p0.c());
                } else {
                    gVarJ1.l(dVarG, scopeValue, str4, strZ2);
                    dVarG.flowContext = flowContext;
                    String strD = kotlinx.serialization.json.b.f88604d.d(in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.serializers.a.f65126a, dVarG);
                    String strA3 = in.swiggy.android.swiggylynx.utils.b.a(strD, cVarY1, fVarM1, strA);
                    try {
                        k kVar3 = Result.b;
                        failure = m.j(rVar2.e(strA3));
                    } catch (Throwable th2) {
                        k kVar4 = Result.b;
                        failure = new Result.Failure(th2);
                    }
                    if (Result.a(failure) != null) {
                        try {
                            failure2 = m.j(rVar2.e(strD));
                        } catch (Throwable th3) {
                            k kVar5 = Result.b;
                            failure2 = new Result.Failure(th3);
                        }
                        if (Result.a(failure2) != null) {
                            failure2 = new kotlinx.serialization.json.z(p0.c());
                        }
                        failure = (kotlinx.serialization.json.z) failure2;
                    }
                    zVar = (l) failure;
                }
            }
            l lVar3 = zVar;
            if (str2 != null) {
                try {
                    k kVar6 = Result.b;
                    failure3 = CartLynxFragment.l3.e(str2);
                } catch (Throwable th4) {
                    k kVar7 = Result.b;
                    failure3 = new Result.Failure(th4);
                }
                if (failure3 instanceof Result.Failure) {
                    failure3 = null;
                }
                lVar = (l) failure3;
            } else {
                lVar = null;
            }
            QuickCheckoutType quickCheckoutType = QuickCheckoutType.UPDATE_QUICK_CHECKOUT_FOOTER;
            r rVar4 = in.swiggy.android.swiggylynx.utils.b.f66056a;
            try {
                k kVar8 = Result.b;
                l lVar4 = (l) m.j(lVar3).get("cart_prefetched_response");
                failure4 = (lVar4 == null || (lVar2 = (l) m.j(lVar4).get("last_updated_timestamp")) == null) ? null : m.k(lVar2).a();
            } catch (Throwable th5) {
                k kVar9 = Result.b;
                failure4 = new Result.Failure(th5);
            }
            if (failure4 instanceof Result.Failure) {
                failure4 = null;
            }
            String str5 = (String) failure4;
            if (str5 != null) {
                str3 = str5;
            }
            QuickCheckoutPayload quickCheckoutPayload = new QuickCheckoutPayload(quickCheckoutType, new QuickCheckoutData(lVar3, str, lVar, str3));
            r rVar5 = t.f66022a;
            SwiggyLynxWebView swiggyLynxWebView = cartLynxFragmentO.F2;
            LifecycleOwner viewLifecycleOwner = cartLynxFragmentO.getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            t.b(swiggyLynxWebView, quickCheckoutPayload, LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), cartLynxFragmentO.N1());
        }
    }

    @Override // in.swiggy.android.partialcart.z
    public final boolean l() {
        return this.f51204a.getVisibility() == 0 && o() != null;
    }

    @Override // in.swiggy.android.partialcart.z
    public final void m() {
        if (o() == null) {
            return;
        }
        View view = this.f51204a;
        view.setVisibility(0);
        View view2 = this.b;
        if (view2 != null) {
            view2.setVisibility(this.s ? 0 : 8);
        }
        this.s = false;
        in.swiggy.android.foodcart.overlay.a aVar = this.f51210h;
        if (aVar != null) {
            view.post(new in.swiggy.android.commonsui.bindingadapters.b(27, this, aVar));
        }
        t();
    }

    public final CartLynxFragment o() {
        Fragment fragmentFindFragmentByTag = this.f51205c.findFragmentByTag("CartLynxFragment");
        if (fragmentFindFragmentByTag instanceof CartLynxFragment) {
            return (CartLynxFragment) fragmentFindFragmentByTag;
        }
        return null;
    }

    @Override // in.swiggy.android.partialcart.z
    public final void onActivityResult(int i2, int i3, Intent intent) {
        CartLynxFragment cartLynxFragmentO = o();
        if (cartLynxFragmentO != null) {
            cartLynxFragmentO.onActivityResult(i2, i3, intent);
        }
    }

    public final void p() {
        this.f51204a.removeCallbacks(this.v);
        this.o = true;
        ShimmerFrameLayout shimmerFrameLayout = this.n;
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.stopShimmer();
        }
        View view = this.f51215m;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void q(a0 a0Var) {
        k2 k2VarA;
        a0Var.getClass();
        CartLynxFragment cartLynxFragmentO = o();
        FragmentManager fragmentManager = this.f51205c;
        View view = this.f51204a;
        if (cartLynxFragmentO != null) {
            if (view.getVisibility() == 0) {
                return;
            }
            q1 q1VarBeginTransaction = fragmentManager.beginTransaction();
            q1VarBeginTransaction.i(cartLynxFragmentO);
            q1VarBeginTransaction.f();
            this.f51213k = null;
        }
        this.f51214l = false;
        this.o = false;
        view.removeCallbacks(this.v);
        View view2 = this.p;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        if (this.f51213k == null) {
            this.f51213k = new u(view, new in.swiggy.android.feature.landing.service.a(this, 22), this.b);
        }
        if (this.f51209g) {
            if (!this.q) {
                this.q = true;
                in.swiggy.android.docamerapaybill.fragments.a aVar = new in.swiggy.android.docamerapaybill.fragments.a(this, 15);
                WeakHashMap weakHashMap = x0.f10008a;
                o0.m(view, aVar);
            }
            WeakHashMap weakHashMap2 = x0.f10008a;
            k2 k2VarA2 = androidx.core.view.p0.a(view);
            if (k2VarA2 != null) {
                n(view, u(k2VarA2));
            } else {
                View rootView = view.getRootView();
                if (rootView != null && (k2VarA = androidx.core.view.p0.a(rootView)) != null) {
                    n(view, u(k2VarA));
                }
            }
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
        }
        u uVar = this.f51213k;
        if (uVar != null) {
            int i2 = a0Var.f61657a;
            ChangeWebViewHeightType changeWebViewHeightType = a0Var.b;
            changeWebViewHeightType.getClass();
            uVar.a(uVar.l(i2, changeWebViewHeightType));
            ((View) uVar.f9403c).setVisibility(0);
        }
        in.swiggy.android.foodcart.overlay.a aVar2 = this.f51210h;
        if (aVar2 != null) {
            view.post(new in.swiggy.android.commonsui.bindingadapters.b(27, this, aVar2));
        }
        t();
        s();
        q1 q1VarBeginTransaction2 = fragmentManager.beginTransaction();
        int id = view.getId();
        in.swiggy.android.commonapp.navigator.a aVar3 = CartLynxFragment.j3;
        Bundle bundle = (Bundle) this.f51207e.invoke();
        aVar3.getClass();
        q1VarBeginTransaction2.j(id, in.swiggy.android.commonapp.navigator.a.v(bundle, this.f51206d), "CartLynxFragment");
        ((androidx.fragment.app.a) q1VarBeginTransaction2).p(true);
        i iVar = this.u;
        view.removeCallbacks(iVar);
        view.post(iVar);
    }

    public final void r(boolean z) {
        if (this.r == z) {
            return;
        }
        this.r = z;
        ICartPageLifecycleObserver iCartPageLifecycleObserver = this.f51211i;
        if (z) {
            if (iCartPageLifecycleObserver != null) {
                iCartPageLifecycleObserver.onCartPageOpened();
            }
        } else if (iCartPageLifecycleObserver != null) {
            iCartPageLifecycleObserver.onCartPageClosed();
        }
    }

    public final void s() {
        if (this.f51214l || this.o) {
            return;
        }
        View view = this.p;
        if (view == null || view.getVisibility() != 0) {
            View viewInflate = this.f51215m;
            if (viewInflate == null) {
                int i2 = in.swiggy.android.foodcart.i.partial_cart_shimmer_stub;
                View view2 = this.f51204a;
                ViewStub viewStub = (ViewStub) view2.findViewById(i2);
                viewInflate = viewStub != null ? viewStub.inflate() : null;
                if (viewInflate == null) {
                    viewInflate = view2.findViewById(in.swiggy.android.foodcart.i.partial_cart_shimmer);
                }
            }
            this.f51215m = viewInflate;
            this.n = viewInflate != null ? (ShimmerFrameLayout) viewInflate.findViewById(in.swiggy.android.foodcart.i.partial_cart_shimmer_effect) : null;
            if (viewInflate != null) {
                viewInflate.setVisibility(0);
                viewInflate.bringToFront();
            }
            ShimmerFrameLayout shimmerFrameLayout = this.n;
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.startShimmer();
            }
        }
    }

    public final void t() {
        int i2;
        u uVar = this.f51213k;
        boolean z = false;
        if (uVar != null && (i2 = uVar.f9402a) > 0 && uVar.b >= i2) {
            z = true;
        }
        r(z);
    }
}
