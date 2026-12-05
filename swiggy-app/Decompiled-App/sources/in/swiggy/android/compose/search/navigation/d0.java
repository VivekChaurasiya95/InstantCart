package in.swiggy.android.compose.search.navigation;

import android.view.View;
import androidx.compose.animation.core.i1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import in.swiggy.android.compose.screen.host.SearchPreSearchRoute;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.search.core.b1;
import in.swiggy.android.compose.search.core.p0;
import in.swiggy.android.dagger.o0;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SearchPreSearchRoute f36354a;
    public final javax.inject.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.factory.a f36355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f36356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f36357e;

    public d0(SearchPreSearchRoute searchPreSearchRoute, o0 o0Var, in.swiggy.android.widget.compose.factory.a aVar, m mVar, l lVar) {
        searchPreSearchRoute.getClass();
        o0Var.getClass();
        aVar.getClass();
        lVar.getClass();
        this.f36354a = searchPreSearchRoute;
        this.b = o0Var;
        this.f36355c = aVar;
        this.f36356d = mVar;
        this.f36357e = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v13 */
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
        Object searchPreSearchEntry$Content$4$1;
        LifecycleOwner lifecycleOwner;
        h1 h1Var;
        h1 h1Var2;
        Object searchPreSearchEntry$Content$5$1;
        ?? r12;
        int i4;
        p0Var.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1910298591);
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
            if (!Intrinsics.e(this.f36354a.f34568a, jVar.f36384a.f34591h)) {
                defpackage.e.f("Pre-search belongs to a different Search parent");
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
            in.swiggy.android.compose.search.presearch.i iVar = (in.swiggy.android.compose.search.presearch.i) new ViewModelProvider(current, (ViewModelProvider.Factory) objU).get(in.swiggy.android.compose.search.presearch.i.class);
            y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(iVar.f36481l, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            h1 h1VarW = androidx.compose.runtime.t.w(jVar, i0Var);
            h1 h1VarW2 = androidx.compose.runtime.t.w(p0Var, i0Var);
            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) i0Var.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            in.swiggy.android.compose.navigation.e eVar = (in.swiggy.android.compose.navigation.e) i0Var.k(in.swiggy.android.compose.navigation.f.f33843a);
            SearchRoute searchRoute = jVar.f36384a;
            boolean zI = i0Var.i(iVar) | i0Var.i(jVar) | i0Var.i(p0Var);
            Object objU2 = i0Var.U();
            if (zI || objU2 == obj) {
                objU2 = new SearchPreSearchEntry$Content$2$1(iVar, jVar, p0Var, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.h(iVar, searchRoute, p0Var, (Function2) objU2, i0Var);
            boolean zI2 = i0Var.i(lifecycleOwner2) | i0Var.g(h1VarW);
            Object objU3 = i0Var.U();
            if (zI2 || objU3 == obj) {
                objU3 = new SearchPreSearchEntry$Content$3$1(lifecycleOwner2, h1VarW, null);
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.j.g(i0Var, lifecycleOwner2, (Function2) objU3);
            boolean zI3 = i0Var.i(lifecycleOwner2) | i0Var.i(iVar) | i0Var.g(h1VarW) | i0Var.g(h1VarW2) | i0Var.i(view);
            Object objU4 = i0Var.U();
            if (zI3 || objU4 == obj) {
                searchPreSearchEntry$Content$4$1 = new SearchPreSearchEntry$Content$4$1(lifecycleOwner2, iVar, view, h1VarW, h1VarW2, null);
                lifecycleOwner = lifecycleOwner2;
                h1Var = h1VarW;
                h1Var2 = h1VarW2;
                i0Var.t0(searchPreSearchEntry$Content$4$1);
            } else {
                h1Var = h1VarW;
                h1Var2 = h1VarW2;
                searchPreSearchEntry$Content$4$1 = objU4;
                lifecycleOwner = lifecycleOwner2;
            }
            androidx.compose.runtime.j.h(iVar, lifecycleOwner, view, (Function2) searchPreSearchEntry$Content$4$1, i0Var);
            Object[] objArr = {iVar, lifecycleOwner, eVar, this.f36357e, this.f36356d};
            boolean zI4 = i0Var.i(lifecycleOwner) | i0Var.i(iVar) | i0Var.g(h1Var2) | i0Var.i(eVar) | i0Var.i(this) | i0Var.g(h1Var);
            Object objU5 = i0Var.U();
            if (zI4 || objU5 == obj) {
                r12 = 0;
                i4 = 1;
                searchPreSearchEntry$Content$5$1 = new SearchPreSearchEntry$Content$5$1(lifecycleOwner, iVar, eVar, this, h1Var2, h1Var, null);
                i0Var.t0(searchPreSearchEntry$Content$5$1);
            } else {
                searchPreSearchEntry$Content$5$1 = objU5;
                r12 = 0;
                i4 = 1;
            }
            androidx.compose.runtime.j.j(objArr, (Function2) searchPreSearchEntry$Content$5$1, i0Var);
            if (Intrinsics.e(p0Var.b, b1.f36082a)) {
                i0Var.j0(1391358690);
                boolean zG2 = i0Var.g(h1Var);
                Object objU6 = i0Var.U();
                if (zG2 || objU6 == obj) {
                    objU6 = new a(3, h1Var);
                    i0Var.t0(objU6);
                }
                coil3.svg.internal.a.a(r12, (Function0) objU6, i0Var, r12, i4);
                List list = (List) y2VarCollectAsStateWithLifecycle.getValue();
                boolean zG3 = i0Var.g(h1Var);
                Object objU7 = i0Var.U();
                if (zG3 || objU7 == r3) {
                    objU7 = new a(4, h1Var);
                    i0Var.t0(objU7);
                }
                Function0 function0 = (Function0) objU7;
                boolean zG4 = i0Var.g(h1Var);
                Object objU8 = i0Var.U();
                if (zG4 || objU8 == r3) {
                    objU8 = new a(5, h1Var);
                    i0Var.t0(objU8);
                }
                in.swiggy.android.discovery.viewmodels.l.i(list, this.f36355c, function0, (Function0) objU8, null, i0Var, 0, 16);
            } else {
                i0Var.j0(1386356995);
            }
            i0Var.s(r12);
        } else {
            this = this;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i1(this, p0Var, i2, 24);
        }
    }
}
