package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$LongRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt", f = "DragGestureDetector.kt", l = {1166}, m = "horizontalDrag-jO51t88", v = 1)
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DragGestureDetectorKt$horizontalDrag$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function1 f3109a;
    public androidx.compose.ui.input.pointer.g0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Orientation f3110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.compose.ui.input.pointer.g0 f3111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Ref$LongRef f3112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f3113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3114g;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f3113f = obj;
        this.f3114g |= Integer.MIN_VALUE;
        return w.h(null, 0L, null, this);
    }
}
