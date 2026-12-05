package in.swiggy.android.instamart.discovery.landing.compose.screen;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.layout.n2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.v2;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.j9;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final javax.inject.a f53667a;
    public final in.swiggy.android.couponlessoffers.usecases.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.factory.a f53668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.accounts.fragmentservices.impl.e f53669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.searchresults.f f53670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.feature.header.location.a f53671f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f53672g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFeatureFlags f53673h;

    public e1(in.swiggy.android.dagger.o0 o0Var, in.swiggy.android.couponlessoffers.usecases.a aVar, in.swiggy.android.widget.compose.factory.a aVar2, in.swiggy.android.accounts.fragmentservices.impl.e eVar, in.swiggy.android.searchresults.f fVar, in.swiggy.android.feature.header.location.a aVar3, in.swiggy.android.analytics.interfaces.a aVar4, IFeatureFlags iFeatureFlags) {
        o0Var.getClass();
        aVar.getClass();
        fVar.getClass();
        aVar3.getClass();
        aVar4.getClass();
        iFeatureFlags.getClass();
        this.f53667a = o0Var;
        this.b = aVar;
        this.f53668c = aVar2;
        this.f53669d = eVar;
        this.f53670e = fVar;
        this.f53671f = aVar3;
        this.f53672g = aVar4;
        this.f53673h = iFeatureFlags;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0164  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7, types: [int] */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(androidx.compose.runtime.m mVar, int i2) {
        Object instamartDiscoveryLandingNavEntry$Content$5$1;
        kotlin.coroutines.d dVar;
        ?? r15;
        LifecycleOwner lifecycleOwner;
        Object instamartDiscoveryLandingNavEntry$Content$7$1;
        in.swiggy.android.widget.compose.kit.b2 b2Var;
        int i3;
        Object instamartDiscoveryLandingNavEntry$Content$13$1;
        LifecycleOwner lifecycleOwner2;
        e1 e1Var = this;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1871975463);
        char c2 = 2;
        int i4 = i2 | (i0Var.i(e1Var) ? 4 : 2);
        int i5 = 1;
        boolean z = false;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(i0Var, LocalViewModelStoreOwner.$stable);
            if (current == null) {
                defpackage.e.f("InstamartDiscoveryLandingNavEntry requires a ViewModelStoreOwner");
                return;
            }
            javax.inject.a aVar = e1Var.f53667a;
            boolean zG = i0Var.g(aVar);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = in.swiggy.android.mvvm.utils.j.a(aVar);
                i0Var.t0(objU);
            }
            g2 g2Var = (g2) new ViewModelProvider(current, (ViewModelProvider.Factory) objU).get(g2.class);
            in.swiggy.android.widget.compose.kit.b2 b2Var2 = g2Var.p;
            LifecycleOwner lifecycleOwner3 = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            Object objK = i0Var.k(AndroidCompositionLocals_androidKt.b);
            AppCompatActivity appCompatActivity = objK instanceof AppCompatActivity ? (AppCompatActivity) objK : null;
            FragmentManager supportFragmentManager = appCompatActivity != null ? appCompatActivity.getSupportFragmentManager() : null;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU2;
            boolean zG2 = i0Var.g(appCompatActivity);
            Object objU3 = i0Var.U();
            if (zG2 || objU3 == w0Var) {
                objU3 = appCompatActivity != null ? new z(appCompatActivity, new a1(0, h1Var)) : null;
                i0Var.t0(objU3);
            }
            z zVar = (z) objU3;
            boolean zBooleanValue = ((Boolean) h1Var.getValue()).booleanValue();
            Object objU4 = i0Var.U();
            int i6 = 3;
            if (objU4 == w0Var) {
                objU4 = new in.swiggy.android.instamart.config.s(i6);
                i0Var.t0(objU4);
            }
            coil3.svg.internal.a.a(zBooleanValue, (Function0) objU4, i0Var, 48, 0);
            Object objU5 = i0Var.U();
            if (objU5 == w0Var) {
                objU5 = new AtomicBoolean(false);
                i0Var.t0(objU5);
            }
            AtomicBoolean atomicBoolean = (AtomicBoolean) objU5;
            if (appCompatActivity == null || zVar == null) {
                i0Var.j0(2125490217);
            } else {
                AppCompatActivity appCompatActivity2 = zVar.f53923a;
                if (atomicBoolean.compareAndSet(false, true)) {
                    i0Var.j0(2130740749);
                    if (kotlin.text.x.q(appCompatActivity2.getIntent().getStringExtra("is_botd_flow"), "true", true) && in.swiggy.android.swiggylynx.utils.e.b()) {
                        appCompatActivity2.getWindow().setBackgroundDrawable(null);
                        if (!kotlin.text.x.q(appCompatActivity2.getIntent().getStringExtra("is_fall_back_image"), "true", true)) {
                            com.facebook.appevents.c.b0(appCompatActivity2.getWindow(), false);
                            appCompatActivity2.getWindow().setStatusBarColor(0);
                        }
                        appCompatActivity2.postponeEnterTransition();
                        zVar.f53928g = true;
                    }
                    View decorView = appCompatActivity.getWindow().getDecorView();
                    boolean zI = i0Var.i(zVar);
                    Object objU6 = i0Var.U();
                    if (zI || objU6 == w0Var) {
                        objU6 = new y(zVar, i5);
                        i0Var.t0(objU6);
                    }
                    decorView.post((Runnable) objU6);
                    z = false;
                } else {
                    i0Var.j0(2125490217);
                }
            }
            i0Var.s(z);
            boolean zI2 = i0Var.i(zVar);
            Object objU7 = i0Var.U();
            if (zI2 || objU7 == w0Var) {
                objU7 = new j0(zVar, 3);
                i0Var.t0(objU7);
            }
            androidx.compose.runtime.j.e(zVar, (Function1) objU7, i0Var);
            AppCompatActivity appCompatActivity3 = appCompatActivity;
            x1 x1Var = (x1) FlowExtKt.collectAsStateWithLifecycle(g2Var.V, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7).getValue();
            boolean zI3 = i0Var.i(x1Var) | i0Var.i(zVar);
            Object objU8 = i0Var.U();
            if (zI3 || objU8 == w0Var) {
                objU8 = new InstamartDiscoveryLandingNavEntry$Content$4$1(x1Var, zVar, null);
                i0Var.t0(objU8);
            }
            androidx.compose.runtime.j.i(zVar, x1Var, (Function2) objU8, i0Var);
            j9 j9Var = (j9) i0Var.k(in.swiggy.android.compose.screen.host.h2.f34992a);
            Object[] objArr = {g2Var, lifecycleOwner3, supportFragmentManager, j9Var};
            boolean zI4 = i0Var.i(supportFragmentManager) | i0Var.i(e1Var) | i0Var.i(g2Var) | i0Var.i(j9Var) | i0Var.i(lifecycleOwner3);
            Object objU9 = i0Var.U();
            if (zI4 || objU9 == w0Var) {
                dVar = null;
                r15 = z;
                instamartDiscoveryLandingNavEntry$Content$5$1 = new InstamartDiscoveryLandingNavEntry$Content$5$1(supportFragmentManager, e1Var, g2Var, j9Var, lifecycleOwner3, null);
                lifecycleOwner = lifecycleOwner3;
                i0Var.t0(instamartDiscoveryLandingNavEntry$Content$5$1);
            } else {
                dVar = null;
                r15 = z;
                lifecycleOwner = lifecycleOwner3;
                instamartDiscoveryLandingNavEntry$Content$5$1 = objU9;
            }
            androidx.compose.runtime.j.j(objArr, (Function2) instamartDiscoveryLandingNavEntry$Content$5$1, i0Var);
            boolean zI5 = i0Var.i(g2Var) | i0Var.i(zVar) | i0Var.i(lifecycleOwner);
            Object objU10 = i0Var.U();
            if (zI5 || objU10 == w0Var) {
                objU10 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(11, lifecycleOwner, g2Var, zVar);
                i0Var.t0(objU10);
            }
            androidx.compose.runtime.j.c(lifecycleOwner, g2Var, zVar, (Function1) objU10, i0Var);
            androidx.activity.result.contract.k kVar = new androidx.activity.result.contract.k(c2);
            boolean zI6 = i0Var.i(g2Var);
            Object objU11 = i0Var.U();
            if (zI6 || objU11 == w0Var) {
                objU11 = new c2(g2Var, i5);
                i0Var.t0(objU11);
            }
            androidx.activity.compose.r rVarA = com.google.common.util.concurrent.c.A(kVar, (Function1) objU11, i0Var, r15);
            in.swiggy.android.compose.navigation.e eVar = (in.swiggy.android.compose.navigation.e) i0Var.k(in.swiggy.android.compose.navigation.f.f33843a);
            Object[] objArr2 = {r17, view, eVar, appCompatActivity3};
            boolean zI7 = i0Var.i(r17) | i0Var.i(g2Var) | i0Var.i(view) | i0Var.i(appCompatActivity3) | i0Var.i(e1Var) | i0Var.i(eVar);
            Object objU12 = i0Var.U();
            if (zI7 || objU12 == w0Var) {
                b2Var = r17;
                i3 = 4;
                instamartDiscoveryLandingNavEntry$Content$7$1 = new InstamartDiscoveryLandingNavEntry$Content$7$1(b2Var, g2Var, view, appCompatActivity3, e1Var, eVar, null);
                g2Var = g2Var;
                e1Var = e1Var;
                i0Var.t0(instamartDiscoveryLandingNavEntry$Content$7$1);
            } else {
                b2Var = b2Var2;
                instamartDiscoveryLandingNavEntry$Content$7$1 = objU12;
                i3 = 4;
            }
            androidx.compose.runtime.j.j(objArr2, (Function2) instamartDiscoveryLandingNavEntry$Content$7$1, i0Var);
            boolean zI8 = i0Var.i(lifecycleOwner) | i0Var.i(g2Var);
            Object objU13 = i0Var.U();
            if (zI8 || objU13 == w0Var) {
                objU13 = new InstamartDiscoveryLandingNavEntry$Content$8$1(lifecycleOwner, g2Var, dVar);
                i0Var.t0(objU13);
            }
            androidx.compose.runtime.j.i(g2Var, lifecycleOwner, (Function2) objU13, i0Var);
            v2 v2Var = (v2) i0Var.k(androidx.compose.ui.platform.i1.u);
            boolean zG3 = i0Var.g(v2Var) | i0Var.i(b2Var);
            Object objU14 = i0Var.U();
            if (zG3 || objU14 == w0Var) {
                objU14 = new InstamartDiscoveryLandingNavEntry$Content$9$1(v2Var, b2Var, dVar);
                i0Var.t0(objU14);
            }
            androidx.compose.runtime.j.i(v2Var, b2Var, (Function2) objU14, i0Var);
            boolean zI9 = i0Var.i(e1Var);
            Object objU15 = i0Var.U();
            if (zI9 || objU15 == w0Var) {
                objU15 = new j0(e1Var, i3);
                i0Var.t0(objU15);
            }
            androidx.compose.runtime.j.e(e1Var.f53669d, (Function1) objU15, i0Var);
            boolean zI10 = i0Var.i(e1Var) | i0Var.i(rVarA);
            Object objU16 = i0Var.U();
            if (zI10 || objU16 == w0Var) {
                objU16 = new y0(r15, e1Var, rVarA);
                i0Var.t0(objU16);
            }
            androidx.compose.runtime.j.d(e1Var.f53671f, rVarA, (Function1) objU16, i0Var);
            boolean zG4 = i0Var.g(g2Var);
            Object objU17 = i0Var.U();
            if (zG4 || objU17 == w0Var) {
                objU17 = new AtomicBoolean(true);
                i0Var.t0(objU17);
            }
            AtomicBoolean atomicBoolean2 = (AtomicBoolean) objU17;
            boolean zI11 = i0Var.i(atomicBoolean2);
            Object objU18 = i0Var.U();
            if (zI11 || objU18 == w0Var) {
                objU18 = new j0(atomicBoolean2, 2);
                i0Var.t0(objU18);
            }
            androidx.compose.runtime.j.e(g2Var, (Function1) objU18, i0Var);
            boolean zI12 = i0Var.i(lifecycleOwner) | i0Var.i(e1Var) | i0Var.i(g2Var) | i0Var.i(atomicBoolean2);
            Object objU19 = i0Var.U();
            if (zI12 || objU19 == w0Var) {
                lifecycleOwner2 = lifecycleOwner;
                instamartDiscoveryLandingNavEntry$Content$13$1 = new InstamartDiscoveryLandingNavEntry$Content$13$1(lifecycleOwner2, e1Var, g2Var, atomicBoolean2, null);
                i0Var.t0(instamartDiscoveryLandingNavEntry$Content$13$1);
            } else {
                instamartDiscoveryLandingNavEntry$Content$13$1 = objU19;
                lifecycleOwner2 = lifecycleOwner;
            }
            androidx.compose.runtime.j.i(g2Var, lifecycleOwner2, (Function2) instamartDiscoveryLandingNavEntry$Content$13$1, i0Var);
            t1.g(g2Var, e1Var.f53668c, null, androidx.compose.runtime.internal.g.d(-241636413, new x0(e1Var, g2Var), i0Var), i0Var, 3136);
        } else {
            e1Var = e1Var;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new o0(e1Var, i2, 2);
        }
    }

    public final void b(g2 g2Var, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(4695313);
        int i3 = (i0Var.i(g2Var) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            in.swiggy.android.compose.instamart.error.j jVar = (in.swiggy.android.compose.instamart.error.j) FlowExtKt.collectAsStateWithLifecycle(g2Var.T3().f33145d, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7).getValue();
            int iIntValue = ((Number) FlowExtKt.collectAsStateWithLifecycle(g2Var.Y, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7).getValue()).intValue();
            in.swiggy.android.dls.imageloading.a aVar = (in.swiggy.android.dls.imageloading.a) ((in.swiggy.android.viewmodelfactoryutils.error.j) g2Var.g1.getF87262a()).r.getF87262a();
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            int iIntValue2 = ((Number) g2Var.W.getF87262a()).intValue();
            boolean zI = i0Var.i(g2Var);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                InstamartDiscoveryLandingNavEntry$ErrorContent$1$1 instamartDiscoveryLandingNavEntry$ErrorContent$1$1 = new InstamartDiscoveryLandingNavEntry$ErrorContent$1$1(1, g2Var, g2.class, "onErrorAction", "onErrorAction(Lin/swiggy/android/compose/instamart/error/InstamartErrorAction;)V", 0);
                i0Var.t0(instamartDiscoveryLandingNavEntry$ErrorContent$1$1);
                objU = instamartDiscoveryLandingNavEntry$ErrorContent$1$1;
            }
            in.swiggy.android.compose.instamart.error.i.b(jVar, aVar, k0Var, iIntValue2, iIntValue, (Function1) ((kotlin.reflect.f) objU), false, i0Var, 384, 64);
            i0Var = i0Var;
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new x0(this, g2Var, i2);
        }
    }
}
