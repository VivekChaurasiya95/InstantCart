package in.swiggy.android.imshoppinglist.shoppingListV2.popup;

import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.n;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.theme.ThemeColorMode;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53162a;
    public final /* synthetic */ SaveShoppingListPopup b;

    public /* synthetic */ e(SaveShoppingListPopup saveShoppingListPopup, int i2) {
        this.f53162a = i2;
        this.b = saveShoppingListPopup;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f53162a;
        SaveShoppingListPopup saveShoppingListPopup = this.b;
        int i3 = 1;
        m mVar = (m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                int i4 = SaveShoppingListPopup.a2;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(ThemeColorMode.InstamartLight, androidx.compose.runtime.internal.g.d(-1144740291, new e(saveShoppingListPopup, i3), i0Var), i0Var, 54);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                int i5 = SaveShoppingListPopup.a2;
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.instamart_widgets.di.b.i((y) FlowExtKt.collectAsStateWithLifecycle(((j) saveShoppingListPopup.E1()).u, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7).getValue(), n2.e(n.b, 1.0f), null, null, null, null, i0Var2, 48, 60);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
