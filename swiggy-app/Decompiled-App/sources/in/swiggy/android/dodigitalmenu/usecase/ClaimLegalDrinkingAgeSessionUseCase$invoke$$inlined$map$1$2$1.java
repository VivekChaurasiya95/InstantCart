package in.swiggy.android.dodigitalmenu.usecase;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.usecase.ClaimLegalDrinkingAgeSessionUseCase$invoke$$inlined$map$1$2", f = "ClaimLegalDrinkingAgeSessionUseCase.kt", l = {50}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ClaimLegalDrinkingAgeSessionUseCase$invoke$$inlined$map$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f46210a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f46211c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClaimLegalDrinkingAgeSessionUseCase$invoke$$inlined$map$1$2$1(b bVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f46211c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f46210a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f46211c.emit(null, this);
    }
}
