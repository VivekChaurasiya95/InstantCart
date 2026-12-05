package in.swiggy.android.instamart.usecase;

import in.swiggy.android.imshoppinglist.shoppingListV2.popup.SaveShoppingListViewModel$onSubmit$$inlined$ioScope$1;
import in.swiggy.android.tejas.im.userPrefrence.k;
import in.swiggy.android.tejas.im.userPrefrence.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f54168a;
    public final dagger.a b;

    public d(k kVar, dagger.a aVar) {
        aVar.getClass();
        this.f54168a = kVar;
        this.b = aVar;
    }

    public final Object a(l lVar, SaveShoppingListViewModel$onSubmit$$inlined$ioScope$1 saveShoppingListViewModel$onSubmit$$inlined$ioScope$1) {
        e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.scheduling.d.f88225a, new SaveShoppingListUseCase$invoke$2(lVar, this, null), saveShoppingListViewModel$onSubmit$$inlined$ioScope$1);
    }
}
