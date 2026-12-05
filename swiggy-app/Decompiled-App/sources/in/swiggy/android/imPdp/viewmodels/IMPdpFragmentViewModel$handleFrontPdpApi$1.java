package in.swiggy.android.imPdp.viewmodels;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.viewmodels.IMPdpFragmentViewModel", f = "IMPdpFragmentViewModel.kt", l = {922, 931, 934}, m = "handleFrontPdpApi", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class IMPdpFragmentViewModel$handleFrontPdpApi$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f52767a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f52768c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPdpFragmentViewModel$handleFrontPdpApi$1(h hVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f52767a = obj;
        this.f52768c |= Integer.MIN_VALUE;
        return h.R3(this.b, null, null, null, null, this);
    }
}
