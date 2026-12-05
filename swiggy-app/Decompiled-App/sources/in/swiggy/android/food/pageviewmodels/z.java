package in.swiggy.android.food.pageviewmodels;

import androidx.lifecycle.ViewModelKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class z {
    public static void a(y yVar, Function0 function0) {
        yVar.getClass();
        function0.getClass();
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), null, null, new FoodDiscoveryFragmentViewModelHelperKt$actionWithoutTranslationEvents$1(yVar, function0, null), 3);
    }

    public static final void b(y yVar, long j2, Function0 function0) {
        yVar.getClass();
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), null, null, new FoodDiscoveryFragmentViewModelHelperKt$performDelayedAction$1(j2, function0, null), 3);
    }
}
