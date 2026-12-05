package in.swiggy.grouporder;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f84385a;
    public final /* synthetic */ GroupOrderInteractionFragment b;

    public /* synthetic */ c(GroupOrderInteractionFragment groupOrderInteractionFragment, int i2) {
        this.f84385a = i2;
        this.b = groupOrderInteractionFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f84385a;
        GroupOrderInteractionFragment groupOrderInteractionFragment = this.b;
        int i3 = 2;
        int i4 = 1;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                kotlin.reflect.k[] kVarArr = GroupOrderInteractionFragment.X;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(-1827173911, new c(groupOrderInteractionFragment, i4), i0Var), i0Var, 54);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                kotlin.reflect.k[] kVarArr2 = GroupOrderInteractionFragment.X;
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    h1 h1VarD = t.d(groupOrderInteractionFragment.u1().C, i0Var2, 0);
                    boolean zI = i0Var2.i(groupOrderInteractionFragment);
                    Object objU = i0Var2.U();
                    if (zI || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new b(groupOrderInteractionFragment, i3);
                        i0Var2.t0(objU);
                    }
                    in.swiggy.android.widget.list.unserviceable.restaurant.di.b.b(h1VarD, (Function0) objU, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
