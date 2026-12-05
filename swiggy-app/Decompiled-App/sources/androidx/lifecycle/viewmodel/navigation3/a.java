package androidx.lifecycle.viewmodel.navigation3;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.navigation3.runtime.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10882a;
    public final /* synthetic */ g b;

    public /* synthetic */ a(g gVar, int i2) {
        this.f10882a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f10882a;
        g gVar = this.b;
        m mVar = (m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                return ViewModelStoreNavEntryDecorator._init_$lambda$1$1(gVar, mVar, iIntValue);
            case 1:
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    gVar.a(i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 2:
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    gVar.a(i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 3:
                i0 i0Var3 = (i0) mVar;
                if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    gVar.a(i0Var3, 0);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            default:
                i0 i0Var4 = (i0) mVar;
                if (i0Var4.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    gVar.a(i0Var4, 0);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
        }
    }
}
