package in.swiggy.android.compose.search.navigation;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.u2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w1;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.i1;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compose.screen.host.SearchResultDeeplinkData;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.a2;
import in.swiggy.android.compose.screen.host.o2;
import in.swiggy.android.compose.screen.host.s1;
import in.swiggy.android.compose.search.core.b1;
import in.swiggy.android.compose.search.core.c1;
import in.swiggy.android.compose.search.core.d1;
import in.swiggy.android.compose.search.core.e1;
import in.swiggy.android.compose.search.core.f1;
import in.swiggy.android.compose.search.core.p0;
import in.swiggy.android.dagger.o0;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f36341a;
    public final in.swiggy.android.commons.utils.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.factory.a f36342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final javax.inject.a f36343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final javax.inject.a f36344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final javax.inject.a f36345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.analytics.a f36346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a2 f36347h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l f36348i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m f36349j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.compose.search.contract.o f36350k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.menu.item.compose.factory.a f36351l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.actions.c f36352m;
    public final in.swiggy.android.compose.search.result.actions.e n;
    public final in.swiggy.android.compose.search.result.filters.a o;
    public final in.swiggy.android.compose.search.screen.d p;
    public final in.swiggy.android.listingkit.interfaces.k q;
    public final in.swiggy.android.listingkit.interfaces.x r;

    public c0(SearchRoute searchRoute, IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.a aVar, in.swiggy.android.widget.compose.factory.a aVar2, o0 o0Var, o0 o0Var2, o0 o0Var3, in.swiggy.android.commonapp.search.compose.analytics.a aVar3, a2 a2Var, l lVar, m mVar, in.swiggy.android.compose.search.contract.o oVar, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar4, in.swiggy.android.commonapp.search.compose.result.actions.c cVar, in.swiggy.android.compose.search.result.actions.e eVar, in.swiggy.android.compose.search.result.filters.a aVar5, in.swiggy.android.compose.search.screen.d dVar, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.listingkit.interfaces.x xVar) {
        searchRoute.getClass();
        iFeatureFlags.getClass();
        aVar.getClass();
        aVar2.getClass();
        o0Var.getClass();
        o0Var2.getClass();
        o0Var3.getClass();
        aVar3.getClass();
        a2Var.getClass();
        lVar.getClass();
        oVar.getClass();
        eVar.getClass();
        aVar5.getClass();
        kVar.getClass();
        xVar.getClass();
        this.f36341a = iFeatureFlags;
        this.b = aVar;
        this.f36342c = aVar2;
        this.f36343d = o0Var;
        this.f36344e = o0Var2;
        this.f36345f = o0Var3;
        this.f36346g = aVar3;
        this.f36347h = a2Var;
        this.f36348i = lVar;
        this.f36349j = mVar;
        this.f36350k = oVar;
        this.f36351l = aVar4;
        this.f36352m = cVar;
        this.n = eVar;
        this.o = aVar5;
        this.p = dVar;
        this.q = kVar;
        this.r = xVar;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0366  */
    /* JADX WARN: Code duplicated, block: B:109:0x037c  */
    /* JADX WARN: Code duplicated, block: B:110:0x037f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0387  */
    /* JADX WARN: Code duplicated, block: B:113:0x038a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0392  */
    /* JADX WARN: Code duplicated, block: B:119:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:122:0x03be  */
    /* JADX WARN: Code duplicated, block: B:126:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:128:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:130:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:135:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:137:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:139:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:144:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:146:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:148:0x0400  */
    /* JADX WARN: Code duplicated, block: B:153:0x040b  */
    /* JADX WARN: Code duplicated, block: B:155:0x040e  */
    /* JADX WARN: Code duplicated, block: B:160:0x043a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x043c  */
    /* JADX WARN: Code duplicated, block: B:162:0x0449  */
    /* JADX WARN: Code duplicated, block: B:175:0x0472  */
    /* JADX WARN: Code duplicated, block: B:179:0x0491  */
    /* JADX WARN: Code duplicated, block: B:182:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:185:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:186:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:192:0x04de  */
    /* JADX WARN: Code duplicated, block: B:196:0x0510  */
    /* JADX WARN: Code duplicated, block: B:200:0x0535  */
    /* JADX WARN: Code duplicated, block: B:204:0x055c  */
    /* JADX WARN: Code duplicated, block: B:208:0x0595  */
    /* JADX WARN: Code duplicated, block: B:212:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:218:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:222:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:226:0x0632  */
    /* JADX WARN: Code duplicated, block: B:231:0x067e  */
    /* JADX WARN: Code duplicated, block: B:237:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:244:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:246:0x06f4 A[PHI: r49
  0x06f4: PHI (r49v4 androidx.lifecycle.LifecycleOwner) = (r49v2 androidx.lifecycle.LifecycleOwner), (r49v5 androidx.lifecycle.LifecycleOwner) binds: [B:245:0x06f2, B:243:0x06eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:247:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:250:0x0704 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:253:0x0714  */
    /* JADX WARN: Code duplicated, block: B:256:0x073d  */
    /* JADX WARN: Code duplicated, block: B:258:0x0743  */
    /* JADX WARN: Code duplicated, block: B:264:0x0751 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:265:0x0753  */
    /* JADX WARN: Code duplicated, block: B:268:0x0768  */
    /* JADX WARN: Code duplicated, block: B:270:0x076e  */
    /* JADX WARN: Code duplicated, block: B:276:0x077c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:277:0x077e  */
    /* JADX WARN: Code duplicated, block: B:280:0x0796 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:283:0x079b  */
    /* JADX WARN: Code duplicated, block: B:286:0x07b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:289:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:292:0x07d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:293:0x07d6  */
    /* JADX WARN: Code duplicated, block: B:296:0x0813 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:299:0x0825  */
    /* JADX WARN: Code duplicated, block: B:302:0x0886  */
    /* JADX WARN: Code duplicated, block: B:304:0x088c  */
    /* JADX WARN: Code duplicated, block: B:309:0x08ae A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:312:0x08c6  */
    /* JADX WARN: Code duplicated, block: B:315:0x091d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:318:0x0923  */
    /* JADX WARN: Code duplicated, block: B:321:0x095e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:324:0x0964  */
    /* JADX WARN: Code duplicated, block: B:326:0x09e0  */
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
    public final void a(SearchRoute searchRoute, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        LifecycleOwner lifecycleOwner;
        boolean z;
        boolean zG;
        Object objU;
        e1 e1Var;
        String str;
        MapBuilder mapBuilder;
        String str2;
        SearchResultDeeplinkData searchResultDeeplinkData;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean zG2;
        Object objU2;
        in.swiggy.android.compose.search.result.y yVarA;
        in.swiggy.android.compose.search.result.y yVar;
        boolean zG3;
        Object objU3;
        boolean zI;
        Object objU4;
        in.swiggy.android.compose.search.result.f0 f0Var;
        Object objU5;
        u2 u2Var;
        Long lValueOf;
        boolean zI2;
        Object objU6;
        in.swiggy.android.compose.mrocart.x xVar;
        boolean zI3;
        Object objU7;
        boolean zI4;
        Object objU8;
        boolean zI5;
        Object objU9;
        boolean zG4;
        Object objU10;
        boolean zI6;
        Object objU11;
        boolean zI7;
        Object objU12;
        boolean zI8;
        Object objU13;
        LifecycleOwner lifecycleOwner2;
        Object[] objArr;
        boolean zI9;
        Object aVar;
        Object[] objArr2;
        final c0 c0Var;
        LifecycleOwner lifecycleOwner3;
        a0 a0Var;
        in.swiggy.android.compose.navigation.e eVar;
        o2 o2Var;
        Object objU14;
        androidx.compose.ui.focus.r rVar;
        androidx.compose.ui.focus.j jVar;
        f2 f2Var;
        View view;
        h1 h1VarW;
        boolean zI10;
        Object objU15;
        LifecycleOwner lifecycleOwner4;
        boolean z2;
        boolean zI11;
        Object searchParentEntry$Content$12$1;
        w0 w0Var;
        LifecycleOwner lifecycleOwner5;
        SearchRoute searchRoute2;
        boolean zI12;
        Object objU16;
        boolean zI13;
        Object objU17;
        boolean zI14;
        Object objU18;
        boolean zI15;
        Object objU19;
        boolean zI16;
        Object objU20;
        boolean zI17;
        Object objU21;
        androidx.compose.ui.focus.j jVar2;
        boolean z3;
        f2 f2Var2;
        h1 h1Var;
        LifecycleOwner lifecycleOwner6;
        LifecycleOwner lifecycleOwner7;
        in.swiggy.android.compose.search.state.l lVar;
        a0 a0Var2;
        boolean zI18;
        Object objU22;
        w0 w0Var2;
        androidx.compose.runtime.i0 i0Var2;
        in.swiggy.android.compose.search.state.l lVar2;
        a0 a0Var3;
        LifecycleOwner lifecycleOwner8;
        boolean zI19;
        Object objU23;
        i iVar;
        boolean zI20;
        Object objU24;
        a0 a0Var4;
        final c0 c0Var2 = this;
        SearchRoute searchRoute3 = searchRoute;
        androidx.compose.runtime.internal.f fVar2 = fVar;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(-73549764);
        int i3 = 2;
        int i4 = i2 | (i0Var3.i(searchRoute3) ? 4 : 2) | (i0Var3.i(fVar2) ? 32 : 16) | (i0Var3.i(c0Var2) ? 256 : 128);
        if (i0Var3.Z(i4 & 1, (i4 & 147) != 146)) {
            i0Var3.e0();
            if ((i2 & 1) != 0 && !i0Var3.F()) {
                i0Var3.c0();
            }
            i0Var3.t();
            IFeatureFlags iFeatureFlags = c0Var2.f36341a;
            boolean zG5 = i0Var3.g(iFeatureFlags);
            in.swiggy.android.commons.utils.a aVar2 = c0Var2.b;
            boolean zG6 = zG5 | i0Var3.g(aVar2);
            Object objU25 = i0Var3.U();
            w0 w0Var3 = androidx.compose.runtime.l.f6605a;
            if (zG6 || objU25 == w0Var3) {
                objU25 = Boolean.valueOf(((in.swiggy.android.dependencyconfig.d) aVar2).f() && com.facebook.appevents.j.O(iFeatureFlags.getValue("enable_compose_search_marker"), false));
                i0Var3.t0(objU25);
            }
            boolean zBooleanValue = ((Boolean) objU25).booleanValue();
            LocalViewModelStoreOwner localViewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE;
            int i5 = LocalViewModelStoreOwner.$stable;
            ViewModelStoreOwner current = localViewModelStoreOwner.getCurrent(i0Var3, i5);
            if (current == null) {
                defpackage.e.f("Required value was null.");
                return;
            }
            javax.inject.a aVar3 = c0Var2.f36343d;
            boolean zG7 = i0Var3.g(aVar3);
            Object objU26 = i0Var3.U();
            if (zG7 || objU26 == w0Var3) {
                objU26 = in.swiggy.android.mvvm.utils.j.a(aVar3);
                i0Var3.t0(objU26);
            }
            in.swiggy.android.compose.search.state.l lVar3 = (in.swiggy.android.compose.search.state.l) new ViewModelProvider(current, (ViewModelProvider.Factory) objU26).get(in.swiggy.android.compose.search.state.l.class);
            final kotlinx.coroutines.flow.e0 e0Var = lVar3.c0;
            final kotlinx.coroutines.flow.e0 e0Var2 = lVar3.T1;
            final kotlinx.coroutines.flow.e0 e0Var3 = lVar3.Q;
            final kotlinx.coroutines.flow.e0 e0Var4 = lVar3.X;
            boolean zI21 = i0Var3.i(lVar3);
            Object objU27 = i0Var3.U();
            if (zI21 || objU27 == w0Var3) {
                objU27 = new SearchParentEntry$Content$searchBarState$1$1(0, lVar3, in.swiggy.android.compose.search.state.l.class, "dismissPredictionIfVisible", "dismissPredictionIfVisible()Z", 0);
                i0Var3.t0(objU27);
            }
            Function0 function0 = (Function0) ((kotlin.reflect.f) objU27);
            z2 z2Var = h.f36373a;
            e0Var.getClass();
            e0Var2.getClass();
            e0Var3.getClass();
            e0Var4.getClass();
            ViewModelStoreOwner current2 = localViewModelStoreOwner.getCurrent(i0Var3, i5);
            if (current2 == null) {
                defpackage.e.f("Required value was null.");
                return;
            }
            boolean zG8 = i0Var3.g(e0Var) | i0Var3.g(e0Var2) | i0Var3.g(e0Var3) | i0Var3.g(e0Var4);
            Object objU28 = i0Var3.U();
            if (zG8 || objU28 == w0Var3) {
                objU28 = new in.swiggy.android.mvvm.utils.i(new javax.inject.a() { // from class: in.swiggy.android.compose.search.navigation.f
                    @Override // javax.inject.a
                    public final Object get() {
                        return new in.swiggy.android.compose.search.state.h(e0Var, e0Var2, e0Var3, e0Var4);
                    }
                });
                i0Var3.t0(objU28);
            }
            in.swiggy.android.compose.search.state.h hVar = (in.swiggy.android.compose.search.state.h) new ViewModelProvider(current2, (ViewModelProvider.Factory) objU28).get(in.swiggy.android.compose.search.state.h.class);
            h1 h1VarW2 = androidx.compose.runtime.t.w(function0, i0Var3);
            boolean zG9 = i0Var3.g(hVar);
            Object objU29 = i0Var3.U();
            if (zG9 || objU29 == w0Var3) {
                objU29 = new i(hVar.f37511g, hVar.f37510f, hVar.f37508d, new a(i3, h1VarW2), new SearchBarStateContentKt$rememberParentSearchBarState$2$2(1, hVar, in.swiggy.android.compose.search.state.h.class, "dispatch", "dispatch(Lin/swiggy/android/compose/search/state/SearchBarAction;)V", 0));
                i0Var3.t0(objU29);
            }
            i iVar2 = (i) objU29;
            javax.inject.a aVar4 = c0Var2.f36344e;
            boolean zG10 = i0Var3.g(aVar4);
            Object objU30 = i0Var3.U();
            if (zG10 || objU30 == w0Var3) {
                objU30 = (in.swiggy.android.compose.search.cart.h) aVar4.get();
                i0Var3.t0(objU30);
            }
            in.swiggy.android.compose.search.cart.h hVar2 = (in.swiggy.android.compose.search.cart.h) objU30;
            javax.inject.a aVar5 = c0Var2.f36345f;
            boolean zG11 = i0Var3.g(aVar5);
            Object objU31 = i0Var3.U();
            if (zG11 || objU31 == w0Var3) {
                objU31 = (in.swiggy.android.compose.mrocart.x) aVar5.get();
                i0Var3.t0(objU31);
            }
            in.swiggy.android.compose.mrocart.x xVar2 = (in.swiggy.android.compose.mrocart.x) objU31;
            final in.swiggy.android.compose.search.state.l lVar4 = lVar3;
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(hVar2.f36038j, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(xVar2.f33828m, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(lVar4.c0, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle4 = FlowExtKt.collectAsStateWithLifecycle(lVar4.T1, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle5 = FlowExtKt.collectAsStateWithLifecycle(lVar4.V1, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle6 = FlowExtKt.collectAsStateWithLifecycle(lVar4.A0, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle7 = FlowExtKt.collectAsStateWithLifecycle(lVar4.c1, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle8 = FlowExtKt.collectAsStateWithLifecycle(lVar4.e1, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle9 = FlowExtKt.collectAsStateWithLifecycle(lVar4.g1, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle10 = FlowExtKt.collectAsStateWithLifecycle(lVar4.p1, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle11 = FlowExtKt.collectAsStateWithLifecycle(lVar4.I, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle12 = FlowExtKt.collectAsStateWithLifecycle(lVar4.K, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle13 = FlowExtKt.collectAsStateWithLifecycle(lVar4.M, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle14 = FlowExtKt.collectAsStateWithLifecycle(lVar4.P, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle15 = FlowExtKt.collectAsStateWithLifecycle(lVar4.R, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            y2 y2VarCollectAsStateWithLifecycle16 = FlowExtKt.collectAsStateWithLifecycle(iVar2.f36376a, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            in.swiggy.android.compose.search.result.overlays.n nVar = ((p0) y2VarCollectAsStateWithLifecycle16.getValue()).f36130f;
            in.swiggy.android.compose.search.result.veg.f fVar3 = ((p0) y2VarCollectAsStateWithLifecycle16.getValue()).f36131g;
            in.swiggy.android.compose.search.result.loading.g gVar = ((p0) y2VarCollectAsStateWithLifecycle16.getValue()).n;
            y2 y2VarCollectAsStateWithLifecycle17 = FlowExtKt.collectAsStateWithLifecycle(lVar4.C0, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var3, 0, 7);
            LifecycleOwner lifecycleOwner9 = (LifecycleOwner) i0Var3.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
            boolean zG12 = i0Var3.g(lifecycleOwner9);
            Object objU32 = i0Var3.U();
            if (zG12 || objU32 == w0Var3) {
                objU32 = androidx.compose.runtime.t.p(Boolean.valueOf(lifecycleOwner9.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)));
                i0Var3.t0(objU32);
            }
            h1 h1Var2 = (h1) objU32;
            boolean zG13 = i0Var3.g(c0Var2.r) | i0Var3.g(lifecycleOwner9);
            Object objU33 = i0Var3.U();
            if (zG13 || objU33 == w0Var3) {
                objU33 = new a0(c0Var2, lifecycleOwner9);
                i0Var3.t0(objU33);
            }
            final a0 a0Var5 = (a0) objU33;
            boolean zG14 = i0Var3.g(lVar4) | i0Var3.g(a0Var5);
            in.swiggy.android.compose.search.result.actions.e eVar2 = c0Var2.n;
            boolean zG15 = zG14 | i0Var3.g(eVar2);
            Object objU34 = i0Var3.U();
            if (zG15 || objU34 == w0Var3) {
                objU34 = new Function1() { // from class: in.swiggy.android.compose.search.navigation.o
                    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        in.swiggy.android.compose.search.core.o0 o0Var = (in.swiggy.android.compose.search.core.o0) obj;
                        o0Var.getClass();
                        if (o0Var.equals(in.swiggy.android.compose.search.core.q.f36138a)) {
                            AppCompatActivity appCompatActivity = ((in.swiggy.android.commonapp.search.compose.result.actions.e) this.f36402a.n).f31461a;
                            if (!a0Var5.a() || appCompatActivity.isFinishing() || appCompatActivity.isDestroyed()) {
                                lVar4.k4(o0Var);
                            } else {
                                FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                                supportFragmentManager.getClass();
                                if (supportFragmentManager.isDestroyed() || supportFragmentManager.findFragmentByTag("RestaurantListingFragme") == null) {
                                    lVar4.k4(o0Var);
                                } else if (!supportFragmentManager.isStateSaved()) {
                                    supportFragmentManager.popBackStack();
                                }
                            }
                        } else {
                            lVar4.k4(o0Var);
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var3.t0(objU34);
            }
            Function1 function1 = (Function1) objU34;
            in.swiggy.android.compose.search.result.f0 f0Var2 = ((f1) y2VarCollectAsStateWithLifecycle3.getValue()).f36101g;
            boolean zG16 = i0Var3.g(f0Var2 != null ? Long.valueOf(f0Var2.f36591a) : null);
            Object objU35 = i0Var3.U();
            if (zG16 || objU35 == w0Var3) {
                in.swiggy.android.compose.search.result.f0 f0Var3 = ((f1) y2VarCollectAsStateWithLifecycle3.getValue()).f36101g;
                in.swiggy.android.compose.search.result.y yVar2 = f0Var3 != null ? new in.swiggy.android.compose.search.result.y(((f1) y2VarCollectAsStateWithLifecycle3.getValue()).f36103i, f0Var3.f36591a, f0Var3.b, f0Var3.f36592c) : null;
                i0Var3.t0(yVar2);
                objU35 = yVar2;
            } else {
                eVar2 = eVar2;
            }
            in.swiggy.android.compose.search.result.y yVar3 = (in.swiggy.android.compose.search.result.y) objU35;
            e1 e1Var2 = ((f1) y2VarCollectAsStateWithLifecycle3.getValue()).b;
            int i6 = (i4 & 14) ^ 6;
            in.swiggy.android.compose.search.result.actions.e eVar3 = eVar2;
            if (i6 <= 4 || !i0Var3.g(searchRoute3)) {
                lifecycleOwner = lifecycleOwner9;
                if ((i4 & 6) != 4) {
                    z = false;
                }
                zG = i0Var3.g(e1Var2) | z;
                objU = i0Var3.U();
                if (zG || objU == w0Var3) {
                    e1Var = ((f1) y2VarCollectAsStateWithLifecycle3.getValue()).b;
                    searchRoute3.getClass();
                    e1Var.getClass();
                    if (e1Var.equals(b1.f36082a)) {
                        str = "presearch";
                    } else if (e1Var.equals(d1.f36088a)) {
                        str = "autosuggest";
                    } else {
                        if (!e1Var.equals(c1.f36085a)) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        str = "results";
                    }
                    MapBuilder mapBuilder2 = new MapBuilder();
                    mapBuilder2.put("compose_show_chrome", Boolean.FALSE);
                    MapBuilder mapBuilderB = mapBuilder2.b();
                    mapBuilder = new MapBuilder();
                    mapBuilder.put("search_surface", str);
                    str2 = searchRoute3.b;
                    searchResultDeeplinkData = searchRoute3.f34589f;
                    if (StringsKt.T(str2)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        mapBuilder.put("screen_source", str2);
                    }
                    str3 = searchRoute3.f34585a;
                    if (StringsKt.T(str3)) {
                        str3 = null;
                    }
                    if (str3 != null) {
                        mapBuilder.put("launch_query", str3);
                    }
                    if (searchResultDeeplinkData != null && (str6 = searchResultDeeplinkData.b) != null) {
                        if (StringsKt.T(str6)) {
                            str6 = null;
                        }
                        if (str6 != null) {
                            mapBuilder.put("submit_action", str6);
                        }
                    }
                    if (searchResultDeeplinkData != null && (str5 = searchResultDeeplinkData.f34577h) != null) {
                        if (StringsKt.T(str5)) {
                            str5 = null;
                        }
                        if (str5 != null) {
                            mapBuilder.put("entity_type", str5);
                        }
                    }
                    if (searchResultDeeplinkData != null && (str4 = searchResultDeeplinkData.f34574e) != null) {
                        if (StringsKt.T(str4)) {
                            str4 = null;
                        }
                        if (str4 != null) {
                            mapBuilder.put("category", str4);
                        }
                    }
                    objU = new in.swiggy.android.compose.search.screen.k(mapBuilderB, mapBuilder.b());
                    i0Var3.t0(objU);
                }
                in.swiggy.android.compose.search.screen.k kVar = (in.swiggy.android.compose.search.screen.k) objU;
                zG2 = i0Var3.g(((f1) y2VarCollectAsStateWithLifecycle3.getValue()).f36103i) | i0Var3.g(yVar3);
                objU2 = i0Var3.U();
                if (zG2 || objU2 == w0Var3) {
                    if (yVar3 != null) {
                        yVarA = in.swiggy.android.compose.search.result.y.a(yVar3, ((f1) y2VarCollectAsStateWithLifecycle3.getValue()).f36103i);
                    } else {
                        yVarA = null;
                    }
                    i0Var3.t0(yVarA);
                    objU2 = yVarA;
                }
                yVar = (in.swiggy.android.compose.search.result.y) objU2;
                zG3 = ((i6 <= 4 && i0Var3.g(searchRoute3)) || (i4 & 6) == 4) | i0Var3.g(function1) | i0Var3.g(yVar);
                objU3 = i0Var3.U();
                if (zG3 || objU3 == w0Var3) {
                    objU3 = new j(searchRoute3, function1, yVar);
                    i0Var3.t0(objU3);
                }
                j jVar3 = (j) objU3;
                zI = i0Var3.i(lVar4) | i0Var3.i(a0Var5);
                objU4 = i0Var3.U();
                if (zI || objU4 == w0Var3) {
                    objU4 = new androidx.navigation.p0(25, lVar4, a0Var5);
                    i0Var3.t0(objU4);
                }
                androidx.compose.runtime.j.d(lVar4, a0Var5, (Function1) objU4, i0Var3);
                f0Var = ((f1) y2VarCollectAsStateWithLifecycle3.getValue()).f36101g;
                objU5 = i0Var3.U();
                if (objU5 == w0Var3) {
                    objU5 = androidx.compose.runtime.t.n(Long.MIN_VALUE);
                    i0Var3.t0(objU5);
                }
                u2Var = (u2) objU5;
                if (f0Var != null) {
                    lValueOf = Long.valueOf(f0Var.f36591a);
                } else {
                    lValueOf = null;
                }
                zI2 = i0Var3.i(f0Var) | i0Var3.i(hVar2) | i0Var3.i(xVar2);
                objU6 = i0Var3.U();
                if (!zI2 || objU6 == w0Var3) {
                    objU6 = new SearchParentEntry$Content$2$1(f0Var, hVar2, xVar2, u2Var, null);
                    xVar = xVar2;
                    i0Var3.t0(objU6);
                } else {
                    xVar = xVar2;
                }
                androidx.compose.runtime.j.h(hVar2, xVar, lValueOf, (Function2) objU6, i0Var3);
                e1 e1Var3 = ((f1) y2VarCollectAsStateWithLifecycle3.getValue()).b;
                zI3 = i0Var3.i(hVar2) | i0Var3.g(y2VarCollectAsStateWithLifecycle3);
                objU7 = i0Var3.U();
                if (zI3 || objU7 == w0Var3) {
                    objU7 = new SearchParentEntry$Content$3$1(hVar2, y2VarCollectAsStateWithLifecycle3, null);
                    i0Var3.t0(objU7);
                }
                androidx.compose.runtime.j.i(hVar2, e1Var3, (Function2) objU7, i0Var3);
                in.swiggy.android.compose.mrocart.a aVar6 = (in.swiggy.android.compose.mrocart.a) y2VarCollectAsStateWithLifecycle10.getValue();
                zI4 = i0Var3.i(xVar) | i0Var3.g(y2VarCollectAsStateWithLifecycle10);
                objU8 = i0Var3.U();
                if (zI4 || objU8 == w0Var3) {
                    objU8 = new SearchParentEntry$Content$4$1(xVar, y2VarCollectAsStateWithLifecycle10, null);
                    i0Var3.t0(objU8);
                }
                androidx.compose.runtime.j.i(xVar, aVar6, (Function2) objU8, i0Var3);
                e1 e1Var4 = ((f1) y2VarCollectAsStateWithLifecycle3.getValue()).b;
                zI5 = i0Var3.i(xVar) | i0Var3.g(y2VarCollectAsStateWithLifecycle3);
                objU9 = i0Var3.U();
                if (zI5 || objU9 == w0Var3) {
                    objU9 = new SearchParentEntry$Content$5$1(xVar, y2VarCollectAsStateWithLifecycle3, null);
                    i0Var3.t0(objU9);
                }
                androidx.compose.runtime.j.i(xVar, e1Var4, (Function2) objU9, i0Var3);
                Boolean boolValueOf = Boolean.valueOf(((in.swiggy.android.compose.mrocart.t) y2VarCollectAsStateWithLifecycle2.getValue()).f33806a);
                Boolean boolValueOf2 = Boolean.valueOf(((in.swiggy.android.compose.mrocart.t) y2VarCollectAsStateWithLifecycle2.getValue()).f33808d);
                zG4 = i0Var3.g(y2VarCollectAsStateWithLifecycle2) | i0Var3.i(xVar);
                objU10 = i0Var3.U();
                if (zG4 || objU10 == w0Var3) {
                    objU10 = new SearchParentEntry$Content$6$1(xVar, y2VarCollectAsStateWithLifecycle2, null);
                    i0Var3.t0(objU10);
                }
                androidx.compose.runtime.j.h(xVar, boolValueOf, boolValueOf2, (Function2) objU10, i0Var3);
                Boolean boolValueOf3 = Boolean.valueOf(((in.swiggy.android.compose.mrocart.t) y2VarCollectAsStateWithLifecycle2.getValue()).f33806a);
                zI6 = i0Var3.i(hVar2) | i0Var3.g(y2VarCollectAsStateWithLifecycle2);
                objU11 = i0Var3.U();
                if (zI6 || objU11 == w0Var3) {
                    objU11 = new SearchParentEntry$Content$7$1(hVar2, y2VarCollectAsStateWithLifecycle2, null);
                    i0Var3.t0(objU11);
                }
                androidx.compose.runtime.j.i(hVar2, boolValueOf3, (Function2) objU11, i0Var3);
                zI7 = i0Var3.i(hVar2);
                objU12 = i0Var3.U();
                if (zI7 || objU12 == w0Var3) {
                    objU12 = new q(hVar2, 0);
                    i0Var3.t0(objU12);
                }
                androidx.compose.runtime.j.e(hVar2, (Function1) objU12, i0Var3);
                zI8 = i0Var3.i(xVar);
                objU13 = i0Var3.U();
                if (zI8 || objU13 == w0Var3) {
                    objU13 = new q(xVar, 1);
                    i0Var3.t0(objU13);
                }
                androidx.compose.runtime.j.e(xVar, (Function1) objU13, i0Var3);
                in.swiggy.android.compose.mrocart.h.a(xVar, i0Var3, 8);
                lifecycleOwner2 = lifecycleOwner;
                objArr = new Object[]{lifecycleOwner2, lVar4, this.f36351l, a0Var5};
                zI9 = i0Var3.i(lVar4) | i0Var3.i(lifecycleOwner2) | i0Var3.i(this) | i0Var3.i(a0Var5);
                Object objU36 = i0Var3.U();
                if (!zI9 || objU36 == w0Var3) {
                    objArr2 = objArr;
                    c0Var = this;
                    aVar = new androidx.compose.animation.core.a(lVar4, lifecycleOwner2, c0Var, a0Var5, 9);
                    lVar4 = lVar4;
                    lifecycleOwner3 = lifecycleOwner2;
                    a0Var = a0Var5;
                    i0Var3.t0(aVar);
                } else {
                    objArr2 = objArr;
                    aVar = objU36;
                    a0Var = a0Var5;
                    c0Var = this;
                    lifecycleOwner3 = lifecycleOwner2;
                }
                androidx.compose.runtime.j.f(objArr2, (Function1) aVar, i0Var3);
                eVar = (in.swiggy.android.compose.navigation.e) i0Var3.k(in.swiggy.android.compose.navigation.f.f33843a);
                o2Var = (o2) i0Var3.k(s1.f35548a);
                objU14 = i0Var3.U();
                if (objU14 == w0Var3) {
                    objU14 = defpackage.w.d(i0Var3);
                }
                rVar = (androidx.compose.ui.focus.r) objU14;
                jVar = (androidx.compose.ui.focus.j) i0Var3.k(i1.f8067i);
                f2Var = (f2) i0Var3.k(i1.q);
                view = (View) i0Var3.k(AndroidCompositionLocals_androidKt.f7936f);
                h1VarW = androidx.compose.runtime.t.w(searchRoute3, i0Var3);
                zI10 = i0Var3.i(lVar4);
                objU15 = i0Var3.U();
                if (zI10 || objU15 == w0Var3) {
                    objU15 = new SearchParentEntry$Content$11$1(lVar4, null);
                    i0Var3.t0(objU15);
                }
                androidx.compose.runtime.j.i(lVar4, view, (Function2) objU15, i0Var3);
                String str7 = searchRoute3.f34591h;
                String str8 = searchRoute3.f34590g;
                Object[] objArr3 = {lVar4, lifecycleOwner3, o2Var, str7};
                boolean zI22 = i0Var3.i(lifecycleOwner3) | i0Var3.i(lVar4) | i0Var3.i(c0Var);
                if (i6 > 4 || !i0Var3.i(searchRoute3)) {
                    lifecycleOwner4 = lifecycleOwner3;
                    if ((i4 & 6) != 4) {
                        z2 = false;
                    }
                    zI11 = zI22 | z2 | i0Var3.i(o2Var);
                    Object objU37 = i0Var3.U();
                    if (!zI11 || objU37 == w0Var3) {
                        w0Var = w0Var3;
                        LifecycleOwner lifecycleOwner10 = lifecycleOwner4;
                        searchParentEntry$Content$12$1 = new SearchParentEntry$Content$12$1(lifecycleOwner10, lVar4, c0Var, searchRoute3, o2Var, null);
                        lifecycleOwner5 = lifecycleOwner10;
                        searchRoute2 = searchRoute3;
                        i0Var3.t0(searchParentEntry$Content$12$1);
                    } else {
                        searchParentEntry$Content$12$1 = objU37;
                        searchRoute2 = searchRoute3;
                        lifecycleOwner5 = lifecycleOwner4;
                        w0Var = w0Var3;
                    }
                    androidx.compose.runtime.j.j(objArr3, (Function2) searchParentEntry$Content$12$1, i0Var3);
                    zI12 = i0Var3.i(c0Var) | ((i6 <= 4 && i0Var3.i(searchRoute2)) || (i4 & 6) == 4);
                    objU16 = i0Var3.U();
                    if (zI12 || objU16 == w0Var) {
                        objU16 = new SearchParentEntry$Content$13$1(c0Var, searchRoute2, null);
                        i0Var3.t0(objU16);
                    }
                    androidx.compose.runtime.j.g(i0Var3, str8, (Function2) objU16);
                    zI13 = i0Var3.i(lVar4) | ((i6 <= 4 && i0Var3.i(searchRoute2)) || (i4 & 6) == 4);
                    objU17 = i0Var3.U();
                    if (zI13 || objU17 == w0Var) {
                        objU17 = new SearchParentEntry$Content$14$1(lVar4, searchRoute2, null);
                        i0Var3.t0(objU17);
                    }
                    androidx.compose.runtime.j.i(lVar4, str8, (Function2) objU17, i0Var3);
                    zI14 = i0Var3.i(c0Var);
                    objU18 = i0Var3.U();
                    if (zI14 || objU18 == w0Var) {
                        final int i7 = 0;
                        objU18 = new Function1(c0Var) { // from class: in.swiggy.android.compose.search.navigation.r
                            public final /* synthetic */ c0 b;

                            {
                                this.b = c0Var;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i8 = i7;
                                c0 c0Var3 = this.b;
                                androidx.compose.runtime.d0 d0Var = (androidx.compose.runtime.d0) obj;
                                switch (i8) {
                                    case 0:
                                        d0Var.getClass();
                                        return new z(c0Var3, 0);
                                    case 1:
                                        d0Var.getClass();
                                        return new z(c0Var3, 1);
                                    default:
                                        d0Var.getClass();
                                        return new z(c0Var3, 2);
                                }
                            }
                        };
                        i0Var3.t0(objU18);
                    }
                    androidx.compose.runtime.j.e(c0Var.f36350k, (Function1) objU18, i0Var3);
                    zI15 = i0Var3.i(c0Var);
                    objU19 = i0Var3.U();
                    if (zI15 || objU19 == w0Var) {
                        final int i8 = 1;
                        objU19 = new Function1(c0Var) { // from class: in.swiggy.android.compose.search.navigation.r
                            public final /* synthetic */ c0 b;

                            {
                                this.b = c0Var;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i9 = i8;
                                c0 c0Var3 = this.b;
                                androidx.compose.runtime.d0 d0Var = (androidx.compose.runtime.d0) obj;
                                switch (i9) {
                                    case 0:
                                        d0Var.getClass();
                                        return new z(c0Var3, 0);
                                    case 1:
                                        d0Var.getClass();
                                        return new z(c0Var3, 1);
                                    default:
                                        d0Var.getClass();
                                        return new z(c0Var3, 2);
                                }
                            }
                        };
                        i0Var3.t0(objU19);
                    }
                    in.swiggy.android.commonapp.search.compose.result.actions.c cVar = c0Var.f36352m;
                    androidx.compose.runtime.j.e(cVar, (Function1) objU19, i0Var3);
                    zI16 = i0Var3.i(c0Var);
                    objU20 = i0Var3.U();
                    if (zI16 || objU20 == w0Var) {
                        final int i9 = 2;
                        objU20 = new Function1(c0Var) { // from class: in.swiggy.android.compose.search.navigation.r
                            public final /* synthetic */ c0 b;

                            {
                                this.b = c0Var;
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                int i10 = i9;
                                c0 c0Var3 = this.b;
                                androidx.compose.runtime.d0 d0Var = (androidx.compose.runtime.d0) obj;
                                switch (i10) {
                                    case 0:
                                        d0Var.getClass();
                                        return new z(c0Var3, 0);
                                    case 1:
                                        d0Var.getClass();
                                        return new z(c0Var3, 1);
                                    default:
                                        d0Var.getClass();
                                        return new z(c0Var3, 2);
                                }
                            }
                        };
                        i0Var3.t0(objU20);
                    }
                    androidx.compose.runtime.j.e(eVar3, (Function1) objU20, i0Var3);
                    zI17 = i0Var3.i(c0Var) | i0Var3.i(lVar4) | i0Var3.g(h1Var2) | i0Var3.i(jVar) | i0Var3.g(f2Var) | i0Var3.i(lifecycleOwner5);
                    objU21 = i0Var3.U();
                    if (!zI17 || objU21 == w0Var) {
                        jVar2 = jVar;
                        z3 = false;
                        f2Var2 = f2Var;
                        c0 c0Var3 = c0Var;
                        in.swiggy.android.compose.search.state.l lVar5 = lVar4;
                        LifecycleOwner lifecycleOwner11 = lifecycleOwner5;
                        h1Var = h1Var2;
                        objU21 = new androidx.compose.material.z(c0Var3, lifecycleOwner11, lVar5, h1Var, jVar2, f2Var2, 2);
                        c0Var = c0Var3;
                        lifecycleOwner6 = lifecycleOwner11;
                        lVar4 = lVar5;
                        i0Var3.t0(objU21);
                    } else {
                        jVar2 = jVar;
                        z3 = false;
                        f2Var2 = f2Var;
                        lifecycleOwner6 = lifecycleOwner5;
                        h1Var = h1Var2;
                    }
                    androidx.compose.runtime.j.d(lifecycleOwner6, lVar4, (Function1) objU21, i0Var3);
                    lifecycleOwner7 = lifecycleOwner6;
                    lVar = lVar4;
                    Object[] objArr4 = {lifecycleOwner7, lVar, eVar, c0Var.f36350k, a0Var, c0Var.q};
                    a0Var2 = a0Var;
                    boolean zI23 = i0Var3.i(lifecycleOwner7) | i0Var3.i(lVar) | i0Var3.g(f2Var2) | i0Var3.i(jVar2) | i0Var3.i(o2Var);
                    if ((i6 <= 4 && i0Var3.i(searchRoute2)) || (i4 & 6) == 4) {
                    }
                    zI18 = zI23 | z3 | i0Var3.i(a0Var2) | i0Var3.i(c0Var) | i0Var3.i(view);
                    objU22 = i0Var3.U();
                    if (!zI18 || objU22 == w0Var) {
                        w0Var2 = w0Var;
                        i0Var2 = i0Var3;
                        lVar2 = lVar;
                        c0 c0Var4 = c0Var;
                        objU22 = new SearchParentEntry$Content$19$1(lifecycleOwner7, lVar2, rVar, f2Var2, jVar2, o2Var, searchRoute2, a0Var2, c0Var4, view, null);
                        a0Var3 = a0Var2;
                        c0Var = c0Var4;
                        lifecycleOwner8 = lifecycleOwner7;
                        i0Var2.t0(objU22);
                    } else {
                        a0Var3 = a0Var2;
                        w0Var2 = w0Var;
                        lifecycleOwner8 = lifecycleOwner7;
                        i0Var2 = i0Var3;
                        lVar2 = lVar;
                    }
                    androidx.compose.runtime.j.j(objArr4, (Function2) objU22, i0Var2);
                    zI19 = i0Var2.i(lVar2) | i0Var2.i(iVar2) | i0Var2.g(h1VarW) | i0Var2.i(eVar) | i0Var2.i(c0Var) | i0Var2.i(a0Var3);
                    objU23 = i0Var2.U();
                    w0 w0Var4 = w0Var2;
                    if (!zI19 || objU23 == w0Var4) {
                        in.swiggy.android.compose.search.state.l lVar6 = lVar2;
                        a0 a0Var6 = a0Var3;
                        c0 c0Var5 = c0Var;
                        SearchParentEntry$Content$20$1 searchParentEntry$Content$20$1 = new SearchParentEntry$Content$20$1(lVar6, iVar2, eVar, c0Var5, a0Var6, h1VarW, null);
                        iVar = iVar2;
                        c0Var = c0Var5;
                        a0Var3 = a0Var6;
                        lVar2 = lVar6;
                        i0Var2.t0(searchParentEntry$Content$20$1);
                        objU23 = searchParentEntry$Content$20$1;
                    } else {
                        iVar = iVar2;
                    }
                    androidx.compose.runtime.j.h(lVar2, eVar, c0Var.f36348i, (Function2) objU23, i0Var2);
                    Object[] objArr5 = {lifecycleOwner8, lVar2, a0Var3, cVar};
                    zI20 = i0Var2.i(lifecycleOwner8) | i0Var2.i(lVar2) | i0Var2.i(a0Var3) | i0Var2.i(c0Var);
                    objU24 = i0Var2.U();
                    if (!zI20 || objU24 == w0Var4) {
                        a0 a0Var7 = a0Var3;
                        SearchParentEntry$Content$21$1 searchParentEntry$Content$21$1 = new SearchParentEntry$Content$21$1(lifecycleOwner8, lVar2, a0Var7, c0Var, null);
                        a0Var4 = a0Var7;
                        i0Var2.t0(searchParentEntry$Content$21$1);
                        objU24 = searchParentEntry$Content$21$1;
                    } else {
                        a0Var4 = a0Var3;
                    }
                    androidx.compose.runtime.j.j(objArr5, (Function2) objU24, i0Var2);
                    w1 w1VarA = in.swiggy.android.widget.compose.kit.d0.f69864a.a(h1Var);
                    u uVar = new u(lVar2, this, kVar, rVar, function1, gVar, nVar, iVar, a0Var4, fVar3, xVar, zBooleanValue, y2VarCollectAsStateWithLifecycle3, y2VarCollectAsStateWithLifecycle4, y2VarCollectAsStateWithLifecycle5, y2VarCollectAsStateWithLifecycle6, y2VarCollectAsStateWithLifecycle7, y2VarCollectAsStateWithLifecycle8, y2VarCollectAsStateWithLifecycle9, y2VarCollectAsStateWithLifecycle11, y2VarCollectAsStateWithLifecycle12, y2VarCollectAsStateWithLifecycle13, y2VarCollectAsStateWithLifecycle14, y2VarCollectAsStateWithLifecycle15, y2VarCollectAsStateWithLifecycle, y2VarCollectAsStateWithLifecycle16, y2VarCollectAsStateWithLifecycle2, y2VarCollectAsStateWithLifecycle17, jVar3, fVar, searchRoute, 2);
                    c0Var2 = this;
                    fVar2 = fVar;
                    searchRoute3 = searchRoute;
                    i0Var = i0Var2;
                    androidx.compose.runtime.j.a(w1VarA, androidx.compose.runtime.internal.g.d(-1700422788, uVar, i0Var), i0Var, 56);
                } else {
                    lifecycleOwner4 = lifecycleOwner3;
                }
                z2 = true;
                zI11 = zI22 | z2 | i0Var3.i(o2Var);
                Object objU38 = i0Var3.U();
                if (zI11) {
                    w0Var = w0Var3;
                    LifecycleOwner lifecycleOwner12 = lifecycleOwner4;
                    searchParentEntry$Content$12$1 = new SearchParentEntry$Content$12$1(lifecycleOwner12, lVar4, c0Var, searchRoute3, o2Var, null);
                    lifecycleOwner5 = lifecycleOwner12;
                    searchRoute2 = searchRoute3;
                    i0Var3.t0(searchParentEntry$Content$12$1);
                } else {
                    w0Var = w0Var3;
                    LifecycleOwner lifecycleOwner13 = lifecycleOwner4;
                    searchParentEntry$Content$12$1 = new SearchParentEntry$Content$12$1(lifecycleOwner13, lVar4, c0Var, searchRoute3, o2Var, null);
                    lifecycleOwner5 = lifecycleOwner13;
                    searchRoute2 = searchRoute3;
                    i0Var3.t0(searchParentEntry$Content$12$1);
                }
                androidx.compose.runtime.j.j(objArr3, (Function2) searchParentEntry$Content$12$1, i0Var3);
                zI12 = i0Var3.i(c0Var) | ((i6 <= 4 && i0Var3.i(searchRoute2)) || (i4 & 6) == 4);
                objU16 = i0Var3.U();
                if (zI12) {
                    objU16 = new SearchParentEntry$Content$13$1(c0Var, searchRoute2, null);
                    i0Var3.t0(objU16);
                } else {
                    objU16 = new SearchParentEntry$Content$13$1(c0Var, searchRoute2, null);
                    i0Var3.t0(objU16);
                }
                androidx.compose.runtime.j.g(i0Var3, str8, (Function2) objU16);
                zI13 = i0Var3.i(lVar4) | ((i6 <= 4 && i0Var3.i(searchRoute2)) || (i4 & 6) == 4);
                objU17 = i0Var3.U();
                if (zI13) {
                    objU17 = new SearchParentEntry$Content$14$1(lVar4, searchRoute2, null);
                    i0Var3.t0(objU17);
                } else {
                    objU17 = new SearchParentEntry$Content$14$1(lVar4, searchRoute2, null);
                    i0Var3.t0(objU17);
                }
                androidx.compose.runtime.j.i(lVar4, str8, (Function2) objU17, i0Var3);
                zI14 = i0Var3.i(c0Var);
                objU18 = i0Var3.U();
                if (zI14) {
                    final int i10 = 0;
                    objU18 = new Function1(c0Var) { // from class: in.swiggy.android.compose.search.navigation.r
                        public final /* synthetic */ c0 b;

                        {
                            this.b = c0Var;
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i11 = i10;
                            c0 c0Var6 = this.b;
                            androidx.compose.runtime.d0 d0Var = (androidx.compose.runtime.d0) obj;
                            switch (i11) {
                                case 0:
                                    d0Var.getClass();
                                    return new z(c0Var6, 0);
                                case 1:
                                    d0Var.getClass();
                                    return new z(c0Var6, 1);
                                default:
                                    d0Var.getClass();
                                    return new z(c0Var6, 2);
                            }
                        }
                    };
                    i0Var3.t0(objU18);
                } else {
                    final int i11 = 0;
                    objU18 = new Function1(c0Var) { // from class: in.swiggy.android.compose.search.navigation.r
                        public final /* synthetic */ c0 b;

                        {
                            this.b = c0Var;
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i12 = i11;
                            c0 c0Var6 = this.b;
                            androidx.compose.runtime.d0 d0Var = (androidx.compose.runtime.d0) obj;
                            switch (i12) {
                                case 0:
                                    d0Var.getClass();
                                    return new z(c0Var6, 0);
                                case 1:
                                    d0Var.getClass();
                                    return new z(c0Var6, 1);
                                default:
                                    d0Var.getClass();
                                    return new z(c0Var6, 2);
                            }
                        }
                    };
                    i0Var3.t0(objU18);
                }
                androidx.compose.runtime.j.e(c0Var.f36350k, (Function1) objU18, i0Var3);
                zI15 = i0Var3.i(c0Var);
                objU19 = i0Var3.U();
                if (zI15) {
                    final int i12 = 1;
                    objU19 = new Function1(c0Var) { // from class: in.swiggy.android.compose.search.navigation.r
                        public final /* synthetic */ c0 b;

                        {
                            this.b = c0Var;
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i13 = i12;
                            c0 c0Var6 = this.b;
                            androidx.compose.runtime.d0 d0Var = (androidx.compose.runtime.d0) obj;
                            switch (i13) {
                                case 0:
                                    d0Var.getClass();
                                    return new z(c0Var6, 0);
                                case 1:
                                    d0Var.getClass();
                                    return new z(c0Var6, 1);
                                default:
                                    d0Var.getClass();
                                    return new z(c0Var6, 2);
                            }
                        }
                    };
                    i0Var3.t0(objU19);
                } else {
                    final int i13 = 1;
                    objU19 = new Function1(c0Var) { // from class: in.swiggy.android.compose.search.navigation.r
                        public final /* synthetic */ c0 b;

                        {
                            this.b = c0Var;
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i14 = i13;
                            c0 c0Var6 = this.b;
                            androidx.compose.runtime.d0 d0Var = (androidx.compose.runtime.d0) obj;
                            switch (i14) {
                                case 0:
                                    d0Var.getClass();
                                    return new z(c0Var6, 0);
                                case 1:
                                    d0Var.getClass();
                                    return new z(c0Var6, 1);
                                default:
                                    d0Var.getClass();
                                    return new z(c0Var6, 2);
                            }
                        }
                    };
                    i0Var3.t0(objU19);
                }
                in.swiggy.android.commonapp.search.compose.result.actions.c cVar2 = c0Var.f36352m;
                androidx.compose.runtime.j.e(cVar2, (Function1) objU19, i0Var3);
                zI16 = i0Var3.i(c0Var);
                objU20 = i0Var3.U();
                if (zI16) {
                    final int i14 = 2;
                    objU20 = new Function1(c0Var) { // from class: in.swiggy.android.compose.search.navigation.r
                        public final /* synthetic */ c0 b;

                        {
                            this.b = c0Var;
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i15 = i14;
                            c0 c0Var6 = this.b;
                            androidx.compose.runtime.d0 d0Var = (androidx.compose.runtime.d0) obj;
                            switch (i15) {
                                case 0:
                                    d0Var.getClass();
                                    return new z(c0Var6, 0);
                                case 1:
                                    d0Var.getClass();
                                    return new z(c0Var6, 1);
                                default:
                                    d0Var.getClass();
                                    return new z(c0Var6, 2);
                            }
                        }
                    };
                    i0Var3.t0(objU20);
                } else {
                    final int i15 = 2;
                    objU20 = new Function1(c0Var) { // from class: in.swiggy.android.compose.search.navigation.r
                        public final /* synthetic */ c0 b;

                        {
                            this.b = c0Var;
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            int i16 = i15;
                            c0 c0Var6 = this.b;
                            androidx.compose.runtime.d0 d0Var = (androidx.compose.runtime.d0) obj;
                            switch (i16) {
                                case 0:
                                    d0Var.getClass();
                                    return new z(c0Var6, 0);
                                case 1:
                                    d0Var.getClass();
                                    return new z(c0Var6, 1);
                                default:
                                    d0Var.getClass();
                                    return new z(c0Var6, 2);
                            }
                        }
                    };
                    i0Var3.t0(objU20);
                }
                androidx.compose.runtime.j.e(eVar3, (Function1) objU20, i0Var3);
                zI17 = i0Var3.i(c0Var) | i0Var3.i(lVar4) | i0Var3.g(h1Var2) | i0Var3.i(jVar) | i0Var3.g(f2Var) | i0Var3.i(lifecycleOwner5);
                objU21 = i0Var3.U();
                if (zI17) {
                    jVar2 = jVar;
                    z3 = false;
                    f2Var2 = f2Var;
                    c0 c0Var6 = c0Var;
                    in.swiggy.android.compose.search.state.l lVar7 = lVar4;
                    LifecycleOwner lifecycleOwner14 = lifecycleOwner5;
                    h1Var = h1Var2;
                    objU21 = new androidx.compose.material.z(c0Var6, lifecycleOwner14, lVar7, h1Var, jVar2, f2Var2, 2);
                    c0Var = c0Var6;
                    lifecycleOwner6 = lifecycleOwner14;
                    lVar4 = lVar7;
                    i0Var3.t0(objU21);
                } else {
                    jVar2 = jVar;
                    z3 = false;
                    f2Var2 = f2Var;
                    c0 c0Var7 = c0Var;
                    in.swiggy.android.compose.search.state.l lVar8 = lVar4;
                    LifecycleOwner lifecycleOwner15 = lifecycleOwner5;
                    h1Var = h1Var2;
                    objU21 = new androidx.compose.material.z(c0Var7, lifecycleOwner15, lVar8, h1Var, jVar2, f2Var2, 2);
                    c0Var = c0Var7;
                    lifecycleOwner6 = lifecycleOwner15;
                    lVar4 = lVar8;
                    i0Var3.t0(objU21);
                }
                androidx.compose.runtime.j.d(lifecycleOwner6, lVar4, (Function1) objU21, i0Var3);
                lifecycleOwner7 = lifecycleOwner6;
                lVar = lVar4;
                Object[] objArr6 = {lifecycleOwner7, lVar, eVar, c0Var.f36350k, a0Var, c0Var.q};
                a0Var2 = a0Var;
                boolean zI24 = i0Var3.i(lifecycleOwner7) | i0Var3.i(lVar) | i0Var3.g(f2Var2) | i0Var3.i(jVar2) | i0Var3.i(o2Var);
                z3 = i6 <= 4 ? true : true;
                zI18 = zI24 | z3 | i0Var3.i(a0Var2) | i0Var3.i(c0Var) | i0Var3.i(view);
                objU22 = i0Var3.U();
                if (zI18) {
                    w0Var2 = w0Var;
                    i0Var2 = i0Var3;
                    lVar2 = lVar;
                    c0 c0Var8 = c0Var;
                    objU22 = new SearchParentEntry$Content$19$1(lifecycleOwner7, lVar2, rVar, f2Var2, jVar2, o2Var, searchRoute2, a0Var2, c0Var8, view, null);
                    a0Var3 = a0Var2;
                    c0Var = c0Var8;
                    lifecycleOwner8 = lifecycleOwner7;
                    i0Var2.t0(objU22);
                } else {
                    w0Var2 = w0Var;
                    i0Var2 = i0Var3;
                    lVar2 = lVar;
                    c0 c0Var9 = c0Var;
                    objU22 = new SearchParentEntry$Content$19$1(lifecycleOwner7, lVar2, rVar, f2Var2, jVar2, o2Var, searchRoute2, a0Var2, c0Var9, view, null);
                    a0Var3 = a0Var2;
                    c0Var = c0Var9;
                    lifecycleOwner8 = lifecycleOwner7;
                    i0Var2.t0(objU22);
                }
                androidx.compose.runtime.j.j(objArr6, (Function2) objU22, i0Var2);
                zI19 = i0Var2.i(lVar2) | i0Var2.i(iVar2) | i0Var2.g(h1VarW) | i0Var2.i(eVar) | i0Var2.i(c0Var) | i0Var2.i(a0Var3);
                objU23 = i0Var2.U();
                w0 w0Var5 = w0Var2;
                if (zI19) {
                    in.swiggy.android.compose.search.state.l lVar9 = lVar2;
                    a0 a0Var8 = a0Var3;
                    c0 c0Var10 = c0Var;
                    SearchParentEntry$Content$20$1 searchParentEntry$Content$20$2 = new SearchParentEntry$Content$20$1(lVar9, iVar2, eVar, c0Var10, a0Var8, h1VarW, null);
                    iVar = iVar2;
                    c0Var = c0Var10;
                    a0Var3 = a0Var8;
                    lVar2 = lVar9;
                    i0Var2.t0(searchParentEntry$Content$20$2);
                    objU23 = searchParentEntry$Content$20$2;
                } else {
                    in.swiggy.android.compose.search.state.l lVar10 = lVar2;
                    a0 a0Var9 = a0Var3;
                    c0 c0Var11 = c0Var;
                    SearchParentEntry$Content$20$1 searchParentEntry$Content$20$3 = new SearchParentEntry$Content$20$1(lVar10, iVar2, eVar, c0Var11, a0Var9, h1VarW, null);
                    iVar = iVar2;
                    c0Var = c0Var11;
                    a0Var3 = a0Var9;
                    lVar2 = lVar10;
                    i0Var2.t0(searchParentEntry$Content$20$3);
                    objU23 = searchParentEntry$Content$20$3;
                }
                androidx.compose.runtime.j.h(lVar2, eVar, c0Var.f36348i, (Function2) objU23, i0Var2);
                Object[] objArr7 = {lifecycleOwner8, lVar2, a0Var3, cVar2};
                zI20 = i0Var2.i(lifecycleOwner8) | i0Var2.i(lVar2) | i0Var2.i(a0Var3) | i0Var2.i(c0Var);
                objU24 = i0Var2.U();
                if (zI20) {
                    a0 a0Var10 = a0Var3;
                    SearchParentEntry$Content$21$1 searchParentEntry$Content$21$2 = new SearchParentEntry$Content$21$1(lifecycleOwner8, lVar2, a0Var10, c0Var, null);
                    a0Var4 = a0Var10;
                    i0Var2.t0(searchParentEntry$Content$21$2);
                    objU24 = searchParentEntry$Content$21$2;
                } else {
                    a0 a0Var11 = a0Var3;
                    SearchParentEntry$Content$21$1 searchParentEntry$Content$21$3 = new SearchParentEntry$Content$21$1(lifecycleOwner8, lVar2, a0Var11, c0Var, null);
                    a0Var4 = a0Var11;
                    i0Var2.t0(searchParentEntry$Content$21$3);
                    objU24 = searchParentEntry$Content$21$3;
                }
                androidx.compose.runtime.j.j(objArr7, (Function2) objU24, i0Var2);
                w1 w1VarA2 = in.swiggy.android.widget.compose.kit.d0.f69864a.a(h1Var);
                u uVar2 = new u(lVar2, this, kVar, rVar, function1, gVar, nVar, iVar, a0Var4, fVar3, xVar, zBooleanValue, y2VarCollectAsStateWithLifecycle3, y2VarCollectAsStateWithLifecycle4, y2VarCollectAsStateWithLifecycle5, y2VarCollectAsStateWithLifecycle6, y2VarCollectAsStateWithLifecycle7, y2VarCollectAsStateWithLifecycle8, y2VarCollectAsStateWithLifecycle9, y2VarCollectAsStateWithLifecycle11, y2VarCollectAsStateWithLifecycle12, y2VarCollectAsStateWithLifecycle13, y2VarCollectAsStateWithLifecycle14, y2VarCollectAsStateWithLifecycle15, y2VarCollectAsStateWithLifecycle, y2VarCollectAsStateWithLifecycle16, y2VarCollectAsStateWithLifecycle2, y2VarCollectAsStateWithLifecycle17, jVar3, fVar, searchRoute, 2);
                c0Var2 = this;
                fVar2 = fVar;
                searchRoute3 = searchRoute;
                i0Var = i0Var2;
                androidx.compose.runtime.j.a(w1VarA2, androidx.compose.runtime.internal.g.d(-1700422788, uVar2, i0Var), i0Var, 56);
            } else {
                lifecycleOwner = lifecycleOwner9;
            }
            z = true;
            zG = i0Var3.g(e1Var2) | z;
            objU = i0Var3.U();
            if (zG) {
                e1Var = ((f1) y2VarCollectAsStateWithLifecycle3.getValue()).b;
                searchRoute3.getClass();
                e1Var.getClass();
                if (e1Var.equals(b1.f36082a)) {
                    str = "presearch";
                } else if (e1Var.equals(d1.f36088a)) {
                    str = "autosuggest";
                } else {
                    if (!e1Var.equals(c1.f36085a)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    str = "results";
                }
                MapBuilder mapBuilder3 = new MapBuilder();
                mapBuilder3.put("compose_show_chrome", Boolean.FALSE);
                MapBuilder mapBuilderB2 = mapBuilder3.b();
                mapBuilder = new MapBuilder();
                mapBuilder.put("search_surface", str);
                str2 = searchRoute3.b;
                searchResultDeeplinkData = searchRoute3.f34589f;
                if (StringsKt.T(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    mapBuilder.put("screen_source", str2);
                }
                str3 = searchRoute3.f34585a;
                if (StringsKt.T(str3)) {
                    str3 = null;
                }
                if (str3 != null) {
                    mapBuilder.put("launch_query", str3);
                }
                if (searchResultDeeplinkData != null) {
                    if (StringsKt.T(str6)) {
                        str6 = null;
                    }
                    if (str6 != null) {
                        mapBuilder.put("submit_action", str6);
                    }
                }
                if (searchResultDeeplinkData != null) {
                    if (StringsKt.T(str5)) {
                        str5 = null;
                    }
                    if (str5 != null) {
                        mapBuilder.put("entity_type", str5);
                    }
                }
                if (searchResultDeeplinkData != null) {
                    if (StringsKt.T(str4)) {
                        str4 = null;
                    }
                    if (str4 != null) {
                        mapBuilder.put("category", str4);
                    }
                }
                objU = new in.swiggy.android.compose.search.screen.k(mapBuilderB2, mapBuilder.b());
                i0Var3.t0(objU);
            } else {
                e1Var = ((f1) y2VarCollectAsStateWithLifecycle3.getValue()).b;
                searchRoute3.getClass();
                e1Var.getClass();
                if (e1Var.equals(b1.f36082a)) {
                    str = "presearch";
                } else if (e1Var.equals(d1.f36088a)) {
                    str = "autosuggest";
                } else {
                    if (!e1Var.equals(c1.f36085a)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    str = "results";
                }
                MapBuilder mapBuilder4 = new MapBuilder();
                mapBuilder4.put("compose_show_chrome", Boolean.FALSE);
                MapBuilder mapBuilderB3 = mapBuilder4.b();
                mapBuilder = new MapBuilder();
                mapBuilder.put("search_surface", str);
                str2 = searchRoute3.b;
                searchResultDeeplinkData = searchRoute3.f34589f;
                if (StringsKt.T(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    mapBuilder.put("screen_source", str2);
                }
                str3 = searchRoute3.f34585a;
                if (StringsKt.T(str3)) {
                    str3 = null;
                }
                if (str3 != null) {
                    mapBuilder.put("launch_query", str3);
                }
                if (searchResultDeeplinkData != null) {
                    if (StringsKt.T(str6)) {
                        str6 = null;
                    }
                    if (str6 != null) {
                        mapBuilder.put("submit_action", str6);
                    }
                }
                if (searchResultDeeplinkData != null) {
                    if (StringsKt.T(str5)) {
                        str5 = null;
                    }
                    if (str5 != null) {
                        mapBuilder.put("entity_type", str5);
                    }
                }
                if (searchResultDeeplinkData != null) {
                    if (StringsKt.T(str4)) {
                        str4 = null;
                    }
                    if (str4 != null) {
                        mapBuilder.put("category", str4);
                    }
                }
                objU = new in.swiggy.android.compose.search.screen.k(mapBuilderB3, mapBuilder.b());
                i0Var3.t0(objU);
            }
            in.swiggy.android.compose.search.screen.k kVar2 = (in.swiggy.android.compose.search.screen.k) objU;
            zG2 = i0Var3.g(((f1) y2VarCollectAsStateWithLifecycle3.getValue()).f36103i) | i0Var3.g(yVar3);
            objU2 = i0Var3.U();
            if (zG2) {
                if (yVar3 != null) {
                    yVarA = in.swiggy.android.compose.search.result.y.a(yVar3, ((f1) y2VarCollectAsStateWithLifecycle3.getValue()).f36103i);
                } else {
                    yVarA = null;
                }
                i0Var3.t0(yVarA);
                objU2 = yVarA;
            } else {
                if (yVar3 != null) {
                    yVarA = in.swiggy.android.compose.search.result.y.a(yVar3, ((f1) y2VarCollectAsStateWithLifecycle3.getValue()).f36103i);
                } else {
                    yVarA = null;
                }
                i0Var3.t0(yVarA);
                objU2 = yVarA;
            }
            yVar = (in.swiggy.android.compose.search.result.y) objU2;
            zG3 = ((i6 <= 4 && i0Var3.g(searchRoute3)) || (i4 & 6) == 4) | i0Var3.g(function1) | i0Var3.g(yVar);
            objU3 = i0Var3.U();
            if (zG3) {
                objU3 = new j(searchRoute3, function1, yVar);
                i0Var3.t0(objU3);
            } else {
                objU3 = new j(searchRoute3, function1, yVar);
                i0Var3.t0(objU3);
            }
            j jVar4 = (j) objU3;
            zI = i0Var3.i(lVar4) | i0Var3.i(a0Var5);
            objU4 = i0Var3.U();
            if (zI) {
                objU4 = new androidx.navigation.p0(25, lVar4, a0Var5);
                i0Var3.t0(objU4);
            } else {
                objU4 = new androidx.navigation.p0(25, lVar4, a0Var5);
                i0Var3.t0(objU4);
            }
            androidx.compose.runtime.j.d(lVar4, a0Var5, (Function1) objU4, i0Var3);
            f0Var = ((f1) y2VarCollectAsStateWithLifecycle3.getValue()).f36101g;
            objU5 = i0Var3.U();
            if (objU5 == w0Var3) {
                objU5 = androidx.compose.runtime.t.n(Long.MIN_VALUE);
                i0Var3.t0(objU5);
            }
            u2Var = (u2) objU5;
            if (f0Var != null) {
                lValueOf = Long.valueOf(f0Var.f36591a);
            } else {
                lValueOf = null;
            }
            zI2 = i0Var3.i(f0Var) | i0Var3.i(hVar2) | i0Var3.i(xVar2);
            objU6 = i0Var3.U();
            if (zI2) {
                objU6 = new SearchParentEntry$Content$2$1(f0Var, hVar2, xVar2, u2Var, null);
                xVar = xVar2;
                i0Var3.t0(objU6);
            } else {
                objU6 = new SearchParentEntry$Content$2$1(f0Var, hVar2, xVar2, u2Var, null);
                xVar = xVar2;
                i0Var3.t0(objU6);
            }
            androidx.compose.runtime.j.h(hVar2, xVar, lValueOf, (Function2) objU6, i0Var3);
            e1 e1Var5 = ((f1) y2VarCollectAsStateWithLifecycle3.getValue()).b;
            zI3 = i0Var3.i(hVar2) | i0Var3.g(y2VarCollectAsStateWithLifecycle3);
            objU7 = i0Var3.U();
            if (zI3) {
                objU7 = new SearchParentEntry$Content$3$1(hVar2, y2VarCollectAsStateWithLifecycle3, null);
                i0Var3.t0(objU7);
            } else {
                objU7 = new SearchParentEntry$Content$3$1(hVar2, y2VarCollectAsStateWithLifecycle3, null);
                i0Var3.t0(objU7);
            }
            androidx.compose.runtime.j.i(hVar2, e1Var5, (Function2) objU7, i0Var3);
            in.swiggy.android.compose.mrocart.a aVar7 = (in.swiggy.android.compose.mrocart.a) y2VarCollectAsStateWithLifecycle10.getValue();
            zI4 = i0Var3.i(xVar) | i0Var3.g(y2VarCollectAsStateWithLifecycle10);
            objU8 = i0Var3.U();
            if (zI4) {
                objU8 = new SearchParentEntry$Content$4$1(xVar, y2VarCollectAsStateWithLifecycle10, null);
                i0Var3.t0(objU8);
            } else {
                objU8 = new SearchParentEntry$Content$4$1(xVar, y2VarCollectAsStateWithLifecycle10, null);
                i0Var3.t0(objU8);
            }
            androidx.compose.runtime.j.i(xVar, aVar7, (Function2) objU8, i0Var3);
            e1 e1Var6 = ((f1) y2VarCollectAsStateWithLifecycle3.getValue()).b;
            zI5 = i0Var3.i(xVar) | i0Var3.g(y2VarCollectAsStateWithLifecycle3);
            objU9 = i0Var3.U();
            if (zI5) {
                objU9 = new SearchParentEntry$Content$5$1(xVar, y2VarCollectAsStateWithLifecycle3, null);
                i0Var3.t0(objU9);
            } else {
                objU9 = new SearchParentEntry$Content$5$1(xVar, y2VarCollectAsStateWithLifecycle3, null);
                i0Var3.t0(objU9);
            }
            androidx.compose.runtime.j.i(xVar, e1Var6, (Function2) objU9, i0Var3);
            Boolean boolValueOf4 = Boolean.valueOf(((in.swiggy.android.compose.mrocart.t) y2VarCollectAsStateWithLifecycle2.getValue()).f33806a);
            Boolean boolValueOf5 = Boolean.valueOf(((in.swiggy.android.compose.mrocart.t) y2VarCollectAsStateWithLifecycle2.getValue()).f33808d);
            zG4 = i0Var3.g(y2VarCollectAsStateWithLifecycle2) | i0Var3.i(xVar);
            objU10 = i0Var3.U();
            if (zG4) {
                objU10 = new SearchParentEntry$Content$6$1(xVar, y2VarCollectAsStateWithLifecycle2, null);
                i0Var3.t0(objU10);
            } else {
                objU10 = new SearchParentEntry$Content$6$1(xVar, y2VarCollectAsStateWithLifecycle2, null);
                i0Var3.t0(objU10);
            }
            androidx.compose.runtime.j.h(xVar, boolValueOf4, boolValueOf5, (Function2) objU10, i0Var3);
            Boolean boolValueOf6 = Boolean.valueOf(((in.swiggy.android.compose.mrocart.t) y2VarCollectAsStateWithLifecycle2.getValue()).f33806a);
            zI6 = i0Var3.i(hVar2) | i0Var3.g(y2VarCollectAsStateWithLifecycle2);
            objU11 = i0Var3.U();
            if (zI6) {
                objU11 = new SearchParentEntry$Content$7$1(hVar2, y2VarCollectAsStateWithLifecycle2, null);
                i0Var3.t0(objU11);
            } else {
                objU11 = new SearchParentEntry$Content$7$1(hVar2, y2VarCollectAsStateWithLifecycle2, null);
                i0Var3.t0(objU11);
            }
            androidx.compose.runtime.j.i(hVar2, boolValueOf6, (Function2) objU11, i0Var3);
            zI7 = i0Var3.i(hVar2);
            objU12 = i0Var3.U();
            if (zI7) {
                objU12 = new q(hVar2, 0);
                i0Var3.t0(objU12);
            } else {
                objU12 = new q(hVar2, 0);
                i0Var3.t0(objU12);
            }
            androidx.compose.runtime.j.e(hVar2, (Function1) objU12, i0Var3);
            zI8 = i0Var3.i(xVar);
            objU13 = i0Var3.U();
            if (zI8) {
                objU13 = new q(xVar, 1);
                i0Var3.t0(objU13);
            } else {
                objU13 = new q(xVar, 1);
                i0Var3.t0(objU13);
            }
            androidx.compose.runtime.j.e(xVar, (Function1) objU13, i0Var3);
            in.swiggy.android.compose.mrocart.h.a(xVar, i0Var3, 8);
            lifecycleOwner2 = lifecycleOwner;
            objArr = new Object[]{lifecycleOwner2, lVar4, this.f36351l, a0Var5};
            zI9 = i0Var3.i(lVar4) | i0Var3.i(lifecycleOwner2) | i0Var3.i(this) | i0Var3.i(a0Var5);
            Object objU39 = i0Var3.U();
            if (zI9) {
                objArr2 = objArr;
                c0Var = this;
                aVar = new androidx.compose.animation.core.a(lVar4, lifecycleOwner2, c0Var, a0Var5, 9);
                lVar4 = lVar4;
                lifecycleOwner3 = lifecycleOwner2;
                a0Var = a0Var5;
                i0Var3.t0(aVar);
            } else {
                objArr2 = objArr;
                c0Var = this;
                aVar = new androidx.compose.animation.core.a(lVar4, lifecycleOwner2, c0Var, a0Var5, 9);
                lVar4 = lVar4;
                lifecycleOwner3 = lifecycleOwner2;
                a0Var = a0Var5;
                i0Var3.t0(aVar);
            }
            androidx.compose.runtime.j.f(objArr2, (Function1) aVar, i0Var3);
            eVar = (in.swiggy.android.compose.navigation.e) i0Var3.k(in.swiggy.android.compose.navigation.f.f33843a);
            o2Var = (o2) i0Var3.k(s1.f35548a);
            objU14 = i0Var3.U();
            if (objU14 == w0Var3) {
                objU14 = defpackage.w.d(i0Var3);
            }
            rVar = (androidx.compose.ui.focus.r) objU14;
            jVar = (androidx.compose.ui.focus.j) i0Var3.k(i1.f8067i);
            f2Var = (f2) i0Var3.k(i1.q);
            view = (View) i0Var3.k(AndroidCompositionLocals_androidKt.f7936f);
            h1VarW = androidx.compose.runtime.t.w(searchRoute3, i0Var3);
            zI10 = i0Var3.i(lVar4);
            objU15 = i0Var3.U();
            if (zI10) {
                objU15 = new SearchParentEntry$Content$11$1(lVar4, null);
                i0Var3.t0(objU15);
            } else {
                objU15 = new SearchParentEntry$Content$11$1(lVar4, null);
                i0Var3.t0(objU15);
            }
            androidx.compose.runtime.j.i(lVar4, view, (Function2) objU15, i0Var3);
            String str9 = searchRoute3.f34591h;
            String str10 = searchRoute3.f34590g;
            Object[] objArr8 = {lVar4, lifecycleOwner3, o2Var, str9};
            boolean zI25 = i0Var3.i(lifecycleOwner3) | i0Var3.i(lVar4) | i0Var3.i(c0Var);
            if (i6 > 4) {
                lifecycleOwner4 = lifecycleOwner3;
                if ((i4 & 6) != 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                lifecycleOwner4 = lifecycleOwner3;
                if ((i4 & 6) != 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            zI11 = zI25 | z2 | i0Var3.i(o2Var);
            Object objU310 = i0Var3.U();
            if (zI11) {
                w0Var = w0Var3;
                LifecycleOwner lifecycleOwner16 = lifecycleOwner4;
                searchParentEntry$Content$12$1 = new SearchParentEntry$Content$12$1(lifecycleOwner16, lVar4, c0Var, searchRoute3, o2Var, null);
                lifecycleOwner5 = lifecycleOwner16;
                searchRoute2 = searchRoute3;
                i0Var3.t0(searchParentEntry$Content$12$1);
            } else {
                w0Var = w0Var3;
                LifecycleOwner lifecycleOwner17 = lifecycleOwner4;
                searchParentEntry$Content$12$1 = new SearchParentEntry$Content$12$1(lifecycleOwner17, lVar4, c0Var, searchRoute3, o2Var, null);
                lifecycleOwner5 = lifecycleOwner17;
                searchRoute2 = searchRoute3;
                i0Var3.t0(searchParentEntry$Content$12$1);
            }
            androidx.compose.runtime.j.j(objArr8, (Function2) searchParentEntry$Content$12$1, i0Var3);
            zI12 = i0Var3.i(c0Var) | ((i6 <= 4 && i0Var3.i(searchRoute2)) || (i4 & 6) == 4);
            objU16 = i0Var3.U();
            if (zI12) {
                objU16 = new SearchParentEntry$Content$13$1(c0Var, searchRoute2, null);
                i0Var3.t0(objU16);
            } else {
                objU16 = new SearchParentEntry$Content$13$1(c0Var, searchRoute2, null);
                i0Var3.t0(objU16);
            }
            androidx.compose.runtime.j.g(i0Var3, str10, (Function2) objU16);
            zI13 = i0Var3.i(lVar4) | ((i6 <= 4 && i0Var3.i(searchRoute2)) || (i4 & 6) == 4);
            objU17 = i0Var3.U();
            if (zI13) {
                objU17 = new SearchParentEntry$Content$14$1(lVar4, searchRoute2, null);
                i0Var3.t0(objU17);
            } else {
                objU17 = new SearchParentEntry$Content$14$1(lVar4, searchRoute2, null);
                i0Var3.t0(objU17);
            }
            androidx.compose.runtime.j.i(lVar4, str10, (Function2) objU17, i0Var3);
            zI14 = i0Var3.i(c0Var);
            objU18 = i0Var3.U();
            if (zI14) {
                final int i16 = 0;
                objU18 = new Function1(c0Var) { // from class: in.swiggy.android.compose.search.navigation.r
                    public final /* synthetic */ c0 b;

                    {
                        this.b = c0Var;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i17 = i16;
                        c0 c0Var12 = this.b;
                        androidx.compose.runtime.d0 d0Var = (androidx.compose.runtime.d0) obj;
                        switch (i17) {
                            case 0:
                                d0Var.getClass();
                                return new z(c0Var12, 0);
                            case 1:
                                d0Var.getClass();
                                return new z(c0Var12, 1);
                            default:
                                d0Var.getClass();
                                return new z(c0Var12, 2);
                        }
                    }
                };
                i0Var3.t0(objU18);
            } else {
                final int i17 = 0;
                objU18 = new Function1(c0Var) { // from class: in.swiggy.android.compose.search.navigation.r
                    public final /* synthetic */ c0 b;

                    {
                        this.b = c0Var;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i18 = i17;
                        c0 c0Var12 = this.b;
                        androidx.compose.runtime.d0 d0Var = (androidx.compose.runtime.d0) obj;
                        switch (i18) {
                            case 0:
                                d0Var.getClass();
                                return new z(c0Var12, 0);
                            case 1:
                                d0Var.getClass();
                                return new z(c0Var12, 1);
                            default:
                                d0Var.getClass();
                                return new z(c0Var12, 2);
                        }
                    }
                };
                i0Var3.t0(objU18);
            }
            androidx.compose.runtime.j.e(c0Var.f36350k, (Function1) objU18, i0Var3);
            zI15 = i0Var3.i(c0Var);
            objU19 = i0Var3.U();
            if (zI15) {
                final int i18 = 1;
                objU19 = new Function1(c0Var) { // from class: in.swiggy.android.compose.search.navigation.r
                    public final /* synthetic */ c0 b;

                    {
                        this.b = c0Var;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i19 = i18;
                        c0 c0Var12 = this.b;
                        androidx.compose.runtime.d0 d0Var = (androidx.compose.runtime.d0) obj;
                        switch (i19) {
                            case 0:
                                d0Var.getClass();
                                return new z(c0Var12, 0);
                            case 1:
                                d0Var.getClass();
                                return new z(c0Var12, 1);
                            default:
                                d0Var.getClass();
                                return new z(c0Var12, 2);
                        }
                    }
                };
                i0Var3.t0(objU19);
            } else {
                final int i19 = 1;
                objU19 = new Function1(c0Var) { // from class: in.swiggy.android.compose.search.navigation.r
                    public final /* synthetic */ c0 b;

                    {
                        this.b = c0Var;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i110 = i19;
                        c0 c0Var12 = this.b;
                        androidx.compose.runtime.d0 d0Var = (androidx.compose.runtime.d0) obj;
                        switch (i110) {
                            case 0:
                                d0Var.getClass();
                                return new z(c0Var12, 0);
                            case 1:
                                d0Var.getClass();
                                return new z(c0Var12, 1);
                            default:
                                d0Var.getClass();
                                return new z(c0Var12, 2);
                        }
                    }
                };
                i0Var3.t0(objU19);
            }
            in.swiggy.android.commonapp.search.compose.result.actions.c cVar3 = c0Var.f36352m;
            androidx.compose.runtime.j.e(cVar3, (Function1) objU19, i0Var3);
            zI16 = i0Var3.i(c0Var);
            objU20 = i0Var3.U();
            if (zI16) {
                final int i110 = 2;
                objU20 = new Function1(c0Var) { // from class: in.swiggy.android.compose.search.navigation.r
                    public final /* synthetic */ c0 b;

                    {
                        this.b = c0Var;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i111 = i110;
                        c0 c0Var12 = this.b;
                        androidx.compose.runtime.d0 d0Var = (androidx.compose.runtime.d0) obj;
                        switch (i111) {
                            case 0:
                                d0Var.getClass();
                                return new z(c0Var12, 0);
                            case 1:
                                d0Var.getClass();
                                return new z(c0Var12, 1);
                            default:
                                d0Var.getClass();
                                return new z(c0Var12, 2);
                        }
                    }
                };
                i0Var3.t0(objU20);
            } else {
                final int i111 = 2;
                objU20 = new Function1(c0Var) { // from class: in.swiggy.android.compose.search.navigation.r
                    public final /* synthetic */ c0 b;

                    {
                        this.b = c0Var;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i112 = i111;
                        c0 c0Var12 = this.b;
                        androidx.compose.runtime.d0 d0Var = (androidx.compose.runtime.d0) obj;
                        switch (i112) {
                            case 0:
                                d0Var.getClass();
                                return new z(c0Var12, 0);
                            case 1:
                                d0Var.getClass();
                                return new z(c0Var12, 1);
                            default:
                                d0Var.getClass();
                                return new z(c0Var12, 2);
                        }
                    }
                };
                i0Var3.t0(objU20);
            }
            androidx.compose.runtime.j.e(eVar3, (Function1) objU20, i0Var3);
            zI17 = i0Var3.i(c0Var) | i0Var3.i(lVar4) | i0Var3.g(h1Var2) | i0Var3.i(jVar) | i0Var3.g(f2Var) | i0Var3.i(lifecycleOwner5);
            objU21 = i0Var3.U();
            if (zI17) {
                jVar2 = jVar;
                z3 = false;
                f2Var2 = f2Var;
                c0 c0Var12 = c0Var;
                in.swiggy.android.compose.search.state.l lVar11 = lVar4;
                LifecycleOwner lifecycleOwner18 = lifecycleOwner5;
                h1Var = h1Var2;
                objU21 = new androidx.compose.material.z(c0Var12, lifecycleOwner18, lVar11, h1Var, jVar2, f2Var2, 2);
                c0Var = c0Var12;
                lifecycleOwner6 = lifecycleOwner18;
                lVar4 = lVar11;
                i0Var3.t0(objU21);
            } else {
                jVar2 = jVar;
                z3 = false;
                f2Var2 = f2Var;
                c0 c0Var13 = c0Var;
                in.swiggy.android.compose.search.state.l lVar12 = lVar4;
                LifecycleOwner lifecycleOwner19 = lifecycleOwner5;
                h1Var = h1Var2;
                objU21 = new androidx.compose.material.z(c0Var13, lifecycleOwner19, lVar12, h1Var, jVar2, f2Var2, 2);
                c0Var = c0Var13;
                lifecycleOwner6 = lifecycleOwner19;
                lVar4 = lVar12;
                i0Var3.t0(objU21);
            }
            androidx.compose.runtime.j.d(lifecycleOwner6, lVar4, (Function1) objU21, i0Var3);
            lifecycleOwner7 = lifecycleOwner6;
            lVar = lVar4;
            Object[] objArr9 = {lifecycleOwner7, lVar, eVar, c0Var.f36350k, a0Var, c0Var.q};
            a0Var2 = a0Var;
            boolean zI26 = i0Var3.i(lifecycleOwner7) | i0Var3.i(lVar) | i0Var3.g(f2Var2) | i0Var3.i(jVar2) | i0Var3.i(o2Var);
            if (i6 <= 4) {
            }
            zI18 = zI26 | z3 | i0Var3.i(a0Var2) | i0Var3.i(c0Var) | i0Var3.i(view);
            objU22 = i0Var3.U();
            if (zI18) {
                w0Var2 = w0Var;
                i0Var2 = i0Var3;
                lVar2 = lVar;
                c0 c0Var14 = c0Var;
                objU22 = new SearchParentEntry$Content$19$1(lifecycleOwner7, lVar2, rVar, f2Var2, jVar2, o2Var, searchRoute2, a0Var2, c0Var14, view, null);
                a0Var3 = a0Var2;
                c0Var = c0Var14;
                lifecycleOwner8 = lifecycleOwner7;
                i0Var2.t0(objU22);
            } else {
                w0Var2 = w0Var;
                i0Var2 = i0Var3;
                lVar2 = lVar;
                c0 c0Var15 = c0Var;
                objU22 = new SearchParentEntry$Content$19$1(lifecycleOwner7, lVar2, rVar, f2Var2, jVar2, o2Var, searchRoute2, a0Var2, c0Var15, view, null);
                a0Var3 = a0Var2;
                c0Var = c0Var15;
                lifecycleOwner8 = lifecycleOwner7;
                i0Var2.t0(objU22);
            }
            androidx.compose.runtime.j.j(objArr9, (Function2) objU22, i0Var2);
            zI19 = i0Var2.i(lVar2) | i0Var2.i(iVar2) | i0Var2.g(h1VarW) | i0Var2.i(eVar) | i0Var2.i(c0Var) | i0Var2.i(a0Var3);
            objU23 = i0Var2.U();
            w0 w0Var6 = w0Var2;
            if (zI19) {
                in.swiggy.android.compose.search.state.l lVar13 = lVar2;
                a0 a0Var12 = a0Var3;
                c0 c0Var16 = c0Var;
                SearchParentEntry$Content$20$1 searchParentEntry$Content$20$4 = new SearchParentEntry$Content$20$1(lVar13, iVar2, eVar, c0Var16, a0Var12, h1VarW, null);
                iVar = iVar2;
                c0Var = c0Var16;
                a0Var3 = a0Var12;
                lVar2 = lVar13;
                i0Var2.t0(searchParentEntry$Content$20$4);
                objU23 = searchParentEntry$Content$20$4;
            } else {
                in.swiggy.android.compose.search.state.l lVar14 = lVar2;
                a0 a0Var13 = a0Var3;
                c0 c0Var17 = c0Var;
                SearchParentEntry$Content$20$1 searchParentEntry$Content$20$5 = new SearchParentEntry$Content$20$1(lVar14, iVar2, eVar, c0Var17, a0Var13, h1VarW, null);
                iVar = iVar2;
                c0Var = c0Var17;
                a0Var3 = a0Var13;
                lVar2 = lVar14;
                i0Var2.t0(searchParentEntry$Content$20$5);
                objU23 = searchParentEntry$Content$20$5;
            }
            androidx.compose.runtime.j.h(lVar2, eVar, c0Var.f36348i, (Function2) objU23, i0Var2);
            Object[] objArr10 = {lifecycleOwner8, lVar2, a0Var3, cVar3};
            zI20 = i0Var2.i(lifecycleOwner8) | i0Var2.i(lVar2) | i0Var2.i(a0Var3) | i0Var2.i(c0Var);
            objU24 = i0Var2.U();
            if (zI20) {
                a0 a0Var14 = a0Var3;
                SearchParentEntry$Content$21$1 searchParentEntry$Content$21$4 = new SearchParentEntry$Content$21$1(lifecycleOwner8, lVar2, a0Var14, c0Var, null);
                a0Var4 = a0Var14;
                i0Var2.t0(searchParentEntry$Content$21$4);
                objU24 = searchParentEntry$Content$21$4;
            } else {
                a0 a0Var15 = a0Var3;
                SearchParentEntry$Content$21$1 searchParentEntry$Content$21$5 = new SearchParentEntry$Content$21$1(lifecycleOwner8, lVar2, a0Var15, c0Var, null);
                a0Var4 = a0Var15;
                i0Var2.t0(searchParentEntry$Content$21$5);
                objU24 = searchParentEntry$Content$21$5;
            }
            androidx.compose.runtime.j.j(objArr10, (Function2) objU24, i0Var2);
            w1 w1VarA3 = in.swiggy.android.widget.compose.kit.d0.f69864a.a(h1Var);
            u uVar3 = new u(lVar2, this, kVar2, rVar, function1, gVar, nVar, iVar, a0Var4, fVar3, xVar, zBooleanValue, y2VarCollectAsStateWithLifecycle3, y2VarCollectAsStateWithLifecycle4, y2VarCollectAsStateWithLifecycle5, y2VarCollectAsStateWithLifecycle6, y2VarCollectAsStateWithLifecycle7, y2VarCollectAsStateWithLifecycle8, y2VarCollectAsStateWithLifecycle9, y2VarCollectAsStateWithLifecycle11, y2VarCollectAsStateWithLifecycle12, y2VarCollectAsStateWithLifecycle13, y2VarCollectAsStateWithLifecycle14, y2VarCollectAsStateWithLifecycle15, y2VarCollectAsStateWithLifecycle, y2VarCollectAsStateWithLifecycle16, y2VarCollectAsStateWithLifecycle2, y2VarCollectAsStateWithLifecycle17, jVar4, fVar, searchRoute, 2);
            c0Var2 = this;
            fVar2 = fVar;
            searchRoute3 = searchRoute;
            i0Var = i0Var2;
            androidx.compose.runtime.j.a(w1VarA3, androidx.compose.runtime.internal.g.d(-1700422788, uVar3, i0Var), i0Var, 56);
        } else {
            i0Var = i0Var3;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new p(c0Var2, searchRoute3, fVar2, i2);
        }
    }
}
