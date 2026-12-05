package in.swiggy.android.compose.instamart.print;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import in.swiggy.android.compose.screen.host.g2;
import in.swiggy.android.rating.compose.screen.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33490a;
    public final /* synthetic */ g2 b;

    public /* synthetic */ a(g2 g2Var, int i2) {
        this.f33490a = i2;
        this.b = g2Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f33490a;
        g2 g2Var = this.b;
        m mVar = (m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ((b) g2Var.f34949a).a(i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ((d) g2Var.f34949a).a(i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
            default:
                i0 i0Var3 = (i0) mVar;
                if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ((g) g2Var.f34949a).a(i0Var3, 0);
                } else {
                    i0Var3.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
