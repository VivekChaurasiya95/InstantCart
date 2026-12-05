package in.swiggy.android.tejas.feature.menu;

import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.feature.menu.search.PostableSearchRequest;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.r;
import java.util.Map;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    private final in.swiggy.android.commons.utils.a appBuildDetails;

    @NotNull
    private final in.swiggy.android.tejas.api.c errorChecker;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c errorTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c exceptionTransformer;

    @NotNull
    private final IFavouriteAPI favouriteApi;

    @NotNull
    private final IMeuItemCollectionResultAPI itemCollectionResultAPI;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c listingResponseTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c listingResponseWithGandalfResponseTransformer;

    @NotNull
    private final IMenuListingAPI menuListingAPI;

    public f(in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, IMenuListingAPI iMenuListingAPI, IMeuItemCollectionResultAPI iMeuItemCollectionResultAPI, IFavouriteAPI iFavouriteAPI, in.swiggy.android.tejas.api.c cVar3, in.swiggy.android.tejas.commons.transformers.c cVar4, in.swiggy.android.tejas.e eVar, in.swiggy.android.commons.utils.a aVar) {
        cVar.getClass();
        cVar2.getClass();
        iMenuListingAPI.getClass();
        iMeuItemCollectionResultAPI.getClass();
        cVar3.getClass();
        cVar4.getClass();
        aVar.getClass();
        this.listingResponseTransformer = cVar;
        this.listingResponseWithGandalfResponseTransformer = cVar2;
        this.menuListingAPI = iMenuListingAPI;
        this.itemCollectionResultAPI = iMeuItemCollectionResultAPI;
        this.favouriteApi = iFavouriteAPI;
        this.errorChecker = cVar3;
        this.errorTransformer = cVar4;
        this.exceptionTransformer = eVar;
        this.appBuildDetails = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0090, code lost:
    
        if (r0 == r9) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, double d2, double d3, Object obj, String str2, ContinuationImpl continuationImpl) {
        MenuListingManager$getCrossSellItems$1 menuListingManager$getCrossSellItems$1;
        Response response;
        if (continuationImpl instanceof MenuListingManager$getCrossSellItems$1) {
            menuListingManager$getCrossSellItems$1 = (MenuListingManager$getCrossSellItems$1) continuationImpl;
            int i2 = menuListingManager$getCrossSellItems$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                menuListingManager$getCrossSellItems$1.label = i2 - Integer.MIN_VALUE;
            } else {
                menuListingManager$getCrossSellItems$1 = new MenuListingManager$getCrossSellItems$1(this, continuationImpl);
            }
        } else {
            menuListingManager$getCrossSellItems$1 = new MenuListingManager$getCrossSellItems$1(this, continuationImpl);
        }
        MenuListingManager$getCrossSellItems$1 menuListingManager$getCrossSellItems$2 = menuListingManager$getCrossSellItems$1;
        Object crossSellJsonItems = menuListingManager$getCrossSellItems$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = menuListingManager$getCrossSellItems$2.label;
        try {
            if (i3 == 0) {
                l.b(crossSellJsonItems);
                boolean zG = ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g();
                IMenuListingAPI iMenuListingAPI = this.menuListingAPI;
                if (zG) {
                    menuListingManager$getCrossSellItems$2.L$0 = null;
                    menuListingManager$getCrossSellItems$2.L$1 = null;
                    menuListingManager$getCrossSellItems$2.L$2 = null;
                    menuListingManager$getCrossSellItems$2.D$0 = d2;
                    menuListingManager$getCrossSellItems$2.D$1 = d3;
                    menuListingManager$getCrossSellItems$2.label = 1;
                    crossSellJsonItems = iMenuListingAPI.getCrossSellItems(str, d2, d3, str2, obj, menuListingManager$getCrossSellItems$2);
                    if (crossSellJsonItems == coroutineSingletons) {
                    }
                    response = (Response) crossSellJsonItems;
                } else {
                    menuListingManager$getCrossSellItems$2.L$0 = null;
                    menuListingManager$getCrossSellItems$2.L$1 = null;
                    menuListingManager$getCrossSellItems$2.L$2 = null;
                    menuListingManager$getCrossSellItems$2.D$0 = d2;
                    menuListingManager$getCrossSellItems$2.D$1 = d3;
                    menuListingManager$getCrossSellItems$2.label = 2;
                    crossSellJsonItems = iMenuListingAPI.getCrossSellJsonItems(str, d2, d3, str2, obj, menuListingManager$getCrossSellItems$2);
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                l.b(crossSellJsonItems);
                response = (Response) crossSellJsonItems;
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(crossSellJsonItems);
                response = (Response) crossSellJsonItems;
            }
            return r.INSTANCE.b(response, this.errorChecker, this.listingResponseTransformer, this.errorTransformer);
        } catch (Exception e2) {
            s qVar = (s) this.exceptionTransformer.transform(e2);
            if (qVar == null) {
                qVar = new q(r.MESSAGE_UNSUCCESSFUL_RESPONSE, null, null, null, null, 30);
            }
            return new g(qVar, null, null, 30);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object b(boolean z, double d2, double d3, String str, PostableMenuRequest postableMenuRequest, String str2, Map map, ContinuationImpl continuationImpl) {
        MenuListingManager$getMenuListingWithGandalfResponse$1 menuListingManager$getMenuListingWithGandalfResponse$1;
        if (continuationImpl instanceof MenuListingManager$getMenuListingWithGandalfResponse$1) {
            menuListingManager$getMenuListingWithGandalfResponse$1 = (MenuListingManager$getMenuListingWithGandalfResponse$1) continuationImpl;
            int i2 = menuListingManager$getMenuListingWithGandalfResponse$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                menuListingManager$getMenuListingWithGandalfResponse$1.label = i2 - Integer.MIN_VALUE;
            } else {
                menuListingManager$getMenuListingWithGandalfResponse$1 = new MenuListingManager$getMenuListingWithGandalfResponse$1(this, continuationImpl);
            }
        } else {
            menuListingManager$getMenuListingWithGandalfResponse$1 = new MenuListingManager$getMenuListingWithGandalfResponse$1(this, continuationImpl);
        }
        MenuListingManager$getMenuListingWithGandalfResponse$1 menuListingManager$getMenuListingWithGandalfResponse$2 = menuListingManager$getMenuListingWithGandalfResponse$1;
        Object menuListing = menuListingManager$getMenuListingWithGandalfResponse$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = menuListingManager$getMenuListingWithGandalfResponse$2.label;
        try {
            if (i3 == 0) {
                l.b(menuListing);
                IMenuListingAPI iMenuListingAPI = this.menuListingAPI;
                menuListingManager$getMenuListingWithGandalfResponse$2.L$0 = null;
                menuListingManager$getMenuListingWithGandalfResponse$2.L$1 = null;
                menuListingManager$getMenuListingWithGandalfResponse$2.L$2 = null;
                menuListingManager$getMenuListingWithGandalfResponse$2.L$3 = null;
                menuListingManager$getMenuListingWithGandalfResponse$2.Z$0 = z;
                menuListingManager$getMenuListingWithGandalfResponse$2.D$0 = d2;
                menuListingManager$getMenuListingWithGandalfResponse$2.D$1 = d3;
                menuListingManager$getMenuListingWithGandalfResponse$2.label = 1;
                menuListing = iMenuListingAPI.getMenuListing(str, z, d2, d3, str2, postableMenuRequest, map, menuListingManager$getMenuListingWithGandalfResponse$2);
                if (menuListing == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(menuListing);
            }
            return r.INSTANCE.b((Response) menuListing, this.errorChecker, this.listingResponseWithGandalfResponseTransformer, this.errorTransformer);
        } catch (Exception e2) {
            s qVar = (s) this.exceptionTransformer.transform(e2);
            if (qVar == null) {
                qVar = new q(r.MESSAGE_UNSUCCESSFUL_RESPONSE, null, null, null, null, 30);
            }
            return new g(qVar, null, null, 30);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object c(String str, boolean z, double d2, double d3, String str2, PostableMenuRequest postableMenuRequest, ContinuationImpl continuationImpl) {
        MenuListingManager$getResolveMenuListingWithGandalfResponse$1 menuListingManager$getResolveMenuListingWithGandalfResponse$1;
        if (continuationImpl instanceof MenuListingManager$getResolveMenuListingWithGandalfResponse$1) {
            menuListingManager$getResolveMenuListingWithGandalfResponse$1 = (MenuListingManager$getResolveMenuListingWithGandalfResponse$1) continuationImpl;
            int i2 = menuListingManager$getResolveMenuListingWithGandalfResponse$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                menuListingManager$getResolveMenuListingWithGandalfResponse$1.label = i2 - Integer.MIN_VALUE;
            } else {
                menuListingManager$getResolveMenuListingWithGandalfResponse$1 = new MenuListingManager$getResolveMenuListingWithGandalfResponse$1(this, continuationImpl);
            }
        } else {
            menuListingManager$getResolveMenuListingWithGandalfResponse$1 = new MenuListingManager$getResolveMenuListingWithGandalfResponse$1(this, continuationImpl);
        }
        MenuListingManager$getResolveMenuListingWithGandalfResponse$1 menuListingManager$getResolveMenuListingWithGandalfResponse$2 = menuListingManager$getResolveMenuListingWithGandalfResponse$1;
        Object resolveMenuListing = menuListingManager$getResolveMenuListingWithGandalfResponse$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = menuListingManager$getResolveMenuListingWithGandalfResponse$2.label;
        try {
            if (i3 == 0) {
                l.b(resolveMenuListing);
                IMenuListingAPI iMenuListingAPI = this.menuListingAPI;
                menuListingManager$getResolveMenuListingWithGandalfResponse$2.L$0 = null;
                menuListingManager$getResolveMenuListingWithGandalfResponse$2.L$1 = null;
                menuListingManager$getResolveMenuListingWithGandalfResponse$2.L$2 = null;
                menuListingManager$getResolveMenuListingWithGandalfResponse$2.Z$0 = z;
                menuListingManager$getResolveMenuListingWithGandalfResponse$2.D$0 = d2;
                menuListingManager$getResolveMenuListingWithGandalfResponse$2.D$1 = d3;
                menuListingManager$getResolveMenuListingWithGandalfResponse$2.label = 1;
                resolveMenuListing = iMenuListingAPI.getResolveMenuListing(str, z, d2, d3, str2, postableMenuRequest, menuListingManager$getResolveMenuListingWithGandalfResponse$2);
                if (resolveMenuListing == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(resolveMenuListing);
            }
            return r.INSTANCE.b((Response) resolveMenuListing, this.errorChecker, this.listingResponseWithGandalfResponseTransformer, this.errorTransformer);
        } catch (Exception e2) {
            s qVar = (s) this.exceptionTransformer.transform(e2);
            if (qVar == null) {
                qVar = new q(r.MESSAGE_UNSUCCESSFUL_RESPONSE, null, null, null, null, 30);
            }
            return new g(qVar, null, null, 30);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object d(PostableSearchRequest postableSearchRequest, double d2, double d3, String str, ContinuationImpl continuationImpl) {
        MenuListingManager$getSearchListing$1 menuListingManager$getSearchListing$1;
        if (continuationImpl instanceof MenuListingManager$getSearchListing$1) {
            menuListingManager$getSearchListing$1 = (MenuListingManager$getSearchListing$1) continuationImpl;
            int i2 = menuListingManager$getSearchListing$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                menuListingManager$getSearchListing$1.label = i2 - Integer.MIN_VALUE;
            } else {
                menuListingManager$getSearchListing$1 = new MenuListingManager$getSearchListing$1(this, continuationImpl);
            }
        } else {
            menuListingManager$getSearchListing$1 = new MenuListingManager$getSearchListing$1(this, continuationImpl);
        }
        MenuListingManager$getSearchListing$1 menuListingManager$getSearchListing$2 = menuListingManager$getSearchListing$1;
        Object searchListing = menuListingManager$getSearchListing$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = menuListingManager$getSearchListing$2.label;
        try {
            if (i3 == 0) {
                l.b(searchListing);
                menuListingManager$getSearchListing$2.L$0 = null;
                menuListingManager$getSearchListing$2.L$1 = null;
                menuListingManager$getSearchListing$2.D$0 = d2;
                menuListingManager$getSearchListing$2.D$1 = d3;
                menuListingManager$getSearchListing$2.label = 1;
                boolean zG = ((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).g();
                IMenuListingAPI iMenuListingAPI = this.menuListingAPI;
                searchListing = zG ? iMenuListingAPI.getSearchListing(postableSearchRequest, d2, d3, str, menuListingManager$getSearchListing$2) : iMenuListingAPI.getSearchJsonListing(postableSearchRequest, d2, d3, str, menuListingManager$getSearchListing$2);
                if (searchListing == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(searchListing);
            }
            return r.INSTANCE.b((Response) searchListing, this.errorChecker, this.listingResponseTransformer, this.errorTransformer);
        } catch (Exception e2) {
            s qVar = (s) this.exceptionTransformer.transform(e2);
            if (qVar == null) {
                qVar = new q(r.MESSAGE_UNSUCCESSFUL_RESPONSE, null, null, null, null, 30);
            }
            return new g(qVar, null, null, 30);
        }
    }
}
