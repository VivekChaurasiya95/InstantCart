package androidx.lifecycle.viewmodel.navigation3;

import androidx.activity.compose.i;
import androidx.compose.foundation.gestures.v;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.f;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.navigation3.runtime.g;
import androidx.navigation3.runtime.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/lifecycle/viewmodel/navigation3/ViewModelStoreNavEntryDecorator;", "", "T", "Landroidx/navigation3/runtime/h;", "Landroidx/lifecycle/ViewModelStore;", "viewModelStore", "Lkotlin/Function0;", "", "removeViewModelStoreOnPop", "<init>", "(Landroidx/lifecycle/ViewModelStore;Lkotlin/jvm/functions/Function0;)V", "lifecycle-viewmodel-navigation3"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ViewModelStoreNavEntryDecorator<T> extends h {
    public static final int $stable = 0;

    public ViewModelStoreNavEntryDecorator(@NotNull ViewModelStore viewModelStore, @NotNull Function0<Boolean> function0) {
        super(new i(28, function0, viewModelStore), new f(new v(viewModelStore, 3), true, -1481256515));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(Function0 function0, ViewModelStore viewModelStore, Object obj) {
        if (((Boolean) function0.invoke()).booleanValue()) {
            ViewModelStoreNavEntryDecoratorKt__ViewModelStoreNavEntryDecoratorKt.getEntryViewModel$ViewModelStoreNavEntryDecoratorKt__ViewModelStoreNavEntryDecoratorKt(viewModelStore).clearViewModelStoreOwnerForKey(obj);
        }
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(ViewModelStore viewModelStore, g gVar, m mVar, int i2) {
        if ((i2 & 6) == 0) {
            i2 |= ((i0) mVar).g(gVar) ? 4 : 2;
        }
        int i3 = 0;
        i0 i0Var = (i0) mVar;
        if (i0Var.Z(i2 & 1, (i2 & 19) != 18)) {
            ViewModelStore viewModelStoreViewModelStoreForKey = ViewModelStoreNavEntryDecoratorKt__ViewModelStoreNavEntryDecoratorKt.getEntryViewModel$ViewModelStoreNavEntryDecoratorKt__ViewModelStoreNavEntryDecoratorKt(viewModelStore).viewModelStoreForKey(gVar.b);
            androidx.savedstate.h hVar = (androidx.savedstate.h) i0Var.k(androidx.savedstate.compose.a.f11928a);
            Object objU = i0Var.U();
            if (objU == l.f6605a) {
                objU = new ViewModelStoreNavEntryDecorator$2$childViewModelStoreOwner$1$1(hVar, viewModelStoreViewModelStoreForKey);
                i0Var.t0(objU);
            }
            j.a(LocalViewModelStoreOwner.INSTANCE.provides((ViewModelStoreNavEntryDecorator$2$childViewModelStoreOwner$1$1) objU), androidx.compose.runtime.internal.g.d(1108866301, new a(gVar, i3), i0Var), i0Var, 56);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1$1(g gVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        if (i0Var.Z(i2 & 1, (i2 & 3) != 2)) {
            gVar.a(i0Var, 0);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
