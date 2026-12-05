package in.swiggy.android.imOverlay.viewmodels;

import androidx.lifecycle.ViewModelKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52713a;
    public final /* synthetic */ in.swiggy.android.mvvm.aarch.a b;

    public /* synthetic */ c(in.swiggy.android.mvvm.aarch.a aVar, int i2) {
        this.f52713a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f52713a;
        in.swiggy.android.mvvm.aarch.a aVar = this.b;
        switch (i2) {
            case 0:
                g gVar = (g) aVar;
                if (((Boolean) obj).booleanValue()) {
                    n.w(ViewModelKt.getViewModelScope(gVar), null, null, new MiniOverlayViewModel$retryDataHandler$1(gVar, null), 3);
                }
                break;
            default:
                MiniMxnFragmentViewModel miniMxnFragmentViewModel = (MiniMxnFragmentViewModel) aVar;
                if (((Boolean) obj).booleanValue()) {
                    miniMxnFragmentViewModel.S3().b();
                }
                break;
        }
        return Unit.f87273a;
    }
}
