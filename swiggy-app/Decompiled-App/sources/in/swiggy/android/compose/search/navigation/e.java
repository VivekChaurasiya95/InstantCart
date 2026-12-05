package in.swiggy.android.compose.search.navigation;

import androidx.compose.animation.core.i1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import in.swiggy.android.compose.screen.host.SearchAutoSuggestRoute;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.search.core.d1;
import in.swiggy.android.compose.search.core.p0;
import in.swiggy.android.dagger.o0;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchAutoSuggestRoute f36358a;
    public final javax.inject.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.factory.a f36359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f36360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f36361e;

    public e(SearchAutoSuggestRoute searchAutoSuggestRoute, o0 o0Var, in.swiggy.android.widget.compose.factory.a aVar, m mVar, l lVar) {
        searchAutoSuggestRoute.getClass();
        o0Var.getClass();
        aVar.getClass();
        lVar.getClass();
        this.f36358a = searchAutoSuggestRoute;
        this.b = o0Var;
        this.f36359c = aVar;
        this.f36360d = mVar;
        this.f36361e = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v6 */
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
    public final void a(p0 p0Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        e eVar;
        Object searchAutoSuggestEntry$Content$3$1;
        h1 h1Var;
        h1 h1Var2;
        Object searchAutoSuggestEntry$Content$5$1;
        ?? r13;
        h1 h1Var3;
        p0Var.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1001492749);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(p0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(this) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            j jVar = (j) i0Var.k(k.f36397a);
            String str = this.f36358a.f34565a;
            SearchRoute searchRoute = jVar.f36384a;
            SearchRoute searchRoute2 = jVar.f36384a;
            if (!Intrinsics.e(str, searchRoute.f34591h)) {
                defpackage.e.f("Autosuggest belongs to a different Search parent");
                return;
            }
            ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(i0Var, LocalViewModelStoreOwner.$stable);
            if (current == null) {
                defpackage.e.f("Required value was null.");
                return;
            }
            javax.inject.a aVar = this.b;
            boolean zG = i0Var.g(aVar);
            Object objU = i0Var.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (zG || objU == obj) {
                objU = in.swiggy.android.mvvm.utils.j.a(aVar);
                i0Var.t0(objU);
            }
            in.swiggy.android.compose.search.suggestion.k kVar = (in.swiggy.android.compose.search.suggestion.k) new ViewModelProvider(current, (ViewModelProvider.Factory) objU).get(in.swiggy.android.compose.search.suggestion.k.class);
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(kVar.v, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            h1 h1VarW = androidx.compose.runtime.t.w(jVar, i0Var);
            h1 h1VarW2 = androidx.compose.runtime.t.w(p0Var, i0Var);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
            in.swiggy.android.compose.navigation.e eVar2 = (in.swiggy.android.compose.navigation.e) i0Var.k(in.swiggy.android.compose.navigation.f.f33843a);
            boolean zI = i0Var.i(kVar) | i0Var.i(jVar) | i0Var.i(p0Var);
            Object objU2 = i0Var.U();
            if (zI || objU2 == obj) {
                objU2 = new SearchAutoSuggestEntry$Content$2$1(kVar, jVar, p0Var, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.h(kVar, searchRoute2, p0Var, (Function2) objU2, i0Var);
            boolean zI2 = i0Var.i(lifecycleOwner) | i0Var.i(kVar) | i0Var.g(h1VarW) | i0Var.g(h1VarW2);
            Object objU3 = i0Var.U();
            if (zI2 || objU3 == obj) {
                searchAutoSuggestEntry$Content$3$1 = new SearchAutoSuggestEntry$Content$3$1(lifecycleOwner, kVar, h1VarW, h1VarW2, null);
                h1Var = h1VarW;
                h1Var2 = h1VarW2;
                i0Var.t0(searchAutoSuggestEntry$Content$3$1);
            } else {
                searchAutoSuggestEntry$Content$3$1 = objU3;
                h1Var = h1VarW;
                h1Var2 = h1VarW2;
            }
            androidx.compose.runtime.j.i(kVar, lifecycleOwner, (Function2) searchAutoSuggestEntry$Content$3$1, i0Var);
            boolean zI3 = i0Var.i(lifecycleOwner) | i0Var.i(kVar) | i0Var.g(h1Var) | i0Var.g(h1Var2);
            Object objU4 = i0Var.U();
            if (zI3 || objU4 == obj) {
                SearchAutoSuggestEntry$Content$4$1 searchAutoSuggestEntry$Content$4$1 = new SearchAutoSuggestEntry$Content$4$1(lifecycleOwner, kVar, h1Var, h1Var2, null);
                i0Var.t0(searchAutoSuggestEntry$Content$4$1);
                objU4 = searchAutoSuggestEntry$Content$4$1;
            }
            androidx.compose.runtime.j.i(kVar, lifecycleOwner, (Function2) objU4, i0Var);
            Object[] objArr = {kVar, lifecycleOwner, eVar2, this.f36361e, this.f36360d};
            boolean zI4 = i0Var.i(lifecycleOwner) | i0Var.i(kVar) | i0Var.g(h1Var2) | i0Var.g(h1Var) | i0Var.i(eVar2) | i0Var.i(this);
            Object objU5 = i0Var.U();
            if (zI4 || objU5 == obj) {
                r13 = 0;
                h1Var3 = h1Var;
                searchAutoSuggestEntry$Content$5$1 = new SearchAutoSuggestEntry$Content$5$1(lifecycleOwner, kVar, eVar2, this, h1Var2, h1Var3, null);
                i0Var.t0(searchAutoSuggestEntry$Content$5$1);
            } else {
                r13 = 0;
                h1Var3 = h1Var;
                searchAutoSuggestEntry$Content$5$1 = objU5;
            }
            androidx.compose.runtime.j.j(objArr, (Function2) searchAutoSuggestEntry$Content$5$1, i0Var);
            if (Intrinsics.e(p0Var.b, d1.f36088a) && Intrinsics.e(p0Var.f36132h, searchRoute2.f34590g)) {
                i0Var.j0(1670068408);
                boolean zG2 = i0Var.g(h1Var3);
                Object objU6 = i0Var.U();
                if (zG2 || objU6 == obj) {
                    objU6 = new a(r13, h1Var3);
                    i0Var.t0(objU6);
                }
                coil3.svg.internal.a.a(r13, (Function0) objU6, i0Var, r13, 1);
                in.swiggy.android.compose.search.suggestion.r rVar = (in.swiggy.android.compose.search.suggestion.r) y2VarCollectAsStateWithLifecycle.getValue();
                boolean zG3 = i0Var.g(h1Var3);
                Object objU7 = i0Var.U();
                if (zG3 || objU7 == r1) {
                    objU7 = new a(1, h1Var3);
                    i0Var.t0(objU7);
                }
                in.swiggy.android.discovery.services.b0.j(rVar, this.f36359c, (Function0) objU7, null, i0Var, 0, 8);
            } else {
                i0Var.j0(1665216815);
            }
            i0Var.s(r13);
        } else {
            eVar = this;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i1(eVar, p0Var, i2, 23);
        }
    }
}
