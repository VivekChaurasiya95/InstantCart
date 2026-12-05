package androidx.lifecycle.viewmodel.compose;

import androidx.activity.compose.b;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.v1;
import androidx.compose.runtime.w1;
import androidx.compose.runtime.x;
import androidx.lifecycle.ViewModelStoreOwner;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u00048G¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/lifecycle/viewmodel/compose/LocalViewModelStoreOwner;", "", "<init>", "()V", "Landroidx/lifecycle/ViewModelStoreOwner;", "viewModelStoreOwner", "Landroidx/compose/runtime/w1;", "provides", "(Landroidx/lifecycle/ViewModelStoreOwner;)Landroidx/compose/runtime/w1;", "Landroidx/compose/runtime/v1;", "LocalViewModelStoreOwner", "Landroidx/compose/runtime/v1;", "getCurrent", "(Landroidx/compose/runtime/m;I)Landroidx/lifecycle/ViewModelStoreOwner;", "current", "lifecycle-viewmodel-compose"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LocalViewModelStoreOwner {
    public static final int $stable = 0;

    @NotNull
    public static final LocalViewModelStoreOwner INSTANCE = new LocalViewModelStoreOwner();

    @NotNull
    private static final v1 LocalViewModelStoreOwner = new x(new b(20));

    private LocalViewModelStoreOwner() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewModelStoreOwner LocalViewModelStoreOwner$lambda$0() {
        return null;
    }

    public final ViewModelStoreOwner getCurrent(m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        ViewModelStoreOwner viewModelStoreOwnerFindDefaultViewModelStoreOwner = (ViewModelStoreOwner) i0Var.k(LocalViewModelStoreOwner);
        if (viewModelStoreOwnerFindDefaultViewModelStoreOwner == null) {
            i0Var.j0(1260197608);
            viewModelStoreOwnerFindDefaultViewModelStoreOwner = LocalViewModelStoreOwner_androidKt.findDefaultViewModelStoreOwner(i0Var, 0);
        } else {
            i0Var.j0(1260196492);
        }
        i0Var.s(false);
        return viewModelStoreOwnerFindDefaultViewModelStoreOwner;
    }

    @NotNull
    public final w1 provides(@NotNull ViewModelStoreOwner viewModelStoreOwner) {
        return LocalViewModelStoreOwner.a(viewModelStoreOwner);
    }
}
