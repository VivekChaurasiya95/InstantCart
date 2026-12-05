package in.swiggy.android.commonsui.ui.arch;

import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.w;
import androidx.databinding.z;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.navigation.e0;
import androidx.navigation.fragment.NavHostFragment;
import androidx.work.impl.model.p;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import in.swiggy.android.analytics.newrelic.h;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commonsui.ui.utils.Transition;
import in.swiggy.android.commonsui.view.j;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.mvvm.aarch.MvvmActivity;
import in.swiggy.android.mvvm.aarch.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\u00020\u00062\u00020\u00072\u00020\bR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/commonsui/ui/arch/BaseMvvmActivity;", "Lin/swiggy/android/mvvm/aarch/a;", "VM", "Landroidx/databinding/z;", "VB", "Lin/swiggy/android/mvvm/aarch/MvvmActivity;", "Lin/swiggy/android/commonsui/view/j;", "Lin/swiggy/android/commonsui/interfaces/a;", "", "Landroid/view/View;", "getMRootView", "()Landroid/view/View;", "setMRootView", "(Landroid/view/View;)V", "mRootView", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public abstract class BaseMvvmActivity<VM extends in.swiggy.android.mvvm.aarch.a, VB extends z> extends MvvmActivity<VM, VB> implements j, in.swiggy.android.commonsui.interfaces.a {
    public static final /* synthetic */ int u = 0;
    public final g o;
    public final q0 p;
    public in.swiggy.android.commonsui.ui.arch.navigation.a q;
    public dagger.a r;
    public dagger.a s;
    public dagger.a t;

    public BaseMvvmActivity(int i2, kotlin.jvm.internal.f fVar) {
        g gVar = new g();
        super(i2, fVar);
        this.o = gVar;
        this.p = i.a(Boolean.FALSE);
        getLifecycle().addObserver(gVar);
    }

    public in.swiggy.android.commonsui.rv.c D() {
        return null;
    }

    public void E0() {
        Transition transitionO0 = O0();
        int i2 = transitionO0 == null ? -1 : d.f32395a[transitionO0.ordinal()];
        if (i2 == 1) {
            overridePendingTransition(in.swiggy.android.commonsui.ui.b.activity_slide_in_from_right_new_activity, in.swiggy.android.commonsui.ui.b.activity_slide_out_from_left_previous_activity);
            return;
        }
        if (i2 == 2) {
            overridePendingTransition(in.swiggy.android.commonsui.ui.b.activity_slide_up, in.swiggy.android.commonsui.ui.b.activity_stay);
            return;
        }
        if (i2 == 3) {
            overridePendingTransition(in.swiggy.android.commonsui.ui.b.slide_up_overshoot, in.swiggy.android.commonsui.ui.b.activity_stay);
            return;
        }
        if (i2 == 4) {
            int i3 = in.swiggy.android.commonsui.ui.b.activity_stay;
            overridePendingTransition(i3, i3);
        } else {
            if (i2 != 5) {
                return;
            }
            int i4 = in.swiggy.android.commonsui.ui.b.activity_stay;
            overridePendingTransition(i4, i4);
        }
    }

    public void H0() {
        Transition transitionO0 = O0();
        int i2 = transitionO0 == null ? -1 : d.f32395a[transitionO0.ordinal()];
        if (i2 == 1) {
            overridePendingTransition(in.swiggy.android.commonsui.ui.b.activity_slide_in_from_left_previous_activity, in.swiggy.android.commonsui.ui.b.activity_slide_out_from_left_current_activity);
            return;
        }
        if (i2 == 2 || i2 == 3) {
            overridePendingTransition(in.swiggy.android.commonsui.ui.b.activity_stay, in.swiggy.android.commonsui.ui.b.activity_slide_down);
            return;
        }
        if (i2 == 4) {
            int i3 = in.swiggy.android.commonsui.ui.b.activity_stay;
            overridePendingTransition(i3, i3);
        } else {
            if (i2 != 5) {
                return;
            }
            overridePendingTransition(in.swiggy.android.commonsui.ui.b.activity_stay, in.swiggy.android.commonsui.ui.b.activity_slide_down);
        }
    }

    public final e0 J0(int i2) {
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(i2);
        if (fragmentFindFragmentById instanceof NavHostFragment) {
            return ((NavHostFragment) fragmentFindFragmentById).t1();
        }
        p.h(this, "Activity ", " does not have a NavHostFragment");
        return null;
    }

    public final dagger.a K0() {
        dagger.a aVar = this.t;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final dagger.a N0() {
        dagger.a aVar = this.r;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public Transition O0() {
        return Transition.RIGHT_IN_RIGHT_OUT;
    }

    public final void S0() {
        boolean z;
        int iWidth;
        int iHeight;
        if (((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) K0().get())).b.f()) {
            if (Build.VERSION.SDK_INT < 30) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                iWidth = displayMetrics.widthPixels;
                iHeight = displayMetrics.heightPixels;
            } else {
                Rect bounds = getWindowManager().getCurrentWindowMetrics().getBounds();
                bounds.getClass();
                iWidth = bounds.width();
                iHeight = bounds.height();
            }
            ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) K0().get())).b.h(iWidth, iHeight);
        }
        q0 q0Var = this.p;
        Object obj = K0().get();
        obj.getClass();
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj;
        boolean z2 = false;
        if (com.facebook.appevents.c.f15950a) {
            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
            float fT = bVar.t();
            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                z = false;
            } else {
                in.swiggy.android.commons.utils.j jVar = bVar.b;
                z = l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
            }
            if (z) {
                z2 = true;
            }
        }
        com.airbnb.lottie.compose.a.B(z2, q0Var, null);
    }

    public final void T0(String str) {
        str.getClass();
        g gVar = this.o;
        gVar.getClass();
        View view = (View) gVar.b;
        if (view == null || !(view instanceof ViewGroup)) {
            return;
        }
        int i2 = in.swiggy.android.commonsui.view.l.u;
        in.swiggy.android.commonsui.view.l lVarP = androidx.camera.core.impl.utils.p.P((ViewGroup) view);
        gVar.m1(lVarP);
        lVarP.k(str);
        lVarP.h();
    }

    @Override // in.swiggy.android.commonsui.view.j
    public final void m1(in.swiggy.android.commonsui.view.l lVar) {
        this.o.m1(lVar);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        S0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        S0();
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        S0();
        n.w(LifecycleOwnerKt.getLifecycleScope(this), o0.f88175a, null, new BaseMvvmActivity$logActivityLaunch$1(this, null), 2);
        in.swiggy.android.commonsui.ui.arch.navigation.a aVar = this.q;
        if (aVar == null) {
            Intrinsics.l("navigationDispatcher");
            throw null;
        }
        aVar.f32398a.observe(this, new m(new e(this, 0)));
        in.swiggy.android.commonsui.ui.arch.navigation.a aVar2 = this.q;
        if (aVar2 == null) {
            Intrinsics.l("navigationDispatcher");
            throw null;
        }
        aVar2.b.observe(this, new m(new e(this, 1)));
        D0().f57508a = getIntent().getExtras();
        D0().init();
        this.o.b = C0().f10142e;
        D0().f57509c.observe(this, new m(new h(7)));
        D0().b.observe(this, new m(new w(this, 20)));
        C0().N(225, D0());
        C0().j();
        E0();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        dagger.a aVar = this.s;
        if (aVar == null) {
            Intrinsics.l("breadcrumbLogger");
            throw null;
        }
        in.swiggy.android.commons.breadcrumb.a aVar2 = (in.swiggy.android.commons.breadcrumb.a) aVar.get();
        String simpleName = getClass().getSimpleName();
        aVar2.getClass();
        aVar2.b(new in.swiggy.android.commons.breadcrumb.model.n(simpleName, "onDestroy"));
        super.onDestroy();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        H0();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        dagger.a aVar = this.s;
        if (aVar == null) {
            Intrinsics.l("breadcrumbLogger");
            throw null;
        }
        in.swiggy.android.commons.breadcrumb.a aVar2 = (in.swiggy.android.commons.breadcrumb.a) aVar.get();
        String simpleName = getClass().getSimpleName();
        aVar2.getClass();
        aVar2.b(new in.swiggy.android.commons.breadcrumb.model.n(simpleName, "onResume"));
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public final boolean onSupportNavigateUp() {
        e0 e0VarJ0 = J0(in.swiggy.android.commonsui.ui.j.navHostFragment);
        return e0VarJ0 == null ? e0VarJ0.d() : NavigationController.navigateUp(e0VarJ0);
    }

    public void setMRootView(View view) {
        this.o.b = view;
    }
}
