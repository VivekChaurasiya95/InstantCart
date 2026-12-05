package in.swiggy.android.docamerapaybill.repository;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.docamerapaybill.repository.PayBillDineoutRepository", f = "PayBillDineoutRepository.kt", l = {90}, m = "getBill", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PayBillDineoutRepository$getBill$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f45392a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f45393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f45394d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayBillDineoutRepository$getBill$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f45393c = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f45394d |= Integer.MIN_VALUE;
        return this.f45393c.a(null, null, null, false, this);
    }
}
