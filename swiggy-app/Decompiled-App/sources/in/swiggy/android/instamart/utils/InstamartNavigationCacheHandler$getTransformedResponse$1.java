package in.swiggy.android.instamart.utils;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.utils.InstamartNavigationCacheHandler", f = "InstamartNavigationCacheHandler.kt", l = {53}, m = "getTransformedResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartNavigationCacheHandler$getTransformedResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.instamart.repository.e f54171a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f54172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f54173d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartNavigationCacheHandler$getTransformedResponse$1(f fVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f54172c = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f54173d |= Integer.MIN_VALUE;
        return f.a(this.f54172c, null, null, this);
    }
}
