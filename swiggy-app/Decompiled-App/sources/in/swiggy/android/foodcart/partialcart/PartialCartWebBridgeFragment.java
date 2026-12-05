package in.swiggy.android.foodcart.partialcart;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.v;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.work.impl.model.p;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import in.swiggy.android.compose.screen.host.w7;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.swiggylynx.plugin.cart.changeWebViewHeight.ChangeWebViewHeightType;
import in.swiggy.android.view.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/foodcart/partialcart/PartialCartWebBridgeFragment;", "Landroidx/fragment/app/Fragment;", "Lin/swiggy/android/foodcart/c;", "Lin/swiggy/android/mvvm/injection/a;", "Ldagger/android/d;", "Lin/swiggy/android/base/services/uicomponent/a;", "<init>", "()V", "foodcart"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class PartialCartWebBridgeFragment extends Fragment implements in.swiggy.android.foodcart.c, in.swiggy.android.mvvm.injection.a, dagger.android.d, in.swiggy.android.base.services.uicomponent.a, TraceFieldInterface {
    public j9 N;
    public e O;
    public View P;
    public l Q;

    @Override // in.swiggy.android.mvvm.services.m
    public final void G0(int i2, String str) {
        str.getClass();
        l lVar = this.Q;
        View view = this.P;
        if (view != null) {
            this.Q = in.swiggy.android.notificationkit.processors.b.I(lVar, view, str, i2);
        } else {
            Intrinsics.l("overlayView");
            throw null;
        }
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void I0() {
        AppCompatActivity appCompatActivityA0 = a0();
        View currentFocus = appCompatActivityA0 != null ? appCompatActivityA0.getCurrentFocus() : null;
        if (currentFocus != null) {
            Context f30397e = getF30397e();
            Object systemService = f30397e != null ? f30397e.getSystemService("input_method") : null;
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
        }
    }

    @Override // in.swiggy.android.foodcart.c
    public final void M() {
        e eVar = this.O;
        if (eVar != null) {
            eVar.M();
        }
    }

    @Override // in.swiggy.android.foodcart.c
    public final void T0(boolean z) {
        e eVar = this.O;
        if (eVar != null) {
            eVar.T0(z);
        }
    }

    @Override // in.swiggy.android.foodcart.c
    public final void a(int i2, ChangeWebViewHeightType changeWebViewHeightType, Function0 function0) {
        changeWebViewHeightType.getClass();
        function0.getClass();
        e eVar = this.O;
        if (eVar != null) {
            eVar.a(i2, changeWebViewHeightType, function0);
        }
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final AppCompatActivity a0() {
        FragmentActivity activity = getActivity();
        if (activity instanceof AppCompatActivity) {
            return (AppCompatActivity) activity;
        }
        return null;
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void c(String str) {
        Context applicationContext;
        str.getClass();
        Context f30397e = getF30397e();
        if (f30397e == null || (applicationContext = f30397e.getApplicationContext()) == null) {
            AppCompatActivity appCompatActivityA0 = a0();
            applicationContext = appCompatActivityA0 != null ? appCompatActivityA0.getApplicationContext() : null;
        }
        if (applicationContext != null) {
            in.swiggy.android.orderdetails.utils.b.a0(applicationContext, str, 1);
        }
    }

    @Override // in.swiggy.android.mvvm.injection.a
    /* JADX INFO: renamed from: c0, reason: from getter */
    public final j9 getN() {
        return this.N;
    }

    @Override // in.swiggy.android.foodcart.c
    public final void c1(String str) {
        str.getClass();
        e eVar = this.O;
        if (eVar != null) {
            eVar.c1(str);
        }
    }

    @Override // in.swiggy.android.foodcart.c
    public final void d(String str) {
        str.getClass();
        e eVar = this.O;
        if (eVar != null) {
            eVar.d(str);
        }
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void f(int i2) {
        Window window;
        AppCompatActivity appCompatActivityA0 = a0();
        if (appCompatActivityA0 == null || (window = appCompatActivityA0.getWindow()) == null) {
            return;
        }
        View decorView = window.getDecorView();
        decorView.getClass();
        if (i2 != 101) {
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-1281));
        } else {
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1280);
            window.setStatusBarColor(requireContext().getColor(in.swiggy.android.commonsui.ui.f.transparent));
        }
    }

    @Override // in.swiggy.android.mvvm.injection.a
    public final void f1(j9 j9Var) {
        this.N = j9Var;
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void g0(int i2) {
        com.facebook.appevents.cloudbridge.c m2Var;
        boolean z = i2 == 103;
        FragmentActivity activity = getActivity();
        Window window = activity != null ? activity.getWindow() : null;
        View decorView = window != null ? window.getDecorView() : null;
        if (window == null || decorView == null) {
            return;
        }
        v vVar = new v(decorView);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            m2Var = new o2(window, vVar);
        } else if (i3 >= 30) {
            m2Var = new n2(window, vVar);
        } else {
            m2Var = i3 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
        }
        m2Var.B();
        m2Var.Z(z);
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void g1(int i2) {
        Window window;
        Window window2;
        AppCompatActivity appCompatActivityA0 = a0();
        if (appCompatActivityA0 != null && (window2 = appCompatActivityA0.getWindow()) != null) {
            window2.addFlags(Integer.MIN_VALUE);
        }
        AppCompatActivity appCompatActivityA1 = a0();
        if (appCompatActivityA1 == null || (window = appCompatActivityA1.getWindow()) == null) {
            return;
        }
        window.setStatusBarColor(i2);
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final FragmentManager getSupportFragmentManager() {
        AppCompatActivity appCompatActivityA0 = a0();
        if (appCompatActivityA0 != null) {
            return appCompatActivityA0.getSupportFragmentManager();
        }
        return null;
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final View i0() {
        View view = this.P;
        if (view != null) {
            return view;
        }
        Intrinsics.l("overlayView");
        throw null;
    }

    @Override // in.swiggy.android.foodcart.c
    public final void l0() {
        e eVar = this.O;
        if (eVar != null) {
            eVar.l0();
        }
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void l1() {
        AppCompatActivity appCompatActivityA0 = a0();
        if (appCompatActivityA0 != null) {
            appCompatActivityA0.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("PartialCartWebBridgeFragment");
        try {
            TraceMachine.enterMethod(null, "PartialCartWebBridgeFragment#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "PartialCartWebBridgeFragment#onCreate", null);
        }
        super.onCreate(bundle);
        if (bundle != null) {
            List<Fragment> fragments = getChildFragmentManager().getFragments();
            fragments.getClass();
            for (Fragment fragment : CollectionsKt.E0(fragments)) {
                q1 q1VarBeginTransaction = getChildFragmentManager().beginTransaction();
                q1VarBeginTransaction.i(fragment);
                q1VarBeginTransaction.f();
            }
            getChildFragmentManager().registerFragmentLifecycleCallbacks(new w7(this, 2), false);
        }
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(null, "PartialCartWebBridgeFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "PartialCartWebBridgeFragment#onCreateView", null);
        }
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(in.swiggy.android.foodcart.j.partial_cart_web_overlay_container, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(in.swiggy.android.foodcart.i.partial_cart_overlay);
        viewFindViewById.getClass();
        this.P = viewFindViewById;
        TraceMachine.exitMethod();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment, in.swiggy.android.mvvm.services.m
    public final void q0(Intent intent) {
        AppCompatActivity appCompatActivityA0 = a0();
        if (appCompatActivityA0 != null) {
            appCompatActivityA0.startActivity(intent);
        }
    }

    @Override // androidx.fragment.app.Fragment, in.swiggy.android.mvvm.services.m, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        AppCompatActivity appCompatActivityA0 = a0();
        if (appCompatActivityA0 != null) {
            appCompatActivityA0.startActivity(intent);
        }
    }

    @Override // dagger.android.d
    public final dagger.android.b t() {
        return new dagger.android.b() { // from class: in.swiggy.android.foodcart.partialcart.h
            @Override // dagger.android.b
            public final void inject(Object obj) {
                j9 j9Var = this.f51202a.N;
                if (j9Var != null) {
                    obj.getClass();
                    if (j9Var.a(obj)) {
                        return;
                    }
                    p.g(androidx.camera.camera2.internal.l.m(obj, "No injector factory bound for ", " in the nav-entry injector"));
                }
            }
        };
    }

    @Override // in.swiggy.android.foodcart.c
    public final void w0() {
        e eVar = this.O;
        if (eVar != null) {
            eVar.w0();
        }
    }
}
