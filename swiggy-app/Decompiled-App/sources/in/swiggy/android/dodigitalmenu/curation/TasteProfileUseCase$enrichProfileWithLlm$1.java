package in.swiggy.android.dodigitalmenu.curation;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.curation.TasteProfileUseCase", f = "TasteProfileUseCase.kt", l = {130, 131}, m = "enrichProfileWithLlm", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TasteProfileUseCase$enrichProfileWithLlm$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.ondevicellm.food.g f45853a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f45854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f45855d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TasteProfileUseCase$enrichProfileWithLlm$1(r rVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f45854c = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f45855d |= Integer.MIN_VALUE;
        return r.a(this.f45854c, null, this);
    }
}
