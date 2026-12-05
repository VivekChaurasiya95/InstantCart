package androidx.compose.foundation.lazy;

import kotlin.Unit;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3897a;
    public final /* synthetic */ androidx.compose.runtime.internal.f b;

    public /* synthetic */ k(androidx.compose.runtime.internal.f fVar, int i2) {
        this.f3897a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2 = this.f3897a;
        androidx.compose.runtime.internal.f fVar = this.b;
        switch (i2) {
            case 0:
                d dVar = (d) obj;
                ((Integer) obj2).getClass();
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((androidx.compose.runtime.i0) mVar).g(dVar) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 131) != 130)) {
                    fVar.invoke(dVar, i0Var, Integer.valueOf(iIntValue & 14));
                } else {
                    i0Var.c0();
                }
                break;
            default:
                androidx.compose.foundation.lazy.grid.j jVar = (androidx.compose.foundation.lazy.grid.j) obj;
                ((Integer) obj2).getClass();
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((androidx.compose.runtime.i0) mVar2).g(jVar) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 131) != 130)) {
                    fVar.invoke(jVar, i0Var2, Integer.valueOf(iIntValue2 & 14));
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
