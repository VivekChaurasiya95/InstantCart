package in.swiggy.android.nudgeFramework.usecase;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.nudgeFramework.usecase.GetAllNudgeUseCase", f = "GetAllNudgeUseCase.kt", l = {22}, m = "invoke", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class GetAllNudgeUseCase$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref$ObjectRef f60539a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f60540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f60541d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetAllNudgeUseCase$invoke$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f60540c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f60541d |= Integer.MIN_VALUE;
        return this.f60540c.a(this);
    }
}
