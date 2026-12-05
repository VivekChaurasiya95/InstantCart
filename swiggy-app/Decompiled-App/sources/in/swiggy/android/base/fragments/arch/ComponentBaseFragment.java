package in.swiggy.android.base.fragments.arch;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.v;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.databinding.z;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.d;
import com.facebook.appevents.cloudbridge.c;
import in.swiggy.android.base.g;
import in.swiggy.android.base.services.uicomponent.a;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.notificationkit.processors.b;
import in.swiggy.android.view.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\u00020\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/base/fragments/arch/ComponentBaseFragment;", "Lin/swiggy/android/base/g;", "VM", "Landroidx/databinding/z;", "VB", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/base/services/uicomponent/a;", "base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ComponentBaseFragment<VM extends g, VB extends z> extends BaseFragment implements a {
    public in.swiggy.android.repositories.interfaces.a c0;
    public l p0;

    public final in.swiggy.android.repositories.interfaces.a A1() {
        in.swiggy.android.repositories.interfaces.a aVar = this.c0;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mUser");
        throw null;
    }

    public String B1() {
        return "-";
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void G0(int i2, String str) {
        str.getClass();
        this.p0 = b.I(this.p0, i0(), str, i2);
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void I0() {
        AppCompatActivity appCompatActivityA0 = a0();
        View currentFocus = appCompatActivityA0 != null ? appCompatActivityA0.getCurrentFocus() : null;
        if (currentFocus != null) {
            Context context = getF30397e();
            Object systemService = context != null ? context.getSystemService("input_method") : null;
            systemService.getClass();
            ((InputMethodManager) systemService).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final AppCompatActivity a0() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return (AppCompatActivity) activity;
        }
        return null;
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void c(String str) {
        Context applicationContext;
        str.getClass();
        Context context = getF30397e();
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            AppCompatActivity appCompatActivityA0 = a0();
            applicationContext = appCompatActivityA0 != null ? appCompatActivityA0.getApplicationContext() : null;
        }
        if (applicationContext != null) {
            in.swiggy.android.orderdetails.utils.b.a0(applicationContext, str, 1);
        }
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void f(int i2) {
        if (i2 == 101) {
            AppCompatActivity appCompatActivityA0 = a0();
            Window window = appCompatActivityA0 != null ? appCompatActivityA0.getWindow() : null;
            View decorView = window != null ? window.getDecorView() : null;
            if (decorView != null) {
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1280);
            }
            Context context = getF30397e();
            g1(context != null ? context.getColor(f.transparent) : -1);
            return;
        }
        AppCompatActivity appCompatActivityA1 = a0();
        Window window2 = appCompatActivityA1 != null ? appCompatActivityA1.getWindow() : null;
        View decorView2 = window2 != null ? window2.getDecorView() : null;
        if (decorView2 != null) {
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-1281));
        }
        AppCompatActivity appCompatActivityA2 = a0();
        Window window3 = appCompatActivityA2 != null ? appCompatActivityA2.getWindow() : null;
        g1(window3 != null ? window3.getStatusBarColor() : -1);
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void g0(int i2) {
        c m2Var;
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
        AppCompatActivity appCompatActivityA0 = a0();
        Window window = appCompatActivityA0 != null ? appCompatActivityA0.getWindow() : null;
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
        }
        if (window != null) {
            window.setStatusBarColor(i2);
        }
    }

    @Override // in.swiggy.android.mvvm.services.h
    public final ComponentName getComponentName() {
        AppCompatActivity appCompatActivityA0 = a0();
        if (appCompatActivityA0 != null) {
            return appCompatActivityA0.getComponentName();
        }
        return null;
    }

    @Override // in.swiggy.android.mvvm.services.m
    public FragmentManager getSupportFragmentManager() {
        AppCompatActivity appCompatActivityA0 = a0();
        if (appCompatActivityA0 != null) {
            return appCompatActivityA0.getSupportFragmentManager();
        }
        return null;
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final View i0() {
        View view = t1().f10142e;
        view.getClass();
        return view;
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void l1() {
        AppCompatActivity appCompatActivityA0 = a0();
        if (appCompatActivityA0 != null) {
            appCompatActivityA0.onBackPressed();
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        g gVar = (g) u1();
        if (d.a0(gVar.B)) {
            return;
        }
        gVar.s.f(d.a0(gVar.B) ? "" : gVar.f30504l.d(in.swiggy.android.base.f.firebase_screen_load_trace, gVar.B.toLowerCase()));
    }

    @Override // androidx.fragment.app.Fragment, in.swiggy.android.mvvm.services.m
    public final void q0(Intent intent) {
        AppCompatActivity appCompatActivityA0 = a0();
        if (appCompatActivityA0 != null) {
            appCompatActivityA0.startActivity(intent);
        }
    }
}
