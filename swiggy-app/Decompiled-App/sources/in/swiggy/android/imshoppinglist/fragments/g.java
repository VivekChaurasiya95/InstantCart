package in.swiggy.android.imshoppinglist.fragments;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.imshoppinglist.viewmodels.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53068a;
    public final /* synthetic */ ShoppingListResultsFragment b;

    public /* synthetic */ g(ShoppingListResultsFragment shoppingListResultsFragment, int i2) {
        this.f53068a = i2;
        this.b = shoppingListResultsFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f53068a;
        ShoppingListResultsFragment shoppingListResultsFragment = this.b;
        int i3 = 2;
        m mVar = (m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                int i4 = ShoppingListResultsFragment.y1;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(ThemeColorMode.InstamartLight, androidx.compose.runtime.internal.g.d(-1249043041, new g(shoppingListResultsFragment, i3), i0Var), i0Var, 54);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                int i5 = ShoppingListResultsFragment.y1;
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(ThemeColorMode.InstamartLight, androidx.compose.runtime.internal.g.d(-909335082, new g(shoppingListResultsFragment, 3), i0Var2), i0Var2, 54);
                } else {
                    i0Var2.c0();
                }
                break;
            case 2:
                int i6 = ShoppingListResultsFragment.y1;
                i0 i0Var3 = (i0) mVar;
                if (i0Var3.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.composer.feature.shoppingList.ui.a.e(false, i0Var3, ((i) shoppingListResultsFragment.u1()).A.size(), 6);
                } else {
                    i0Var3.c0();
                }
                break;
            default:
                int i7 = ShoppingListResultsFragment.y1;
                i0 i0Var4 = (i0) mVar;
                if (i0Var4.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    h1 h1VarD = t.d(((i) shoppingListResultsFragment.u1()).D, i0Var4, 0);
                    int size = ((i) shoppingListResultsFragment.u1()).A.size();
                    String str = (String) h1VarD.getValue();
                    boolean zI = i0Var4.i(shoppingListResultsFragment);
                    Object objU = i0Var4.U();
                    if (zI || objU == l.f6605a) {
                        objU = new f(shoppingListResultsFragment, 1);
                        i0Var4.t0(objU);
                    }
                    in.swiggy.android.composer.feature.shoppingList.ui.b.a(null, size, str, (Function0) objU, i0Var4, 0, 1);
                } else {
                    i0Var4.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
