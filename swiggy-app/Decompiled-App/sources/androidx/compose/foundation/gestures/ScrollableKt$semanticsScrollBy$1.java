package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$FloatRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.gestures.ScrollableKt", f = "Scrollable.kt", l = {1149}, m = "semanticsScrollBy-d-4ec7I", v = 1)
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScrollableKt$semanticsScrollBy$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j1 f3208a;
    public Ref$FloatRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f3209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3210d;

    public ScrollableKt$semanticsScrollBy$1(ContinuationImpl continuationImpl) {
        super(continuationImpl);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f3209c = obj;
        this.f3210d |= Integer.MIN_VALUE;
        return a1.a(null, 0L, this);
    }
}
