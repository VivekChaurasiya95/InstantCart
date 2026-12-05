package in.swiggy.android.food.pageviewmodels;

import androidx.databinding.ObservableArrayList;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.pageviewmodels.FoodDiscoveryFragmentViewModel", f = "FoodDiscoveryFragmentViewModel.kt", l = {7125}, m = "triggerAutoScroll", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FoodDiscoveryFragmentViewModel$triggerAutoScroll$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ObservableArrayList f50909a;
    public kotlinx.coroutines.sync.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f50910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f50911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f50912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f50913f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodDiscoveryFragmentViewModel$triggerAutoScroll$1(y yVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f50912e = yVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f50911d = obj;
        this.f50913f |= Integer.MIN_VALUE;
        return y.U3(this.f50912e, null, 0L, this);
    }
}
