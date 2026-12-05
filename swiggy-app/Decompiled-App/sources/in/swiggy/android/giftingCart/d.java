package in.swiggy.android.giftingCart;

import androidx.concurrent.futures.q;
import androidx.work.impl.model.p;
import coil.compose.h;
import com.google.android.exoplayer2.util.r;
import in.swiggy.android.giftingCartKit.models.GiftingItemType;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.data.l;
import in.swiggy.android.imCart.y;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import io.reactivex.s;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.internal.j;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f51641a;
    public final in.swiggy.android.cartkit.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ICartService f51642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f51643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f51644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.discovery.gifting.b f51645f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j0 f51646g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j0 f51647h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f51648i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final io.reactivex.disposables.a f51649j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f51650k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f51651l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinkedHashMap f51652m;

    public d(y yVar, in.swiggy.android.cartkit.interfaces.a aVar, ICartService iCartService, e eVar, in.swiggy.android.discovery.gifting.b bVar) {
        io.reactivex.android.schedulers.e eVarA = io.reactivex.android.schedulers.b.a();
        yVar.getClass();
        aVar.getClass();
        iCartService.getClass();
        eVar.getClass();
        bVar.getClass();
        this.f51641a = yVar;
        this.b = aVar;
        this.f51642c = iCartService;
        this.f51643d = eVarA;
        this.f51644e = eVar;
        this.f51645f = bVar;
        j0 j0VarB = k.b(0, 0, null, 7);
        this.f51646g = j0VarB;
        this.f51647h = j0VarB;
        this.f51648i = n.a(o0.f88175a.plus(n.d()));
        this.f51649j = new io.reactivex.disposables.a();
        this.f51650k = new LinkedHashMap();
        this.f51651l = LazyKt.lazy(new in.swiggy.android.fragments.scenesOnboarding.c(this, 3));
        this.f51652m = new LinkedHashMap();
    }

    public final d0 a() {
        j jVarQ = i.q(this.f51647h, new kotlinx.coroutines.flow.s(new h(this.f51641a.x(), 11), 1));
        kotlinx.coroutines.flow.o0 o0Var = new kotlinx.coroutines.flow.o0(0L, Long.MAX_VALUE);
        r rVarD = k.d(jVarQ, 0);
        j0 j0VarA = k.a(0, rVarD.f19746a, (BufferOverflow) rVarD.f19747c);
        return new d0(j0VarA, k.g(this.f51648i, (CoroutineContext) rVarD.f19748d, (kotlinx.coroutines.flow.g) rVarD.b, j0VarA, o0Var, k.b));
    }

    public final in.swiggy.android.giftingCartKit.models.a b() {
        y yVar = this.f51641a;
        boolean z = yVar.getCart() instanceof c0;
        ICartService iCartService = this.f51642c;
        return z ? new in.swiggy.android.giftingCartKit.models.a(((c0) yVar.getCart()).f52017a, iCartService.getCart()) : new in.swiggy.android.giftingCartKit.models.a(null, iCartService.getCart());
    }

    public final int c(String str, GiftingItemType giftingItemType) {
        List<l> list;
        str.getClass();
        giftingItemType.getClass();
        int i2 = c.f51631a[giftingItemType.ordinal()];
        int iP = 0;
        if (i2 == 1) {
            in.swiggy.android.imCart.data.i iVar = b().f51673a;
            if (iVar != null && (list = iVar.b) != null) {
                for (l lVar : list) {
                    if (Intrinsics.e(lVar.f52273a, str)) {
                        iP += lVar.b;
                    }
                }
            }
        } else {
            if (i2 != 2) {
                p.j();
                return 0;
            }
            in.swiggy.android.repositories.cart.interfaces.cart.a aVar = b().b;
            if (aVar != null) {
                for (MenuItemInCart menuItemInCart : aVar.B()) {
                    menuItemInCart.getClass();
                    if (Intrinsics.e(menuItemInCart.m().mId, str)) {
                        iP = menuItemInCart.p() + iP;
                    }
                }
                return iP;
            }
        }
        return iP;
    }

    public final void d(MenuItem menuItem, Restaurant restaurant, String str, CTA cta) {
        d dVar;
        io.reactivex.disposables.b bVarK;
        String str2 = menuItem.mId;
        LinkedHashMap linkedHashMap = this.f51650k;
        if (linkedHashMap.containsKey(str2)) {
            return;
        }
        this.f51652m.put(str2, str);
        io.reactivex.d dVarSubscribeMenuItemChanged = this.f51642c.subscribeMenuItemChanged(str2);
        if (dVarSubscribeMenuItemChanged != null) {
            dVar = this;
            bVarK = dVarSubscribeMenuItemChanged.i(this.f51643d).k(new in.swiggy.android.feature.collection.compose.d(new b(str2, dVar, menuItem, cta, restaurant), 22));
        } else {
            dVar = this;
            bVarK = null;
        }
        if (bVarK != null) {
            linkedHashMap.put(str2, bVarK);
            dVar.f51649j.b(bVarK);
        }
    }

    public final int e() {
        List list;
        in.swiggy.android.giftingCartKit.models.a aVarB = b();
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar = aVarB.b;
        int iS = aVar != null ? aVar.S() : 0;
        in.swiggy.android.imCart.data.i iVar = aVarB.f51673a;
        if (iVar != null && (list = iVar.b) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iS += ((l) it.next()).b;
            }
        }
        return iS;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x008d  */
    public final void f(in.swiggy.android.giftingCartKit.operations.f fVar) {
        boolean z = fVar instanceof in.swiggy.android.giftingCartKit.operations.a;
        Lazy lazy = this.f51651l;
        in.swiggy.android.cartkit.interfaces.a aVar = this.b;
        if (z) {
            in.swiggy.android.giftingCartKit.operations.a aVar2 = (in.swiggy.android.giftingCartKit.operations.a) fVar;
            String str = aVar2.f51686c;
            Restaurant restaurant = aVar2.b;
            MenuItem menuItem = aVar2.f51685a;
            aVar.e(menuItem, restaurant, str);
            d(menuItem, restaurant, str, null);
            return;
        }
        boolean z2 = fVar instanceof in.swiggy.android.giftingCartKit.operations.b;
        y yVar = this.f51641a;
        if (z2) {
            in.swiggy.android.giftingCartKit.operations.b bVar = (in.swiggy.android.giftingCartKit.operations.b) fVar;
            yVar.o(new in.swiggy.android.imCart.operations.e(bVar.f51687a, bVar.b, bVar.f51688c, bVar.f51689d, bVar.f51690e));
            return;
        }
        if (!(fVar instanceof in.swiggy.android.giftingCartKit.operations.c)) {
            if (fVar instanceof in.swiggy.android.giftingCartKit.operations.d) {
                in.swiggy.android.giftingCartKit.operations.d dVar = (in.swiggy.android.giftingCartKit.operations.d) fVar;
                yVar.o(new in.swiggy.android.imCart.operations.f(dVar.f51695a, dVar.b, dVar.f51696c, dVar.f51697d, dVar.f51698e, dVar.f51699f, dVar.f51700g, false, false, null, 1792));
                return;
            }
            return;
        }
        ICartService iCartService = this.f51642c;
        if (iCartService.getCart().o() != null) {
            in.swiggy.android.giftingCartKit.operations.c cVar = (in.swiggy.android.giftingCartKit.operations.c) fVar;
            if (Intrinsics.e(iCartService.getCart().g0(), cVar.b.mId)) {
                in.swiggy.android.giftingCartKit.operations.c cVar2 = (in.swiggy.android.giftingCartKit.operations.c) fVar;
                aVar.A(cVar2.f51691a, cVar2.b, cVar2.f51692c, cVar2.f51693d);
            } else {
                this.b.x(cVar.f51691a, cVar.b, iCartService.getCart().g0(), iCartService.getCart().o().f(), new in.swiggy.android.customisationsheets.sheets.ui.f(this, 4));
            }
        } else {
            in.swiggy.android.giftingCartKit.operations.c cVar3 = (in.swiggy.android.giftingCartKit.operations.c) fVar;
            aVar.A(cVar3.f51691a, cVar3.b, cVar3.f51692c, cVar3.f51693d);
        }
        in.swiggy.android.giftingCartKit.operations.c cVar4 = (in.swiggy.android.giftingCartKit.operations.c) fVar;
        d(cVar4.f51691a, cVar4.b, cVar4.f51692c, cVar4.f51694e);
    }
}
