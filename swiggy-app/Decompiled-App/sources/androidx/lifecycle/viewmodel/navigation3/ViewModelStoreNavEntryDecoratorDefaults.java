package androidx.lifecycle.viewmodel.navigation3;

import android.app.Activity;
import androidx.activity.compose.o;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/lifecycle/viewmodel/navigation3/ViewModelStoreNavEntryDecoratorDefaults;", "", "<init>", "()V", "Lkotlin/Function0;", "", "removeViewModelStoreOnPop", "(Landroidx/compose/runtime/m;I)Lkotlin/jvm/functions/Function0;", "lifecycle-viewmodel-navigation3"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ViewModelStoreNavEntryDecoratorDefaults {
    public static final int $stable = 0;

    @NotNull
    public static final ViewModelStoreNavEntryDecoratorDefaults INSTANCE = new ViewModelStoreNavEntryDecoratorDefaults();

    private ViewModelStoreNavEntryDecoratorDefaults() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeViewModelStoreOnPop$lambda$0$0(Activity activity) {
        boolean z = false;
        if (activity != null && activity.isChangingConfigurations()) {
            z = true;
        }
        return !z;
    }

    @NotNull
    public final Function0<Boolean> removeViewModelStoreOnPop(m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        Activity activity = (Activity) i0Var.k(o.f153a);
        boolean zI = i0Var.i(activity);
        Object objU = i0Var.U();
        if (zI || objU == l.f6605a) {
            objU = new b(activity);
            i0Var.t0(objU);
        }
        return (Function0) objU;
    }
}
