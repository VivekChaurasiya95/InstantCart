package androidx.constraintlayout.compose;

import androidx.compose.runtime.h1;
import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.z0;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f8923a;
    public final /* synthetic */ p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f8924c;

    public i(w wVar, p pVar, h1 h1Var) {
        this.f8923a = wVar;
        this.b = pVar;
        this.f8924c = h1Var;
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
        long jH = this.f8923a.h(j2, b1Var.getLayoutDirection(), this.b, list, b1Var);
        this.f8924c.getValue();
        final w wVar = this.f8923a;
        return b1Var.c0((int) (jH >> 32), (int) (jH & 4294967295L), p0.c(), new Function1<s1, Unit>() { // from class: androidx.constraintlayout.compose.ConstraintLayoutKt$rememberConstraintLayoutMeasurePolicy$1$measurePolicy$1$measure$1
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
