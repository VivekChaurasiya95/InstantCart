package in.swiggy.android.dish.dishviewmodels;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dish.dishviewmodels.DigitalMenuMastHeadViewModel", f = "DigitalMenuMastHeadViewModel.kt", l = {192}, m = "getViewType", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DigitalMenuMastHeadViewModel$getViewType$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f43514a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f43515c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DigitalMenuMastHeadViewModel$getViewType$1(f fVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f43514a = obj;
        this.f43515c |= Integer.MIN_VALUE;
        return f.F0(this.b, this);
    }
}
