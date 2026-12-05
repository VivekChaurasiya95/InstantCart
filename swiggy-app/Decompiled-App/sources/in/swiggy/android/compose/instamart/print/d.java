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
import in.swiggy.android.compose.instamart.print.viewmodel.k;
import in.swiggy.android.compose.instamart.print.viewmodel.y;
import in.swiggy.android.dagger.o0;
import in.swiggy.android.mvvm.utils.j;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final javax.inject.a f33587a;
    public final javax.inject.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.compose.instamart.print.result.b f33588c;

    public d(o0 o0Var, o0 o0Var2, in.swiggy.android.compose.instamart.print.result.b bVar) {
        o0Var.getClass();
        o0Var2.getClass();
        bVar.getClass();
        this.f33587a = o0Var;
        this.b = o0Var2;
        this.f33588c = bVar;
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
        i0Var.l0(-908277223);
        int i3 = (i0Var.i(this) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(i0Var, LocalViewModelStoreOwner.$stable);
            if (current == null) {
                e.f("InstamartPrintPreviewNavEntry requires a ViewModelStoreOwner");
                return;
            }
            javax.inject.a aVar = this.f33587a;
            boolean zG = i0Var.g(aVar);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = j.a(aVar);
                i0Var.t0(objU);
            }
            ViewModelProvider.Factory factory = (ViewModelProvider.Factory) objU;
            javax.inject.a aVar2 = this.b;
            boolean zG2 = i0Var.g(aVar2);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = j.a(aVar2);
                i0Var.t0(objU2);
            }
            k kVar = (k) new ViewModelProvider(current, factory).get(k.class);
            y yVar = (y) new ViewModelProvider(current, (ViewModelProvider.Factory) objU2).get(y.class);
            boolean zI = i0Var.i(yVar) | i0Var.i(kVar);
            Object objU3 = i0Var.U();
            if (zI || objU3 == w0Var) {
                objU3 = new InstamartPrintPreviewNavEntry$Content$1$1(yVar, kVar, null);
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.j.g(i0Var, yVar, (Function2) objU3);
            boolean zI2 = i0Var.i(yVar) | i0Var.i(this);
            Object objU4 = i0Var.U();
            if (zI2 || objU4 == w0Var) {
                objU4 = new InstamartPrintPreviewNavEntry$Content$2$1(yVar, this, null);
                i0Var.t0(objU4);
            }
            androidx.compose.runtime.j.g(i0Var, yVar, (Function2) objU4);
            in.swiggy.android.dls.compose.theme.j.a(null, g.d(1613681552, new s(19, kVar, yVar), i0Var), i0Var, 48, 1);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.commonsui.ui.view.quickfilter.d(this, i2, 5);
        }
    }
}
