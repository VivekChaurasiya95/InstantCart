package in.swiggy.android.commonapp.search.compose.result.veg;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.lifecycle.Lifecycle;
import defpackage.w;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.nh;
import in.swiggy.android.compose.search.result.veg.e;
import in.swiggy.android.feature.vegmode.VegPopupSelectionFragment;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f31714a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f31716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f31717e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public VegPopupSelectionFragment f31718f;

    public d(AppCompatActivity appCompatActivity, SearchRoute searchRoute) {
        appCompatActivity.getClass();
        searchRoute.getClass();
        this.f31714a = appCompatActivity;
        this.b = w.k("veg_selection_result:", searchRoute.f34591h);
        Set set = nh.f35316a;
        this.f31715c = nh.a(searchRoute.b);
    }

    public final boolean a() {
        if (this.f31716d || !this.f31715c || this.f31717e == null) {
            return false;
        }
        AppCompatActivity appCompatActivity = this.f31714a;
        return in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity) && appCompatActivity.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED) && !appCompatActivity.getSupportFragmentManager().isDestroyed();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f31716d) {
            return;
        }
        this.f31716d = true;
        c cVar = this.f31717e;
        if (cVar != null) {
            cVar.close();
        }
        AppCompatActivity appCompatActivity = this.f31714a;
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        if (appCompatActivity.isChangingConfigurations() || !in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity) || supportFragmentManager.isDestroyed()) {
            this.f31718f = null;
            return;
        }
        VegPopupSelectionFragment vegPopupSelectionFragmentD = d();
        this.f31718f = null;
        if (vegPopupSelectionFragmentD == null) {
            return;
        }
        if (vegPopupSelectionFragmentD.isAdded()) {
            vegPopupSelectionFragmentD.dismissAllowingStateLoss();
            return;
        }
        q1 q1VarBeginTransaction = supportFragmentManager.beginTransaction();
        q1VarBeginTransaction.i(vegPopupSelectionFragmentD);
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
    }

    public final VegPopupSelectionFragment d() {
        Fragment fragmentFindFragmentByTag = this.f31714a.getSupportFragmentManager().findFragmentByTag("VegPopupSelectionFragment");
        if (fragmentFindFragmentByTag == null) {
            VegPopupSelectionFragment vegPopupSelectionFragment = this.f31718f;
            if (vegPopupSelectionFragment == null || vegPopupSelectionFragment.getLifecycle().getState() != Lifecycle.State.INITIALIZED || vegPopupSelectionFragment.isRemoving()) {
                return null;
            }
            return vegPopupSelectionFragment;
        }
        VegPopupSelectionFragment vegPopupSelectionFragment2 = fragmentFindFragmentByTag instanceof VegPopupSelectionFragment ? (VegPopupSelectionFragment) fragmentFindFragmentByTag : null;
        if (vegPopupSelectionFragment2 != null) {
            Bundle arguments = vegPopupSelectionFragment2.getArguments();
            if (!Intrinsics.e(arguments != null ? arguments.getString("veg_selection_result_key") : null, this.b) || vegPopupSelectionFragment2.isRemoving()) {
                vegPopupSelectionFragment2 = null;
            }
            if (vegPopupSelectionFragment2 != null) {
                this.f31718f = vegPopupSelectionFragment2;
                return vegPopupSelectionFragment2;
            }
        }
        return null;
    }
}
