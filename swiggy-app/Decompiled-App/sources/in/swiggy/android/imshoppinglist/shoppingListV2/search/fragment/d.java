package in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment;

import androidx.databinding.ObservableArrayList;
import androidx.work.impl.model.p;
import in.swiggy.android.tejas.feature.home.model.m;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53272a;
    public final /* synthetic */ ShoppingListSearchFragmentViewModel b;

    public /* synthetic */ d(ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel, int i2) {
        this.f53272a = i2;
        this.b = shoppingListSearchFragmentViewModel;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f53272a;
        ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel = this.b;
        switch (i2) {
            case 0:
                ObservableArrayList observableArrayList = shoppingListSearchFragmentViewModel.f53262m;
                observableArrayList.clear();
                observableArrayList.addAll((List) obj);
                return Unit.f87273a;
            case 1:
                in.swiggy.android.imshoppinglist.shoppingListV2.search.data.e eVar = (in.swiggy.android.imshoppinglist.shoppingListV2.search.data.e) obj;
                ObservableArrayList observableArrayList2 = shoppingListSearchFragmentViewModel.f53262m;
                observableArrayList2.clear();
                shoppingListSearchFragmentViewModel.R3().g();
                m mVar = eVar.b;
                if (mVar != null) {
                    shoppingListSearchFragmentViewModel.R3().d(mVar, eVar.f53239c, true);
                }
                observableArrayList2.addAll(eVar.f53238a);
                return Unit.f87273a;
            default:
                in.swiggy.android.imshoppinglist.shoppingListV2.search.data.c cVar = (in.swiggy.android.imshoppinglist.shoppingListV2.search.data.c) obj;
                if (Intrinsics.e(cVar, in.swiggy.android.imshoppinglist.shoppingListV2.search.data.a.f53230a)) {
                    shoppingListSearchFragmentViewModel.R3().c();
                } else {
                    if (!(cVar instanceof in.swiggy.android.imshoppinglist.shoppingListV2.search.data.b)) {
                        p.j();
                        return null;
                    }
                    in.swiggy.android.imshoppinglist.shoppingListV2.search.data.b bVar = (in.swiggy.android.imshoppinglist.shoppingListV2.search.data.b) cVar;
                    m mVar2 = bVar.b;
                    if (mVar2 != null) {
                        shoppingListSearchFragmentViewModel.R3().d(mVar2, bVar.f53232c, true);
                    }
                    shoppingListSearchFragmentViewModel.f53262m.addAll(bVar.f53231a);
                }
                return Unit.f87273a;
        }
    }
}
