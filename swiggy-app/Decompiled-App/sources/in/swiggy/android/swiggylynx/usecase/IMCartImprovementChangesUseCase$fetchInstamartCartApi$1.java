package in.swiggy.android.swiggylynx.usecase;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.usecase.IMCartImprovementChangesUseCase", f = "IMCartImprovementChangesUseCase.kt", l = {97}, m = "fetchInstamartCartApi", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class IMCartImprovementChangesUseCase$fetchInstamartCartApi$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f66025a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f66026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f66027d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMCartImprovementChangesUseCase$fetchInstamartCartApi$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f66026c = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f66027d |= Integer.MIN_VALUE;
        return c.a(this.f66026c, this);
    }
}
