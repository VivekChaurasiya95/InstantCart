package androidx.compose.animation;

import androidx.compose.animation.core.k2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/unit/m;", "<unused var>", "Landroidx/compose/animation/core/x0;", "invoke-TemP2vQ", "(JJ)Landroidx/compose/animation/core/x0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class AnimatedContentKt$SizeTransform$1 extends Lambda implements Function2<androidx.compose.ui.unit.m, androidx.compose.ui.unit.m, androidx.compose.animation.core.x0> {
    public static final AnimatedContentKt$SizeTransform$1 b = new AnimatedContentKt$SizeTransform$1(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long j2 = ((androidx.compose.ui.unit.m) obj).f8737a;
        long j3 = ((androidx.compose.ui.unit.m) obj2).f8737a;
        androidx.compose.ui.geometry.c cVar = k2.f2589a;
        return androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, new androidx.compose.ui.unit.m(4294967297L), 1);
    }
}
