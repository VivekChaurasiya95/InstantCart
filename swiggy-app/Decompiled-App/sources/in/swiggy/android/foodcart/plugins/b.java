package in.swiggy.android.foodcart.plugins;

import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.CartUpdateParams;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.UpdateLocalCartRequestPayload;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51224a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f51225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f51226d;

    public /* synthetic */ b(f fVar, ICartServiceProvider iCartServiceProvider, String str, ArrayList arrayList) {
        this.f51224a = 2;
        this.b = iCartServiceProvider;
        this.f51225c = str;
        this.f51226d = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f51224a;
        Object obj = this.f51226d;
        Object obj2 = this.f51225c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                return ((ICartServiceProvider) obj3).getCartService(new CartServiceProviderContext((String) obj2, (String) obj));
            case 1:
                ((f) obj3).f51234e.syncDeliveryAddressToRemainingCarts((Address) obj2, (LinkedHashSet) obj);
                return Unit.f87273a;
            case 2:
                ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) obj3;
                String str = (String) obj2;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) obj).iterator();
                while (true) {
                    String str2 = null;
                    if (!it.hasNext()) {
                        Set setI0 = CollectionsKt.I0(arrayList);
                        List<MroCartEntry> activeCartEntriesForScope = iCartServiceProvider.getActiveCartEntriesForScope(str);
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<T> it2 = activeCartEntriesForScope.iterator();
                        while (it2.hasNext()) {
                            String restaurantId = ((MroCartEntry) it2.next()).getContext().getRestaurantId();
                            if (StringsKt.T(restaurantId)) {
                                restaurantId = null;
                            }
                            if (restaurantId != null) {
                                arrayList2.add(restaurantId);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj4 : arrayList2) {
                            if (!setI0.contains((String) obj4)) {
                                arrayList3.add(obj4);
                            }
                        }
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            iCartServiceProvider.clearFoodCart(new CartServiceProviderContext((String) it3.next(), str));
                        }
                        return Unit.f87273a;
                    }
                    String str3 = ((CartUpdateParams) it.next()).f65106a;
                    if (str3 != null && !StringsKt.T(str3)) {
                        str2 = str3;
                    }
                    if (str2 != null) {
                        arrayList.add(str2);
                    }
                }
                break;
            default:
                ((f) obj3).J((String) obj2, (UpdateLocalCartRequestPayload) obj);
                return Unit.f87273a;
        }
    }

    public /* synthetic */ b(int i2, Object obj, Object obj2, Object obj3) {
        this.f51224a = i2;
        this.b = obj;
        this.f51225c = obj2;
        this.f51226d = obj3;
    }
}
