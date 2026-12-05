package in.swiggy.android.giftingCart;

import androidx.concurrent.futures.q;
import in.swiggy.android.giftingCartKit.models.GiftingItemType;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f51627a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MenuItem f51628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CTA f51629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Restaurant f51630e;

    public /* synthetic */ b(String str, d dVar, MenuItem menuItem, CTA cta, Restaurant restaurant) {
        this.f51627a = str;
        this.b = dVar;
        this.f51628c = menuItem;
        this.f51629d = cta;
        this.f51630e = restaurant;
    }

    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r0v18 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2;
        ?? r0;
        int i3;
        in.swiggy.android.giftingCartKit.operations.f aVar;
        Object obj2;
        String link;
        d dVar = this.b;
        Lazy lazy = dVar.f51651l;
        String str = ((MenuItemInCart) obj).m().mId;
        String str2 = this.f51627a;
        if (Intrinsics.e(str, str2)) {
            Map map = (Map) lazy.getF87262a();
            q qVar = dVar.f51648i;
            e eVar = dVar.f51644e;
            LinkedHashMap linkedHashMap = dVar.f51652m;
            LinkedHashMap linkedHashMap2 = dVar.f51650k;
            Object obj3 = map.get(str2);
            if (obj3 == null) {
                obj3 = 0;
                map.put(str2, obj3);
            }
            int iIntValue = ((Number) obj3).intValue();
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = dVar.f51642c.getCart();
            MenuItem menuItem = this.f51628c;
            int iC0 = cart.c0(menuItem);
            if (iC0 != iIntValue) {
                String str3 = (String) linkedHashMap.get(str2);
                if (str3 != null) {
                    e eVar2 = dVar.f51644e;
                    Restaurant restaurant = this.f51630e;
                    if (iC0 > iIntValue) {
                        GiftingItemType giftingItemType = GiftingItemType.FOOD;
                        CTA cta = this.f51629d;
                        if (cta != null) {
                            link = cta.getLink();
                            obj2 = null;
                        } else {
                            obj2 = null;
                            link = null;
                        }
                        e.b(eVar2, str2, giftingItemType, link, iC0 - iIntValue, 16);
                        i3 = 3;
                        i2 = iC0;
                        aVar = new in.swiggy.android.giftingCartKit.operations.c(menuItem, restaurant, str3, null, 16);
                        r0 = obj2;
                    } else {
                        r0 = 0;
                        i2 = iC0;
                        i3 = 3;
                        if (eVar2.d() != null && eVar.d() == GiftingItemType.FOOD) {
                            str2.getClass();
                            eVar.g(iIntValue - i2, str2);
                        }
                        aVar = new in.swiggy.android.giftingCartKit.operations.a(menuItem, restaurant, str3);
                    }
                    n.w(qVar, r0, r0, new GiftingCartImpl$subscribeToFoodItemChanges$subscription$1$1(dVar, aVar, r0), i3);
                } else {
                    i2 = iC0;
                }
            } else {
                i2 = iC0;
                n.w(qVar, null, null, new GiftingCartImpl$subscribeToFoodItemChanges$subscription$1$2(dVar, null), 3);
            }
            ((Map) lazy.getF87262a()).put(str2, Integer.valueOf(i2));
            if (i2 == 0) {
                io.reactivex.disposables.b bVar = (io.reactivex.disposables.b) linkedHashMap2.get(str2);
                if (bVar != null) {
                    dVar.f51649j.a(bVar);
                }
                io.reactivex.disposables.b bVar2 = (io.reactivex.disposables.b) linkedHashMap2.get(str2);
                if (bVar2 != null) {
                    bVar2.dispose();
                }
                linkedHashMap2.remove(str2);
                ((Map) lazy.getF87262a()).remove(str2);
                linkedHashMap.remove(str2);
            }
        }
        return Unit.f87273a;
    }
}
