package in.swiggy.android.commonapp.search.compose.result.actions;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonapp.search.compose.result.actions.SearchCartErrorBridge", f = "SearchCartErrorBridge.kt", l = {169}, m = "collectWhileResumed", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SearchCartErrorBridge$collectWhileResumed$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31432a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31433c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCartErrorBridge$collectWhileResumed$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31432a = obj;
        this.f31433c |= Integer.MIN_VALUE;
        return this.b.d(null, null, null, this);
    }
}
