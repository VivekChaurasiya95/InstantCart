package in.swiggy.android.imshoppinglist.viewmodels;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.instamart_base.store.StoreType;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f53368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f53369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q0 f53370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f53371g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f53372h;

    public d(in.swiggy.android.analytics.interfaces.a aVar, k kVar) {
        aVar.getClass();
        kVar.getClass();
        this.f53368d = aVar;
        this.f53369e = kVar;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(ShoppingListUIState.HALF_CARD);
        this.f53370f = q0VarA;
        this.f53371g = q0VarA;
    }

    public final in.swiggy.android.analytics.gtm.c R3(String str, HashMap map) {
        String strF = this.f53369e.f(StoreType.PRIMARY);
        if (strF == null) {
            strF = "";
        }
        HashMap mapE = p0.e(new Pair("storeId", strF), new Pair("bl", "IM"));
        mapE.putAll(map);
        in.swiggy.android.analytics.gtm.c cVarV = this.f53368d.v(9999, "easy-cart-halfcard", str, "-", mapE);
        cVarV.getClass();
        return cVarV;
    }

    public final void S3(String str) {
        this.f53368d.d(R3("click-easy-cart-option", p0.e(new Pair("selectedOption", str))));
    }

    public final void T3() {
        this.f53368d.a(R3("impression-easy-cart-halfcard", new HashMap()));
    }

    public final void U3(ShoppingListUIState shoppingListUIState) {
        shoppingListUIState.getClass();
        n.w(ViewModelKt.getViewModelScope(this), null, null, new ShoppingListHalfCardFragmentViewModel$toggleUiState$1(this, shoppingListUIState, null), 3);
    }

    public final void V3() {
        n.w(ViewModelKt.getViewModelScope(this), null, null, new ShoppingListHalfCardFragmentViewModel$toggleVideoPopup$1(this, null), 3);
    }
}
