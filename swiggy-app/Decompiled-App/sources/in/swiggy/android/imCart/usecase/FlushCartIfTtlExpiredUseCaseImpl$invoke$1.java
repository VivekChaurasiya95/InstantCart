package in.swiggy.android.imCart.usecase;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.imCart.usecase.FlushCartIfTtlExpiredUseCaseImpl", f = "FlushCartIfTtlExpiredUseCase.kt", l = {50}, m = "invoke", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FlushCartIfTtlExpiredUseCaseImpl$invoke$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f52468a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f52469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f52470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f52471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f52472f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlushCartIfTtlExpiredUseCaseImpl$invoke$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f52471e = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f52470d = obj;
        this.f52472f |= Integer.MIN_VALUE;
        return this.f52471e.a(null, false, this);
    }
}
