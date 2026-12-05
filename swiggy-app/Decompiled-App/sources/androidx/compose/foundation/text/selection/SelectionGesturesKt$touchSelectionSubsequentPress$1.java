package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.q1;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$LongRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", f = "SelectionGestures.kt", l = {193, 232}, m = "touchSelectionSubsequentPress", v = 1)
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SelectionGesturesKt$touchSelectionSubsequentPress$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.ui.input.pointer.g0 f5082a;
    public q1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ref$LongRef f5083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f5084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f5085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5086f;

    public SelectionGesturesKt$touchSelectionSubsequentPress$1(BaseContinuationImpl baseContinuationImpl) {
        super(baseContinuationImpl);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f5085e = obj;
        this.f5086f |= Integer.MIN_VALUE;
        return y.d(null, null, null, 0, this);
    }
}
