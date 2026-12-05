package in.swiggy.android.food.pageviewmodels;

import androidx.lifecycle.ViewModelKt;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50945a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l(Object obj, int i2) {
        this.f50945a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f50945a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                y yVar = (y) ((WeakReference) obj).get();
                if (yVar != null) {
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), yVar.t.w2(), null, new FoodDiscoveryFragmentViewModel$setupOverlayDataProvider$1$1$1(yVar, null), 2);
                }
                break;
            case 1:
                ((h) obj).invoke();
                break;
            default:
                ((m) obj).invoke();
                break;
        }
        return Unit.f87273a;
    }
}
