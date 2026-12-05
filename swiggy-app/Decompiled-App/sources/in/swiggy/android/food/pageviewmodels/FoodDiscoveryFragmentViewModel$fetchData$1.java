package in.swiggy.android.food.pageviewmodels;

import com.swiggy.gandalf.widgets.v2.RequestMode;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.pageviewmodels.FoodDiscoveryFragmentViewModel", f = "FoodDiscoveryFragmentViewModel.kt", l = {4216}, m = "fetchData", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FoodDiscoveryFragmentViewModel$fetchData$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RequestMode f50847a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f50848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f50849d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodDiscoveryFragmentViewModel$fetchData$1(y yVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f50848c = yVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f50849d |= Integer.MIN_VALUE;
        return this.f50848c.g4(null, this);
    }
}
