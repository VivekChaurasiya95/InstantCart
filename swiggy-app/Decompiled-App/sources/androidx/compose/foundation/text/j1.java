package androidx.compose.foundation.text;

import kotlin.Unit;

/* JADX INFO: loaded from: classes3.dex */
public final class j1 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.collection.l0 f4872a;
    public final /* synthetic */ k1 b;

    public j1(androidx.collection.l0 l0Var, k1 k1Var) {
        this.f4872a = l0Var;
        this.b = k1Var;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        androidx.compose.foundation.interaction.k kVar = (androidx.compose.foundation.interaction.k) obj;
        boolean z = kVar instanceof androidx.compose.foundation.interaction.i;
        androidx.collection.l0 l0Var = this.f4872a;
        if (z || (kVar instanceof androidx.compose.foundation.interaction.f) || (kVar instanceof androidx.compose.foundation.interaction.n)) {
            l0Var.a(kVar);
        } else if (kVar instanceof androidx.compose.foundation.interaction.j) {
            l0Var.j(((androidx.compose.foundation.interaction.j) kVar).f3507a);
        } else if (kVar instanceof androidx.compose.foundation.interaction.g) {
            l0Var.j(((androidx.compose.foundation.interaction.g) kVar).f3506a);
        } else if (kVar instanceof androidx.compose.foundation.interaction.o) {
            l0Var.j(((androidx.compose.foundation.interaction.o) kVar).f3511a);
        } else if (kVar instanceof androidx.compose.foundation.interaction.m) {
            l0Var.j(((androidx.compose.foundation.interaction.m) kVar).f3509a);
        }
        Object[] objArr = l0Var.f2162a;
        int i2 = l0Var.b;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            k1 k1Var = this.b;
            if (i3 >= i2) {
                ((androidx.compose.runtime.s2) k1Var.b).j(i4);
                return Unit.f87273a;
            }
            androidx.compose.foundation.interaction.k kVar2 = (androidx.compose.foundation.interaction.k) objArr[i3];
            if (kVar2 instanceof androidx.compose.foundation.interaction.i) {
                k1Var.getClass();
                i4 |= 2;
            } else if (kVar2 instanceof androidx.compose.foundation.interaction.f) {
                k1Var.getClass();
                i4 |= 1;
            } else if (kVar2 instanceof androidx.compose.foundation.interaction.n) {
                k1Var.getClass();
                i4 |= 4;
            }
            i3++;
        }
    }
}
