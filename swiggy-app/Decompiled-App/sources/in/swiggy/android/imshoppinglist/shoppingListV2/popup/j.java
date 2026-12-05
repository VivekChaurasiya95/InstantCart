package in.swiggy.android.imshoppinglist.shoppingListV2.popup;

import android.os.Bundle;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.o;
import in.swiggy.android.dls.compose.superbutton.r;
import in.swiggy.android.dls.compose.superbutton.w;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.data.UpdateShoppingListModel;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f53167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f53168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.a f53169f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.a f53170g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f53171h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f53172i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f53173j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f53174k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f53175l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f53176m;
    public final j0 n;
    public final d0 o;
    public final Lazy p;
    public final Lazy q;
    public final ObservableArrayList r;
    public final ObservableField s;
    public final ObservableArrayList t;
    public final q0 u;
    public final androidx.databinding.b v;
    public final ObservableBoolean w;
    public final ObservableField x;
    public final ObservableBoolean y;

    public j(dagger.a aVar, dagger.a aVar2, dagger.a aVar3, dagger.a aVar4) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        this.f53167d = aVar;
        this.f53168e = aVar2;
        this.f53169f = aVar3;
        this.f53170g = aVar4;
        final int i2 = 0;
        this.f53175l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.popup.i
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                j jVar = this.b;
                switch (i3) {
                    case 0:
                        Bundle bundle = jVar.f57508a;
                        if (bundle != null) {
                            return (UpdateShoppingListModel) bundle.getParcelable("saveShoppingListPopup_updateDataModel");
                        }
                        return null;
                    case 1:
                        Object obj = jVar.f53170g.get();
                        obj.getClass();
                        BusinessLine businessLine = BusinessLine.Instamart;
                        dagger.a aVar5 = jVar.f53168e;
                        return in.swiggy.android.commonsui.utils.dls.j.a((in.swiggy.android.commonsui.utils.dls.j) obj, businessLine, Integer.valueOf(((in.swiggy.android.mvvm.services.k) aVar5.get()).n(in.swiggy.dls.componentkit.e.dls_ck_dimen_64dp)), Integer.valueOf(((in.swiggy.android.mvvm.services.k) aVar5.get()).n(in.swiggy.dls.componentkit.e.dls_ck_dimen_64dp)), false, false, 1010);
                    default:
                        Object obj2 = jVar.f53169f.get();
                        obj2.getClass();
                        return in.swiggy.android.commonsui.utils.dls.i.c((in.swiggy.android.commonsui.utils.dls.i) obj2, 0, false, null, false, 31);
                }
            }
        });
        int i3 = 24;
        this.f53176m = LazyKt.lazy(new in.swiggy.android.imOverlay.multivariant.viewmodel.j(24));
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.n = j0VarB;
        this.o = kotlinx.coroutines.flow.i.c(j0VarB);
        final int i4 = 1;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.popup.i
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                j jVar = this.b;
                switch (i5) {
                    case 0:
                        Bundle bundle = jVar.f57508a;
                        if (bundle != null) {
                            return (UpdateShoppingListModel) bundle.getParcelable("saveShoppingListPopup_updateDataModel");
                        }
                        return null;
                    case 1:
                        Object obj = jVar.f53170g.get();
                        obj.getClass();
                        BusinessLine businessLine = BusinessLine.Instamart;
                        dagger.a aVar5 = jVar.f53168e;
                        return in.swiggy.android.commonsui.utils.dls.j.a((in.swiggy.android.commonsui.utils.dls.j) obj, businessLine, Integer.valueOf(((in.swiggy.android.mvvm.services.k) aVar5.get()).n(in.swiggy.dls.componentkit.e.dls_ck_dimen_64dp)), Integer.valueOf(((in.swiggy.android.mvvm.services.k) aVar5.get()).n(in.swiggy.dls.componentkit.e.dls_ck_dimen_64dp)), false, false, 1010);
                    default:
                        Object obj2 = jVar.f53169f.get();
                        obj2.getClass();
                        return in.swiggy.android.commonsui.utils.dls.i.c((in.swiggy.android.commonsui.utils.dls.i) obj2, 0, false, null, false, 31);
                }
            }
        });
        final int i5 = 2;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.popup.i
            public final /* synthetic */ j b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                j jVar = this.b;
                switch (i6) {
                    case 0:
                        Bundle bundle = jVar.f57508a;
                        if (bundle != null) {
                            return (UpdateShoppingListModel) bundle.getParcelable("saveShoppingListPopup_updateDataModel");
                        }
                        return null;
                    case 1:
                        Object obj = jVar.f53170g.get();
                        obj.getClass();
                        BusinessLine businessLine = BusinessLine.Instamart;
                        dagger.a aVar5 = jVar.f53168e;
                        return in.swiggy.android.commonsui.utils.dls.j.a((in.swiggy.android.commonsui.utils.dls.j) obj, businessLine, Integer.valueOf(((in.swiggy.android.mvvm.services.k) aVar5.get()).n(in.swiggy.dls.componentkit.e.dls_ck_dimen_64dp)), Integer.valueOf(((in.swiggy.android.mvvm.services.k) aVar5.get()).n(in.swiggy.dls.componentkit.e.dls_ck_dimen_64dp)), false, false, 1010);
                    default:
                        Object obj2 = jVar.f53169f.get();
                        obj2.getClass();
                        return in.swiggy.android.commonsui.utils.dls.i.c((in.swiggy.android.commonsui.utils.dls.i) obj2, 0, false, null, false, 31);
                }
            }
        });
        this.r = new ObservableArrayList();
        ObservableField observableField = new ObservableField("");
        this.s = observableField;
        this.t = new ObservableArrayList();
        o oVar = new o(null);
        CharSequence charSequence = (CharSequence) observableField.b;
        this.u = kotlinx.coroutines.flow.i.a(new y(oVar, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.b.f44479c, (charSequence == null || StringsKt.T(charSequence)) ? in.swiggy.android.dls.compose.superbutton.d.f44487a : in.swiggy.android.dls.compose.superbutton.e.f44492a, w.f44519a, r.b, ButtonElevationConfig.OFF, "Save list", (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, new SaveShoppingListViewModel$buttonDataModel$1(0, this, j.class, "onSubmit", "onSubmit()V", 0), 1792));
        this.v = new androidx.databinding.b(this, i3);
        this.w = new ObservableBoolean(false);
        this.x = new ObservableField("");
        this.y = new ObservableBoolean(false);
    }

    public final void R3() {
        this.y.f(true);
        n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new SaveShoppingListViewModel$moveNameCursorToEnd$$inlined$uiScope$1(null, this), 2);
    }

    public final void S3(d dVar) {
        n.w(ViewModelKt.getViewModelScope(this), null, null, new SaveShoppingListViewModel$sendEvent$1(this, dVar, null), 3);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        HashMap mapE = p0.e(new Pair("bl", "IM"));
        dagger.a aVar = this.f53174k;
        if (aVar == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) aVar.get();
        String str = this.f53173j;
        if (str == null) {
            Intrinsics.l("screenName");
            throw null;
        }
        in.swiggy.android.analytics.gtm.c cVarS = aVar2.s(str, "impression-save-list-cta", "-", 9999, "-", mapE);
        dagger.a aVar3 = this.f53174k;
        if (aVar3 == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        ((in.swiggy.android.analytics.interfaces.a) aVar3.get()).a(cVarS);
        this.s.z(this.v);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.s.y3(this.v);
        this.r.clear();
    }
}
