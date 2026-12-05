package in.swiggy.android.dodigitalmenu.curation;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.curation.TasteProfileUseCase", f = "TasteProfileUseCase.kt", l = {139}, m = "awaitProfile", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TasteProfileUseCase$awaitProfile$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f45851a;
    public final /* synthetic */ r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f45852c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TasteProfileUseCase$awaitProfile$1(r rVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = rVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f45851a = obj;
        this.f45852c |= Integer.MIN_VALUE;
        return this.b.c(this);
    }
}
