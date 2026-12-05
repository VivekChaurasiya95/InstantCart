package in.swiggy.android.mndutils.litemode;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mndutils.litemode.DineoutLiteSession", f = "DineoutLiteSession.kt", l = {127}, m = "completeProgressAndAwait", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DineoutLiteSession$completeProgressAndAwait$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f57153a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f57154c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutLiteSession$completeProgressAndAwait$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f57153a = obj;
        this.f57154c |= Integer.MIN_VALUE;
        return this.b.b(this);
    }
}
