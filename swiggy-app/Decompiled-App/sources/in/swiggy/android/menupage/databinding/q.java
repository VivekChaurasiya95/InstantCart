package in.swiggy.android.menupage.databinding;

import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56218a;
    public in.swiggy.android.mvvm.viewmodels.k b;

    public /* synthetic */ q(int i2) {
        this.f56218a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List listE0;
        List<MroCartEntry> activeCartEntries;
        switch (this.f56218a) {
            case 0:
                this.b.D4();
                break;
            default:
                in.swiggy.android.mvvm.viewmodels.k kVar = this.b;
                kVar.getClass();
                in.swiggy.android.mvvm.viewmodels.k.G4(kVar, "click-view-all-cart", null, 14);
                ICartServiceProvider iCartServiceProvider = kVar.X1;
                if (iCartServiceProvider == null || (activeCartEntries = iCartServiceProvider.getActiveCartEntries()) == null) {
                    listE0 = null;
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = activeCartEntries.iterator();
                    while (it.hasNext()) {
                        in.swiggy.android.repositories.cart.interfaces.cart.a cart = ((MroCartEntry) it.next()).getCartService().getCart();
                        if (cart != null) {
                            arrayList.add(cart);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : arrayList) {
                        in.swiggy.android.repositories.cart.interfaces.cart.a aVar = (in.swiggy.android.repositories.cart.interfaces.cart.a) obj;
                        if (!aVar.isEmpty() && aVar.u() == com.facebook.appevents.f.b) {
                            arrayList2.add(obj);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        String strG0 = ((in.swiggy.android.repositories.cart.interfaces.cart.a) it2.next()).g0();
                        if (strG0 == null || StringsKt.T(strG0)) {
                            strG0 = null;
                        }
                        if (strG0 != null) {
                            arrayList3.add(strG0);
                        }
                    }
                    listE0 = CollectionsKt.E0(CollectionsKt.H0(arrayList3));
                }
                if (listE0 == null) {
                    listE0 = EmptyList.f87280a;
                }
                if (!listE0.isEmpty()) {
                    ICartServiceProvider iCartServiceProvider2 = kVar.X1;
                    if (iCartServiceProvider2 != null) {
                        ICartServiceProvider.retainSelectedRestaurantIds$default(iCartServiceProvider2, null, listE0, 1, null);
                    }
                    in.swiggy.android.menupage.viewmodel.l lVar = kVar.t2;
                    if (lVar != null) {
                        lVar.invoke();
                    }
                }
                break;
        }
        return null;
    }
}
