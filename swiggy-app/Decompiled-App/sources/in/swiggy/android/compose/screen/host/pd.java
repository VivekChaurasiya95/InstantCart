package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.header.model.FasterOutletBanner;
import in.swiggy.android.tejas.commons.oldapi.models.menu.FastestOutletViewType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class pd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dagger.y8 f35389a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f35390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f35391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f35392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f35393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f35394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f35395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function1 f35396i;

    public pd(MenuRoute menuRoute, in.swiggy.android.dagger.y8 y8Var) {
        menuRoute.getClass();
        y8Var.getClass();
        this.f35389a = y8Var;
        this.b = menuRoute.v;
        this.f35390c = s0.D(menuRoute);
        this.f35393f = menuRoute.f34503i;
        this.f35394g = menuRoute.J;
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[LOOP:0: B:81:0x0126->B:100:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x010b  */
    /* JADX WARN: Code duplicated, block: B:73:0x010e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:83:0x012c  */
    /* JADX WARN: Code duplicated, block: B:85:0x0136  */
    /* JADX WARN: Code duplicated, block: B:86:0x013d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0141  */
    /* JADX WARN: Code duplicated, block: B:89:0x0150  */
    /* JADX WARN: Code duplicated, block: B:93:0x0156  */
    /* JADX WARN: Code duplicated, block: B:96:0x0153 A[SYNTHETIC] */
    public final Object a(String str, ContinuationImpl continuationImpl) {
        MenuListingCoordinator$fetch$1 menuListingCoordinator$fetch$1;
        String str2;
        FasterOutletBanner fasterOutletBanner;
        String siblingOutletId;
        FasterOutletBanner fasterOutletBanner2;
        in.swiggy.android.tejas.feature.listing.l lVar;
        List listI;
        in.swiggy.android.tejas.f fVar;
        in.swiggy.android.tejas.h hVar;
        in.swiggy.android.tejas.feature.listing.l lVar2;
        List<ListingCardEntity> listI2;
        Restaurant data;
        if (continuationImpl instanceof MenuListingCoordinator$fetch$1) {
            menuListingCoordinator$fetch$1 = (MenuListingCoordinator$fetch$1) continuationImpl;
            int i2 = menuListingCoordinator$fetch$1.f34464e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                menuListingCoordinator$fetch$1.f34464e = i2 - Integer.MIN_VALUE;
            } else {
                menuListingCoordinator$fetch$1 = new MenuListingCoordinator$fetch$1(this, continuationImpl);
            }
        } else {
            menuListingCoordinator$fetch$1 = new MenuListingCoordinator$fetch$1(this, continuationImpl);
        }
        Object objA = menuListingCoordinator$fetch$1.f34462c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = menuListingCoordinator$fetch$1.f34464e;
        in.swiggy.android.dagger.y8 y8Var = this.f35389a;
        Restaurant restaurant = null;
        if (i3 == 0) {
            kotlin.l.b(objA);
            qd qdVarB = b(str);
            menuListingCoordinator$fetch$1.f34461a = str;
            menuListingCoordinator$fetch$1.f34464e = 1;
            objA = y8Var.a(qdVarB, menuListingCoordinator$fetch$1);
            if (objA != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            str = menuListingCoordinator$fetch$1.f34461a;
            kotlin.l.b(objA);
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fasterOutletBanner2 = menuListingCoordinator$fetch$1.b;
            kotlin.l.b(objA);
        }
        fVar = (in.swiggy.android.tejas.f) objA;
        if (fVar instanceof in.swiggy.android.tejas.h) {
            hVar = (in.swiggy.android.tejas.h) fVar;
        } else {
            hVar = null;
        }
        if (hVar != null && (lVar2 = (in.swiggy.android.tejas.feature.listing.l) hVar.c()) != null && (listI2 = lVar2.i()) != null) {
            for (ListingCardEntity listingCardEntity : listI2) {
                if (listingCardEntity instanceof RestaurantEntity) {
                    data = ((RestaurantEntity) listingCardEntity).getData();
                } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.header.model.f) {
                    data = ((in.swiggy.android.tejas.feature.menu.header.model.f) listingCardEntity).a().e().getData();
                } else {
                    data = null;
                }
                if (data != null) {
                    restaurant = data;
                    break;
                }
            }
            if (restaurant != null) {
                restaurant.fasterOutletBanner = fasterOutletBanner2;
            }
        }
        return objA;
        objA = (in.swiggy.android.tejas.f) objA;
        if ((str == null || StringsKt.T(str)) && (((str2 = this.b) == null || StringsKt.T(str2)) && !this.f35395h)) {
            in.swiggy.android.tejas.h hVar2 = objA instanceof in.swiggy.android.tejas.h ? (in.swiggy.android.tejas.h) objA : null;
            if (hVar2 == null || (lVar = (in.swiggy.android.tejas.feature.listing.l) hVar2.c()) == null || (listI = lVar.i()) == null) {
                fasterOutletBanner = null;
                break;
            }
            Iterator it = listI.iterator();
            do {
                if (!it.hasNext()) {
                    fasterOutletBanner = null;
                    break;
                }
                ListingCardEntity listingCardEntity2 = (ListingCardEntity) it.next();
                fasterOutletBanner = listingCardEntity2 instanceof RestaurantEntity ? ((RestaurantEntity) listingCardEntity2).getData().fasterOutletBanner : listingCardEntity2 instanceof in.swiggy.android.tejas.feature.menu.header.model.f ? ((in.swiggy.android.tejas.feature.menu.header.model.f) listingCardEntity2).a().e().getData().fasterOutletBanner : null;
            } while (fasterOutletBanner == null);
            if (fasterOutletBanner != null && fasterOutletBanner.getFastestOutletViewType() == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_AUTO_TRANSITION && (siblingOutletId = fasterOutletBanner.getSiblingOutletId()) != null) {
                if (StringsKt.T(siblingOutletId) || siblingOutletId.equals(this.f35390c)) {
                    siblingOutletId = null;
                }
                if (siblingOutletId != null) {
                    this.f35395h = true;
                    this.f35391d = true;
                    this.f35392e = this.f35390c;
                    this.f35390c = siblingOutletId;
                    this.f35393f = "faster-outlet";
                    this.f35394g = false;
                    qd qdVarB2 = b(null);
                    menuListingCoordinator$fetch$1.f34461a = null;
                    menuListingCoordinator$fetch$1.b = fasterOutletBanner;
                    menuListingCoordinator$fetch$1.f34464e = 2;
                    objA = y8Var.a(qdVarB2, menuListingCoordinator$fetch$1);
                    if (objA != coroutineSingletons) {
                        fasterOutletBanner2 = fasterOutletBanner;
                        fVar = (in.swiggy.android.tejas.f) objA;
                        if (fVar instanceof in.swiggy.android.tejas.h) {
                            hVar = (in.swiggy.android.tejas.h) fVar;
                        } else {
                            hVar = null;
                        }
                        if (hVar != null) {
                            while (r9.hasNext()) {
                                if (listingCardEntity instanceof RestaurantEntity) {
                                    data = ((RestaurantEntity) listingCardEntity).getData();
                                } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.header.model.f) {
                                    data = ((in.swiggy.android.tejas.feature.menu.header.model.f) listingCardEntity).a().e().getData();
                                } else {
                                    data = null;
                                }
                                if (data != null) {
                                    restaurant = data;
                                    break;
                                }
                            }
                            if (restaurant != null) {
                                restaurant.fasterOutletBanner = fasterOutletBanner2;
                            }
                        }
                    }
                    return coroutineSingletons;
                }
            }
        }
        return objA;
    }

    public final qd b(String str) {
        String str2;
        String str3 = this.f35390c;
        String str4 = this.f35392e;
        String str5 = this.f35393f;
        boolean z = this.f35394g;
        Function1 function1 = this.f35396i;
        return new qd(str3, str4, str5, str, z, (function1 == null || (str2 = (String) ((MenuComposeViewModel$2) function1).invoke(str3)) == null || StringsKt.T(str2)) ? null : str2);
    }
}
