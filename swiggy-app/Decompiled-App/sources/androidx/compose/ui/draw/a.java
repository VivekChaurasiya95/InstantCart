package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v;
import androidx.compose.ui.graphics.w0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static androidx.compose.ui.q a(androidx.compose.ui.q qVar, final float f2) {
        if (androidx.compose.ui.unit.g.b(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) > 0) {
            androidx.compose.ui.unit.g.b(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        final int i2 = 0;
        final boolean z = true;
        return i0.h(qVar, new Function1<w0, Unit>() { // from class: androidx.compose.ui.draw.BlurKt$blur$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                w0 w0Var = (w0) obj;
                float fL0 = w0Var.s.l0() * f2;
                float fL1 = w0Var.s.l0() * f2;
                w0Var.g((fL0 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || fL1 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? null : new v(fL0, fL1, i2));
                w0Var.y(i0.b);
                w0Var.d(z);
                return Unit.f87273a;
            }
        });
    }
}
