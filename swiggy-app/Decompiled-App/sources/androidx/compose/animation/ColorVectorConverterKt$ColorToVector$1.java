package androidx.compose.animation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/b;", "colorSpace", "Landroidx/compose/animation/core/x1;", "Landroidx/compose/ui/graphics/a0;", "Landroidx/compose/animation/core/n;", "invoke", "(Landroidx/compose/ui/graphics/colorspace/b;)Landroidx/compose/animation/core/x1;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class ColorVectorConverterKt$ColorToVector$1 extends Lambda implements Function1<androidx.compose.ui.graphics.colorspace.b, androidx.compose.animation.core.x1> {
    public static final ColorVectorConverterKt$ColorToVector$1 b = new ColorVectorConverterKt$ColorToVector$1(1);

    /* JADX INFO: renamed from: androidx.compose.animation.ColorVectorConverterKt$ColorToVector$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/graphics/a0;", "color", "Landroidx/compose/animation/core/n;", "invoke-8_81llA", "(J)Landroidx/compose/animation/core/n;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    final class AnonymousClass1 extends Lambda implements Function1<androidx.compose.ui.graphics.a0, androidx.compose.animation.core.n> {
        public static final AnonymousClass1 b = new AnonymousClass1(1);

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            long jB = androidx.compose.ui.graphics.a0.b(((androidx.compose.ui.graphics.a0) obj).f7017a, androidx.compose.ui.graphics.colorspace.c.x);
            return new androidx.compose.animation.core.n(androidx.compose.ui.graphics.a0.e(jB), androidx.compose.ui.graphics.a0.i(jB), androidx.compose.ui.graphics.a0.h(jB), androidx.compose.ui.graphics.a0.f(jB));
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        final androidx.compose.ui.graphics.colorspace.b bVar = (androidx.compose.ui.graphics.colorspace.b) obj;
        return new androidx.compose.animation.core.x1(AnonymousClass1.b, new Function1<androidx.compose.animation.core.n, androidx.compose.ui.graphics.a0>() { // from class: androidx.compose.animation.ColorVectorConverterKt$ColorToVector$1.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                androidx.compose.animation.core.n nVar = (androidx.compose.animation.core.n) obj2;
                float f2 = nVar.b;
                float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f2 = 0.0f;
                }
                if (f2 > 1.0f) {
                    f2 = 1.0f;
                }
                float f4 = nVar.f2597c;
                if (f4 < -0.5f) {
                    f4 = -0.5f;
                }
                if (f4 > 0.5f) {
                    f4 = 0.5f;
                }
                float f5 = nVar.f2598d;
                float f6 = f5 >= -0.5f ? f5 : -0.5f;
                float f7 = f6 <= 0.5f ? f6 : 0.5f;
                float f8 = nVar.f2596a;
                if (f8 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    f3 = f8;
                }
                return new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.b(androidx.compose.ui.graphics.i0.a(f2, f4, f7, f3 <= 1.0f ? f3 : 1.0f, androidx.compose.ui.graphics.colorspace.c.x), bVar));
            }
        });
    }
}
