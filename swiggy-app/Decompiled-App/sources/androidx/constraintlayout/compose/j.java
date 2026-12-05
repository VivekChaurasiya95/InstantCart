package androidx.constraintlayout.compose;

import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f8925a;
    public final /* synthetic */ t b;

    public j(w wVar, t tVar) {
        this.f8925a = wVar;
        this.b = tVar;
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicHeight(androidx.compose.ui.layout.w wVar, List list, int i2) {
        return super.maxIntrinsicHeight(wVar, list, i2);
    }

    @Override // androidx.compose.ui.layout.z0
    public final int maxIntrinsicWidth(androidx.compose.ui.layout.w wVar, List list, int i2) {
        return super.maxIntrinsicWidth(wVar, list, i2);
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final a1 mo3measure3p2s80s(b1 b1Var, final List list, long j2) {
        b1Var.getClass();
        list.getClass();
        LayoutDirection layoutDirection = b1Var.getLayoutDirection();
        t tVar = this.b;
        final w wVar = this.f8925a;
        long jH = wVar.h(j2, layoutDirection, tVar, list, b1Var);
        return b1Var.c0((int) (jH >> 32), (int) (jH & 4294967295L), p0.c(), new Function1<s1, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutKt$rememberConstraintLayoutMeasurePolicy$2$1$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                s1 s1Var = (s1) obj;
                s1Var.getClass();
                wVar.g(s1Var, list);
                return Unit.f87273a;
            }
        });
    }

    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicHeight(androidx.compose.ui.layout.w wVar, List list, int i2) {
        return super.minIntrinsicHeight(wVar, list, i2);
    }

    @Override // androidx.compose.ui.layout.z0
    public final int minIntrinsicWidth(androidx.compose.ui.layout.w wVar, List list, int i2) {
        return super.minIntrinsicWidth(wVar, list, i2);
    }
}
