package in.swiggy.android.feature.collection;

import androidx.lifecycle.ViewModelKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class y implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48272a;
    public final /* synthetic */ k0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.primaryfilters.b f48273c;

    public /* synthetic */ y(k0 k0Var, in.swiggy.android.widget.primaryfilters.b bVar, int i2) {
        this.f48272a = i2;
        this.b = k0Var;
        this.f48273c = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f48272a;
        in.swiggy.android.widget.primaryfilters.b bVar = this.f48273c;
        k0 k0Var = this.b;
        switch (i2) {
            case 0:
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(k0Var), null, null, new CollectionFragmentViewModelKt$runAfterDelay$1(new y(k0Var, bVar, 1), null), 3);
                break;
            default:
                ((in.swiggy.android.feature.collection.usecase.e) k0Var.i7.getF87262a()).getClass();
                in.swiggy.android.feature.collection.usecase.e.b(bVar);
                break;
        }
        return Unit.f87273a;
    }
}
