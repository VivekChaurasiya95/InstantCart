package in.swiggy.android.dodigitalmenu.curation;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.curation.DigitalMenuCurationUseCase", f = "DigitalMenuCurationUseCase.kt", l = {JPAKEParticipant.STATE_ROUND_3_VALIDATED, 71, 72}, m = "curateWithNano", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DigitalMenuCurationUseCase$curateWithNano$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f45839a;
    public in.swiggy.android.ondevicellm.food.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.ondevicellm.core.c f45840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f45841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f45842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f45843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f45844g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DigitalMenuCurationUseCase$curateWithNano$1(f fVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f45843f = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f45842e = obj;
        this.f45844g |= Integer.MIN_VALUE;
        return this.f45843f.a(null, null, 0, this);
    }
}
