package com.airbnb.lottie.compose;

import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.node.w;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends androidx.compose.ui.p implements w {
    public int o;
    public int p;

    @Override // androidx.compose.ui.node.w
    public final a1 i(b1 b1Var, y0 y0Var, long j2) {
        long jA;
        y0Var.getClass();
        long jD = androidx.compose.ui.unit.c.d(j2, com.facebook.appevents.cloudbridge.c.b(this.o, this.p));
        if (androidx.compose.ui.unit.b.h(j2) == Integer.MAX_VALUE && androidx.compose.ui.unit.b.i(j2) != Integer.MAX_VALUE) {
            int i2 = (int) (jD >> 32);
            int i3 = (this.p * i2) / this.o;
            jA = androidx.compose.ui.unit.c.a(i2, i2, i3, i3);
        } else if (androidx.compose.ui.unit.b.i(j2) != Integer.MAX_VALUE || androidx.compose.ui.unit.b.h(j2) == Integer.MAX_VALUE) {
            int i4 = (int) (jD >> 32);
            int i5 = (int) (jD & 4294967295L);
            jA = androidx.compose.ui.unit.c.a(i4, i4, i5, i5);
        } else {
            int i6 = (int) (jD & 4294967295L);
            int i7 = (this.o * i6) / this.p;
            jA = androidx.compose.ui.unit.c.a(i7, i7, i6, i6);
        }
        final t1 t1VarR = y0Var.R(jA);
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, p0.c(), new Function1<s1, Unit>() { // from class: com.airbnb.lottie.compose.LottieAnimationSizeNode$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                s1 s1Var = (s1) obj;
                s1Var.getClass();
                s1.k(s1Var, t1VarR, 0, 0);
                return Unit.f87273a;
            }
        });
    }
}
