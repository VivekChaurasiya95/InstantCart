package in.swiggy.android.dodigitalmenu.lda;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.lda.LegalDrinkingAgeConsentViewModel", f = "LegalDrinkingAgeConsentViewModel.kt", l = {93}, m = "claimSession", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class LegalDrinkingAgeConsentViewModel$claimSession$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f45910a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f45911c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LegalDrinkingAgeConsentViewModel$claimSession$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f45910a = obj;
        this.f45911c |= Integer.MIN_VALUE;
        return this.b.b(null, this);
    }
}
