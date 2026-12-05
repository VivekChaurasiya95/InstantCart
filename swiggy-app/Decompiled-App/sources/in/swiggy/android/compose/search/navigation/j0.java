package in.swiggy.android.compose.search.navigation;

import androidx.compose.animation.core.i1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import in.swiggy.android.compose.screen.host.SearchResultRoute;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.ma;
import in.swiggy.android.compose.screen.host.r7;
import in.swiggy.android.compose.search.core.c1;
import in.swiggy.android.compose.search.core.e1;
import in.swiggy.android.compose.search.core.f1;
import in.swiggy.android.compose.search.core.p0;
import in.swiggy.android.compose.search.result.filters.q0;
import in.swiggy.android.compose.search.result.n0;
import in.swiggy.android.dagger.y2;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchResultRoute f36386a;
    public final javax.inject.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.factory.a f36387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.compose.search.result.filters.a f36388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.compose.search.screen.d f36389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f36390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f36391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f36392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.a f36393i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.veg.d f36394j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.overlays.g f36395k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.x f36396l;

    public j0(SearchResultRoute searchResultRoute, y2 y2Var, in.swiggy.android.widget.compose.factory.a aVar, in.swiggy.android.compose.search.result.filters.a aVar2, in.swiggy.android.compose.search.screen.d dVar, m mVar, l lVar, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.commonapp.navigator.a aVar3, in.swiggy.android.commonapp.search.compose.result.veg.d dVar2, in.swiggy.android.commonapp.search.compose.result.overlays.g gVar, in.swiggy.android.listingkit.interfaces.x xVar) {
        searchResultRoute.getClass();
        y2Var.getClass();
        aVar.getClass();
        aVar2.getClass();
        lVar.getClass();
        kVar.getClass();
        xVar.getClass();
        this.f36386a = searchResultRoute;
        this.b = y2Var;
        this.f36387c = aVar;
        this.f36388d = aVar2;
        this.f36389e = dVar;
        this.f36390f = mVar;
        this.f36391g = lVar;
        this.f36392h = kVar;
        this.f36393i = aVar3;
        this.f36394j = dVar2;
        this.f36395k = gVar;
        this.f36396l = xVar;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x046a  */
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
    public final void a(p0 p0Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        h1 h1Var;
        i iVar;
        i0 i0Var2;
        h1 h1Var2;
        h1 h1Var3;
        h1 h1Var4;
        LifecycleOwner lifecycleOwner;
        n0 n0Var;
        androidx.compose.runtime.y2 y2Var;
        n0 n0Var2;
        Object searchResultEntry$Content$7$1;
        j0 j0Var;
        i0 i0Var3;
        androidx.compose.runtime.i0 i0Var4;
        LifecycleOwner lifecycleOwner2;
        Object searchResultEntry$Content$11$1;
        h1 h1Var5;
        j0 j0Var2;
        in.swiggy.android.compose.search.result.y yVar;
        in.swiggy.android.compose.search.screen.w wVar;
        boolean z;
        in.swiggy.android.compose.search.result.f0 f0Var;
        j0 j0Var3 = this;
        p0Var.getClass();
        androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar;
        i0Var5.l0(-1137817123);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var5.i(p0Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var5.i(j0Var3) ? 32 : 16;
        }
        if (i0Var5.Z(i3 & 1, (i3 & 19) != 18)) {
            j jVar = (j) i0Var5.k(k.f36397a);
            i iVar2 = (i) i0Var5.k(h.f36373a);
            String str = j0Var3.f36386a.f34582a;
            SearchRoute searchRoute = jVar.f36384a;
            in.swiggy.android.compose.search.result.y yVar2 = jVar.f36385c;
            if (!Intrinsics.e(str, searchRoute.f34591h)) {
                defpackage.e.f("Results belongs to a different Search parent");
                return;
            }
            ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(i0Var5, LocalViewModelStoreOwner.$stable);
            if (current == null) {
                defpackage.e.f("Required value was null.");
                return;
            }
            javax.inject.a aVar = j0Var3.b;
            boolean zG = i0Var5.g(aVar);
            Object objU = i0Var5.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = in.swiggy.android.mvvm.utils.j.a(aVar);
                i0Var5.t0(objU);
            }
            n0 n0Var3 = (n0) new ViewModelProvider(current, (ViewModelProvider.Factory) objU).get(n0.class);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(n0Var3.p, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var5, 0, 7);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(n0Var3.x, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var5, 0, 7);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(n0Var3.y, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var5, 0, 7);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle4 = FlowExtKt.collectAsStateWithLifecycle(n0Var3.z, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var5, 0, 7);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle5 = FlowExtKt.collectAsStateWithLifecycle(n0Var3.A, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var5, 0, 7);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle6 = FlowExtKt.collectAsStateWithLifecycle(n0Var3.B, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var5, 0, 7);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle7 = FlowExtKt.collectAsStateWithLifecycle(n0Var3.C, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var5, 0, 7);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle8 = FlowExtKt.collectAsStateWithLifecycle(n0Var3.t, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var5, 0, 7);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle9 = FlowExtKt.collectAsStateWithLifecycle(n0Var3.v, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var5, 0, 7);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle10 = FlowExtKt.collectAsStateWithLifecycle(n0Var3.u, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var5, 0, 7);
            LifecycleOwner lifecycleOwner3 = (LifecycleOwner) i0Var5.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
            in.swiggy.android.compose.navigation.e eVar = (in.swiggy.android.compose.navigation.e) i0Var5.k(in.swiggy.android.compose.navigation.f.f33843a);
            h1 h1VarW = androidx.compose.runtime.t.w(jVar, i0Var5);
            h1 h1VarW2 = androidx.compose.runtime.t.w(p0Var, i0Var5);
            h1 h1VarW3 = androidx.compose.runtime.t.w(((f1) y2VarCollectAsStateWithLifecycle.getValue()).f36101g, i0Var5);
            boolean zG2 = i0Var5.g(lifecycleOwner3);
            Object objU2 = i0Var5.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var5.t0(objU2);
            }
            h1 h1Var6 = (h1) objU2;
            boolean zG3 = i0Var5.g(j0Var3.f36396l) | i0Var5.g(lifecycleOwner3);
            Object objU3 = i0Var5.U();
            if (zG3 || objU3 == w0Var) {
                objU3 = new i0(j0Var3, lifecycleOwner3, h1VarW2, h1VarW);
                i0Var5.t0(objU3);
            }
            i0 i0Var6 = (i0) objU3;
            boolean zG4 = i0Var5.g(n0Var3) | i0Var5.g(i0Var6);
            Object objU4 = i0Var5.U();
            if (zG4 || objU4 == w0Var) {
                h1Var = h1VarW;
                objU4 = new androidx.compose.animation.core.a(i0Var6, n0Var3, h1VarW3, h1Var, 10);
                i0Var5.t0(objU4);
            } else {
                h1Var = h1VarW;
            }
            Function1 function1 = (Function1) objU4;
            boolean zI = i0Var5.i(n0Var3) | i0Var5.i(i0Var6) | i0Var5.i(j0Var3);
            Object objU5 = i0Var5.U();
            if (zI || objU5 == w0Var) {
                objU5 = new androidx.navigation.p0(n0Var3, i0Var6, j0Var3);
                i0Var5.t0(objU5);
            }
            androidx.compose.runtime.j.c(n0Var3, i0Var6, j0Var3.f36393i, (Function1) objU5, i0Var5);
            Object[] objArr = {n0Var3, i0Var6, j0Var3.f36395k, iVar2};
            boolean zI2 = i0Var5.i(n0Var3) | i0Var5.i(j0Var3) | i0Var5.i(i0Var6) | i0Var5.i(iVar2);
            Object objU6 = i0Var5.U();
            if (zI2 || objU6 == w0Var) {
                iVar = iVar2;
                i0Var2 = i0Var6;
                objU6 = new androidx.compose.animation.core.a(n0Var3, j0Var3, iVar, i0Var2, 11);
                n0Var3 = n0Var3;
                i0Var5.t0(objU6);
            } else {
                i0Var2 = i0Var6;
                iVar = iVar2;
            }
            androidx.compose.runtime.j.f(objArr, (Function1) objU6, i0Var5);
            Object[] objArr2 = {n0Var3, searchRoute, p0Var, yVar2};
            boolean zI3 = i0Var5.i(n0Var3) | i0Var5.i(r33) | i0Var5.i(p0Var);
            Object objU7 = i0Var5.U();
            if (zI3 || objU7 == w0Var) {
                objU7 = new SearchResultEntry$Content$4$1(n0Var3, r33, p0Var, null);
                i0Var5.t0(objU7);
            }
            androidx.compose.runtime.j.j(objArr2, (Function2) objU7, i0Var5);
            boolean zI4 = i0Var5.i(lifecycleOwner3) | i0Var5.i(n0Var3) | i0Var5.g(h1Var) | i0Var5.g(h1VarW2) | i0Var5.g(h1Var6);
            Object objU8 = i0Var5.U();
            if (zI4 || objU8 == w0Var) {
                h1Var2 = h1Var6;
                n0 n0Var4 = n0Var3;
                h1Var3 = h1Var;
                h1Var4 = h1VarW2;
                objU8 = new SearchResultEntry$Content$5$1(lifecycleOwner3, n0Var4, h1Var2, h1Var3, h1Var4, null);
                lifecycleOwner = lifecycleOwner3;
                n0Var = n0Var4;
                i0Var5.t0(objU8);
            } else {
                h1Var2 = h1Var6;
                h1Var3 = h1Var;
                h1Var4 = h1VarW2;
                n0Var = n0Var3;
                lifecycleOwner = lifecycleOwner3;
            }
            androidx.compose.runtime.j.i(n0Var, lifecycleOwner, (Function2) objU8, i0Var5);
            i iVar3 = iVar;
            h1 h1Var7 = h1Var2;
            h1 h1Var8 = h1Var3;
            h1 h1Var9 = h1Var4;
            i0 i0Var7 = i0Var2;
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle11 = FlowExtKt.collectAsStateWithLifecycle((kotlinx.coroutines.flow.p0) i0Var5.k(r7.b), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var5, 0, 7);
            Boolean bool = (Boolean) y2VarCollectAsStateWithLifecycle11.getValue();
            bool.getClass();
            h1 h1VarW4 = androidx.compose.runtime.t.w(bool, i0Var5);
            Object[] objArr3 = new Object[0];
            boolean zG5 = i0Var5.g(y2VarCollectAsStateWithLifecycle11);
            Object objU9 = i0Var5.U();
            if (zG5 || objU9 == w0Var) {
                objU9 = new e0(y2VarCollectAsStateWithLifecycle11, 2);
                i0Var5.t0(objU9);
            }
            h1 h1Var10 = (h1) androidx.compose.runtime.saveable.k.d(objArr3, (Function0) objU9, i0Var5, 0);
            boolean zI5 = i0Var5.i(lifecycleOwner) | i0Var5.g(h1VarW4) | i0Var5.g(y2VarCollectAsStateWithLifecycle) | i0Var5.g(h1Var10) | i0Var5.i(n0Var);
            Object objU10 = i0Var5.U();
            if (zI5 || objU10 == w0Var) {
                n0 n0Var5 = n0Var;
                objU10 = new SearchResultEntry$Content$6$1(lifecycleOwner, h1VarW4, y2VarCollectAsStateWithLifecycle, n0Var5, h1Var10, null);
                y2Var = y2VarCollectAsStateWithLifecycle;
                n0Var2 = n0Var5;
                i0Var5.t0(objU10);
            } else {
                y2Var = y2VarCollectAsStateWithLifecycle;
                n0Var2 = n0Var;
            }
            androidx.compose.runtime.j.i(n0Var2, lifecycleOwner, (Function2) objU10, i0Var5);
            Object[] objArr4 = {n0Var2, lifecycleOwner, this.f36392h, i0Var7};
            boolean zI6 = i0Var5.i(lifecycleOwner) | i0Var5.i(n0Var2) | i0Var5.g(h1Var8) | i0Var5.i(i0Var7) | i0Var5.i(this);
            Object objU11 = i0Var5.U();
            if (zI6 || objU11 == w0Var) {
                j0Var = this;
                i0Var3 = i0Var7;
                i0Var4 = i0Var5;
                lifecycleOwner2 = lifecycleOwner;
                searchResultEntry$Content$7$1 = new SearchResultEntry$Content$7$1(lifecycleOwner2, n0Var2, i0Var3, j0Var, h1Var8, null);
                i0Var4.t0(searchResultEntry$Content$7$1);
            } else {
                searchResultEntry$Content$7$1 = objU11;
                j0Var = this;
                i0Var3 = i0Var7;
                i0Var4 = i0Var5;
                lifecycleOwner2 = lifecycleOwner;
            }
            androidx.compose.runtime.j.j(objArr4, (Function2) searchResultEntry$Content$7$1, i0Var4);
            Object[] objArr5 = {n0Var2, lifecycleOwner2, i0Var3, iVar3};
            boolean zI7 = i0Var4.i(lifecycleOwner2) | i0Var4.i(iVar3) | i0Var4.i(i0Var3) | i0Var4.i(n0Var2);
            Object objU12 = i0Var4.U();
            if (zI7 || objU12 == w0Var) {
                objU12 = new SearchResultEntry$Content$8$1(lifecycleOwner2, iVar3, i0Var3, n0Var2, null);
                i0Var4.t0(objU12);
            }
            androidx.compose.runtime.j.j(objArr5, (Function2) objU12, i0Var4);
            boolean zI8 = i0Var4.i(j0Var);
            Object objU13 = i0Var4.U();
            if (zI8 || objU13 == w0Var) {
                objU13 = new q(j0Var, 2);
                i0Var4.t0(objU13);
            }
            in.swiggy.android.commonapp.search.compose.result.veg.d dVar = j0Var.f36394j;
            androidx.compose.runtime.j.e(dVar, (Function1) objU13, i0Var4);
            Object[] objArr6 = {n0Var2, lifecycleOwner2, i0Var3, dVar};
            boolean zI9 = i0Var4.i(lifecycleOwner2) | i0Var4.i(n0Var2) | i0Var4.i(j0Var) | i0Var4.i(i0Var3);
            Object objU14 = i0Var4.U();
            if (zI9 || objU14 == w0Var) {
                j0 j0Var4 = j0Var;
                i0 i0Var8 = i0Var3;
                SearchResultEntry$Content$10$1 searchResultEntry$Content$10$1 = new SearchResultEntry$Content$10$1(lifecycleOwner2, n0Var2, j0Var4, i0Var8, null);
                j0Var = j0Var4;
                i0Var3 = i0Var8;
                i0Var4.t0(searchResultEntry$Content$10$1);
                objU14 = searchResultEntry$Content$10$1;
            }
            androidx.compose.runtime.j.j(objArr6, (Function2) objU14, i0Var4);
            Object[] objArr7 = {n0Var2, lifecycleOwner2, eVar, i0Var3, j0Var.f36391g, j0Var.f36390f};
            boolean zI10 = i0Var4.i(lifecycleOwner2) | i0Var4.i(n0Var2) | i0Var4.g(h1Var9) | i0Var4.g(h1Var8) | i0Var4.i(i0Var3) | i0Var4.i(eVar) | i0Var4.i(j0Var);
            Object objU15 = i0Var4.U();
            if (zI10 || objU15 == w0Var) {
                j0 j0Var5 = j0Var;
                h1Var5 = h1Var8;
                searchResultEntry$Content$11$1 = new SearchResultEntry$Content$11$1(lifecycleOwner2, n0Var2, i0Var3, eVar, j0Var5, h1Var9, h1Var5, null);
                j0Var2 = j0Var5;
                i0Var4.t0(searchResultEntry$Content$11$1);
            } else {
                searchResultEntry$Content$11$1 = objU15;
                h1Var5 = h1Var8;
                j0Var2 = j0Var;
            }
            androidx.compose.runtime.j.j(objArr7, (Function2) searchResultEntry$Content$11$1, i0Var4);
            e1 e1Var = p0Var.b;
            String str2 = p0Var.f36132h;
            boolean z2 = Intrinsics.e(e1Var, c1.f36085a) && Intrinsics.e(str2, searchRoute.f34590g);
            if (yVar2 != null) {
                yVar = yVar2;
                if (!Intrinsics.e(yVar.f37212a, str2)) {
                    yVar = null;
                }
            } else {
                yVar = null;
            }
            boolean z3 = yVar != null && ((f0Var = ((f1) y2Var.getValue()).f36101g) == null || f0Var.f36591a != yVar.b);
            in.swiggy.android.compose.search.result.f0 f0Var2 = ((f1) y2Var.getValue()).f36101g;
            if (z3) {
                f0Var2 = null;
            }
            List list = z3 ? EmptyList.f87280a : (List) y2VarCollectAsStateWithLifecycle2.getValue();
            androidx.compose.runtime.i0 i0Var9 = i0Var4;
            boolean z4 = z2;
            in.swiggy.android.compose.search.screen.w wVarG = in.swiggy.android.compose.search.screen.v.g(f0Var2, z4, (q0) y2VarCollectAsStateWithLifecycle4.getValue(), j0Var2.f36389e, i0Var9, 0);
            in.swiggy.android.compose.search.result.f0 f0Var3 = f0Var2;
            e1 e1Var2 = p0Var.b;
            String str3 = p0Var.f36132h;
            in.swiggy.android.compose.search.result.f0 f0Var4 = ((f1) y2Var.getValue()).f36101g;
            Long lValueOf = f0Var4 != null ? Long.valueOf(f0Var4.f36591a) : null;
            in.swiggy.android.compose.search.result.f0 f0Var5 = ((f1) y2Var.getValue()).f36101g;
            Boolean boolValueOf = f0Var5 != null ? Boolean.valueOf(f0Var5.f36595f) : null;
            Boolean bool2 = (Boolean) ((w2) wVarG.b.f37326j).getValue();
            bool2.getClass();
            Object[] objArr8 = {n0Var2, e1Var2, str3, lValueOf, boolValueOf, bool2, (in.swiggy.android.compose.search.result.overlays.n) y2VarCollectAsStateWithLifecycle8.getValue(), (in.swiggy.android.compose.search.result.veg.f) y2VarCollectAsStateWithLifecycle9.getValue(), (String) y2VarCollectAsStateWithLifecycle10.getValue(), searchRoute.f34590g};
            n0 n0Var6 = n0Var2;
            boolean zG6 = i0Var9.g(y2Var) | i0Var9.h(z4) | i0Var9.i(iVar3) | i0Var9.i(jVar) | i0Var9.g(y2VarCollectAsStateWithLifecycle8) | i0Var9.g(y2VarCollectAsStateWithLifecycle9) | i0Var9.g(y2VarCollectAsStateWithLifecycle10) | i0Var9.g(y2VarCollectAsStateWithLifecycle3) | i0Var9.i(wVarG);
            Object objU16 = i0Var9.U();
            if (zG6 || objU16 == w0Var) {
                wVar = wVarG;
                objU16 = new SearchResultEntry$Content$12$1(z4, iVar3, jVar, wVar, y2Var, y2VarCollectAsStateWithLifecycle8, y2VarCollectAsStateWithLifecycle9, y2VarCollectAsStateWithLifecycle10, y2VarCollectAsStateWithLifecycle3, null);
                i0Var9.t0(objU16);
            } else {
                wVar = wVarG;
            }
            androidx.compose.runtime.j.j(objArr8, (Function2) objU16, i0Var9);
            if (z4) {
                i0Var9.j0(-817039150);
                boolean zG7 = i0Var9.g(h1Var5);
                Object objU17 = i0Var9.U();
                if (zG7 || objU17 == w0Var) {
                    objU17 = new a(6, h1Var5);
                    i0Var9.t0(objU17);
                }
                coil3.svg.internal.a.a(false, (Function0) objU17, i0Var9, 0, 1);
                j0Var3 = j0Var2;
                z = false;
                i0Var = i0Var9;
                androidx.compose.runtime.j.a(in.swiggy.android.widget.compose.kit.d0.f69864a.a(h1Var7), androidx.compose.runtime.internal.g.d(1072922232, new ma(wVar, f0Var3, list, j0Var3, function1, n0Var6, y2VarCollectAsStateWithLifecycle7, z3, y2VarCollectAsStateWithLifecycle3, y2VarCollectAsStateWithLifecycle4, y2VarCollectAsStateWithLifecycle5, y2VarCollectAsStateWithLifecycle6), i0Var), i0Var, 56);
            } else {
                i0Var = i0Var9;
                j0Var3 = j0Var2;
                z = false;
                i0Var.j0(-832348283);
            }
            i0Var.s(z);
        } else {
            i0Var = i0Var5;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i1(j0Var3, p0Var, i2, 25);
        }
    }
}
