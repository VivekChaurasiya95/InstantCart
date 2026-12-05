package in.swiggy.android.base.activities;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import androidx.work.impl.model.j;
import com.newrelic.agent.android.NewRelic;
import com.newrelic.agent.android.util.Constants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.analytics.newrelic.m;
import in.swiggy.android.base.g;
import in.swiggy.android.commonapp.n;
import in.swiggy.android.commoninterfaces.b;
import in.swiggy.android.commons.breadcrumb.model.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.room.f;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.utils.Transition;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.mvvm.base.MvvmActivity;
import in.swiggy.android.view.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class MvvmSwiggyBaseActivity extends MvvmActivity implements in.swiggy.android.base.services.uicomponent.a, b, in.swiggy.android.commonsui.interfaces.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f30495m;
    public dagger.a n;
    public dagger.a o;
    public SharedPreferences p;
    public in.swiggy.android.commons.utils.a q;
    public f r;
    public in.swiggy.android.commons.breadcrumb.a s;
    public IFeatureFlags t;
    public dagger.a u;
    public dagger.b v;
    public j w;
    public g x;
    public Application y;
    public l z;

    @Override // in.swiggy.android.mvvm.services.m
    public final void C(Intent intent, int i2) {
        startActivityForResult(intent, i2, null);
    }

    public in.swiggy.android.commonsui.rv.c D() {
        return null;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public LayoutInflater E0() {
        ((SwiggyApplication) ((d) this.q).b).getClass();
        return getLayoutInflater().cloneInContext(new ContextThemeWrapper(this, n.NavDrawerAppTheme));
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void G0(int i2, String str) {
        this.z = in.swiggy.android.notificationkit.processors.b.I(this.z, this.f57526l.f10142e, str, i2);
    }

    public final void H0(Intent intent, Bundle bundle) {
        if (intent != null) {
            if (this.r == null) {
                this.r = f.b(this);
            }
            this.r.c(intent.getExtras());
        }
        if (bundle != null) {
            if (this.r == null) {
                this.r = f.b(this);
            }
            this.r.c(bundle);
        }
    }

    public Transition J0() {
        return Transition.RIGHT_IN_RIGHT_OUT;
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void c(String str) {
        in.swiggy.android.orderdetails.utils.b.a0(getApplicationContext(), str, 1);
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void f(int i2) {
        if (i2 == 101) {
            View decorView = getWindow().getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1280);
            g1(getColor(in.swiggy.android.commonsui.ui.f.transparent));
        } else {
            View decorView2 = getWindow().getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-1281));
            g1(getWindow().getStatusBarColor());
        }
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void g0(int i2) {
        View decorView = getWindow().getDecorView();
        if (i2 == 103) {
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
        } else {
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
        }
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final void g1(int i2) {
        Window window = getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(i2);
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final Activity getActivity() {
        return this;
    }

    @Override // android.app.Activity
    public final Intent getIntent() {
        Intent intent = super.getIntent();
        if (intent != null && intent.getExtras() != null) {
            if (this.r == null) {
                this.r = f.b(this);
            }
            this.r.a(intent.getExtras());
        }
        return intent;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        g gVar = this.x;
        if (gVar != null) {
            gVar.K3(i2, i3, intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        int iWidth;
        int iHeight;
        super.onAttachedToWindow();
        if (((in.swiggy.android.commons.utils.contextservice.b) ((c) this.u.get())).b.f()) {
            if (Build.VERSION.SDK_INT < 30) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                iWidth = displayMetrics.widthPixels;
                iHeight = displayMetrics.heightPixels;
            } else {
                Rect bounds = getWindowManager().getCurrentWindowMetrics().getBounds();
                iWidth = bounds.width();
                iHeight = bounds.height();
            }
            ((in.swiggy.android.commons.utils.contextservice.b) ((c) this.u.get())).b.h(iWidth, iHeight);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.mvvm.base.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Application application = (Application) getApplicationContext();
        this.y = application;
        if (application instanceof in.swiggy.android.interfaces.a) {
            SwiggyApplication swiggyApplication = (SwiggyApplication) ((in.swiggy.android.interfaces.a) application);
            swiggyApplication.getClass();
            w1 w1Var = (w1) swiggyApplication.u();
            this.f27359i = (dagger.android.c) w1Var.o5.get();
            this.f30495m = (c) w1Var.t.get();
            this.n = dagger.internal.b.a(w1Var.N);
            this.o = dagger.internal.b.a(w1Var.o);
            dagger.internal.b.a(w1Var.Q);
            this.p = (SharedPreferences) w1Var.f40459d.get();
            this.q = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
            this.r = w1Var.M0();
            this.s = (in.swiggy.android.commons.breadcrumb.a) w1Var.E2.get();
            this.t = (IFeatureFlags) w1Var.f40463h.get();
            this.u = dagger.internal.b.a(w1Var.t);
            this.v = (dagger.b) w1Var.x7.f27364a;
        }
        super.onCreate(bundle);
        String str = "unknown";
        String simpleName = getClass().getSimpleName();
        try {
            int i2 = getPackageManager().getActivityInfo(getComponentName(), 0).launchMode;
            if (i2 == 0) {
                str = Constants.SessionReplay.PAYLOAD_TYPE_STANDARD;
            } else if (i2 == 1) {
                str = "singleTop";
            } else if (i2 == 2) {
                str = "singleTask";
            } else if (i2 == 3) {
                str = "singleInstance";
            }
        } catch (Exception unused) {
        }
        in.swiggy.android.commons.breadcrumb.a aVar = this.s;
        aVar.getClass();
        aVar.b(new e(simpleName, str));
        String strL = l();
        if (m.a() && (strL != null || m.f30107a)) {
            NewRelic.setInteractionName(strL);
        }
        g gVar = (g) C0();
        this.x = gVar;
        this.v.injectMembers(gVar);
        this.x.m4(getIntent().getExtras());
        this.f57526l.J(this);
        this.f57526l.f10142e.setFilterTouchesWhenObscured(true);
        this.f57526l.j();
        g1(getColor(in.swiggy.android.commonsui.ui.f.white100));
        f(102);
        g0(PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
        int i3 = a.f30496a[J0().ordinal()];
        if (i3 == 1) {
            overridePendingTransition(in.swiggy.android.commonsui.ui.b.activity_slide_in_from_right_new_activity, in.swiggy.android.commonsui.ui.b.activity_slide_out_from_left_previous_activity);
        } else if (i3 == 2) {
            overridePendingTransition(in.swiggy.android.commonsui.ui.b.activity_slide_up, in.swiggy.android.commonsui.ui.b.activity_stay);
        } else if (i3 == 3) {
            overridePendingTransition(in.swiggy.android.base.c.slide_up_overshoot, in.swiggy.android.commonsui.ui.b.activity_stay);
        } else if (i3 == 4) {
            int i4 = in.swiggy.android.commonsui.ui.b.activity_stay;
            overridePendingTransition(i4, i4);
        } else if (i3 == 5) {
            int i5 = in.swiggy.android.commonsui.ui.b.activity_stay;
            overridePendingTransition(i5, i5);
        }
        in.swiggy.android.commons.breadcrumb.a aVar2 = this.s;
        String simpleName2 = getClass().getSimpleName();
        aVar2.getClass();
        aVar2.b(new in.swiggy.android.commons.breadcrumb.model.n(simpleName2, "onCreate"));
        if ((getIntent().getFlags() & 1048576) == 1048576) {
            finish();
        }
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.s.c(getClass().getSimpleName(), "onDestroy");
        g gVar = this.x;
        if (gVar != null) {
            gVar.onDestroy();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.s.c(getClass().getSimpleName(), "onPause");
        if (isFinishing()) {
            int i2 = a.f30496a[J0().ordinal()];
            if (i2 == 1) {
                overridePendingTransition(in.swiggy.android.payment.d.activity_slide_in_from_left_previous_activity, in.swiggy.android.payment.d.activity_slide_out_from_left_current_activity);
            } else if (i2 == 2 || i2 == 3) {
                overridePendingTransition(in.swiggy.android.commonsui.ui.b.activity_stay, in.swiggy.android.commonsui.ui.b.activity_slide_down);
            } else if (i2 == 4) {
                int i3 = in.swiggy.android.commonsui.ui.b.activity_stay;
                overridePendingTransition(i3, i3);
            } else if (i2 == 5) {
                overridePendingTransition(in.swiggy.android.commonsui.ui.b.activity_stay, in.swiggy.android.commonsui.ui.b.activity_slide_down);
            }
        }
        g gVar = this.x;
        if (gVar != null) {
            gVar.O3();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.s.c(getClass().getSimpleName(), "onResume");
        g gVar = this.x;
        if (gVar != null) {
            gVar.P3();
        }
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        g gVar = this.x;
        if (gVar != null) {
            gVar.Q3();
        }
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context, in.swiggy.android.mvvm.services.m
    public final void startActivity(Intent intent) {
        H0(intent, null);
        super.startActivity(intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void startActivityForResult(Intent intent, int i2, Bundle bundle) {
        try {
            H0(intent, bundle);
            super.startActivityForResult(intent, i2, bundle);
        } catch (Exception unused) {
            w.h("MvvmSwiggyBaseActivity", "Unable to resolve activity..");
        }
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent, Bundle bundle) {
        H0(intent, bundle);
        super.startActivity(intent, bundle);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void startActivityForResult(Intent intent, int i2) {
        startActivityForResult(intent, i2, null);
    }
}
