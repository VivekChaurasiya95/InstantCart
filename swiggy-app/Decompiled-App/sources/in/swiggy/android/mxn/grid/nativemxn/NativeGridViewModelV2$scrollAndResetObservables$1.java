package in.swiggy.android.mxn.grid.nativemxn;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.grid.nativemxn.NativeGridViewModelV2", f = "NativeGridViewModelV2.kt", l = {1165}, m = "scrollAndResetObservables", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class NativeGridViewModelV2$scrollAndResetObservables$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f59428a;
    public final /* synthetic */ u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59429c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeGridViewModelV2$scrollAndResetObservables$1(u uVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = uVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f59428a = obj;
        this.f59429c |= Integer.MIN_VALUE;
        return this.b.y1(0, this);
    }
}
