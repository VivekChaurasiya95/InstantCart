package in.swiggy.android.imshoppinglist;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53044a;
    public final /* synthetic */ in.swiggy.android.composer.dls.a b;

    public /* synthetic */ a(in.swiggy.android.composer.dls.a aVar, int i2) {
        this.f53044a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f53044a;
        in.swiggy.android.composer.dls.a aVar = this.b;
        m mVar = (m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    i0Var.j0(859535015);
                    in.swiggy.android.dls.compose.utils.c.a(aVar.f37769a, aVar.b, 24576, 0, aVar.f37770c, aVar.f37771d, i0Var, n.b);
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    i0Var2.j0(-30912074);
                    in.swiggy.android.dls.compose.utils.c.a(aVar.f37769a, aVar.b, 24576, 0, aVar.f37770c, aVar.f37771d, i0Var2, n.b);
                    i0Var2.s(false);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
