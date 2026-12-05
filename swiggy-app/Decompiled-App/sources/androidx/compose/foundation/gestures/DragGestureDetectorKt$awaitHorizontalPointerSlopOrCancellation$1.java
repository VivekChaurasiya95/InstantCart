package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", l = {1172, 1216}, m = "awaitHorizontalPointerSlopOrCancellation-gDDlDlE", v = 1)
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DragGestureDetectorKt$awaitHorizontalPointerSlopOrCancellation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function2 f3070a;
    public androidx.compose.ui.input.pointer.g0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ref$LongRef f3071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public n1 f3072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.compose.ui.input.pointer.q f3073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f3074f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f3075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3076h;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f3075g = obj;
        this.f3076h |= Integer.MIN_VALUE;
        return w.b(null, 0L, 0, null, this);
    }
}
