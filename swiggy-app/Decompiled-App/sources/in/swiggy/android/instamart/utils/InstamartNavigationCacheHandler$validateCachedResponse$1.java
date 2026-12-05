package in.swiggy.android.instamart.utils;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.utils.InstamartNavigationCacheHandler", f = "InstamartNavigationCacheHandler.kt", l = {102}, m = "validateCachedResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartNavigationCacheHandler$validateCachedResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f54183a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f54184c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartNavigationCacheHandler$validateCachedResponse$1(f fVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f54183a = obj;
        this.f54184c |= Integer.MIN_VALUE;
        return this.b.d(null, null, this);
    }
}
