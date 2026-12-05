package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerEventPass;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", f = "TapGestureDetector.kt", l = {378, 392}, m = "waitForUpOrCancellation", v = 1)
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class TapGestureDetectorKt$waitForUpOrCancellation$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.ui.input.pointer.g0 f3319a;
    public PointerEventPass b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f3320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3321d;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f3320c = obj;
        this.f3321d |= Integer.MIN_VALUE;
        return k1.j(null, null, this);
    }
}
