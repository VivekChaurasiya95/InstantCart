package in.swiggy.android.compose.screen.host;

import android.R;
import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.common.collect.ImmutableSet;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.tracing.TraceMachine;
import in.swiggy.android.compose.navigation.NavigationInvocationOutcome;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/compose/screen/host/ComposeHostActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Landroidx/navigationevent/d;", "Lin/swiggy/android/deeplink/d;", "Lin/swiggy/android/deeplink/interfaces/f;", "Ldagger/android/d;", "<init>", "()V", "compose-screen-host"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public class ComposeHostActivity extends AppCompatActivity implements in.swiggy.android.deeplink.d, in.swiggy.android.deeplink.interfaces.f, dagger.android.d, TraceFieldInterface {
    public static final /* synthetic */ int F = 0;
    public xh B;
    public dagger.a C;
    public final kotlinx.coroutines.flow.q0 D;
    public final kotlinx.coroutines.flow.e0 E;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Boolean f33886l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f33887m;
    public ImmutableSet n;
    public Set o;
    public ImmutableSet p;
    public c2 q;
    public a2 r;
    public a2 s;
    public in.swiggy.android.compose.navigation.b t;
    public in.swiggy.android.compose.navigation.a u;
    public in.swiggy.android.compose.navigation.i v;
    public in.swiggy.android.compose.navigation.h w;
    public in.swiggy.android.compose.navigation.d x;
    public w2 y;
    public dagger.a z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.navigationevent.c f33883i = new androidx.navigationevent.c(new x0(this, 2));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.navigationevent.a f33884j = new androidx.navigationevent.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.permission.b f33885k = new in.swiggy.android.permission.b(this, kotlin.collections.z.c("android.permission.RECORD_AUDIO"));
    public final String A = androidx.compose.ui.unit.a.g();

    public ComposeHostActivity() {
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
        this.D = q0VarA;
        this.E = kotlinx.coroutines.flow.i.d(q0VarA);
    }

    public final void C0() {
        xh xhVar = this.B;
        if (xhVar == null) {
            return;
        }
        int i2 = n1.f35300a[xhVar.b().ordinal()];
        if (i2 == 1) {
            if (K0(xhVar.a())) {
                this.B = null;
            }
        } else if (i2 != 2) {
            androidx.work.impl.model.p.j();
        } else if (J0().e(xhVar.a()) != NavigationRoutingOutcome.Unhandled) {
            this.B = null;
        }
    }

    public final void D0() {
        Boolean bool = this.f33886l;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            int i2 = zBooleanValue ? tg.activity_stay : tg.activity_slide_in_from_left_previous_activity;
            int i3 = zBooleanValue ? tg.activity_stay : tg.activity_slide_out_from_left_current_activity;
            if (Build.VERSION.SDK_INT >= 34) {
                overrideActivityTransition(1, i2, i3);
            } else {
                overridePendingTransition(i2, i3);
            }
        }
    }

    public final void E0() {
        com.facebook.appevents.cloudbridge.c m2Var;
        getWindow().setSoftInputMode(48);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            getWindow().setNavigationBarDividerColor(0);
        }
        Window window = getWindow();
        androidx.appcompat.app.v vVar = new androidx.appcompat.app.v(getWindow().getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            m2Var = new androidx.core.view.o2(window, vVar);
        } else if (i3 >= 30) {
            m2Var = new androidx.core.view.n2(window, vVar);
        } else {
            m2Var = i3 >= 26 ? new androidx.core.view.m2(window, vVar) : new androidx.core.view.l2(window, vVar);
        }
        m2Var.Z(true);
        m2Var.Y(true);
        if (i2 >= 29) {
            getWindow().setNavigationBarContrastEnforced(false);
        }
        if (i2 >= 34) {
            D0();
        }
    }

    public final in.swiggy.android.compose.navigation.b H0() {
        in.swiggy.android.compose.navigation.b bVar = this.t;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("navigationInvocationContext");
        throw null;
    }

    public final w2 J0() {
        w2 w2Var = this.y;
        if (w2Var != null) {
            return w2Var;
        }
        Intrinsics.l("rootCoordinator");
        throw null;
    }

    public final boolean K0(in.swiggy.android.deeplink.e eVar) {
        eVar.getClass();
        ComposeHostRoute composeHostRoute = null;
        ComposeHostRoute composeHostRoute2 = eVar instanceof ComposeHostRoute ? (ComposeHostRoute) eVar : null;
        if (composeHostRoute2 != null) {
            String strB = H0().b();
            if (strB == null) {
                ImmutableSet immutableSet = this.p;
                if (immutableSet == null) {
                    Intrinsics.l("warmLaunchPolicies");
                    throw null;
                }
                Iterator<E> it = immutableSet.iterator();
                while (it.hasNext()) {
                    ComposeHostRoute composeHostRouteA = ((e3) it.next()).a(composeHostRoute2, J0().a());
                    if (composeHostRouteA != null) {
                        composeHostRoute = composeHostRouteA;
                        break;
                    }
                }
            }
            NavigationRoutingOutcome navigationRoutingOutcomeC = (composeHostRoute == null || J0().d(composeHostRoute) == NavigationRoutingOutcome.Unhandled) ? J0().c(H0().c(), composeHostRoute2, strB) : NavigationRoutingOutcome.CreatedNonResultEntry;
            if (strB != null) {
                int i2 = n1.b[navigationRoutingOutcomeC.ordinal()];
                if (i2 == 1) {
                    H0().d(NavigationInvocationOutcome.InPlaceCompose);
                } else if (i2 == 2) {
                    H0().d(NavigationInvocationOutcome.InPlaceComposeWithoutResult);
                } else if (i2 != 3 && i2 != 4) {
                    androidx.work.impl.model.p.j();
                    return false;
                }
            }
            if (navigationRoutingOutcomeC == NavigationRoutingOutcome.CreatedResultEntry || navigationRoutingOutcomeC == NavigationRoutingOutcome.CreatedNonResultEntry) {
                return true;
            }
        }
        return false;
    }

    public final void N0(int i2) {
        if (this instanceof InstamartPrintComposeHostActivity) {
            return;
        }
        getWindow().setBackgroundDrawable(new ColorDrawable(i2));
        if (Build.VERSION.SDK_INT >= 30) {
            setTranslucent(false);
        } else {
            try {
                kotlin.k kVar = Result.b;
                Method declaredMethod = Activity.class.getDeclaredMethod("convertFromTranslucent", null);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(this, null);
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                new Result.Failure(th);
            }
        }
        com.facebook.appevents.c.b0(getWindow(), false);
        getWindow().getDecorView().requestApplyInsets();
    }

    public final void O0() {
        Class<?> cls;
        if (this instanceof InstamartPrintComposeHostActivity) {
            return;
        }
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        if (Build.VERSION.SDK_INT >= 30) {
            setTranslucent(true);
        } else {
            try {
                kotlin.k kVar = Result.b;
                Method declaredMethod = Activity.class.getDeclaredMethod("getActivityOptions", null);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(this, null);
                Class<?>[] declaredClasses = Activity.class.getDeclaredClasses();
                declaredClasses.getClass();
                int length = declaredClasses.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        cls = null;
                        break;
                    }
                    cls = declaredClasses[i2];
                    if (StringsKt.K(cls.getSimpleName(), "TranslucentConversionListener", false)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                Method declaredMethod2 = Activity.class.getDeclaredMethod("convertToTranslucent", cls, ActivityOptions.class);
                declaredMethod2.setAccessible(true);
                declaredMethod2.invoke(this, null, objInvoke);
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                new Result.Failure(th);
            }
            kotlin.k kVar3 = Result.b;
        }
        com.facebook.appevents.c.b0(getWindow(), false);
    }

    public final void S0() {
        int iWidth;
        int iHeight;
        dagger.a aVar = this.C;
        if (aVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        if (((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar.get())).b.f()) {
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
            dagger.a aVar2 = this.C;
            if (aVar2 == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar2.get())).b.h(iWidth, iHeight);
        }
        Boolean boolValueOf = Boolean.valueOf(ic.a(this));
        kotlinx.coroutines.flow.q0 q0Var = this.D;
        q0Var.getClass();
        q0Var.l(null, boolValueOf);
    }

    public final int T0() {
        TypedValue typedValue = new TypedValue();
        getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        int i2 = typedValue.resourceId;
        if (i2 != 0) {
            return getColor(i2);
        }
        int i3 = typedValue.type;
        if (28 > i3 || i3 >= 32) {
            return -1;
        }
        return typedValue.data;
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 34) {
            if (!this.f33887m) {
                D0();
            } else if (i2 >= 34) {
                overrideActivityTransition(1, tg.activity_slide_in_from_left_previous_activity, tg.activity_slide_out_from_left_current_activity);
            } else {
                overridePendingTransition(tg.activity_slide_in_from_left_previous_activity, tg.activity_slide_out_from_left_current_activity);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.navigationevent.d
    /* JADX INFO: renamed from: getNavigationEventDispatcher, reason: from getter */
    public final androidx.navigationevent.c getF33883i() {
        return this.f33883i;
    }

    @Override // in.swiggy.android.deeplink.interfaces.f
    public final String h0() {
        Intent intent = getIntent();
        intent.getClass();
        ComposeHostRoute composeHostRouteN = kc.n(intent);
        return ((composeHostRouteN instanceof InstamartDiscoveryLandingRoute) || (composeHostRouteN instanceof InstamartPrintUploadRoute) || (composeHostRouteN instanceof InstamartPrintPreviewRoute)) ? "instamart" : "";
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        in.swiggy.android.compose.navigation.a aVar = this.u;
        if (aVar == null) {
            Intrinsics.l("externalActivityResultCoordinator");
            throw null;
        }
        if (aVar.c(intent, i3)) {
            return;
        }
        super.onActivityResult(i2, i3, intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        S0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        S0();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        Bundle bundle2;
        TraceMachine.startTracing("ComposeHostActivity");
        try {
            TraceMachine.enterMethod(null, "ComposeHostActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "ComposeHostActivity#onCreate", null);
        }
        Intent intent = getIntent();
        intent.getClass();
        ComposeHostRoute composeHostRouteN = kc.n(intent);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 != 26) {
            setRequestedOrientation(1);
        }
        if (composeHostRouteN instanceof SearchRoute) {
            this.f33886l = bundle != null ? Boolean.valueOf(bundle.getBoolean("search_pre_search_xp_enabled", ((SearchRoute) composeHostRouteN).getF34588e())) : Boolean.valueOf(((SearchRoute) composeHostRouteN).getF34588e());
        }
        com.facebook.appevents.cloudbridge.c.A(this);
        if (bundle != null && (bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key")) != null) {
            bundle2.remove("android:support:fragments");
            LogInstrumentation.i("ComposeHostActivity", "Dropped support FragmentManager saved fragments from relaunch state");
        }
        super.onCreate(bundle);
        S0();
        if (composeHostRouteN == null || (((z = composeHostRouteN instanceof SearchRoute)) && !nh.b((SearchRoute) composeHostRouteN))) {
            finish();
            TraceMachine.exitMethod();
            return;
        }
        Set set = this.o;
        if (set == null) {
            Intrinsics.l("routeResolvers");
            throw null;
        }
        v4 v4VarH = s0.H(composeHostRouteN, kc.m(set));
        if (v4VarH == null) {
            finish();
            TraceMachine.exitMethod();
            return;
        }
        boolean z2 = (z || (this instanceof InstamartPrintComposeHostActivity)) ? false : true;
        this.f33887m = z2;
        if (z2) {
            if (i2 >= 34) {
                overrideActivityTransition(0, tg.activity_slide_in_from_right_new_activity, tg.activity_slide_in_from_left_previous_activity);
                if (i2 >= 34) {
                    overrideActivityTransition(1, tg.activity_slide_in_from_left_previous_activity, tg.activity_slide_out_from_left_current_activity);
                } else {
                    overridePendingTransition(tg.activity_slide_in_from_left_previous_activity, tg.activity_slide_out_from_left_current_activity);
                }
            } else {
                overridePendingTransition(tg.activity_slide_in_from_right_new_activity, tg.activity_slide_in_from_left_previous_activity);
            }
        }
        int iT0 = !(this instanceof InstamartPrintComposeHostActivity) ? T0() : 0;
        if (z) {
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
        } else {
            getWindow().setBackgroundDrawable(new ColorDrawable(iT0));
        }
        androidx.activity.u.b(this);
        if (z) {
            E0();
            O0();
        }
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        k.a.I(decorView, this);
        this.f33883i.b(this.f33884j);
        getOnBackPressedDispatcher().b(new androidx.activity.compose.internal.b(this, 4), this);
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new ComposeHostActivity$collectHostCommands$1(this, null), 3);
        androidx.activity.compose.m.a(this, new androidx.compose.runtime.internal.f(new m1(this, v4VarH, iT0), true, 1758228714));
        if (z) {
            ViewGroup viewGroup = (ViewGroup) findViewById(R.id.content);
            if (viewGroup.findViewById(vg.search_frame) == null) {
                FragmentContainerView fragmentContainerView = new FragmentContainerView(this);
                fragmentContainerView.setId(vg.search_frame);
                fragmentContainerView.setClickable(false);
                fragmentContainerView.setFocusable(false);
                viewGroup.addView(fragmentContainerView, new ViewGroup.LayoutParams(-1, -1));
            }
            View decorView2 = getWindow().getDecorView();
            decorView2.getClass();
            androidx.core.view.z.a(decorView2, new o1(decorView2, this));
        }
        TraceMachine.exitMethod();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        k.a.I(decorView, null);
        androidx.navigationevent.c cVar = this.f33883i;
        cVar.d();
        boolean z = true;
        cVar.b = true;
        kotlin.collections.r rVar = new kotlin.collections.r();
        rVar.addLast(cVar);
        while (!rVar.isEmpty()) {
            androidx.navigationevent.c cVar2 = (androidx.navigationevent.c) rVar.removeFirst();
            cVar2.b = z;
            androidx.collection.m0 m0Var = cVar2.f11221e;
            androidx.collection.m0 m0Var2 = cVar2.f11222f;
            androidx.collection.m0 m0Var3 = cVar2.f11220d;
            Object[] objArr = m0Var3.b;
            long[] jArr = m0Var3.f2166c;
            int i2 = m0Var3.f2168e;
            while (i2 != Integer.MAX_VALUE) {
                int i3 = (int) (2147483647L & (jArr[i2] >> 31));
                rVar.addLast((androidx.navigationevent.c) objArr[i2]);
                i2 = i3;
            }
            androidx.collection.m0 m0VarJ = in.swiggy.android.widget.list.expandable.cta.di.a.j(m0Var2);
            Object[] objArr2 = m0VarJ.b;
            long[] jArr2 = m0VarJ.f2166c;
            int i4 = m0VarJ.f2168e;
            while (i4 != Integer.MAX_VALUE) {
                kotlin.collections.r rVar2 = rVar;
                int i5 = (int) ((jArr2[i4] >> 31) & 2147483647L);
                androidx.navigationevent.h hVar = (androidx.navigationevent.h) objArr2[i4];
                androidx.navigationevent.j jVar = cVar.f11219c;
                jVar.getClass();
                hVar.getClass();
                jVar.f11269k.h(hVar);
                jVar.f11268j.h(hVar);
                jVar.f11267i.h(hVar);
                hVar.f11259a = null;
                hVar.c();
                i4 = i5;
                rVar = rVar2;
            }
            kotlin.collections.r rVar3 = rVar;
            m0Var2.b();
            androidx.collection.m0 m0VarJ2 = in.swiggy.android.widget.list.expandable.cta.di.a.j(m0Var);
            Object[] objArr3 = m0VarJ2.b;
            long[] jArr3 = m0VarJ2.f2166c;
            int i6 = m0VarJ2.f2168e;
            while (i6 != Integer.MAX_VALUE) {
                int i7 = (int) ((jArr3[i6] >> 31) & 2147483647L);
                ((androidx.navigationevent.e) objArr3[i6]).f();
                i6 = i7;
            }
            m0Var.b();
            m0Var3.b();
            rVar = rVar3;
            z = true;
        }
        s0.x(this.A);
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        ComposeHostRoute composeHostRouteN = kc.n(intent);
        SearchRoute searchRoute = composeHostRouteN instanceof SearchRoute ? (SearchRoute) composeHostRouteN : null;
        if (searchRoute != null && nh.b(searchRoute)) {
            setIntent(intent);
            boolean z = this.f33886l == null;
            if (z) {
                this.f33886l = Boolean.valueOf(searchRoute.getF34588e());
            }
            E0();
            if (z) {
                getWindow().setBackgroundDrawableResource(ug.search_compose_presearch_starting_overlay);
                View decorView = getWindow().getDecorView();
                decorView.getClass();
                androidx.core.view.z.a(decorView, new o1(decorView, this));
            }
            a2 a2Var = this.s;
            if (a2Var != null) {
                a2Var.a(new t1(searchRoute));
            } else {
                Intrinsics.l("commandSink");
                throw null;
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        xh xhVarA = d3.a();
        if (xhVarA != null) {
            this.B = xhVarA;
        }
        C0();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        Boolean bool = this.f33886l;
        if (bool != null) {
            bundle.putBoolean("search_pre_search_xp_enabled", bool.booleanValue());
        }
        if (isChangingConfigurations()) {
            List<Fragment> fragments = getSupportFragmentManager().getFragments();
            fragments.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : fragments) {
                if (obj instanceof DialogFragment) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                LifecycleOwner lifecycleOwner = (DialogFragment) obj2;
                in.swiggy.android.mvvm.injection.a aVar = lifecycleOwner instanceof in.swiggy.android.mvvm.injection.a ? (in.swiggy.android.mvvm.injection.a) lifecycleOwner : null;
                if ((aVar != null ? aVar.getN() : null) != null) {
                    arrayList2.add(obj2);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((DialogFragment) it.next()).dismissAllowingStateLoss();
            }
            if (!arrayList2.isEmpty()) {
                getSupportFragmentManager().executePendingTransactions();
            }
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped(isChangingConfigurations());
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent, Bundle bundle) {
        intent.getClass();
        if (H0().b() != null) {
            H0().d(NavigationInvocationOutcome.ExternalActivityWithoutResult);
        }
        super.startActivity(intent, bundle);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void startActivityForResult(Intent intent, int i2, Bundle bundle) {
        intent.getClass();
        if (i2 == -1 || H0().b() == null) {
            super.startActivityForResult(intent, i2, bundle);
            return;
        }
        in.swiggy.android.compose.navigation.a aVar = this.u;
        if (aVar == null) {
            Intrinsics.l("externalActivityResultCoordinator");
            throw null;
        }
        aVar.b();
        try {
            super.startActivityForResult(intent, i2, bundle);
        } catch (Throwable th) {
            in.swiggy.android.compose.navigation.a aVar2 = this.u;
            if (aVar2 != null) {
                aVar2.a();
                throw th;
            }
            Intrinsics.l("externalActivityResultCoordinator");
            throw null;
        }
    }

    @Override // dagger.android.d
    public final dagger.android.b t() {
        dagger.a aVar = this.z;
        if (aVar == null) {
            Intrinsics.l("fragmentInjector");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        return (dagger.android.b) obj;
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        intent.getClass();
        startActivity(intent, null);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void startActivityForResult(Intent intent, int i2) {
        intent.getClass();
        startActivityForResult(intent, i2, null);
    }
}
