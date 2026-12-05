package in.swiggy.android.dls.compose.addbutton;

import androidx.compose.runtime.i0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class w implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44181a;
    public final /* synthetic */ androidx.compose.runtime.internal.f b;

    public /* synthetic */ w(androidx.compose.runtime.internal.f fVar, int i2) {
        this.f44181a = i2;
        this.b = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f44181a;
        androidx.compose.runtime.internal.f fVar = this.b;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    i0 i0Var = (i0) mVar;
                    if (i0Var.I()) {
                        i0Var.c0();
                    } else {
                        fVar.invoke(mVar, 6);
                    }
                } else {
                    fVar.invoke(mVar, 6);
                }
                break;
            default:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    i0 i0Var2 = (i0) mVar2;
                    if (i0Var2.I()) {
                        i0Var2.c0();
                    } else {
                        fVar.invoke(mVar2, 0);
                    }
                } else {
                    fVar.invoke(mVar2, 0);
                }
                break;
        }
        return Unit.f87273a;
    }
}
