package in.swiggy.android.dls.compose.superbutton;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44480a;
    public final /* synthetic */ y b;

    public /* synthetic */ b0(y yVar, int i2) {
        this.f44480a = i2;
        this.b = yVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f44480a;
        y yVar = this.b;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                    if (i0Var.I()) {
                        i0Var.c0();
                    } else {
                        coil3.network.g.c(yVar, ((o) yVar.f44520a).f44512e, mVar, 0, 0);
                    }
                } else {
                    coil3.network.g.c(yVar, ((o) yVar.f44520a).f44512e, mVar, 0, 0);
                }
                break;
            case 1:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var2.I()) {
                        i0Var2.c0();
                    } else {
                        coil3.network.g.c(yVar, ((p) yVar.f44520a).f44514f, mVar2, 0, 4);
                    }
                } else {
                    coil3.network.g.c(yVar, ((p) yVar.f44520a).f44514f, mVar2, 0, 4);
                }
                break;
            default:
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                    if (i0Var3.I()) {
                        i0Var3.c0();
                    } else {
                        coil3.network.g.c(yVar, null, mVar3, 48, 4);
                    }
                } else {
                    coil3.network.g.c(yVar, null, mVar3, 48, 4);
                }
                break;
        }
        return Unit.f87273a;
    }
}
