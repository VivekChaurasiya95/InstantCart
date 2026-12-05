package in.swiggy.android.nux.loginsignup.ephemeral;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.loginsignup.ephemeral.EphemeralOTPUseCase", f = "EphemeralOTPUseCase.kt", l = {44}, m = "handleEphemeralEnvUseCase", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class EphemeralOTPUseCase$handleEphemeralEnvUseCase$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f60652a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f60653c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EphemeralOTPUseCase$handleEphemeralEnvUseCase$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f60652a = obj;
        this.f60653c |= Integer.MIN_VALUE;
        return this.b.R3(this);
    }
}
