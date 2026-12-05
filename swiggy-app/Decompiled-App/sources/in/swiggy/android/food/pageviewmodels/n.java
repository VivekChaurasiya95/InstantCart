package in.swiggy.android.food.pageviewmodels;

import androidx.lifecycle.ViewModelKt;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class n implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50947a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n(Object obj, int i2) {
        this.f50947a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f50947a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                y yVar = (y) ((WeakReference) obj2).get();
                if (yVar != null) {
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), yVar.t.w2(), null, new FoodDiscoveryFragmentViewModel$setupOverlayDataProvider$2$1$1(yVar, str, null), 2);
                }
                break;
            default:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((kotlinx.coroutines.t) obj2).W(bool);
                break;
        }
        return Unit.f87273a;
    }
}
