package in.swiggy.android.fragments;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.z;
import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commonapp.n;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.mvvm.base.MvvmBottomSheetDialogFragment;
import in.swiggy.android.view.l;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MvvmSwiggyBottomSheetFragment extends MvvmBottomSheetDialogFragment implements in.swiggy.android.commonsFeature.b, in.swiggy.android.base.services.uicomponent.a, in.swiggy.android.mvvm.injection.a {
    public l A0;
    public j9 C0;
    public AppCompatActivity X;
    public CommonAppApplication Y;
    public in.swiggy.android.mvvm.services.j Z;
    public in.swiggy.android.networkutils.d c0;
    public in.swiggy.android.base.g p0;

    @Override // in.swiggy.android.mvvm.services.m
    public final void G0(int i2, String str) {
        this.A0 = in.swiggy.android.notificationkit.processors.b.I(this.A0, this.W.f10142e, str, i2);
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final AppCompatActivity a0() {
        return this.X;
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void c(String str) {
        AppCompatActivity appCompatActivity = this.X;
        if (appCompatActivity != null) {
            in.swiggy.android.orderdetails.utils.b.a0(appCompatActivity, str, 1);
        }
    }

    @Override // in.swiggy.android.mvvm.injection.a
    /* JADX INFO: renamed from: c0 */
    public final j9 getV() {
        return this.C0;
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void f(int i2) {
        if (i2 == 101) {
            getActivity().getWindow().setFlags(512, 512);
        } else {
            getActivity().getWindow().clearFlags(512);
        }
    }

    @Override // in.swiggy.android.mvvm.injection.a
    public final void f1(j9 j9Var) {
        this.C0 = j9Var;
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void g0(int i2) {
        View decorView = getActivity().getWindow().getDecorView();
        if (i2 == 103) {
            decorView.setSystemUiVisibility(8192);
        } else {
            decorView.setSystemUiVisibility(0);
        }
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void g1(int i2) {
        Window window = getActivity().getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(i2);
    }

    @Override // in.swiggy.android.mvvm.services.h
    public final ComponentName getComponentName() {
        return this.X.getComponentName();
    }

    @Override // androidx.fragment.app.Fragment, in.swiggy.android.mvvm.services.h
    /* JADX INFO: renamed from: getContext */
    public final Context getF30397e() {
        return this.X;
    }

    @Override // in.swiggy.android.commonsFeature.b
    public final in.swiggy.android.tejas.network.c j0() {
        if (this.c0 == null) {
            this.c0 = new in.swiggy.android.networkutils.d();
        }
        return this.c0;
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void l1() {
        getActivity().onBackPressed();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        this.p0.K3(i2, i3, intent);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AppCompatActivity appCompatActivity = (AppCompatActivity) getActivity();
        this.X = appCompatActivity;
        this.Y = (CommonAppApplication) appCompatActivity.getApplicationContext();
        j9 j9Var = this.C0;
        if (j9Var == null || !j9Var.a(this)) {
            SwiggyApplication swiggyApplication = (SwiggyApplication) this.Y;
            swiggyApplication.getClass();
            ((w1) swiggyApplication.u()).b0(this);
        }
    }

    @Override // in.swiggy.android.mvvm.base.MvvmBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FragmentActivity activity = getActivity();
        ((SwiggyApplication) this.Y).getClass();
        View viewOnCreateView = super.onCreateView(layoutInflater.cloneInContext(new androidx.appcompat.view.d(activity, n.NavDrawerAppTheme)), viewGroup, bundle);
        in.swiggy.android.base.g gVar = (in.swiggy.android.base.g) x1();
        this.p0 = gVar;
        SwiggyApplication swiggyApplication = (SwiggyApplication) this.Y;
        swiggyApplication.getClass();
        gVar.getClass();
        ((w1) swiggyApplication.u()).Z(gVar);
        this.p0.m4(getArguments());
        z zVar = this.W;
        if (zVar != null) {
            zVar.j();
        }
        z1();
        return viewOnCreateView;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.p0.onDestroy();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.p0.O3();
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.p0.P3();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.p0.Q3();
    }

    @Override // in.swiggy.android.mvvm.view.bottomsheet.CustomBottomSheetDialogFragment
    public final void v1() {
        this.p0.getClass();
    }

    public abstract void z1();
}
