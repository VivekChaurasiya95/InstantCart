package in.swiggy.android.commonsui.inflater;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.commonsui.inflater.SwiggyAsyncLayoutInflater", f = "SwiggyAsyncLayoutInflater.kt", l = {134}, m = "inflateAsync", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SwiggyAsyncLayoutInflater$inflateAsync$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f32289a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32290c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggyAsyncLayoutInflater$inflateAsync$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f32289a = obj;
        this.f32290c |= Integer.MIN_VALUE;
        return this.b.b(0, null, false, this);
    }
}
