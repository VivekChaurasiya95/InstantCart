package androidx.compose.foundation.gestures;

import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic", f = "MouseWheelScrollingLogic.kt", l = {MlKitException.CODE_SCANNER_CANCELLED}, m = "dispatchMouseWheelScroll$waitNextScrollDelta", v = 1)
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r0 f3175a;
    public Ref$ObjectRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ref$FloatRef f3176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j1 f3177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Ref$ObjectRef f3178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f3179f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3180g;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f3179f = obj;
        this.f3180g |= Integer.MIN_VALUE;
        return r0.e(null, null, null, null, null, 0L, this);
    }
}
