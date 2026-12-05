package in.swiggy.android.compose.search.screen;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.screen.SearchHeaderScrollState", f = "SearchHeaderScroll.kt", l = {JPAKEParticipant.STATE_ROUND_3_VALIDATED, 71}, m = "resetToTop", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SearchHeaderScrollState$resetToTop$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f37234a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37235c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHeaderScrollState$resetToTop$1(f fVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f37234a = obj;
        this.f37235c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
