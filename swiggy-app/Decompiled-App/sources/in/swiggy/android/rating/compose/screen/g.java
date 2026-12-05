package in.swiggy.android.rating.compose.screen;

import android.content.Intent;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import in.swiggy.android.compose.screen.host.a2;
import in.swiggy.android.compose.screen.host.v1;
import in.swiggy.android.dagger.o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final javax.inject.a f62393a;
    public final in.swiggy.android.listingkit.interfaces.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a2 f62394c;

    public g(o0 o0Var, in.swiggy.android.listingkit.interfaces.k kVar, a2 a2Var) {
        o0Var.getClass();
        kVar.getClass();
        a2Var.getClass();
        this.f62393a = o0Var;
        this.b = kVar;
        this.f62394c = a2Var;
    }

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
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1547528144);
        int i3 = (i0Var.i(this) ? 4 : 2) | i2;
        int i4 = 1;
        int i5 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(i0Var, LocalViewModelStoreOwner.$stable);
            if (current == null) {
                defpackage.e.f("RatingNavEntry requires a ViewModelStoreOwner");
                return;
            }
            javax.inject.a aVar = this.f62393a;
            boolean zG = i0Var.g(aVar);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = in.swiggy.android.mvvm.utils.j.a(aVar);
                i0Var.t0(objU);
            }
            p pVar = (p) new ViewModelProvider(current, (ViewModelProvider.Factory) objU).get(p.class);
            in.swiggy.android.compose.navigation.e eVar = (in.swiggy.android.compose.navigation.e) i0Var.k(in.swiggy.android.compose.navigation.f.f33843a);
            boolean zI = i0Var.i(pVar) | i0Var.i(this) | i0Var.i(eVar);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new RatingNavEntry$Content$1$1(pVar, this, eVar, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.i(pVar, eVar, (Function2) objU2, i0Var);
            boolean zI2 = i0Var.i(pVar) | i0Var.i(this) | i0Var.i(eVar);
            Object objU3 = i0Var.U();
            if (zI2 || objU3 == w0Var) {
                objU3 = new f(pVar, this, eVar, i5);
                i0Var.t0(objU3);
            }
            coil3.svg.internal.a.a(false, (Function0) objU3, i0Var, 0, 1);
            boolean zI3 = i0Var.i(pVar) | i0Var.i(this) | i0Var.i(eVar);
            Object objU4 = i0Var.U();
            if (zI3 || objU4 == w0Var) {
                objU4 = new f(pVar, this, eVar, i4);
                i0Var.t0(objU4);
            }
            Function0 function0 = (Function0) objU4;
            boolean zI4 = i0Var.i(this) | i0Var.i(eVar) | i0Var.i(pVar);
            Object objU5 = i0Var.U();
            if (zI4 || objU5 == w0Var) {
                objU5 = new f(this, eVar, pVar);
                i0Var.t0(objU5);
            }
            i.c(pVar, function0, (Function0) objU5, null, i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.mvvm.viewmodels.address.e(this, i2, 8);
        }
    }

    public final void b(in.swiggy.android.compose.navigation.e eVar, boolean z) {
        if (!z) {
            eVar.b();
        } else {
            this.f62394c.f34619a.a(new v1(new Intent()));
        }
    }
}
