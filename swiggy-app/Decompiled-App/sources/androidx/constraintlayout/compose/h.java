package androidx.constraintlayout.compose;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h {
    public int b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f8920a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8921c = 1000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8922d = 1000;

    public final g a(final float f2) {
        final int i2 = this.f8922d;
        this.f8922d = i2 + 1;
        this.f8920a.add(new Function1<x, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutBaseScope$createGuidelineFromStart$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                x xVar = (x) obj;
                xVar.getClass();
                Integer numValueOf = Integer.valueOf(i2);
                androidx.constraintlayout.core.state.b bVarA = xVar.a(numValueOf);
                if (bVarA.f9073c == null) {
                    androidx.constraintlayout.core.state.helpers.a aVar = new androidx.constraintlayout.core.state.helpers.a();
                    aVar.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    aVar.f9099c = numValueOf;
                    bVarA.f9073c = aVar;
                    bVarA.a(aVar.b());
                }
                androidx.constraintlayout.core.state.helpers.a aVar2 = bVarA.f9073c;
                LayoutDirection layoutDirection = xVar.f8958h;
                if (layoutDirection == null) {
                    Intrinsics.l("layoutDirection");
                    throw null;
                }
                LayoutDirection layoutDirection2 = LayoutDirection.Ltr;
                float f3 = f2;
                if (layoutDirection == layoutDirection2) {
                    aVar2.b = f3;
                } else {
                    aVar2.b = 1.0f - f3;
                }
                return Unit.f87273a;
            }
        });
        this.b = ((this.b * 1009) + 3) % 1000000007;
        this.b = ((this.b * 1009) + Float.hashCode(f2)) % 1000000007;
        return new g(Integer.valueOf(i2), 0);
    }
}
