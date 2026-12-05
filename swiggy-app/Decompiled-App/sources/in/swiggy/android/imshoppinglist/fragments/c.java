package in.swiggy.android.imshoppinglist.fragments;

import androidx.compose.animation.c0;
import androidx.compose.animation.o;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.fragments.j;
import in.swiggy.android.imshoppinglist.viewmodels.ShoppingListUIState;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53063a;
    public final /* synthetic */ ShoppingListHalfCardFragment b;

    public /* synthetic */ c(ShoppingListHalfCardFragment shoppingListHalfCardFragment, int i2) {
        this.f53063a = i2;
        this.b = shoppingListHalfCardFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f53063a;
        ShoppingListHalfCardFragment shoppingListHalfCardFragment = this.b;
        int i3 = 1;
        m mVar = (m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(in.swiggy.android.apputils.c.h(BusinessLine.Instamart, AppType.Instamart, null, 28), androidx.compose.runtime.internal.g.d(1534413628, new c(shoppingListHalfCardFragment, i3), i0Var), i0Var, 48);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(shoppingListHalfCardFragment.v1().f53371g, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
                    boolean z = y2VarCollectAsStateWithLifecycle.getValue() == ShoppingListUIState.HALF_CARD;
                    Object objU = i0Var2.U();
                    if (objU == l.f6605a) {
                        objU = new j(20);
                        i0Var2.t0(objU);
                    }
                    o.d(z, null, null, c0.t((Function1) objU), null, androidx.compose.runtime.internal.g.d(2081162260, new in.swiggy.android.dogallery.ui.gallery.tab.a(shoppingListHalfCardFragment, 3), i0Var2), i0Var2, 199680, 22);
                    if (y2VarCollectAsStateWithLifecycle.getValue() == ShoppingListUIState.LOADER) {
                        i0Var2.j0(380757493);
                        in.swiggy.android.composer.feature.shoppingList.ui.a.e(true, i0Var2, 1, 54);
                    } else {
                        i0Var2.j0(373643334);
                    }
                    i0Var2.s(false);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
