package in.swiggy.address.formV2.ui;

import androidx.compose.animation.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y2;
import kotlin.Unit;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class y implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28358a = 0;
    public final /* synthetic */ in.swiggy.address.formV2.actionHandler.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28360d;

    public /* synthetic */ y(h1 h1Var, in.swiggy.address.formV2.actionHandler.b bVar, h1 h1Var2) {
        this.f28359c = h1Var;
        this.b = bVar;
        this.f28360d = h1Var2;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f28358a;
        in.swiggy.address.formV2.actionHandler.b bVar = this.b;
        Object obj4 = this.f28360d;
        Object obj5 = this.f28359c;
        switch (i2) {
            case 0:
                androidx.compose.animation.p pVar = (androidx.compose.animation.p) obj;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                ((Integer) obj3).getClass();
                pVar.getClass();
                androidx.compose.runtime.j.a(f0.b.a(pVar), androidx.compose.runtime.internal.g.d(-2093377390, new z((y2) obj5, bVar, (y2) obj4), mVar), mVar, 56);
                break;
            default:
                in.swiggy.address.formV2.statemanagers.buildingPhoto.d dVar = (in.swiggy.address.formV2.statemanagers.buildingPhoto.d) obj5;
                in.swiggy.address.formV2.m mVar2 = (in.swiggy.address.formV2.m) obj4;
                g1 g1Var = (g1) obj;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                g1Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((i0) mVar3).g(g1Var) ? 4 : 2;
                }
                i0 i0Var = (i0) mVar3;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    androidx.compose.runtime.j.a(f0.f28251a.a(g1Var), androidx.compose.runtime.internal.g.d(-408893708, new z(dVar, mVar2, bVar), i0Var), i0Var, 56);
                } else {
                    i0Var.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ y(in.swiggy.address.formV2.statemanagers.buildingPhoto.d dVar, in.swiggy.address.formV2.m mVar, in.swiggy.address.formV2.actionHandler.b bVar) {
        this.f28359c = dVar;
        this.f28360d = mVar;
        this.b = bVar;
    }
}
