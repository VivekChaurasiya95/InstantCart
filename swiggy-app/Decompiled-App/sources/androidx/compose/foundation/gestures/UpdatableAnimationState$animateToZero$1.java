package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.gestures.UpdatableAnimationState", f = "UpdatableAnimationState.kt", l = {100, 151}, m = "animateToZero", v = 1)
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class UpdatableAnimationState$animateToZero$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.f f3333a;
    public Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f3334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f3335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r1 f3336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3337f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdatableAnimationState$animateToZero$1(r1 r1Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f3336e = r1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f3335d = obj;
        this.f3337f |= Integer.MIN_VALUE;
        return this.f3336e.a(null, null, this);
    }
}
