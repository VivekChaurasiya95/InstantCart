package in.swiggy.android.commonapp.search.compose.result;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonapp.search.compose.result.TejasSearchResultGatewayImpl", f = "TejasSearchResultGatewayImpl.kt", l = {66, 76}, m = "getResults", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TejasSearchResultGatewayImpl$getResults$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.compose.search.result.b0 f31422a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n0 f31423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31424d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TejasSearchResultGatewayImpl$getResults$1(n0 n0Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f31423c = n0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f31424d |= Integer.MIN_VALUE;
        return this.f31423c.a(null, this);
    }
}
