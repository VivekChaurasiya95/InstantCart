package in.swiggy.android.commonapp.search.compose.suggestion;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonapp.search.compose.suggestion.TejasSearchSuggestionGatewayImpl", f = "TejasSearchSuggestionGatewayImpl.kt", l = {JPAKEParticipant.STATE_ROUND_3_VALIDATED}, m = "getSuggestions", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TejasSearchSuggestionGatewayImpl$getSuggestions$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31743a;
    public final /* synthetic */ e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31744c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TejasSearchSuggestionGatewayImpl$getSuggestions$1(e0 e0Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = e0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31743a = obj;
        this.f31744c |= Integer.MIN_VALUE;
        return this.b.a(null, this);
    }
}
