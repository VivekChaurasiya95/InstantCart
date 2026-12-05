package in.swiggy.android.compose.search.state;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.g1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.state.SearchComposeViewModel", f = "SearchComposeViewModel.kt", l = {663}, m = "collectCartErrors", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SearchComposeViewModel$collectCartErrors$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g1 f37483a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f37484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37485d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchComposeViewModel$collectCartErrors$1(l lVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f37484c = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f37485d |= Integer.MIN_VALUE;
        return this.f37484c.V3(null, null, null, this);
    }
}
