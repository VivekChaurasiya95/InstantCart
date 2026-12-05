package in.swiggy.android.compose.instamart.print;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import defpackage.e;
import in.swiggy.android.accounts.components.ui.header.s;
import in.swiggy.android.compose.instamart.print.viewmodel.y;
import in.swiggy.android.compose.navigation.f;
import in.swiggy.android.compose.screen.host.InstamartPrintUploadRoute;
import in.swiggy.android.compose.screen.host.a2;
import in.swiggy.android.mvvm.utils.j;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InstamartPrintUploadRoute f33491a;
    public final javax.inject.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a2 f33492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.compose.instamart.print.result.b f33493d;

    public b(InstamartPrintUploadRoute instamartPrintUploadRoute, in.swiggy.android.dagger.a2 a2Var, a2 a2Var2, in.swiggy.android.compose.instamart.print.result.b bVar) {
        instamartPrintUploadRoute.getClass();
        a2Var.getClass();
        a2Var2.getClass();
        bVar.getClass();
        this.f33491a = instamartPrintUploadRoute;
        this.b = a2Var;
        this.f33492c = a2Var2;
        this.f33493d = bVar;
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
    public final void a(m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(201724791);
        int i3 = 4;
        int i4 = (i0Var.i(this) ? 4 : 2) | i2;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(i0Var, LocalViewModelStoreOwner.$stable);
            if (current == null) {
                e.f("InstamartPrintNavEntry requires a ViewModelStoreOwner");
                return;
            }
            javax.inject.a aVar = this.b;
            boolean zG = i0Var.g(aVar);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = j.a(aVar);
                i0Var.t0(objU);
            }
            y yVar = (y) new ViewModelProvider(current, (ViewModelProvider.Factory) objU).get(y.class);
            in.swiggy.android.compose.navigation.e eVar = (in.swiggy.android.compose.navigation.e) i0Var.k(f.f33843a);
            boolean zI = i0Var.i(yVar);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new InstamartPrintNavEntry$Content$1$1(yVar, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, yVar, (Function2) objU2);
            boolean zI2 = i0Var.i(yVar) | i0Var.i(this) | i0Var.i(eVar);
            Object objU3 = i0Var.U();
            if (zI2 || objU3 == w0Var) {
                objU3 = new InstamartPrintNavEntry$Content$2$1(yVar, this, eVar, null);
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.j.i(yVar, eVar, (Function2) objU3, i0Var);
            boolean zI3 = i0Var.i(yVar) | i0Var.i(eVar);
            Object objU4 = i0Var.U();
            if (zI3 || objU4 == w0Var) {
                objU4 = new InstamartPrintNavEntry$Content$3$1(yVar, eVar, null);
                i0Var.t0(objU4);
            }
            androidx.compose.runtime.j.i(yVar, eVar, (Function2) objU4, i0Var);
            in.swiggy.android.dls.compose.theme.j.a(null, g.d(416803118, new s(18, yVar, this), i0Var), i0Var, 48, 1);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.commonsui.ui.view.quickfilter.d(this, i2, i3);
        }
    }
}
