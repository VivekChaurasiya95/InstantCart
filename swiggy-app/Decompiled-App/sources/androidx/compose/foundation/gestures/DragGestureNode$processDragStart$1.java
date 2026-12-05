package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.gestures.DragGestureNode", f = "Draggable.kt", l = {616, 619}, m = "processDragStart", v = 1)
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DragGestureNode$processDragStart$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f3129a;
    public androidx.compose.foundation.interaction.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f3130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f3131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3132e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragGestureNode$processDragStart$1(y yVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f3131d = yVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f3130c = obj;
        this.f3132e |= Integer.MIN_VALUE;
        return y.e1(this.f3131d, null, this);
    }
}
