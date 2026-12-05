package in.swiggy.android.orderdetails.decx;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.orderdetails.decx.DecxConversationRepository", f = "DecxConversationRepository.kt", l = {12}, m = "getChatEntry", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DecxConversationRepository$getChatEntry$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f61178a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f61179c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DecxConversationRepository$getChatEntry$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f61178a = obj;
        this.f61179c |= Integer.MIN_VALUE;
        return this.b.a(null, this);
    }
}
