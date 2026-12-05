package androidx.compose.animation.core;

import androidx.compose.animation.core.o;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.animation.core.SuspendAnimationKt", f = "SuspendAnimation.kt", l = {231, 280}, m = "animate", v = 1)
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SuspendAnimationKt$animate$4<T, V extends o> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f2446a;
    public f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function1 f2447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ref$ObjectRef f2448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f2449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2450f;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f2449e = obj;
        this.f2450f |= Integer.MIN_VALUE;
        return r.c(null, null, 0L, null, this);
    }
}
