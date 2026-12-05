package in.swiggy.android.compose.instamart.giftcard.orders;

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
import in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.h;
import in.swiggy.android.compose.navigation.f;
import in.swiggy.android.compose.screen.host.GiftCardOrdersRoute;
import in.swiggy.android.dagger.r2;
import in.swiggy.android.mvvm.utils.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final javax.inject.a f33376a;

    public b(r2 r2Var) {
        r2Var.getClass();
        this.f33376a = r2Var;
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
    public final void a(GiftCardOrdersRoute giftCardOrdersRoute, m mVar, int i2) {
        giftCardOrdersRoute.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-558833003);
        int i3 = (i0Var.i(this) ? 32 : 16) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 17) != 16)) {
            ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(i0Var, LocalViewModelStoreOwner.$stable);
            if (current == null) {
                e.f("GiftCardOrdersNavEntry requires a ViewModelStoreOwner");
                return;
            }
            javax.inject.a aVar = this.f33376a;
            boolean zG = i0Var.g(aVar);
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (zG || objU == w0Var) {
                objU = j.a(aVar);
                i0Var.t0(objU);
            }
            h hVar = (h) new ViewModelProvider(current, (ViewModelProvider.Factory) objU).get(h.class);
            in.swiggy.android.compose.navigation.e eVar = (in.swiggy.android.compose.navigation.e) i0Var.k(f.f33843a);
            boolean zI = i0Var.i(hVar);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new GiftCardOrdersNavEntry$Content$1$1(hVar, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, hVar, (Function2) objU2);
            boolean zI2 = i0Var.i(eVar);
            Object objU3 = i0Var.U();
            if (zI2 || objU3 == w0Var) {
                objU3 = new a(eVar, 1);
                i0Var.t0(objU3);
            }
            coil3.svg.internal.a.a(false, (Function0) objU3, i0Var, 0, 1);
            in.swiggy.android.dls.compose.theme.j.a(null, g.d(-1782981570, new s(14, hVar, eVar), i0Var), i0Var, 48, 1);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new s(this, giftCardOrdersRoute, i2, 15);
        }
    }
}
