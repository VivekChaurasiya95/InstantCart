package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.HoverableNode", f = "Hoverable.kt", l = {Ed448PrivateKeyParameters.SIGNATURE_SIZE}, m = "emitExit", v = 1)
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class HoverableNode$emitExit$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f2938a;
    public final /* synthetic */ b1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2939c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HoverableNode$emitExit$1(b1 b1Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = b1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f2938a = obj;
        this.f2939c |= Integer.MIN_VALUE;
        return b1.b1(this.b, this);
    }
}
