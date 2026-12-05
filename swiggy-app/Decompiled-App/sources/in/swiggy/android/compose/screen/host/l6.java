package in.swiggy.android.compose.screen.host;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.material.SnackbarResult;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.dls.theme.ThemeColorMode;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes5.dex */
public final class l6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LandingCollectionRoute f35191a;
    public final in.swiggy.android.widget.compose.factory.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.x f35192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final javax.inject.a f35193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f35194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SharedPreferences f35195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.impl.a f35196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f35197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.feature.payment.services.interfaces.a f35198i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a2 f35199j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.widget.grid.compose.factory.a f35200k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.navigation.a f35201l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.dagger.i7 f35202m;
    public final in.swiggy.android.dagger.c7 n;
    public final in.swiggy.android.dagger.p6 o;
    public final in.swiggy.android.dagger.n7 p;
    public final in.swiggy.android.dagger.z6 q;
    public final in.swiggy.android.widget.dish.compose.kit.t r;
    public final in.swiggy.android.dagger.b7 s;
    public final in.swiggy.android.foodcart.partialcart.d t;
    public final x7 u;
    public od v;

    public l6(LandingCollectionRoute landingCollectionRoute, in.swiggy.android.widget.compose.factory.a aVar, in.swiggy.android.listingkit.interfaces.x xVar, in.swiggy.android.dagger.o0 o0Var, in.swiggy.android.listingkit.interfaces.k kVar, SharedPreferences sharedPreferences, in.swiggy.android.analytics.impl.a aVar2, in.swiggy.android.repositories.interfaces.a aVar3, in.swiggy.android.feature.payment.services.interfaces.a aVar4, a2 a2Var, in.swiggy.android.widget.grid.compose.factory.a aVar5, in.swiggy.android.navigation.a aVar6, in.swiggy.android.dagger.i7 i7Var, in.swiggy.android.dagger.c7 c7Var, in.swiggy.android.dagger.p6 p6Var, in.swiggy.android.dagger.n7 n7Var, in.swiggy.android.dagger.z6 z6Var, in.swiggy.android.widget.dish.compose.kit.t tVar, in.swiggy.android.dagger.b7 b7Var, in.swiggy.android.foodcart.partialcart.d dVar, x7 x7Var) {
        landingCollectionRoute.getClass();
        xVar.getClass();
        o0Var.getClass();
        kVar.getClass();
        sharedPreferences.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        a2Var.getClass();
        aVar5.getClass();
        aVar6.getClass();
        i7Var.getClass();
        c7Var.getClass();
        p6Var.getClass();
        n7Var.getClass();
        z6Var.getClass();
        tVar.getClass();
        b7Var.getClass();
        dVar.getClass();
        x7Var.getClass();
        this.f35191a = landingCollectionRoute;
        this.b = aVar;
        this.f35192c = xVar;
        this.f35193d = o0Var;
        this.f35194e = kVar;
        this.f35195f = sharedPreferences;
        this.f35196g = aVar2;
        this.f35197h = aVar3;
        this.f35198i = aVar4;
        this.f35199j = a2Var;
        this.f35200k = aVar5;
        this.f35201l = aVar6;
        this.f35202m = i7Var;
        this.n = c7Var;
        this.o = p6Var;
        this.p = n7Var;
        this.q = z6Var;
        this.r = tVar;
        this.s = b7Var;
        this.t = dVar;
        this.u = x7Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(l6 l6Var, in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar, AppCompatActivity appCompatActivity, kotlin.coroutines.d dVar) {
        LandingCollectionNavEntry$launchDynamicPopup$1 landingCollectionNavEntry$launchDynamicPopup$1;
        if (dVar instanceof LandingCollectionNavEntry$launchDynamicPopup$1) {
            landingCollectionNavEntry$launchDynamicPopup$1 = (LandingCollectionNavEntry$launchDynamicPopup$1) dVar;
            int i2 = landingCollectionNavEntry$launchDynamicPopup$1.f34033e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                landingCollectionNavEntry$launchDynamicPopup$1.f34033e = i2 - Integer.MIN_VALUE;
            } else {
                landingCollectionNavEntry$launchDynamicPopup$1 = new LandingCollectionNavEntry$launchDynamicPopup$1(l6Var, dVar);
            }
        } else {
            landingCollectionNavEntry$launchDynamicPopup$1 = new LandingCollectionNavEntry$launchDynamicPopup$1(l6Var, dVar);
        }
        Object obj = landingCollectionNavEntry$launchDynamicPopup$1.f34031c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = landingCollectionNavEntry$launchDynamicPopup$1.f34033e;
        if (i3 == 0) {
            kotlin.l.b(obj);
            landingCollectionNavEntry$launchDynamicPopup$1.f34030a = fVar;
            landingCollectionNavEntry$launchDynamicPopup$1.b = appCompatActivity;
            landingCollectionNavEntry$launchDynamicPopup$1.f34033e = 1;
            if (kotlinx.coroutines.n.l(500L, landingCollectionNavEntry$launchDynamicPopup$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            appCompatActivity = landingCollectionNavEntry$launchDynamicPopup$1.b;
            fVar = landingCollectionNavEntry$launchDynamicPopup$1.f34030a;
            kotlin.l.b(obj);
        }
        if (appCompatActivity == null || !in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity)) {
            return Unit.f87273a;
        }
        l6Var.f35201l.a(appCompatActivity, fVar);
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(l6 l6Var, androidx.compose.material.q3 q3Var, in.swiggy.android.widget.compose.kit.t1 t1Var, ContinuationImpl continuationImpl) {
        LandingCollectionNavEntry$showSnackbar$1 landingCollectionNavEntry$showSnackbar$1;
        if (continuationImpl instanceof LandingCollectionNavEntry$showSnackbar$1) {
            landingCollectionNavEntry$showSnackbar$1 = (LandingCollectionNavEntry$showSnackbar$1) continuationImpl;
            int i2 = landingCollectionNavEntry$showSnackbar$1.f34036d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                landingCollectionNavEntry$showSnackbar$1.f34036d = i2 - Integer.MIN_VALUE;
            } else {
                landingCollectionNavEntry$showSnackbar$1 = new LandingCollectionNavEntry$showSnackbar$1(l6Var, continuationImpl);
            }
        } else {
            landingCollectionNavEntry$showSnackbar$1 = new LandingCollectionNavEntry$showSnackbar$1(l6Var, continuationImpl);
        }
        Object objH = landingCollectionNavEntry$showSnackbar$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = landingCollectionNavEntry$showSnackbar$1.f34036d;
        if (i3 == 0) {
            kotlin.l.b(objH);
            long j2 = t1Var.b;
            LandingCollectionNavEntry$showSnackbar$result$1 landingCollectionNavEntry$showSnackbar$result$1 = new LandingCollectionNavEntry$showSnackbar$result$1(q3Var, t1Var, null);
            landingCollectionNavEntry$showSnackbar$1.f34034a = t1Var;
            landingCollectionNavEntry$showSnackbar$1.f34036d = 1;
            objH = kotlinx.coroutines.f0.h(j2, landingCollectionNavEntry$showSnackbar$result$1, landingCollectionNavEntry$showSnackbar$1);
            if (objH == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            t1Var = landingCollectionNavEntry$showSnackbar$1.f34034a;
            kotlin.l.b(objH);
        }
        if (((SnackbarResult) objH) == SnackbarResult.ActionPerformed) {
            Function0 function0 = t1Var.f69969d;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            Function0 function1 = t1Var.f69970e;
            if (function1 != null) {
                function1.invoke();
            }
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v69 */
    /* JADX WARN: Type inference failed for: r5v70, types: [int] */
    /* JADX WARN: Type inference failed for: r5v83 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(androidx.compose.runtime.m mVar, int i2) {
        Object b6Var;
        Context context;
        in.swiggy.android.compose.mrocart.x xVar;
        j1 j1Var;
        LifecycleOwner lifecycleOwner;
        Object landingCollectionNavEntry$Content$10$1;
        androidx.compose.material.q3 q3Var;
        int i3;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.h1 h1Var;
        j1 j1Var2;
        in.swiggy.android.floatingcta.g gVar;
        float f2;
        j1 j1Var3;
        boolean z;
        ?? r5;
        boolean z2;
        j1 j1Var4;
        l6 l6Var = this;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-144123213);
        int i4 = i2 | (i0Var2.i(l6Var) ? 4 : 2);
        if (i0Var2.Z(i4 & 1, (i4 & 3) != 2)) {
            ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(i0Var2, LocalViewModelStoreOwner.$stable);
            if (current == null) {
                defpackage.e.f("LandingCollectionNavEntry requires a ViewModelStoreOwner");
                return;
            }
            javax.inject.a aVar = l6Var.f35193d;
            boolean zG = i0Var2.g(aVar);
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = in.swiggy.android.mvvm.utils.j.a(aVar);
                i0Var2.t0(objU);
            }
            j1 j1Var5 = (j1) new ViewModelProvider(current, (ViewModelProvider.Factory) objU).get(j1.class);
            in.swiggy.android.widget.compose.kit.b2 b2Var = j1Var5.f35088e;
            in.swiggy.android.compose.mrocart.x xVar2 = j1Var5.F;
            i3 i3Var = j1Var5.n;
            in.swiggy.android.compose.navigation.e eVar = (in.swiggy.android.compose.navigation.e) i0Var2.k(in.swiggy.android.compose.navigation.f.f33843a);
            Boolean bool = (Boolean) i0Var2.k(s7.f35564a);
            boolean zBooleanValue = bool.booleanValue();
            Context context2 = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) i0Var2.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
            boolean zG2 = i0Var2.g(l6Var.f35192c) | i0Var2.g(lifecycleOwner2);
            Object objU2 = i0Var2.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new h6(l6Var, lifecycleOwner2);
                i0Var2.t0(objU2);
            }
            h6 h6Var = (h6) objU2;
            boolean zI = i0Var2.i(j1Var5) | i0Var2.i(h6Var);
            Object objU3 = i0Var2.U();
            if (zI || objU3 == w0Var) {
                objU3 = new t7(9, j1Var5, h6Var);
                i0Var2.t0(objU3);
            }
            androidx.compose.runtime.j.d(j1Var5, h6Var, (Function1) objU3, i0Var2);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(j1Var5.J2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            ThemeColorMode themeColorMode = i3Var.f35043m;
            ThemeColorMode themeColorMode2 = ThemeColorMode.GourmetDark;
            boolean z3 = themeColorMode == themeColorMode2;
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(j1Var5.C0, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            Object objU4 = i0Var2.U();
            if (objU4 == w0Var) {
                objU4 = new androidx.compose.material.q3();
                i0Var2.t0(objU4);
            }
            androidx.compose.material.q3 q3Var2 = (androidx.compose.material.q3) objU4;
            Object objU5 = i0Var2.U();
            if (objU5 == w0Var) {
                objU5 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var2);
                i0Var2.t0(objU5);
            }
            kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) objU5;
            Object objU6 = i0Var2.U();
            if (objU6 == w0Var) {
                objU6 = androidx.compose.runtime.t.p(null);
                i0Var2.t0(objU6);
            }
            androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) objU6;
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(j1Var5.r3, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            ThemeColorMode themeColorMode3 = i3Var.f35043m;
            boolean z4 = themeColorMode3 == themeColorMode2;
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle4 = FlowExtKt.collectAsStateWithLifecycle(xVar2.f33828m, (LifecycleOwner) null, Lifecycle.State.RESUMED, (CoroutineContext) null, i0Var2, 384, 5);
            Boolean boolValueOf = Boolean.valueOf(z4);
            boolean zI2 = i0Var2.i(j1Var5);
            Object objU7 = i0Var2.U();
            if (zI2 || objU7 == w0Var) {
                objU7 = new LandingCollectionNavEntry$Content$2$1(j1Var5, null);
                i0Var2.t0(objU7);
            }
            androidx.compose.runtime.j.g(i0Var2, boolValueOf, (Function2) objU7);
            Boolean boolValueOf2 = Boolean.valueOf(((in.swiggy.android.compose.mrocart.t) y2VarCollectAsStateWithLifecycle4.getValue()).f33806a);
            Boolean boolValueOf3 = Boolean.valueOf(((in.swiggy.android.compose.mrocart.t) y2VarCollectAsStateWithLifecycle4.getValue()).f33808d);
            boolean zG3 = i0Var2.g(y2VarCollectAsStateWithLifecycle4) | i0Var2.i(j1Var5);
            Object objU8 = i0Var2.U();
            if (zG3 || objU8 == w0Var) {
                objU8 = new LandingCollectionNavEntry$Content$3$1(j1Var5, y2VarCollectAsStateWithLifecycle4, null);
                i0Var2.t0(objU8);
            }
            androidx.compose.runtime.j.i(boolValueOf2, boolValueOf3, (Function2) objU8, i0Var2);
            Boolean boolValueOf4 = Boolean.valueOf(((in.swiggy.android.compose.mrocart.t) y2VarCollectAsStateWithLifecycle4.getValue()).f33806a);
            boolean zI3 = i0Var2.i(j1Var5) | i0Var2.g(y2VarCollectAsStateWithLifecycle4);
            Object objU9 = i0Var2.U();
            if (zI3 || objU9 == w0Var) {
                objU9 = new LandingCollectionNavEntry$Content$4$1(j1Var5, y2VarCollectAsStateWithLifecycle4, null);
                i0Var2.t0(objU9);
            }
            androidx.compose.runtime.j.g(i0Var2, boolValueOf4, (Function2) objU9);
            boolean zI4 = i0Var2.i(j1Var5);
            Object objU10 = i0Var2.U();
            if (zI4 || objU10 == w0Var) {
                objU10 = new LandingCollectionNavEntry$Content$5$1(0, j1Var5, j1.class, "onBackPressed", "onBackPressed()V", 0);
                i0Var2.t0(objU10);
            }
            coil3.svg.internal.a.a(false, (Function0) ((kotlin.reflect.f) objU10), i0Var2, 0, 1);
            LandingCollectionRoute landingCollectionRoute = l6Var.f35191a;
            Boolean boolValueOf5 = Boolean.valueOf(landingCollectionRoute.E);
            boolean zI5 = i0Var2.i(l6Var);
            Object objU11 = i0Var2.U();
            int i5 = 8;
            if (zI5 || objU11 == w0Var) {
                objU11 = new eg(l6Var, i5);
                i0Var2.t0(objU11);
            }
            androidx.compose.runtime.j.e(boolValueOf5, (Function1) objU11, i0Var2);
            Boolean bool2 = (Boolean) y2VarCollectAsStateWithLifecycle.getValue();
            bool2.getClass();
            Boolean boolValueOf6 = Boolean.valueOf(z3);
            boolean zI6 = i0Var2.i(l6Var) | i0Var2.g(y2VarCollectAsStateWithLifecycle) | i0Var2.h(z3);
            Object objU12 = i0Var2.U();
            if (zI6 || objU12 == w0Var) {
                objU12 = new LandingCollectionNavEntry$Content$7$1(l6Var, z3, y2VarCollectAsStateWithLifecycle, null);
                i0Var2.t0(objU12);
            }
            androidx.compose.runtime.j.i(bool2, boolValueOf6, (Function2) objU12, i0Var2);
            Object[] objArr = {lifecycleOwner2, j1Var5, l6Var.f35200k, l6Var.f35199j};
            boolean zI7 = i0Var2.i(j1Var5) | i0Var2.i(l6Var) | i0Var2.i(lifecycleOwner2);
            Object objU13 = i0Var2.U();
            if (zI7 || objU13 == w0Var) {
                objU13 = new g(5, j1Var5, lifecycleOwner2, l6Var);
                i0Var2.t0(objU13);
            }
            androidx.compose.runtime.j.f(objArr, (Function1) objU13, i0Var2);
            boolean zI8 = i0Var2.i(l6Var) | i0Var2.i(context2) | i0Var2.i(j1Var5) | i0Var2.i(lifecycleOwner2);
            Object objU14 = i0Var2.U();
            if (zI8 || objU14 == w0Var) {
                context = context2;
                xVar = xVar2;
                j1Var = j1Var5;
                b6Var = new b6(j1Var, lifecycleOwner2, l6Var, context, 0);
                lifecycleOwner = lifecycleOwner2;
                l6Var = l6Var;
                i0Var2.t0(b6Var);
            } else {
                j1Var = j1Var5;
                b6Var = objU14;
                context = context2;
                xVar = xVar2;
                lifecycleOwner = lifecycleOwner2;
            }
            androidx.compose.runtime.j.c(lifecycleOwner, j1Var, context, (Function1) b6Var, i0Var2);
            Object[] objArr2 = {b2Var, j1Var, eVar, context, bool};
            boolean zI9 = i0Var2.i(b2Var) | i0Var2.i(l6Var) | i0Var2.i(j1Var) | i0Var2.i(eVar) | i0Var2.h(zBooleanValue) | i0Var2.i(context) | i0Var2.i(d0Var);
            Object objU15 = i0Var2.U();
            if (zI9 || objU15 == w0Var) {
                q3Var = q3Var2;
                i3 = 8;
                Context context3 = context;
                i0Var = i0Var2;
                j1 j1Var6 = j1Var;
                landingCollectionNavEntry$Content$10$1 = new LandingCollectionNavEntry$Content$10$1(b2Var, l6Var, j1Var6, eVar, zBooleanValue, context3, h1Var2, d0Var, q3Var, null);
                context = context3;
                h1Var = h1Var2;
                j1Var2 = j1Var6;
                i0Var.t0(landingCollectionNavEntry$Content$10$1);
            } else {
                landingCollectionNavEntry$Content$10$1 = objU15;
                q3Var = q3Var2;
                h1Var = h1Var2;
                i3 = 8;
                i0Var = i0Var2;
                j1Var2 = j1Var;
            }
            androidx.compose.runtime.j.j(objArr2, (Function2) landingCollectionNavEntry$Content$10$1, i0Var);
            boolean zI10 = i0Var.i(j1Var2) | i0Var.i(l6Var) | i0Var.i(context);
            Object objU16 = i0Var.U();
            if (zI10 || objU16 == w0Var) {
                objU16 = new LandingCollectionNavEntry$Content$11$1(j1Var2, l6Var, context, null);
                i0Var.t0(objU16);
            }
            androidx.compose.runtime.j.i(j1Var2, context, (Function2) objU16, i0Var);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle5 = FlowExtKt.collectAsStateWithLifecycle(j1Var2.f3, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            in.swiggy.android.partialcart.u uVar = (in.swiggy.android.partialcart.u) y2VarCollectAsStateWithLifecycle5.getValue();
            boolean zG4 = i0Var.g(y2VarCollectAsStateWithLifecycle5) | i0Var.i(l6Var) | i0Var.i(j1Var2);
            Object objU17 = i0Var.U();
            if (zG4 || objU17 == w0Var) {
                objU17 = new LandingCollectionNavEntry$Content$12$1(y2VarCollectAsStateWithLifecycle5, l6Var, j1Var2, null);
                i0Var.t0(objU17);
            }
            androidx.compose.runtime.j.i(j1Var2, uVar, (Function2) objU17, i0Var);
            in.swiggy.android.compose.mrocart.h.a(xVar, i0Var, i3);
            boolean zI11 = i0Var.i(j1Var2) | i0Var.i(l6Var);
            Object objU18 = i0Var.U();
            if (zI11 || objU18 == w0Var) {
                objU18 = new LandingCollectionNavEntry$Content$13$1(j1Var2, l6Var, null);
                i0Var.t0(objU18);
            }
            androidx.compose.runtime.j.i(j1Var2, l6Var.o, (Function2) objU18, i0Var);
            boolean zI12 = i0Var.i(j1Var2) | i0Var.i(l6Var);
            Object objU19 = i0Var.U();
            if (zI12 || objU19 == w0Var) {
                objU19 = new LandingCollectionNavEntry$Content$14$1(j1Var2, l6Var, null);
                i0Var.t0(objU19);
            }
            androidx.compose.runtime.j.i(j1Var2, l6Var.p, (Function2) objU19, i0Var);
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            boolean zI13 = i0Var.i(l6Var) | i0Var.i(view);
            Object objU20 = i0Var.U();
            if (zI13 || objU20 == w0Var) {
                objU20 = new t7(10, l6Var, view);
                i0Var.t0(objU20);
            }
            x7 x7Var = l6Var.u;
            androidx.compose.runtime.j.d(view, x7Var, (Function1) objU20, i0Var);
            boolean zI14 = i0Var.i(j1Var2) | i0Var.i(l6Var);
            Object objU21 = i0Var.U();
            if (zI14 || objU21 == w0Var) {
                objU21 = new LandingCollectionNavEntry$Content$16$1(j1Var2, l6Var, null);
                i0Var.t0(objU21);
            }
            androidx.compose.runtime.j.i(j1Var2, x7Var, (Function2) objU21, i0Var);
            boolean zI15 = i0Var.i(j1Var2) | i0Var.i(l6Var);
            Object objU22 = i0Var.U();
            if (zI15 || objU22 == w0Var) {
                objU22 = new LandingCollectionNavEntry$Content$17$1(j1Var2, l6Var, null);
                i0Var.t0(objU22);
            }
            androidx.compose.runtime.j.i(j1Var2, x7Var, (Function2) objU22, i0Var);
            boolean zI16 = i0Var.i(j1Var2) | i0Var.i(l6Var);
            Object objU23 = i0Var.U();
            if (zI16 || objU23 == w0Var) {
                objU23 = new LandingCollectionNavEntry$Content$18$1(j1Var2, l6Var, null);
                i0Var.t0(objU23);
            }
            androidx.compose.runtime.j.i(j1Var2, l6Var.q, (Function2) objU23, i0Var);
            boolean zI17 = i0Var.i(j1Var2) | i0Var.i(l6Var);
            Object objU24 = i0Var.U();
            if (zI17 || objU24 == w0Var) {
                objU24 = new LandingCollectionNavEntry$Content$19$1(j1Var2, l6Var, null);
                i0Var.t0(objU24);
            }
            androidx.compose.runtime.j.i(j1Var2, l6Var.r, (Function2) objU24, i0Var);
            boolean zI18 = i0Var.i(l6Var) | i0Var.i(j1Var2);
            Object objU25 = i0Var.U();
            if (zI18 || objU25 == w0Var) {
                gVar = null;
                objU25 = new LandingCollectionNavEntry$Content$20$1(j1Var2, l6Var, null);
                i0Var.t0(objU25);
            } else {
                gVar = null;
            }
            androidx.compose.runtime.j.i(j1Var2, l6Var.n, (Function2) objU25, i0Var);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            boolean z5 = landingCollectionRoute.E;
            x7 x7Var2 = l6Var.u;
            boolean zI19 = i0Var.i(x7Var2);
            Object objU26 = i0Var.U();
            if (zI19 || objU26 == w0Var) {
                objU26 = new LandingCollectionNavEntry$Content$21$1$1(1, x7Var2, x7.class, "onScrollingChanged", "onScrollingChanged(Z)V", 0);
                i0Var.t0(objU26);
            }
            j1 j1Var7 = j1Var2;
            androidx.compose.runtime.i0 i0Var3 = i0Var;
            j7.f(j1Var7, l6Var.b, null, z5, androidx.compose.runtime.internal.g.d(732732020, new c6(j1Var7, themeColorMode3, y2VarCollectAsStateWithLifecycle2, y2VarCollectAsStateWithLifecycle4, 0), i0Var), (Function1) ((kotlin.reflect.f) objU26), i0Var3, 24640);
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6885h;
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.material.f0.l(q3Var, androidx.compose.foundation.layout.k.k(androidx.compose.foundation.layout.z2.k(wVar.a(nVar, gVar2)), 16.0f), null, i0Var3, 6, 4);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle6 = FlowExtKt.collectAsStateWithLifecycle(j1Var7.d3, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle7 = FlowExtKt.collectAsStateWithLifecycle(j1Var7.h3, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            androidx.compose.runtime.h1 h1Var3 = j1Var7.d2;
            p0 p0Var = (p0) y2VarCollectAsStateWithLifecycle6.getValue();
            if (p0Var == null) {
                i0Var3.j0(1550367874);
                i0Var3.s(false);
                z = false;
                j1Var3 = j1Var7;
            } else {
                i0Var3.j0(1550367875);
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var3.k(androidx.compose.ui.platform.i1.f8066h);
                if (!((z0) y2VarCollectAsStateWithLifecycle7.getValue()).f35959c || ((z0) y2VarCollectAsStateWithLifecycle7.getValue()).b) {
                    float f3 = o0.b;
                    f2 = 16.0f;
                } else {
                    float fN0 = dVar.n0(((z0) y2VarCollectAsStateWithLifecycle7.getValue()).f35958a);
                    float f4 = o0.b;
                    f2 = fN0 + 10.0f;
                }
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.z2.k(wVar.a(nVar, gVar2)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 7);
                boolean zI20 = i0Var3.i(j1Var7);
                Object objU27 = i0Var3.U();
                if (zI20 || objU27 == w0Var) {
                    objU27 = new LandingCollectionNavEntry$Content$21$3$1$1(0, j1Var7, j1.class, "dismissCollectionSnackbar", "dismissCollectionSnackbar()V", 0);
                    j1Var3 = j1Var7;
                    i0Var3.t0(objU27);
                } else {
                    j1Var3 = j1Var7;
                }
                z = false;
                o0.a(p0Var, qVarO, (Function0) ((kotlin.reflect.f) objU27), i0Var3, 0);
                i0Var3.s(false);
            }
            in.swiggy.android.widget.compose.kit.s1 s1Var = (in.swiggy.android.widget.compose.kit.s1) h1Var.getValue();
            if (s1Var == null) {
                i0Var3.j0(1551269540);
                i0Var3.s(z);
                r5 = z;
            } else {
                i0Var3.j0(1551269541);
                boolean zI21 = i0Var3.i(l6Var) | i0Var3.i(j1Var3) | i0Var3.i(s1Var);
                Object objU28 = i0Var3.U();
                if (zI21 || objU28 == w0Var) {
                    objU28 = new g(l6Var, j1Var3, s1Var, h1Var);
                    i0Var3.t0(objU28);
                }
                zg.a(s1Var, (Function1) objU28, i0Var3, i3);
                r5 = 0;
                i0Var3.s(false);
            }
            l.a(j1Var3, l6Var.t, i0Var3, r5);
            if (Intrinsics.e((q7) ((androidx.compose.runtime.w2) h1Var3).getValue(), n7.f35304a)) {
                i0Var3.j0(188626492);
                in.swiggy.android.floatingcta.g gVarP3 = j1Var3.P3();
                if (gVarP3 instanceof in.swiggy.android.floatingcta.g) {
                    gVar = gVarP3;
                }
                if (gVar == null) {
                    i0Var3.j0(1552453957);
                    z2 = false;
                } else {
                    i0Var3.j0(1552453958);
                    in.swiggy.android.floatingcta.g gVarP4 = j1Var3.P3();
                    boolean z6 = gVarP4 != null && ((Boolean) gVarP4.f50734f.getValue()).booleanValue();
                    boolean zI22 = i0Var3.i(j1Var3);
                    Object objU29 = i0Var3.U();
                    if (zI22 || objU29 == w0Var) {
                        objU29 = new y0(j1Var3, 14);
                        i0Var3.t0(objU29);
                    }
                    z2 = false;
                    coil3.svg.internal.a.a(z6, (Function0) objU29, i0Var3, 0, 0);
                    com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(-1739092419, new n0(gVar, 2), i0Var3), i0Var3, 54);
                }
                i0Var3.s(z2);
            } else {
                z2 = false;
                i0Var3.j0(1529346217);
            }
            i0Var3.s(z2);
            h0 h0Var = (h0) y2VarCollectAsStateWithLifecycle3.getValue();
            if (h0Var == null) {
                i0Var3.j0(1553192749);
                i0Var3.s(z2);
                i0Var2 = i0Var3;
            } else {
                i0Var3.j0(1553192750);
                boolean zI23 = i0Var3.i(j1Var3);
                Object objU30 = i0Var3.U();
                if (zI23 || objU30 == w0Var) {
                    j1 j1Var8 = j1Var3;
                    objU30 = new LandingCollectionNavEntry$Content$21$6$1$1(0, j1Var8, j1.class, "onFtueShown", "onFtueShown()V", 0);
                    j1Var4 = j1Var8;
                    i0Var3.t0(objU30);
                } else {
                    j1Var4 = j1Var3;
                }
                Function0 function1 = (Function0) ((kotlin.reflect.f) objU30);
                boolean zI24 = i0Var3.i(j1Var4);
                Object objU31 = i0Var3.U();
                if (zI24 || objU31 == w0Var) {
                    objU31 = new LandingCollectionNavEntry$Content$21$6$2$1(0, j1Var4, j1.class, "onFtueDismissed", "onFtueDismissed()V", 0);
                    i0Var3.t0(objU31);
                }
                Function0 function2 = (Function0) ((kotlin.reflect.f) objU31);
                boolean zI25 = i0Var3.i(j1Var4);
                Object objU32 = i0Var3.U();
                if (zI25 || objU32 == w0Var) {
                    objU32 = new LandingCollectionNavEntry$Content$21$6$3$1(0, j1Var4, j1.class, "onFtueCtaClicked", "onFtueCtaClicked()V", 0);
                    i0Var3.t0(objU32);
                }
                Function0 function3 = (Function0) ((kotlin.reflect.f) objU32);
                boolean zI26 = i0Var3.i(j1Var4);
                Object objU33 = i0Var3.U();
                if (zI26 || objU33 == w0Var) {
                    objU33 = new LandingCollectionNavEntry$Content$21$6$4$1(0, j1Var4, j1.class, "onFtueFinished", "onFtueFinished()V", 0);
                    i0Var3.t0(objU33);
                }
                w5.a(h0Var, function1, function2, function3, (Function0) ((kotlin.reflect.f) objU33), i0Var3, 0);
                i0Var2 = i0Var3;
                i0Var2.s(false);
            }
            i0Var2.s(true);
        } else {
            l6Var = l6Var;
            i0Var2.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var2.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new n0(l6Var, i2, 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0174  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084  */
    public final void d(in.swiggy.android.widget.compose.kit.h1 h1Var, j1 j1Var) {
        String strT;
        String strSubstring;
        Object failure;
        HashMap map;
        String str;
        List<String> listPathSegments;
        in.swiggy.android.widget.list.paging.c0 c0Var = j1Var.f35956a;
        Function0 function0 = h1Var.f69907h;
        String str2 = h1Var.b;
        if (((Boolean) function0.invoke()).booleanValue()) {
            String str3 = "";
            String str4 = str2 == null ? "" : str2;
            if (kotlin.text.x.x(str4, "swiggy://", false)) {
                strT = kotlin.text.x.t(str4, "swiggy://", "https://www.swiggy.com/", false);
            } else if (kotlin.text.x.x(str4, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                strT = kotlin.text.x.t(str4, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
            } else if (kotlin.text.x.x(str4, "toing://", false)) {
                strT = kotlin.text.x.t(str4, "toing://", "https://www.swiggy.com/", false);
            } else {
                strT = kotlin.text.x.x(str4, "instamart://", false) ? kotlin.text.x.t(str4, "instamart://", "https://www.swiggy.com/", false) : str4;
            }
            HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
            if (kotlin.text.x.x(str4, "swiggy://", false) || kotlin.text.x.x(str4, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(str4, "instamart://", false) || kotlin.text.x.x(str4, "swiggydiners://", false) || kotlin.text.x.x(str4, "toing://", false)) {
                try {
                    int length = str4.length();
                    int iQ = StringsKt.Q(str4, ':', 0, 6);
                    int i2 = iQ + 2;
                    if (length > i2 && str4.charAt(iQ + 1) == '/' && str4.charAt(i2) == '/') {
                        int i3 = iQ + 3;
                        int i4 = i3;
                        while (i4 < length) {
                            char cCharAt = str4.charAt(i4);
                            if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                break;
                            } else {
                                i4++;
                            }
                        }
                        strSubstring = str4.substring(i3, i4);
                    } else {
                        strSubstring = "";
                    }
                } catch (Exception unused) {
                }
            } else if (httpUrlV == null || (strSubstring = httpUrlV.getHost()) == null) {
                strSubstring = "";
            }
            if (httpUrlV != null) {
                httpUrlV.query();
            }
            if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
                kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
            } else {
                new ArrayList(listPathSegments);
            }
            if (httpUrlV != null) {
                httpUrlV.encodedPath();
            }
            if (strSubstring.equals("pageRefresh")) {
                j1Var.y.d(str2);
                j1Var.R3();
                c0Var.j();
                return;
            }
            try {
                kotlin.k kVar = Result.b;
                if (str2 != null) {
                    str3 = str2;
                }
                failure = new URI(str3).getHost();
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            if (!kotlin.text.x.q((String) failure, "mastheadLocalRefresh", true) || (map = h1Var.f69904e) == null || (str = (String) map.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARENT_WIDGET_ID)) == null || StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                j1Var.f35088e.f69854a.a(new in.swiggy.android.widget.compose.kit.g1(str));
                return;
            }
            in.swiggy.android.widget.compose.kit.w1 w1Var = h1Var.f69905f;
            if (w1Var != null) {
                if (str2 == null) {
                    str2 = w1Var.b;
                }
                String str5 = w1Var.f69982a;
                String str6 = w1Var.f69983c;
                String str7 = w1Var.f69984d;
                w1Var.getClass();
                str5.getClass();
                str2.getClass();
                in.swiggy.android.widget.compose.kit.w1 w1Var2 = new in.swiggy.android.widget.compose.kit.w1(str5, str2, str6, str7);
                od odVar = this.v;
                if (odVar == null) {
                    odVar = new od(c0Var);
                    this.v = odVar;
                } else {
                    if (((in.swiggy.android.widget.list.paging.c0) odVar.b) != c0Var) {
                        odVar = null;
                    }
                    if (odVar == null) {
                        odVar = new od(c0Var);
                        this.v = odVar;
                    }
                }
                in.swiggy.android.widget.grid.compose.factory.a aVar = this.f35200k;
                HashSet hashSet = (HashSet) aVar.f71575a.b;
                ConsumerSingleObserver consumerSingleObserver = aVar.n;
                if (consumerSingleObserver != null) {
                    DisposableHelper.dispose(consumerSingleObserver);
                }
                aVar.n = null;
                hashSet.remove(aVar);
                od odVar2 = aVar.f71585l;
                if (odVar2 != null) {
                    ((in.swiggy.android.widget.list.paging.c0) odVar2.b).y = null;
                }
                aVar.f71584k = w1Var2;
                aVar.f71585l = odVar;
                in.swiggy.android.widget.cart.crouton.compose.p pVar = new in.swiggy.android.widget.cart.crouton.compose.p(10, aVar, odVar);
                in.swiggy.android.widget.list.paging.c0 c0Var2 = (in.swiggy.android.widget.list.paging.c0) odVar.b;
                c0Var2.y = new lc(2, odVar, pVar);
                in.swiggy.android.widget.commons.relevance.b bVar = aVar.b;
                if (bVar.f69623c < bVar.b) {
                    hashSet.add(aVar);
                } else {
                    c0Var2.d();
                }
                if (((Boolean) aVar.p.getF87262a()).booleanValue()) {
                    hashSet.add(aVar);
                }
            }
            this.f35194e.r(h1Var.f69901a, h1Var.b, h1Var.f69902c, h1Var.f69903d, h1Var.f69904e);
            Function0 function1 = h1Var.f69906g;
            if (function1 != null) {
                function1.invoke();
            }
        }
    }
}
