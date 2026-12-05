package in.swiggy.android.dagger;

import android.os.SystemClock;
import in.swiggy.android.compose.screen.host.MenuRoute;
import in.swiggy.android.compose.screen.host.qd;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import java.util.HashMap;
import kotlin.collections.builders.MapBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import retrofit2.Response;

/* JADX INFO: loaded from: classes4.dex */
public final class y8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.screen.host.t9 f40650a;
    public final /* synthetic */ MenuRoute b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ dagger.a f40651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.screen.host.prefetch.d f40652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.menu.usecase.interfaces.a f40653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f40654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ICartServiceProvider f40655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.smart_filters.f f40656h;

    public y8(in.swiggy.android.compose.screen.host.t9 t9Var, MenuRoute menuRoute, dagger.a aVar, in.swiggy.android.compose.screen.host.prefetch.d dVar, in.swiggy.android.tejas.feature.menu.usecase.interfaces.a aVar2, in.swiggy.koordinates.core.e eVar, ICartServiceProvider iCartServiceProvider, in.swiggy.android.smart_filters.f fVar) {
        this.f40650a = t9Var;
        this.b = menuRoute;
        this.f40651c = aVar;
        this.f40652d = dVar;
        this.f40653e = aVar2;
        this.f40654f = eVar;
        this.f40655g = iCartServiceProvider;
        this.f40656h = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0260 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:124:0x0262  */
    /* JADX WARN: Code duplicated, block: B:125:0x0264  */
    /* JADX WARN: Code duplicated, block: B:129:0x0284 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:130:0x0285  */
    /* JADX WARN: Code duplicated, block: B:132:0x0288  */
    /* JADX WARN: Code duplicated, block: B:133:0x028a  */
    /* JADX WARN: Code duplicated, block: B:137:0x02b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object a(qd qdVar, ContinuationImpl continuationImpl) {
        MenuComposeEntryDI$providesMenuListingDataSource$1$fetch$1 menuComposeEntryDI$providesMenuListingDataSource$1$fetch$1;
        PostableMenuRequest postableMenuRequestB;
        String strS;
        int i2;
        String str;
        qd qdVar2;
        String str2;
        String str3;
        String str4;
        PostableMenuRequest postableMenuRequest;
        in.swiggy.koordinates.core.e eVar;
        in.swiggy.android.tejas.feature.menu.usecase.interfaces.a aVar;
        boolean z;
        Object objA;
        boolean z2;
        Object objB;
        in.swiggy.android.tejas.h hVarB;
        in.swiggy.android.tejas.feature.listing.l lVar;
        if (continuationImpl instanceof MenuComposeEntryDI$providesMenuListingDataSource$1$fetch$1) {
            menuComposeEntryDI$providesMenuListingDataSource$1$fetch$1 = (MenuComposeEntryDI$providesMenuListingDataSource$1$fetch$1) continuationImpl;
            int i3 = menuComposeEntryDI$providesMenuListingDataSource$1$fetch$1.f39291h;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                menuComposeEntryDI$providesMenuListingDataSource$1$fetch$1.f39291h = i3 - Integer.MIN_VALUE;
            } else {
                menuComposeEntryDI$providesMenuListingDataSource$1$fetch$1 = new MenuComposeEntryDI$providesMenuListingDataSource$1$fetch$1(this, continuationImpl);
            }
        } else {
            menuComposeEntryDI$providesMenuListingDataSource$1$fetch$1 = new MenuComposeEntryDI$providesMenuListingDataSource$1$fetch$1(this, continuationImpl);
        }
        MenuComposeEntryDI$providesMenuListingDataSource$1$fetch$1 menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2 = menuComposeEntryDI$providesMenuListingDataSource$1$fetch$1;
        Object obj = menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39289f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39291h;
        MenuRoute menuRoute = this.b;
        if (i4 == 0) {
            kotlin.l.b(obj);
            postableMenuRequestB = androidx.camera.core.c.B(menuRoute);
            String str5 = menuRoute.S;
            boolean z3 = menuRoute.R;
            in.swiggy.android.compose.screen.host.t9 t9Var = this.f40650a;
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = t9Var.b.getCartService(new CartServiceProviderContext(t9Var.f35616g, null, 2, null)).getCart();
            if (cart.S() <= 0) {
                cart.F(null);
                cart.R(null);
            } else {
                String strH0 = cart.h0();
                if (strH0 != null && strH0.length() != 0 && (strS = cart.s()) != null && strS.length() != 0) {
                    postableMenuRequestB.L(cart.h0());
                    postableMenuRequestB.J(cart.s());
                }
            }
            t9Var.f35614e = postableMenuRequestB.getOfferIds();
            t9Var.f35615f = postableMenuRequestB.getCollectionId();
            String str6 = qdVar.f35482c;
            String str7 = qdVar.f35484e;
            String str8 = qdVar.b;
            String str9 = qdVar.f35481a;
            postableMenuRequestB.Z(str6);
            if (z3 && (str5 == null || str5.length() == 0)) {
                postableMenuRequestB.K();
            }
            in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = this.f40655g.getCartService(new CartServiceProviderContext(str9 == null ? "" : str9, null, 2, null)).getCart();
            String strG0 = cart2 != null ? cart2.g0() : null;
            Boolean boolValueOf = Boolean.valueOf(qdVar.f35483d);
            String str10 = qdVar.f35482c;
            if (!Intrinsics.e(str10, "faster-outlet") && !Intrinsics.e(str10, "store-selector")) {
                str10 = null;
            }
            if (str10 == null) {
                str10 = "";
            }
            com.google.android.play.core.splitinstall.l.c0(postableMenuRequestB, strG0, boolValueOf, str10, str8);
            in.swiggy.android.smart_filters.f fVar = this.f40656h;
            HashMap map = fVar.f64441a;
            if (!fVar.f64445f) {
                map = null;
            }
            com.google.android.play.core.splitinstall.l.e0(postableMenuRequestB, map);
            com.google.android.play.core.splitinstall.l.d0(postableMenuRequestB, fVar.b);
            String str11 = (str5 == null || !z3 || StringsKt.T(str5)) ? null : str5;
            i2 = (str7 == null || str7.equals("")) ? 1 : 0;
            str = menuRoute.e1;
            if (str != null) {
                if (i2 == 0) {
                    str3 = "page_offset";
                } else if (str11 != null) {
                    str3 = "seo_resolve";
                } else if (str8 != null) {
                    str3 = "outlet_switch";
                } else {
                    str3 = !Intrinsics.e(str9, in.swiggy.android.compose.screen.host.s0.D(menuRoute)) ? "restaurant_switch" : null;
                }
                if (str3 != null) {
                    StringBuilder sbW = defpackage.w.w("MENU_PREFETCH_SKIPPED key=", str, " reason=guard_", str3, " restaurant=");
                    sbW.append(str9);
                    sbW.append(" pageOffset=");
                    sbW.append(str7);
                    in.swiggy.android.commons.utils.w.e("MenuPrefetchMeasurement", sbW.toString());
                } else {
                    in.swiggy.android.compose.screen.host.prefetch.b bVar = (in.swiggy.android.compose.screen.host.prefetch.b) this.f40651c.get();
                    menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39285a = qdVar;
                    menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.b = postableMenuRequestB;
                    menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39286c = str11;
                    menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39287d = str;
                    menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39288e = i2;
                    menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39291h = 1;
                    Object objA2 = bVar.a(str, menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2);
                    if (objA2 != coroutineSingletons) {
                        qdVar2 = qdVar;
                        str4 = str11;
                        obj = objA2;
                    }
                }
                return coroutineSingletons;
            }
            qdVar2 = qdVar;
            str2 = str11;
            postableMenuRequest = postableMenuRequestB;
            eVar = this.f40654f;
            aVar = this.f40653e;
            if (str2 != null) {
                if (i2 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                double d2 = eVar.f85061a;
                double d3 = eVar.b;
                String str12 = qdVar2.f35485f;
                menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39285a = null;
                menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.b = null;
                menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39286c = null;
                menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39287d = null;
                menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39288e = i2;
                menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39291h = 2;
                objB = ((in.swiggy.android.menupage.usecase.a) aVar).b(str2, z2, d2, d3, str12, postableMenuRequest, menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2);
                if (objB == coroutineSingletons) {
                    return objB;
                }
            } else {
                if (i2 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                double d4 = eVar.f85061a;
                double d5 = eVar.b;
                String str13 = qdVar2.f35481a;
                String str14 = qdVar2.f35485f;
                MapBuilder mapBuilderZ = androidx.camera.core.c.z(menuRoute);
                menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39285a = null;
                menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.b = null;
                menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39286c = null;
                menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39287d = null;
                menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39288e = i2;
                menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39291h = 3;
                objA = ((in.swiggy.android.menupage.usecase.a) aVar).a(z, d4, d5, str13, postableMenuRequest, str14, mapBuilderZ, menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2);
                if (objA == coroutineSingletons) {
                    return objA;
                }
            }
            return coroutineSingletons;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                kotlin.l.b(obj);
                return obj;
            }
            if (i4 == 3) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i5 = menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39288e;
        String str15 = menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39287d;
        str4 = menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39286c;
        postableMenuRequestB = menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.b;
        qdVar2 = menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39285a;
        kotlin.l.b(obj);
        str = str15;
        i2 = i5;
        Response response = (Response) obj;
        if (response != null) {
            in.swiggy.android.compose.screen.host.prefetch.d dVar = this.f40652d;
            if (response.isSuccessful()) {
                com.swiggy.gandalf.widgets.v2.Response response2 = (com.swiggy.gandalf.widgets.v2.Response) response.body();
                if (response2 == null) {
                    in.swiggy.android.commons.utils.w.e("MenuPrefetchMeasurement", "MENU_PREFETCH_RESPONSE_REJECTED reason=empty_body httpCode=" + response.code());
                } else {
                    try {
                        lVar = (in.swiggy.android.tejas.feature.listing.l) dVar.f35422a.transform(response2);
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.e("MenuPrefetchMeasurement", "MENU_PREFETCH_RESPONSE_REJECTED reason=transform_exception exception=".concat(e2.getClass().getSimpleName()));
                        lVar = null;
                    }
                    if (lVar == null) {
                        in.swiggy.android.commons.utils.w.e("MenuPrefetchMeasurement", "MENU_PREFETCH_RESPONSE_REJECTED reason=empty_transformed_listing");
                    } else {
                        hVarB = in.swiggy.android.tejas.f.a.b(in.swiggy.android.tejas.f.Companion, lVar, Integer.valueOf(response.code()), 2);
                    }
                }
            } else {
                in.swiggy.android.commons.utils.w.e("MenuPrefetchMeasurement", "MENU_PREFETCH_RESPONSE_REJECTED reason=http_unsuccessful httpCode=" + response.code());
            }
            hVarB = null;
        } else {
            hVarB = null;
        }
        if (hVarB != null) {
            Integer num = response != null ? new Integer(response.code()) : null;
            long jUptimeMillis = SystemClock.uptimeMillis();
            StringBuilder sbM = com.appsflyer.internal.k.m("MENU_PREFETCH_HIT key=", str, " httpCode=", " uptime=", num);
            sbM.append(jUptimeMillis);
            in.swiggy.android.commons.utils.w.e("MenuPrefetchMeasurement", sbM.toString());
            return hVarB;
        }
        String str16 = response == null ? "no_parked_or_expired_or_failed" : "mapper_rejected";
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        StringBuilder sbW2 = defpackage.w.w("MENU_PREFETCH_FALLBACK key=", str, " reason=", str16, " uptime=");
        sbW2.append(jUptimeMillis2);
        in.swiggy.android.commons.utils.w.e("MenuPrefetchMeasurement", sbW2.toString());
        str2 = str4;
        postableMenuRequest = postableMenuRequestB;
        eVar = this.f40654f;
        aVar = this.f40653e;
        if (str2 != null) {
            if (i2 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            double d6 = eVar.f85061a;
            double d7 = eVar.b;
            String str17 = qdVar2.f35485f;
            menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39285a = null;
            menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.b = null;
            menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39286c = null;
            menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39287d = null;
            menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39288e = i2;
            menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39291h = 2;
            objB = ((in.swiggy.android.menupage.usecase.a) aVar).b(str2, z2, d6, d7, str17, postableMenuRequest, menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2);
            if (objB == coroutineSingletons) {
                return objB;
            }
        } else {
            if (i2 != 0) {
                z = true;
            } else {
                z = false;
            }
            double d8 = eVar.f85061a;
            double d9 = eVar.b;
            String str18 = qdVar2.f35481a;
            String str19 = qdVar2.f35485f;
            MapBuilder mapBuilderZ2 = androidx.camera.core.c.z(menuRoute);
            menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39285a = null;
            menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.b = null;
            menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39286c = null;
            menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39287d = null;
            menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39288e = i2;
            menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2.f39291h = 3;
            objA = ((in.swiggy.android.menupage.usecase.a) aVar).a(z, d8, d9, str18, postableMenuRequest, str19, mapBuilderZ2, menuComposeEntryDI$providesMenuListingDataSource$1$fetch$2);
            if (objA == coroutineSingletons) {
                return objA;
            }
        }
        return coroutineSingletons;
    }
}
