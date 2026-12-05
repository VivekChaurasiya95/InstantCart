package androidx.compose.animation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/graphics/f1;", "it", "Landroidx/compose/animation/core/l;", "invoke-__ExYCQ", "(J)Landroidx/compose/animation/core/l;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class EnterExitTransitionKt$TransformOriginVectorConverter$1 extends Lambda implements Function1<androidx.compose.ui.graphics.f1, androidx.compose.animation.core.l> {
    public static final EnterExitTransitionKt$TransformOriginVectorConverter$1 b = new EnterExitTransitionKt$TransformOriginVectorConverter$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j2 = ((androidx.compose.ui.graphics.f1) obj).f7100a;
        return new androidx.compose.animation.core.l(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
    }
}
