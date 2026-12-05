package in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.k;
import in.swiggy.android.dls.compose.superbutton.o;
import in.swiggy.android.dls.compose.superbutton.r;
import in.swiggy.android.dls.compose.superbutton.w;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.h;
import in.swiggy.android.mxn.grid.nativemxn.j;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class ShoppingListV2FragmentViewModel extends in.swiggy.android.mvvm.aarch.a {
    public String C;
    public IFeatureFlags L;
    public u1 T;
    public u1 U;
    public u1 V;
    public final j0 W;
    public final d0 X;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.a f53096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.a f53097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.a f53098f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f53099g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f53100h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j f53101i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f53102j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f53103k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f53104l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.a f53105m;
    public dagger.a n;
    public dagger.a o;
    public dagger.b p;
    public dagger.a q;
    public dagger.a r;
    public dagger.a s;
    public dagger.a t;
    public dagger.a u;
    public dagger.a v;
    public io.reactivex.disposables.a z;
    public final ObservableField w = new ObservableField(PageType.HALF_CARD);
    public final Lazy x = LazyKt.lazy(new c(this, 4));
    public final Lazy y = LazyKt.lazy(new c(this, 5));
    public final Lazy A = LazyKt.lazy(new c(this, 6));
    public final Lazy B = LazyKt.lazy(new c(this, 7));
    public final ObservableField D = new ObservableField("");
    public final ObservableField E = new ObservableField("");
    public final ObservableBoolean F = new ObservableBoolean(true);
    public final ObservableField G = new ObservableField(4);
    public final ObservableArrayList H = new ObservableArrayList();
    public final ObservableBoolean I = new ObservableBoolean(false);
    public final ObservableField J = new ObservableField(Boolean.FALSE);
    public final ObservableField K = new ObservableField();
    public final Lazy M = LazyKt.lazy(new c(this, 8));
    public final Lazy N = LazyKt.lazy(new c(this, 9));
    public final Lazy O = LazyKt.lazy(new c(this, 10));
    public final Lazy P = LazyKt.lazy(new c(this, 0));
    public final q0 Q = i.a(new y(new o(null), k.b, in.swiggy.android.dls.compose.superbutton.b.f44479c, in.swiggy.android.dls.compose.superbutton.e.f44492a, w.f44519a, r.b, ButtonElevationConfig.OFF, "", (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, new ShoppingListV2FragmentViewModel$buttonDataModel$1(0, this, ShoppingListV2FragmentViewModel.class, "addToCart", "addToCart()V", 0), 1792));
    public final Lazy R = LazyKt.lazy(new c(this, 11));
    public final Lazy S = LazyKt.lazy(new c(this, 2));

    public ShoppingListV2FragmentViewModel() {
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.W = j0VarB;
        this.X = i.c(j0VarB);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        dagger.a aVar = this.f53102j;
        if (aVar != null) {
            ((h1) aVar.get()).h();
        } else {
            Intrinsics.l("instamartWrapperUseCase");
            throw null;
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        dagger.a aVar = this.f53102j;
        if (aVar == null) {
            Intrinsics.l("instamartWrapperUseCase");
            throw null;
        }
        ((h1) aVar.get()).i(ViewModelKt.getViewModelScope(this));
        dagger.a aVar2 = this.f53105m;
        if (aVar2 == null) {
            Intrinsics.l("instamartPageUseCase");
            throw null;
        }
        Object obj = aVar2.get();
        obj.getClass();
        ((in.swiggy.android.imCart.utils.b) obj).a(j(), false, new c(this, 1));
    }

    public final dagger.a R3() {
        dagger.a aVar = this.r;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("cart");
        throw null;
    }

    public final dagger.a S3() {
        dagger.a aVar = this.f53104l;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final void T3() {
        String string;
        Bundle bundle = this.f57508a;
        if (bundle == null || (string = bundle.getString("key_listId")) == null) {
            V3(in.swiggy.android.imshoppinglist.shoppingListV2.listing.b.f53084a);
            return;
        }
        this.C = string;
        Bundle bundle2 = this.f57508a;
        Object obj = bundle2 != null ? bundle2.get("key_page_type") : null;
        PageType pageType = obj instanceof PageType ? (PageType) obj : null;
        if (pageType != null) {
            this.w.f(pageType);
        }
        U3();
    }

    public final void U3() {
        n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new ShoppingListV2FragmentViewModel$makeApiCall$$inlined$ioScope$1(this, null), 2);
    }

    public final void V3(h hVar) {
        n.w(ViewModelKt.getViewModelScope(this), null, null, new ShoppingListV2FragmentViewModel$sendEvent$1(this, hVar, null), 3);
    }

    public final void W3(SwiggyCommonRecyclerView swiggyCommonRecyclerView) {
        swiggyCommonRecyclerView.getClass();
        ViewGroup.LayoutParams layoutParams = swiggyCommonRecyclerView.getLayoutParams();
        layoutParams.getClass();
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        eVar.Q = ((Number) this.y.getF87262a()).intValue();
        eVar.O = ((Number) this.x.getF87262a()).intValue();
        swiggyCommonRecyclerView.setLayoutParams(eVar);
        swiggyCommonRecyclerView.requestLayout();
    }

    public final void X3() {
        q0 q0Var;
        Object value;
        y yVar;
        dagger.a aVar;
        dagger.a aVar2 = this.f53098f;
        if (aVar2 == null) {
            Intrinsics.l("selectionState");
            throw null;
        }
        Iterator it = ((in.swiggy.android.mxn.instamart.shoppingList.state.a) aVar2.get()).f59992a.values().iterator();
        int iV0 = 0;
        while (it.hasNext()) {
            iV0 += CollectionsKt.v0(((in.swiggy.android.mxn.instamart.model.b) it.next()).b.values());
        }
        this.I.f(iV0 > 0);
        dagger.a aVar3 = this.f53097e;
        if (aVar3 == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        this.E.f(((in.swiggy.android.mvvm.services.k) aVar3.get()).d(in.swiggy.android.imshoppinglist.f.shopping_list_subtitle, Integer.valueOf(iV0)));
        do {
            q0Var = this.Q;
            value = q0Var.getValue();
            yVar = (y) value;
            aVar = this.f53097e;
            if (aVar == null) {
                Intrinsics.l("resourceService");
                throw null;
            }
        } while (!q0Var.j(value, y.a(yVar, null, null, null, ((in.swiggy.android.mvvm.services.k) aVar.get()).d(in.swiggy.android.imshoppinglist.f.shopping_list_add_button, Integer.valueOf(iV0)), null, 3967)));
    }

    public final String j() {
        String str = this.f53103k;
        if (str != null) {
            return str;
        }
        Intrinsics.l("screenName");
        throw null;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        io.reactivex.disposables.a aVar = this.z;
        if (aVar != null) {
            aVar.dispose();
        }
        ((in.swiggy.android.viewmodelfactoryutils.error.j) this.P.getF87262a()).a();
    }
}
