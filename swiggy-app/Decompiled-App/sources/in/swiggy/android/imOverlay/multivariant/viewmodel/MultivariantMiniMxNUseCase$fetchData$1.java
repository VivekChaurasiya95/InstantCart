package in.swiggy.android.imOverlay.multivariant.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.multivariant.viewmodel.MultivariantMiniMxNUseCase", f = "MultivariantMiniMxNUseCase.kt", l = {247, 271}, m = "fetchData$suspendImpl", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MultivariantMiniMxNUseCase$fetchData$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f52554a;
    public in.swiggy.koordinates.core.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f52555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f52556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f52557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f52558f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f52559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f52560h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultivariantMiniMxNUseCase$fetchData$1(m mVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f52559g = mVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f52558f = obj;
        this.f52560h |= Integer.MIN_VALUE;
        return m.n(this.f52559g, null, this);
    }
}
